package com.bank.util;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class TransactionLogger {

    private static final String FILE_NAME = "transactions.txt";

    /**
     * Logs a transaction in a thread-safe manner.
     */
    public static synchronized void log(String data) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(FILE_NAME, true))) {
            bw.write(data);
            bw.newLine();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    /**
     * Returns last N transactions for a specific account.
     */
    public static List<String> getLastTransactions(String accountNo, int limit) {

        List<String> result = new ArrayList<>();

        File file = new File(FILE_NAME);
        if (!file.exists()) {
            return result;
        }

        try (BufferedReader br = new BufferedReader(new FileReader(file))) {

            String line;
            while ((line = br.readLine()) != null) {
                if (line.startsWith(accountNo + ",")) {
                    result.add(line);
                }
            }

        } catch (IOException e) {
            e.printStackTrace();
        }

        // Return last N records
        int fromIndex = Math.max(0, result.size() - limit);
        return result.subList(fromIndex, result.size());
    }
}
