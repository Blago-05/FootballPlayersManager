
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class PlayerDAO {

    // Извеждане на всички футболисти
    public List<Player> getAllPlayers() throws SQLException {

        List<Player> players = new ArrayList<>();
        String sql = "SELECT * FROM dbo.Players ORDER BY id";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                players.add(readPlayer(rs));
            }
        }

        return players;
    }

    // Добавяне на нов футболист
    public boolean addPlayer(Player player) throws SQLException {

        String sql = "INSERT INTO dbo.Players "
                + "(firstName, lastName, team, position, "
                + "nationality, age, shirtNumber) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?)";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            setPlayerParameters(stmt, player);

            return stmt.executeUpdate() > 0;
        }
    }

    // Редактиране на съществуващ футболист
    public boolean updatePlayer(Player player) throws SQLException {

        String sql = "UPDATE dbo.Players SET "
                + "firstName = ?, lastName = ?, team = ?, "
                + "position = ?, nationality = ?, age = ?, "
                + "shirtNumber = ? WHERE id = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            setPlayerParameters(stmt, player);
            stmt.setInt(8, player.getId());

            return stmt.executeUpdate() > 0;
        }
    }

    // Изтриване на футболист по ID
    public boolean deletePlayer(int id) throws SQLException {

        String sql = "DELETE FROM dbo.Players WHERE id = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);

            return stmt.executeUpdate() > 0;
        }
    }

    // Търсене на футболисти
    public List<Player> searchPlayers(String keyword)
            throws SQLException {

        List<Player> players = new ArrayList<>();

        String sql = "SELECT * FROM dbo.Players WHERE "
                + "firstName LIKE ? OR lastName LIKE ? "
                + "OR team LIKE ? OR position LIKE ? "
                + "OR nationality LIKE ? ORDER BY id";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            String search = "%" + keyword + "%";

            for (int i = 1; i <= 5; i++) {
                stmt.setString(i, search);
            }

            try (ResultSet rs = stmt.executeQuery()) {

                while (rs.next()) {
                    players.add(readPlayer(rs));
                }
            }
        }

        return players;
    }

    // Преобразуване на SQL запис в обект Player
    private Player readPlayer(ResultSet rs) throws SQLException {

        return new Player(
                rs.getInt("id"),
                rs.getString("firstName"),
                rs.getString("lastName"),
                rs.getString("team"),
                rs.getString("position"),
                rs.getString("nationality"),
                rs.getInt("age"),
                rs.getInt("shirtNumber")
        );
    }

    // Задаване на параметрите на SQL заявките
    private void setPlayerParameters(
            PreparedStatement stmt, Player player)
            throws SQLException {

        stmt.setString(1, player.getFirstName());
        stmt.setString(2, player.getLastName());
        stmt.setString(3, player.getTeam());
        stmt.setString(4, player.getPosition());
        stmt.setString(5, player.getNationality());
        stmt.setInt(6, player.getAge());
        stmt.setInt(7, player.getShirtNumber());
    }

    // Тестване на извеждането на футболистите
    public static void main(String[] args) {

        PlayerDAO dao = new PlayerDAO();

        try {
            List<Player> players = dao.getAllPlayers();

            for (Player player : players) {
                System.out.println(
                        player.getId() + ". "
                        + player.getFirstName() + " "
                        + player.getLastName() + " | "
                        + player.getTeam()
                );
            }

            System.out.println("Total players: " + players.size());

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}

