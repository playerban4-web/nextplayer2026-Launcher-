package com.exemplo.launcher.game;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class GameLauncher {

    public void launchGame(String javaPath, String nativesDir, String classpath,
                           String username, String version, String gameDir,
                           String assetsDir, String assetIndex, String accessToken, String uuid) throws IOException {

        List<String> command = new ArrayList<>();
        command.add(javaPath); // Caminho do executável java (ex: "java" ou path do JDK)
        command.add("-Xmx2G"); // Memória RAM máxima alocada
        command.add("-Djava.library.path=" + nativesDir);
        command.add("-cp");
        command.add(classpath);

        // Classe principal do Minecraft
        command.add("net.minecraft.client.main.Main");

        // Argumentos do jogo
        command.add("--username");
        command.add(username);
        command.add("--version");
        command.add(version);
        command.add("--gameDir");
        command.add(gameDir);
        command.add("--assetsDir");
        command.add(assetsDir);
        command.add("--assetIndex");
        command.add(assetIndex);
        command.add("--accessToken");
        command.add(accessToken);
        command.add("--uuid");
        command.add(uuid);

        ProcessBuilder processBuilder = new ProcessBuilder(command);
        processBuilder.directory(new File(gameDir));
        processBuilder.inheritIO(); // Mostra os logs do Minecraft no console do launcher
        processBuilder.start();
    }
}
