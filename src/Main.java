public class Main {
    public static void main(String[] args) {
        Statistics stats = new Statistics();

        // Посещения для статистики
        // (second, userAgent, referer, ipAddress)
        stats.addHit(1, "Mozilla/5.0 (Windows NT 10.0; Win64; x64)", "https://google.com/search?q=mywebsite", "192.168.1.10"); // IP: 10, Sec: 1
        stats.addHit(1, "Mozilla/5.0 (Windows NT 10.0; Win64; x64)", "https://yandex.ru/news", "192.168.1.11");       // IP: 11, Sec: 1
        stats.addHit(2, "Opera/9.80 (Windows NT 6.1; WOW64)", "https://yandex.ru/news", "192.168.1.10");             // IP: 10, Sec: 2
        stats.addHit(2, "Baidu Bot (Some info)", "-", "66.249.66.1");                                               // БОТ! Не участвует в посекундном/пользовательском учете
        stats.addHit(3, "Mozilla/5.0 (Linux; Android 10)", "https://twitter.com/profile", "192.168.1.10");          // IP: 10, Sec: 3
        stats.addHit(3, "Mozilla/5.0 (Linux; Android 10)", "https://old.forum.net/topic/123", "192.168.1.12");       // IP: 12, Sec: 3
        stats.addHit(3, "Mozilla/5.0 (Linux; Android 10)", "http://www.anothersite.biz/page1.html", "192.168.1.12"); // IP: 12, Sec: 3

        // --- Результаты ---

        // Пиковая посещаемость:
        // Секунда 1: 2
        // Секунда 2: 1
        // Секунда 3: 3
        int peakPerSecond = stats.calculatePeakThroughputPerSecond();
        System.out.println("Пиковая посещаемость (за секунду, без ботов): " + peakPerSecond); // Ожидается: 3

        // Домены-рефереры:
        List<String> referers = stats.getRefererDomains();
        System.out.println("Список доменов-рефереров: " + referers); // Ожидается: [google.com, yandex.ru, twitter.com, old.forum.net, anothersite.biz]

        // Максимальная посещаемость одним пользователем:
        // IP 192.168.1.10: 3 посещения
        // IP 192.168.1.11: 1 посещение
        // IP 192.168.1.12: 2 посещения
        int maxPerUser = stats.calculateMaxHitsPerUser();
        System.out.println("Максимальная посещаемость одним пользователем (без ботов): " + maxPerUser); // Ожидается: 3
    }
}