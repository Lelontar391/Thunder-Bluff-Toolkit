package com.thunder.bluff.utils;

/**
 * <b><code>DistanceUtils</code></b>
 * <p/>
 * Description
 * <p/>
 * <b>Creation Time:</b> 2022/10/19 10:09 AM.
 *
 * @author zhennan.Xu
 * @since TerryXu-Tools
 */
public class DistanceUtils {

    private static final double EARTH_RADIUS = 6378137; // 赤道半径

    private static double rad(double d) {
        return d * Math.PI / 180.0;
    }

    public static Double getDistance(Double lon1, Double lat1, Double lon2, Double lat2) {

        if (lon1 == null || lat1 == null || lon2 == null || lat2 == null
            || lon1 == 0.0 || lat1 == 0.0 || lon2 == 0.0 || lat2 == 0.0)
            return 100000000d;

        double radLat1 = rad(lat1);
        double radLat2 = rad(lat2);
        double a = radLat1 - radLat2;
        double b = rad(lon1) - rad(lon2);
        double s = 2 * Math.asin(Math.sqrt(Math.pow(Math.sin(a / 2), 2) + Math.cos(radLat1) * Math.cos(radLat2) * Math.pow(Math.sin(b / 2), 2)));
        s = Math.round(s * EARTH_RADIUS);
        return s; // 单位m
    }

    private static Integer scoreForActivateChats(Integer activateChats) {
        Integer score;
        if (activateChats > 0 && activateChats <= 3) {
            score = 10;
        } else if (activateChats > 4 && activateChats <= 9) {
            score = 0;
        } else if (activateChats > 10 && activateChats <= 15) {
            score = -5;
        } else if (activateChats > 16 && activateChats <= 20) {
            score = -10;
        } else if (activateChats > 20 && activateChats <= 30) {
            score = -15;
        } else if (activateChats > 30 && activateChats <= 45) {
            score = -20;
        } else {
            score = -30;
        }
        return score;
    }

    private static Integer scoreForPassiveChats(Integer passiveChats) {
        Integer score;
        if (passiveChats == 0) {
            score = 10;
        } else if (passiveChats > 0 && passiveChats <= 3) {
            score = 5;
        } else if (passiveChats > 3 && passiveChats <= 6) {
            score = 0;
        } else if (passiveChats > 7 && passiveChats <= 10) {
            score = -15;
        } else {
            score = -20;
        }
        return score;
    }

    private static double calcFollwnums(Integer followNums) {
        if (followNums == null || followNums <= 0) {
            return 0;
        }
        if (followNums <= 2000) {
            return followNums * 0.01;
        }
        return 20;
    }

    private static double calcQualtityScore(Integer dynamicNums, Integer dynamicMaxLikes, Integer dynamicMaxReplies) {
        double result = 0;
        if (dynamicNums != null && dynamicNums > 0) {
            result += 10;
        }
        if (dynamicMaxLikes != null && dynamicMaxLikes >= 10) {
            result += 5;
        }

        if (dynamicMaxReplies != null && dynamicMaxReplies >= 5) {
            result += 10;
        }
        return result;
    }

    private static double calcBrief(Integer statementWords) {
        if (statementWords == null || statementWords <= 0) {
            return 0;
        } else if (statementWords < 15) {
            return 10;
        }
        return 20;
    }

    private static Double scoreForDistance(Double distance) {
        double score;
        if (distance <= 3.0) {
            score = 2.0;
        } else if (distance > 3.0 && distance <= 5.0) {
            score = 5.0;
        } else if (distance > 5.0 && distance <= 10.0) {
            score = 4.0;
        } else if (distance > 10.0) {
            score = 1.0;
        } else {
            score = 0.0d;
        }

        return score;
    }

    private static final String m1 = "有房 有车 工作稳定 年龄相仿 年龄比我大 同行业";
    private static final String m2 = "志同道合 健谈 讲义气 敢爱敢恨 成熟稳重 勤奋努力 孝顺 踏实 有责任心 有爱心 温柔体贴 认真负责 积极向上";

    private static final String wish_tags = "100010010001|积极向上\n" +
        "100010010002|认真负责\n" +
        "100010010003|温柔体贴\n" +
        "100010010004|有爱心\n" +
        "100010010005|有责任心\n" +
        "100010010006|踏实\n" +
        "100010010007|孝顺\n" +
        "100010010008|勤奋努力\n" +
        "100010010009|成熟稳重\n" +
        "100010010010|敢爱敢恨\n" +
        "100010010011|讲义气\n" +
        "100010010012|健谈\n" +
        "100010010013|志同道合\n" +
        "100010020001|有车\n" +
        "100010020002|有房\n" +
        "100010020003|工作稳定\n" +
        "100020010001|积极向上\n" +
        "100020010002|认真负责\n" +
        "100020010003|温柔体贴\n" +
        "100020010004|有爱心\n" +
        "100020010005|有责任心\n" +
        "100020010006|踏实\n" +
        "100020010007|孝顺\n" +
        "100020010008|勤奋努力\n" +
        "100020010009|成熟稳重\n" +
        "100020010010|敢爱敢恨\n" +
        "100020010011|讲义气\n" +
        "100020010012|健谈\n" +
        "100020010013|志同道合\n" +
        "100020020001|有车\n" +
        "100020020002|有房\n" +
        "100020020003|工作稳定\n" +
        "100020030001|年龄相仿\n" +
        "100020030002|年龄比我大";
}
