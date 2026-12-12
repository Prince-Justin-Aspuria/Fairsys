/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package database;

/**
 *
 * @author justi
 */

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class dbConnect {

    // Fixed location, independent of where the app is launched from
    private static final File DB_FILE = new File(
            System.getProperty("user.home"), "Fairsys/data/fairsys.db");
    private static final String URL = "jdbc:sqlite:" + DB_FILE.getAbsolutePath();

    // Old versions stored the DB in ./data/fairsys.db (relative to launch folder)
    private static final File LEGACY_DB = new File("data/fairsys.db");

    private static boolean prepared = false;

    private static synchronized void prepareDatabaseFile() {
        if (prepared) {
            return;
        }
        prepared = true;

        File folder = DB_FILE.getParentFile();
        if (!folder.exists()) {
            folder.mkdirs();
        }

        // One-time migration of the old database so existing records are kept
        if (!DB_FILE.exists() && LEGACY_DB.exists()) {
            try {
                Files.copy(LEGACY_DB.toPath(), DB_FILE.toPath(),
                        StandardCopyOption.COPY_ATTRIBUTES);
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }

    // Throws instead of returning null, so callers' catch (SQLException)
    // handles failures and no NullPointerException can occur.
    public static Connection getConnection() throws SQLException {
        prepareDatabaseFile();
        return DriverManager.getConnection(URL);
    }
}
