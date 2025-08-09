package ca.centennial.comp228.lab6;

import javafx.application.Application;
import javafx.application.Platform;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class App extends Application {

    // Thread pool for up to 5 concurrent lotto runs
    private ExecutorService pool;

    @Override
    public void start(Stage stage) {
        // === UI LAYOUT ===
        GridPane root = new GridPane();
        root.setPadding(new Insets(16));
        root.setHgap(10);
        root.setVgap(10);

        Label title = new Label("COMP228 - Lab 6 Lotto Game - Basem Al Balkhi");
        root.add(title, 0, 0, 2, 1);

        Button btnRun = new Button("Run Lotto");
        Button btnExit = new Button("Exit");
        root.add(btnRun, 0, 1);
        root.add(btnExit, 1, 1);

        TextArea output = new TextArea();
        output.setEditable(false);
        output.setPrefRowCount(12);
        output.setWrapText(true);
        root.add(output, 0, 2, 2, 1);

        btnExit.setOnAction(e -> stage.close());

        // === THREAD POOL ===
        pool = Executors.newFixedThreadPool(5); // up to 5 concurrent tasks

        // === DB INIT (just logs a message; schema/table already created in Step B) ===
        try {
            Db.ensureReady();
            output.appendText("DB ready: schema/table verified.\n");
        } catch (Exception ex) {
            output.appendText("DB init failed: " + ex.getMessage() + "\n");
        }

        // === BUTTON HANDLER → 5 threaded runs + SAVE EACH RUN ===
        btnRun.setOnAction(e -> {
            btnRun.setDisable(true);
            output.appendText("Starting 5 threaded runs...\n");

            int runs = 5;
            CountDownLatch latch = new CountDownLatch(runs);
            ArrayList<Future<List<Integer>>> futures = new ArrayList<>();

            for (int i = 1; i <= runs; i++) {
                final int runId = i;

                Callable<List<Integer>> task = () -> {
                    LottoGenerator gen = new LottoGenerator();
                    // Tiny random delay so results finish out of order (proves threading)
                    try { Thread.sleep(150 + (int)(Math.random() * 350)); } catch (InterruptedException ignored) {}
                    List<Integer> nums = gen.generateDefault();

                    // Save this run to DB
                    LottoDao.saveRun(runId, nums);

                    return nums;
                };

                Future<List<Integer>> f = pool.submit(task);
                futures.add(f);

                // When each result is ready, print it to the TextArea on the UI thread
                pool.submit(() -> {
                    try {
                        List<Integer> nums = f.get();
                        Platform.runLater(() ->
                                output.appendText("Run " + runId + ": " + nums + "\n"));
                    } catch (Exception ex) {
                        Platform.runLater(() ->
                                output.appendText("Run " + runId + " failed: " + ex.getMessage() + "\n"));
                    } finally {
                        latch.countDown();
                    }
                });
            }

            // When all runs finish, re-enable the button
            pool.submit(() -> {
                try { latch.await(); } catch (InterruptedException ignored) {}
                Platform.runLater(() -> {
                    output.appendText("All runs finished.\n");
                    btnRun.setDisable(false);
                });
            });
        });

        // === SCENE ===
        Scene scene = new Scene(root, 650, 380);
        stage.setTitle("Lab 6 - Lotto Game");
        stage.setScene(scene);
        stage.show();
    }

    @Override
    public void stop() {
        if (pool != null) pool.shutdownNow();
    }

    public static void main(String[] args) {
        launch();
    }
}
