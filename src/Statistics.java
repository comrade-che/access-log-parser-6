import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

public class Statistics {

    // Свойство для хранения количества посещений по секундам (только для обычных браузеров)
    // Ключ: секунда (Integer), Значение: количество посещений в эту секунду (Integer)
    private Map<Integer, Integer> hitsPerSecond;

    // Свойство для хранения уникальных доменов-рефереров
    private Set<String> refererDomains;

    // Свойство для хранения количества посещений по IP-адресам (только для обычных браузеров)
    // Ключ: IP-адрес (String), Значение: количество посещений от этого IP (Integer)
    private Map<String, Integer> hitsPerUser;

    public Statistics() {
        this.hitsPerSecond = new HashMap<>();
        this.refererDomains = new HashSet<>();
        this.hitsPerUser = new HashMap<>();
    }

    public void addHit(int second, String userAgent, String referer, String ipAddress) {
        boolean isBot = isBot(userAgent);

        // 1. Учет посещений по секундам и по пользователям (если это не бот)
        if (!isBot) {
            // Учет посещений по секундам
            hitsPerSecond.put(second, hitsPerSecond.getOrDefault(second, 0) + 1);

            // Учет посещений по IP-адресам (пользователям)
            hitsPerUser.put(ipAddress, hitsPerUser.getOrDefault(ipAddress, 0) + 1);
        }

        // 2. Сбор доменов-рефереров
        String domain = extractDomain(referer);
        if (domain != null) {
            refererDomains.add(domain);
        }
    }

    // --- Вспомогательные методы ---

    private boolean isBot(String userAgent) {
        if (userAgent == null) {
            return false;
        }
        // Сравнение без учета регистра для надежности
        return userAgent.toLowerCase().contains("bot");
    }

    private String extractDomain(String url) {
        if (url == null || url.trim().isEmpty() || url.equals("-")) {
            return null;
        }

        try {
            // Удаляем протокол (http://, https://) и "www."
            String domain = url.replaceFirst("^(http[s]?://)", "")
                    .replaceFirst("^www\\.", "");

            // Находим первый слэш, чтобы обрезать путь
            int slashIndex = domain.indexOf('/');
            if (slashIndex != -1) {
                domain = domain.substring(0, slashIndex);
            }

            // Домен должен содержать хотя бы одну точку (например, example.com)
            if (!domain.contains(".")) {
                return null;
            }

            return domain;
        } catch (Exception e) {
            // Обработка возможных ошибок парсинга
            return null;
        }
    }

    // --- Методы расчёта ---

    public int calculatePeakThroughputPerSecond() {
        if (hitsPerSecond.isEmpty()) {
            return 0;
        }
        // Находим максимальное значение (количество посещений)
        return Collections.max(hitsPerSecond.values());
    }

    public List<String> getRefererDomains() {
        // Преобразуем HashSet в List для возврата
        return refererDomains.stream().collect(Collectors.toList());
    }

    public int calculateMaxHitsPerUser() {
        if (hitsPerUser.isEmpty()) {
            return 0;
        }
        // Находим максимальное значение (количество посещений)
        return Collections.max(hitsPerUser.values());
    }
}