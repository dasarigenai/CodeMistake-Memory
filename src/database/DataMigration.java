package database;

import model.Mistake;
import repository.MistakeRepository;
import repository.MySQLMistakeRepository;

import java.io.IOException;
import java.sql.SQLException;
import java.util.List;

public class DataMigration {

    public static void main(String[] args) {

        MistakeRepository fileRepository = new MistakeRepository();
        MySQLMistakeRepository mysqlRepository =
                new MySQLMistakeRepository();

        try {

            List<Mistake> mistakes = fileRepository.getAllMistakes();

            int migrated = 0;
            int skipped = 0;

            System.out.println("Starting Data Migration...");
            System.out.println("Records found in text file: " + mistakes.size());

            for (Mistake mistake : mistakes) {

                if (mysqlRepository.existsById(mistake.getId())) {

                    System.out.println(
                        "Skipped existing ID: " + mistake.getId()
                    );

                    skipped++;
                    continue;
                }

                mysqlRepository.saveMistake(mistake);

                System.out.println(
                    "Migrated ID: " + mistake.getId()
                );

                migrated++;
            }

            System.out.println("\nMigration Completed!");
            System.out.println("Total records: " + mistakes.size());
            System.out.println("Migrated: " + migrated);
            System.out.println("Skipped: " + skipped);

        } catch (IOException | SQLException e) {

            System.out.println("Migration failed!");
            System.out.println(e.getMessage());
        }
    }
}