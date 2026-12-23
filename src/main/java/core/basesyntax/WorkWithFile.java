package core.basesyntax;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class WorkWithFile {
    private static final String CSV_DELIMITER = ",";
    private static final String SUPPLY_OPERATION = "supply";
    private static final String BUY_OPERATION = "buy";
    private static final String RESULT_LABEL = "result";

    public void getStatistic(String fromFileName, String toFileName) {
        int[] statistics = calculateStatistics(fromFileName);
        String report = createReport(statistics[0], statistics[1]);
        writeToFile(toFileName, report);
    }

    private int[] calculateStatistics(String fromFileName) {
        int supply = 0;
        int buy = 0;
        try (BufferedReader reader = new BufferedReader(new FileReader(fromFileName))) {
            String value = reader.readLine();
            while (value != null) {
                String[] parts = value.split(CSV_DELIMITER);
                String operation = parts[0];
                int amount = Integer.parseInt(parts[1]);
                if (operation.equals(SUPPLY_OPERATION)) {
                    supply += amount;
                } else if (operation.equals(BUY_OPERATION)) {
                    buy += amount;
                }
                value = reader.readLine();
            }
        } catch (IOException e) {
            throw new RuntimeException("Can't read a file",e);
        }
        int[] array = {supply, buy};

        return array;
    }

    private String createReport(int supply, int buy) {
        StringBuilder report = new StringBuilder();
        report.append(SUPPLY_OPERATION)
                .append(CSV_DELIMITER)
                .append(supply);
        report.append(System.lineSeparator());
        report.append(BUY_OPERATION)
                .append(CSV_DELIMITER)
                .append(buy);
        report.append(System.lineSeparator());
        final int result = supply - buy;
        report.append(RESULT_LABEL)
                .append(CSV_DELIMITER)
                .append(result);
        return report.toString();
    }

    public void writeToFile(String toFileName, String report) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(toFileName))) {
            writer.write(report);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
