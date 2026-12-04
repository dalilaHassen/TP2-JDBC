import java.sql.*;

public class TestConnexion {

    public static void main(String[] args) {

        String url = "jdbc:mysql://localhost:3306/isimm_lab2";
        String user = "root";
        String password = "Root123++";

        try (
            Connection con =
                DriverManager.getConnection(url, user, password)
        ) {

            System.out.println("Connexion réussie !");

            // 1. SELECT ALL
            System.out.println("\n--- TOUS LES ETUDIANTS ---");

            String sql1 = "SELECT * FROM students";

            try (
                Statement st = con.createStatement();
                ResultSet rs = st.executeQuery(sql1)
            ) {
                while (rs.next()) {
                    System.out.println(
                        rs.getInt("id") + " | " +
                        rs.getString("name") + " | " +
                        rs.getString("section") + " | " +
                        rs.getDouble("grade")
                    );
                }
            }

            // 2. SELECT WHERE SECTION = GL
            System.out.println("\n--- ETUDIANTS GL ---");

            String sql2 =
                "SELECT * FROM students WHERE section = ?";

            try (PreparedStatement ps =
                     con.prepareStatement(sql2)) {

                ps.setString(1, "GL");

                try (ResultSet rs = ps.executeQuery()) {
                    while (rs.next()) {
                        System.out.println(
                            rs.getInt("id") + " | " +
                            rs.getString("name") + " | " +
                            rs.getString("section") + " | " +
                            rs.getDouble("grade")
                        );
                    }
                }
            }

            // 3. INSERT
            System.out.println("\n--- INSERT ---");

            String sql3 =
                "INSERT INTO students (name, section, grade) " +
                "VALUES (?, ?, ?)";

            try (PreparedStatement ps =
                     con.prepareStatement(sql3)) {

                ps.setString(1, "Ahmed");
                ps.setString(2, "GL");
                ps.setDouble(3, 15.5);

                int rows = ps.executeUpdate();
                System.out.println(rows + " ligne(s) insérée(s).");
            }

            // 4. UPDATE
            System.out.println("\n--- UPDATE ---");

            String sql4 =
                "UPDATE students SET grade = ? WHERE id = ?";

            try (PreparedStatement ps =
                     con.prepareStatement(sql4)) {

                ps.setDouble(1, 17.5);
                ps.setInt(2, 1);

                int rows = ps.executeUpdate();
                System.out.println(rows + " ligne(s) modifiée(s).");
            }

            // 5. DELETE
            System.out.println("\n--- DELETE ---");

            String sql5 =
                "DELETE FROM students WHERE id = ?";

            try (PreparedStatement ps =
                     con.prepareStatement(sql5)) {

                ps.setInt(1, 1);

                int rows = ps.executeUpdate();
                System.out.println(rows + " ligne(s) supprimée(s).");
            }

            // 6. VERIFICATION FINALE
            System.out.println("\n--- CONTENU FINAL ---");

            try (
                Statement st = con.createStatement();
                ResultSet rs =
                    st.executeQuery("SELECT * FROM students")
            ) {
                while (rs.next()) {
                    System.out.println(
                        rs.getInt("id") + " | " +
                        rs.getString("name") + " | " +
                        rs.getString("section") + " | " +
                        rs.getDouble("grade")
                    );
                }
            }

        } catch (SQLException e) {
            System.out.println("Erreur SQL : " + e.getMessage());
            e.printStackTrace();
        }
    }
}