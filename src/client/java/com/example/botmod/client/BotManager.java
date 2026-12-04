package com.example.botmod.client;

import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

public class BotManager {

    private static final int MAX_LOG_LINES = 200;
    private static final DateTimeFormatter FMT = DateTimeFormatter.ofPattern("HH:mm:ss");

    private final List<String> log = new ArrayList<>();
    private final List<String> bots = new ArrayList<>();

    public synchronized void start(String nick, int count) {
        if (nick.isEmpty()) nick = "Bot";
        for (int i = 1; i <= count; i++) {
            String name = count == 1 ? nick : nick + "_" + i;
            bots.add(name);
            log("[+] Utworzono bota: " + name);
        }
        log("Aktywnych botów: " + bots.size());
    }

    public synchronized void stopAll() {
        for (String name : bots) {
            log("[-] Zatrzymano bota: " + name);
        }
        bots.clear();
        log("Wszystkie boty zatrzymane.");
    }

    public synchronized void log(String msg) {
        log.add("[" + LocalTime.now().format(FMT) + "] " + msg);
        if (log.size() > MAX_LOG_LINES) {
            log.remove(0);
        }
    }

    public synchronized List<String> getLog() {
        return new ArrayList<>(log);
    }

    public synchronized int getBotCount() {
        return bots.size();
    }
}
