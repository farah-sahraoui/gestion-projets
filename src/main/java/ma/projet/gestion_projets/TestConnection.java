package ma.projet.gestion_projets;


import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import javax.sql.DataSource;
import java.sql.Connection;

@Component
public class TestConnection implements CommandLineRunner {

    private final DataSource dataSource;

    public TestConnection(DataSource dataSource) {
        this.dataSource = dataSource;
    }

    @Override
    public void run(String... args) {
        try (Connection conn = dataSource.getConnection()) {
            System.out.println("✅ CONNEXION RÉUSSIE !");
            System.out.println("📊 Base de données : " + conn.getCatalog());

            // Vérifier si les tables existent
            var tables = conn.getMetaData().getTables(conn.getCatalog(), null, "%", new String[]{"TABLE"});
            System.out.println("📋 Tables trouvées :");
            boolean hasTables = false;
            while (tables.next()) {
                System.out.println("   - " + tables.getString("TABLE_NAME"));
                hasTables = true;
            }
            if (!hasTables) {
                System.out.println("   ⚠️ Aucune table trouvée !");
            }

        } catch (Exception e) {
            System.err.println("❌ ÉCHEC DE CONNEXION : " + e.getMessage());
        }
    }
}