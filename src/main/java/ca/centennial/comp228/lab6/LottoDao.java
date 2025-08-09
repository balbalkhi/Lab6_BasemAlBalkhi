package ca.centennial.comp228.lab6;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.List;
import java.util.stream.Collectors;

public final class LottoDao {

    private LottoDao() {}

    /** Save one run (run number + the 6 numbers) into DB. */
    public static void saveRun(int runNo, List<Integer> numbers) throws SQLException {
        // Convert [3, 18, 47, 66, 74, 99] -> "3,18,47,66,74,99"
        String nums = numbers.stream()
                .map(String::valueOf)
                .collect(Collectors.joining(","));

        String sql = "INSERT INTO lotto_run (run_no, numbers) VALUES (?, ?)";

        try (Connection c = Db.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, runNo);
            ps.setString(2, nums);
            ps.executeUpdate();
        }
    }
}
