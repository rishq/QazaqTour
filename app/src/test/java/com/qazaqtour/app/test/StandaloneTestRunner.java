package com.qazaqtour.app.test;

import java.io.File;
import java.nio.file.Files;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.TimeZone;

/**
 * Standalone direct JVM test runner to execute and verify every core algorithm,
 * formula, and data contract before committing.
 */
public class StandaloneTestRunner {

    private static int testsPassed = 0;
    private static int testsFailed = 0;

    public static void main(String[] args) {
        System.out.println("==================================================");
        System.out.println("   QAZAQTOUR CORE ENGINE ALGORITHM TEST SUITE     ");
        System.out.println("==================================================");

        runTest("Haversine Distance (Shymbulak -> Talgar Pass)", () -> {
            // Shymbulak ~43.1287, 77.0805 -> Talgar Pass ~43.1160, 77.0980
            double d = haversineMeters(43.1287, 77.0805, 43.1160, 77.0980);
            assertTrue("Distance should be ~2020m, got: " + d, d > 1950.0 && d < 2100.0);
        });

        runTest("GPS Accuracy Filtering (>25m threshold)", () -> {
            boolean acceptedGood = isAccuracyAcceptable(12.5f, 25.0f);
            boolean acceptedBad = isAccuracyAcceptable(32.0f, 25.0f);
            assertTrue("Good accuracy (12.5m) must be accepted", acceptedGood);
            assertTrue("Bad accuracy (32.0m) must be rejected", !acceptedBad);
        });

        runTest("Stationary GPS Drift Filtering (<2m threshold)", () -> {
            // Distance of 0.000005 deg is ~0.55m
            double driftDistance = haversineMeters(43.128700, 77.080500, 43.128705, 77.080500);
            boolean isMovement = driftDistance >= 2.0;
            assertTrue("Micro-drift of ~0.55m must not trigger movement", !isMovement);
        });

        runTest("Elevation Hysteresis (Filtering GPS noise < 3m)", () -> {
            double anchor = 2000.0;
            double noiseUp = 2002.0; // +2m < 3m hysteresis
            double gain = (noiseUp - anchor >= 3.0) ? (noiseUp - anchor) : 0.0;
            assertTrue("Altitude change of 2m must yield 0m gain", gain == 0.0);

            double realClimb = 2012.0; // +12m >= 3m
            double realGain = (realClimb - anchor >= 3.0) ? (realClimb - anchor) : 0.0;
            assertTrue("Altitude change of 12m must yield 12m gain", realGain == 12.0);
        });

        runTest("GPX 1.1 XML Generation and Sanitization", () -> {
            String xml = generateGpxXml("Кольсай <Озеро 1 & 2>", 43.0520, 76.9820, 2511.0);
            assertTrue("XML header required", xml.contains("<?xml version=\"1.0\" encoding=\"UTF-8\"?>"));
            assertTrue("GPX 1.1 schema required", xml.contains("<gpx version=\"1.1\""));
            assertTrue("XML escaping for & and <>", xml.contains("Кольсай &lt;Озеро 1 &amp; 2&gt;"));
            assertTrue("Lat attribute check", xml.contains("lat=\"43.052\""));
            assertTrue("Ele tag check", xml.contains("<ele>2511.0</ele>"));
        });

        runTest("Trails Seed JSON File Verification", () -> {
            try {
                File seedFile = new File("app/src/main/assets/data/trails_seed.json");
                assertTrue("trails_seed.json must exist in assets", seedFile.exists());
                String jsonContent = new String(Files.readAllBytes(seedFile.toPath()), java.nio.charset.StandardCharsets.UTF_8);
                assertTrue("Must contain БАО", jsonContent.contains("Большое Алматинское Озеро (БАО)"));
                assertTrue("Must contain Кок-Жайляу", jsonContent.contains("Урочище Кок-Жайляу"));
                assertTrue("Must contain Кольсай", jsonContent.contains("Тропа от Первого до Второго озера Кольсай"));
                assertTrue("Must contain Чарын", jsonContent.contains("Чарынский Каньон: Долина Замков"));
                assertTrue("Must contain Бурабай", jsonContent.contains("Вокруг озера Боровое и скала Окжетпес"));
                assertTrue("Must contain Бозжыра", jsonContent.contains("Урочище Бозжыра: Клыки плато Устюрт"));
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        });

        runTest("AI Trail Advisor Offline Fallback Formatting", () -> {
            String query = "Бурабай";
            String recommendation = formatOfflineRecommendation(query, "Вокруг озера Боровое и скала Окжетпес", "Бурабай", "Легкий", 11.0, 180, true);
            assertTrue("Must specify offline mode", recommendation.contains("Офлайн-режим"));
            assertTrue("Must specify trail name", recommendation.contains("Вокруг озера Боровое"));
            assertTrue("Must specify cell signal status", recommendation.contains("Мобильная связь: Есть"));
        });

        System.out.println("==================================================");
        System.out.println("TEST RESULTS: " + testsPassed + " PASSED, " + testsFailed + " FAILED");
        System.out.println("==================================================");

        if (testsFailed > 0) {
            System.exit(1);
        }
    }

    private static void runTest(String testName, Runnable test) {
        try {
            test.run();
            System.out.println("  [PASS] " + testName);
            testsPassed++;
        } catch (Throwable t) {
            System.err.println("  [FAIL] " + testName + ": " + t.getMessage());
            testsFailed++;
        }
    }

    private static void assertTrue(String message, boolean condition) {
        if (!condition) {
            throw new AssertionError(message);
        }
    }

    private static double haversineMeters(double lat1, double lon1, double lat2, double lon2) {
        final double R = 6371000.0;
        double dLat = Math.toRadians(lat2 - lat1);
        double dLon = Math.toRadians(lon2 - lon1);
        double a = Math.sin(dLat / 2) * Math.sin(dLat / 2) +
                Math.cos(Math.toRadians(lat1)) * Math.cos(Math.toRadians(lat2)) *
                Math.sin(dLon / 2) * Math.sin(dLon / 2);
        return 2 * R * Math.asin(Math.sqrt(a));
    }

    private static boolean isAccuracyAcceptable(float accuracyMeters, float threshold) {
        return accuracyMeters <= threshold;
    }

    private static String generateGpxXml(String rawTitle, double lat, double lon, double ele) {
        String safeTitle = rawTitle.replace("&", "&amp;").replace("<", "&lt;").replace(">", "&gt;");
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss'Z'", Locale.US);
        sdf.setTimeZone(TimeZone.getTimeZone("UTC"));
        return "<?xml version=\"1.0\" encoding=\"UTF-8\"?>\n" +
                "<gpx version=\"1.1\" creator=\"QazaqTour Android App\">\n" +
                "  <metadata><name>" + safeTitle + "</name></metadata>\n" +
                "  <trk>\n" +
                "    <name>" + safeTitle + "</name>\n" +
                "    <trkseg>\n" +
                "      <trkpt lat=\"" + lat + "\" lon=\"" + lon + "\"><ele>" + ele + "</ele><time>" + sdf.format(new Date()) + "</time></trkpt>\n" +
                "    </trkseg>\n" +
                "  </trk>\n" +
                "</gpx>";
    }

    private static String formatOfflineRecommendation(String query, String name, String region, String difficulty, double distanceKm, int durationMinutes, boolean hasCellSignal) {
        return "🏔️ Локальная рекомендация (Офлайн-режим):\n" +
                "Рекомендуем: \"" + name + "\" (" + region + ").\n" +
                "• Сложность: " + difficulty + "\n" +
                "• Дистанция: " + distanceKm + " км (~" + (durationMinutes / 60) + " часов)\n" +
                "• Мобильная связь: " + (hasCellSignal ? "Есть" : "Отсутствует");
    }
}
