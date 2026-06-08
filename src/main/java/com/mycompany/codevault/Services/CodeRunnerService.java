package com.mycompany.codevault.Services;

import javax.swing.JTextArea;
import javax.swing.SwingWorker;
import java.io.*;
import java.util.List;

public class CodeRunnerService {

    // Replaced ConsolePanel with JTextArea
    private final JTextArea consoleArea;

    private static final String TEMP_DIR  = System.getProperty("java.io.tmpdir")
                                            + File.separator + "codevault_run"
                                            + File.separator;
    private static final String FILE_NAME = "Main.java";
    private static final String CLASS_NAME = "Main";

    // Constructor now accepts JTextArea
    public CodeRunnerService(JTextArea consoleArea) {
        this.consoleArea = consoleArea;
    }

    public void runCode(String code, Runnable onComplete) {

        // Use JTextArea methods to clear and append text
        consoleArea.setText("");
        consoleArea.append("▶  Starting...\n");

        new SwingWorker<Void, String>() {

            @Override
            protected Void doInBackground() throws Exception {
                File tempDir = new File(TEMP_DIR);
                if (!tempDir.exists()) {
                    tempDir.mkdirs();
                }
                File sourceFile = new File(TEMP_DIR + FILE_NAME);
                try (FileWriter writer = new FileWriter(sourceFile)) {
                    writer.write(code);
                }
                publish("[INFO] Saved to: " + sourceFile.getAbsolutePath());

                publish("[Compiling...]");
                Process compileProcess = Runtime.getRuntime().exec(new String[]{
                    "javac",
                    "-d", TEMP_DIR,
                    sourceFile.getAbsolutePath()
                });

                String compileErrors = readStream(compileProcess.getErrorStream());
                int compileExitCode = compileProcess.waitFor();

                if (compileExitCode != 0) {
                    publish("\n[✗ Compilation Error]");
                    for (String line : compileErrors.split("\n")) {
                        publish(line);
                    }
                    return null;
                }
                publish("[✔ Compiled successfully]\n");

                publish("[Running output:]");
                publish("─────────────────────────────");
                Process runProcess = Runtime.getRuntime().exec(new String[]{
                    "java",
                    "-cp", TEMP_DIR,
                    CLASS_NAME
                });

                String programOutput = readStream(runProcess.getInputStream());
                String runtimeErrors = readStream(runProcess.getErrorStream());

                int runExitCode = runProcess.waitFor();

                if (!programOutput.isEmpty()) {
                    for (String line : programOutput.split("\n")) {
                        publish(line);
                    }
                }

                if (!runtimeErrors.isEmpty()) {
                    publish("\n[✗ Runtime Error]");
                    for (String line : runtimeErrors.split("\n")) {
                        publish(line);
                    }
                }

                publish("─────────────────────────────");
                publish("Process finished with exit code " + runExitCode);

                cleanUp(sourceFile);
                return null;
            }

            @Override
            protected void process(List<String> chunks) {
                for (String line : chunks) {
                    // JTextArea requires explicit newlines here
                    consoleArea.append(line + "\n");
                }
            }

            @Override
            protected void done() {
                if (onComplete != null) {
                    onComplete.run();
                }
                try {
                    get();
                } catch (java.util.concurrent.ExecutionException e) {
                    consoleArea.append("[Unexpected Error] " + e.getCause().getMessage() + "\n");
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            }

        }.execute();
    }

    private String readStream(InputStream stream) throws IOException {
        StringBuilder sb = new StringBuilder();
        try (BufferedReader reader = new BufferedReader(new InputStreamReader(stream))) {
            String line;
            while ((line = reader.readLine()) != null) {
                sb.append(line).append("\n");
            }
        }
        return sb.toString();
    }

    private void cleanUp(File sourceFile) {
        if (sourceFile.exists()) {
            sourceFile.delete();
        }
        File classFile = new File(TEMP_DIR + CLASS_NAME + ".class");
        if (classFile.exists()) {
            classFile.delete();
        }
    }
}