package dao;

public class DatabaseManager {
    private final String databaseUrl = "jdbc:sqlite:library.db";

    public String getDatabaseUrl() {
        return databaseUrl;
    }

    public void initialiseSchema() {
    }
}
