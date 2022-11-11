package com.thunder.bluff.date;
import java.time.Duration;
import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.time.temporal.TemporalUnit;
import java.util.Date;
/**
 * @Project : mock-projet
 * @Package : com.mxc.mockmvc.mockprojet.util
 * @author : Terry
 * @email : terry.xu@mexc.com
 * @date : 2022年07月31日 6:33 PM
 */
public class LocalDateUtil {
    public static final String FORMAT_DEFAULT = "yyyyMMdd";
    public static final String FORMAT_HOUR = "yyyyMMddHH";
    public static final String FORMAT_ALL = "yyyy-MM-dd HH:mm:ss";
    public static final String FORMAT_MIN = "yyyy-MM-dd HH:mm";
    public static final String FORMAT_CHINESE = "yyyy年MM月dd日";
    public static final String FORMAT_ALL_M = "yyyy-MM-dd HH:mm:ss.SSS";
    public static final String FORMAT_SMALL = "yyyyMMddHHmmss";
    public static final String FORMAT_SMALL_L = "yyyyMMddHHmmssSSS";
    public static final String FORMAT_SMALL_HOUR = "yyyyMMddHH";
    public static final String FORMAT_SMALL_MIN = "yyyyMMddHHmm";
    public static final String FORMAT_SMALL_OTHER = "yyMMddHHmmss";
    public static final String FORMAT_DEFAULT_SMALL = "yyyy-MM-dd";
    public static final String FORMAT_TIME = "HH:mm:ss";
    public static final String FORMAT_CHINESE_REMOVE_YEAR = "MM月dd日";
    /**
     * 秒 =》LocalDateTime
     * @param seconds
     * @param type 一般情况下指定为LocalDateUtil.LocalDateTimeType.CTT
     * @return
     */
    public static LocalDateTime secondsToLDT(Long seconds, LocalDateTimeType type) {
        LocalDateTime localDateTime = LocalDateTime.ofInstant(Instant.ofEpochSecond(seconds), new DateSwitch(type).switchDate());
        return localDateTime;
    }
    /**
     * 秒 =》LocalDateTime
     * @param seconds
     * @return
     */
    public static LocalDateTime secondsToDefaultLDT(Long seconds) {
        LocalDateTime localDateTime = LocalDateTime.ofInstant(Instant.ofEpochSecond(seconds), new DateSwitch().switchDate());
        return localDateTime;
    }
    /**
     * 毫秒 =》LocalDateTime
     * @param millSeconds
     * @param type 一般情况下指定为LocalDateUtil.LocalDateTimeType.CTT
     * @return
     */
    public static LocalDateTime millSecondsToLDT(Long millSeconds, LocalDateTimeType type) {
        LocalDateTime localDateTime = LocalDateTime.ofInstant(Instant.ofEpochMilli(millSeconds), new DateSwitch(type).switchDate());
        return localDateTime;
    }
    /**
     * 毫秒 =》LocalDateTime
     * @param millSeconds
     * @return
     */
    public static LocalDateTime millSecondsToDefaultLDT(Long millSeconds) {
        LocalDateTime localDateTime = LocalDateTime.ofInstant(Instant.ofEpochMilli(millSeconds), new DateSwitch().switchDate());
        return localDateTime;
    }
    /**
     * 两个LocalDateTime的Duration
     * @param beginTime
     * @param endTime
     * @return
     */
    public static Duration timeDuration(LocalDateTime beginTime, LocalDateTime endTime) {
        Duration dur = Duration.between(beginTime, endTime);
        return dur;
    }
    /**
     * LocalDateTime 转 Date
     * @param time
     * @return
     */
    public static Date convertDefaultLDTToDate(LocalDateTime time) {
        return Date.from(time.atZone(new DateSwitch().switchDate()).toInstant());
    }
    /**
     * LocalDateTime 转 Date
     * @param time
     * @param type 一般情况下指定为LocalDateUtil.LocalDateTimeType.CTT
     * @return
     */
    public static Date convertLDTToDate(LocalDateTime time, LocalDateTimeType type) {
        return Date.from(time.atZone(new DateSwitch(type).switchDate()).toInstant());
    }
    /**
     * 获取指定日期的毫秒
     * @param time
     * @return
     */
    public static Long getMillSecondsByDefaultLDT(LocalDateTime time) {
        return time.atZone(new DateSwitch().switchDate()).toInstant().toEpochMilli();
    }
    /**
     * 获取指定日期的毫秒
     * @param time
     * @param type 一般情况下指定为LocalDateUtil.LocalDateTimeType.CTT
     * @return
     */
    public static Long getMillSecondsByLDT(LocalDateTime time, LocalDateTimeType type) {
        return time.atZone(new DateSwitch(type).switchDate()).toInstant().toEpochMilli();
    }
    /**
     * 获取指定日期的秒
     * @param time
     * @return
     */
    public static Long getSecondsByDefaultLDT(LocalDateTime time) {
        return time.atZone(new DateSwitch().switchDate()).toInstant().getEpochSecond();
    }
    /**
     * 获取指定日期的秒
     * @param time
     * @param type 一般情况下指定为LocalDateUtil.LocalDateTimeType.CTT
     * @return
     */
    public static Long getSecondsByLDT(LocalDateTime time, LocalDateTimeType type) {
        return time.atZone(new DateSwitch(type).switchDate()).toInstant().getEpochSecond();
    }
    /**
     * 获取指定时间的指定格式
     * @param time
     * @param pattern
     * @return
     */
    public static String formatTime(LocalDateTime time, String pattern) {
        return time.format(DateTimeFormatter.ofPattern(pattern));
    }
    /**
     * 日期加上一个数,根据field不同加不同值,field为ChronoUnit.*
     * @param time
     * @param number
     * @param field
     * @return
     */
    public static LocalDateTime plus(LocalDateTime time, long number, TemporalUnit field) {
        return time.plus(number, field);
    }
    /**
     * 日期减去一个数,根据field不同减不同值,field参数为ChronoUnit.*
     * @param time
     * @param number
     * @param field
     * @return
     */
    public static LocalDateTime minus(LocalDateTime time, long number, TemporalUnit field) {
        return time.minus(number, field);
    }
    public static LocalDateTime convertStringToLDT(String timeStr, String pattern) {
        return LocalDateTime.parse(timeStr, DateTimeFormatter.ofPattern(pattern));
    }
    public static class DateSwitch {
        private LocalDateUtil.LocalDateTimeType type;
        public DateSwitch() {
            this.type = LocalDateTimeType.NULL;
        }
        public DateSwitch(LocalDateUtil.LocalDateTimeType type) {
            this.type = type;
        }
        public ZoneId switchDate() {
            switch (this.type) {
                case ACT:
                case AET:
                case AGT:
                case ART:
                case AST:
                case BET:
                case BST:
                case CAT:
                case CNT:
                case CST:
                case CTT:
                case EAT:
                case ECT:
                case IET:
                case IST:
                case JST:
                case MIT:
                case NET:
                case NST:
                case PLT:
                case PNT:
                case PRT:
                case PST:
                case SST:
                case VST:
                case EST:
                case MST:
                case HST:
                    return ZoneId.of(ZoneId.SHORT_IDS.get(type.toString()));
                case NULL:
                default:
                    return ZoneId.of(ZoneId.systemDefault().getId());
            }
        }
    }
    public static enum LocalDateTimeType {
        /**
         * Australia/Darwin
         */
        ACT,
        /**
         * Australia/Sydney
         */
        AET,
        /**
         * America/Argentina/Buenos_Aires
         */
        AGT,
        /**
         * Africa/Cairo
         */
        ART,
        /**
         * America/Anchorage
         */
        AST,
        /**
         * America/Sao_Paulo
         */
        BET,
        /**
         * Asia/Dhaka
         */
        BST,
        /**
         * Africa/Harare
         */
        CAT,
        /**
         * America/St_Johns
         */
        CNT,
        /**
         * America/Chicago
         */
        CST,
        /**
         * Asia/Shanghai
         */
        CTT,
        /**
         * Africa/Addis_Ababa
         */
        EAT,
        /**
         * Europe/Paris
         */
        ECT,
        /**
         * America/Indiana/Indianapolis
         */
        IET,
        /**
         * Asia/Kolkata
         */
        IST,
        /**
         * Asia/Tokyo
         */
        JST,
        /**
         * Pacific/Apia
         */
        MIT,
        /**
         * Asia/Yerevan
         */
        NET,
        /**
         * Pacific/Auckland
         */
        NST,
        /**
         * Asia/Karachi
         */
        PLT,
        /**
         * America/Phoenix
         */
        PNT,
        /**
         * America/Puerto_Rico
         */
        PRT,
        /**
         * America/Los_Angeles
         */
        PST,
        /**
         * Pacific/Guadalcanal
         */
        SST,
        /**
         * Asia/Ho_Chi_Minh
         */
        VST,
        /**
         * -05:00
         */
        EST,
        /**
         * -07:00
         */
        MST,
        /**
         * -10:00
         */
        HST,
        NULL;
        private LocalDateTimeType() {
        }
    }
    public static void main(String[] args) {
        LocalDateTime secondsToDefaultLocalDateTime = secondsToDefaultLDT(1659265942L);
        System.out.println("secondsToDefaultLocalDateTime===============:" + secondsToDefaultLocalDateTime);
        LocalDateTime secondsToLocalDateTime = secondsToLDT(1659265942L, LocalDateTimeType.ART);
        System.out.println("secondsToLocalDateTime===============:" + secondsToLocalDateTime);
        LocalDateTime millSecondsToDefaultLocalDateTime = millSecondsToDefaultLDT(1659266500934L);
        System.out.println("millSecondsToDefaultLocalDateTime===============:" + millSecondsToDefaultLocalDateTime);
        LocalDateTime millSecondsToLocalDateTime = millSecondsToLDT(1659266500934L, LocalDateTimeType.CTT);
        System.out.println("millSecondsToLocalDateTime===============:" + millSecondsToLocalDateTime);
        Duration duration = timeDuration(secondsToDefaultLocalDateTime, millSecondsToDefaultLocalDateTime);
        System.out.println(String.format("两个时间相差%s天%s时%s分", duration.toDays(), duration.toHours(), duration.toMinutes()));
        Long millSecondsByDefaultLDT = getMillSecondsByDefaultLDT(LocalDateTime.now());
        System.out.println(millSecondsByDefaultLDT);
        System.out.println("millSecondsByDefaultLDT===============:" + millSecondsByDefaultLDT);
        Long millSecondsByLDT = getMillSecondsByLDT(LocalDateTime.now(), LocalDateTimeType.CTT);
        System.out.println("millSecondsByLDT===============:" + millSecondsByLDT);
        Long secondsByDefaultLDT = getSecondsByDefaultLDT(LocalDateTime.now());
        System.out.println("secondsByDefaultLDT===============:" + secondsByDefaultLDT);
        Long secondsByLDT = getSecondsByLDT(LocalDateTime.now(), LocalDateTimeType.CTT);
        System.out.println("secondsByLDT===============:" + secondsByLDT);
        LocalDateTime plus = plus(LocalDateTime.now(), 2, ChronoUnit.DAYS);
        System.out.println("plus===============:" + plus);
        String formatTimeAll = formatTime(LocalDateTime.now(), LocalDateUtil.FORMAT_ALL);
        System.out.println("formatTimeAll===============:" + formatTimeAll);
        String formatTimeChinese = formatTime(LocalDateTime.now(), LocalDateUtil.FORMAT_CHINESE);
        System.out.println("formatTimeChinese===============:" + formatTimeChinese);
        String formatTimeMin = formatTime(LocalDateTime.now(), LocalDateUtil.FORMAT_MIN);
        System.out.println("formatTimeMin===============:" + formatTimeMin);
        String FORMAT_ALL_M = formatTime(LocalDateTime.now(), LocalDateUtil.FORMAT_ALL_M);
        System.out.println("FORMAT_ALL_M===============:" + FORMAT_ALL_M);
        String FORMAT_SMALL = formatTime(LocalDateTime.now(), LocalDateUtil.FORMAT_SMALL);
        System.out.println("FORMAT_SMALL===============:" + FORMAT_SMALL);
        String FORMAT_SMALL_L = formatTime(LocalDateTime.now(), LocalDateUtil.FORMAT_SMALL_L);
        System.out.println("FORMAT_SMALL===============:" + FORMAT_SMALL_L);
        String FORMAT_SMALL_HOUR = formatTime(LocalDateTime.now(), LocalDateUtil.FORMAT_SMALL_HOUR);
        System.out.println("FORMAT_SMALL_HOUR===============:" + FORMAT_SMALL_HOUR);
        String FORMAT_SMALL_MIN = formatTime(LocalDateTime.now(), LocalDateUtil.FORMAT_SMALL_MIN);
        System.out.println("FORMAT_SMALL_MIN===============:" + FORMAT_SMALL_MIN);
        String FORMAT_SMALL_OTHER = formatTime(LocalDateTime.now(), LocalDateUtil.FORMAT_SMALL_OTHER);
        System.out.println("FORMAT_SMALL_OTHER===============:" + FORMAT_SMALL_OTHER);
        String FORMAT_DEFAULT_SMALL = formatTime(LocalDateTime.now(), LocalDateUtil.FORMAT_DEFAULT_SMALL);
        System.out.println("FORMAT_DEFAULT_SMALL===============:" + FORMAT_DEFAULT_SMALL);
        String FORMAT_TIME = formatTime(LocalDateTime.now(), LocalDateUtil.FORMAT_TIME);
        System.out.println("FORMAT_TIME===============:" + FORMAT_TIME);
        String FORMAT_CHINESE_REMOVE_YEAR = formatTime(LocalDateTime.now(), LocalDateUtil.FORMAT_CHINESE_REMOVE_YEAR);
        System.out.println("FORMAT_CHINESE_REMOVE_YEAR===============:" + FORMAT_CHINESE_REMOVE_YEAR);
        Date ldtToDate = convertDefaultLDTToDate(LocalDateTime.now());
        System.out.println("ldtToDate===============:" + ldtToDate);
        Date convertLDTToDate = convertLDTToDate(LocalDateTime.now(), LocalDateTimeType.CTT);
        System.out.println("convertLDTToDate===============:" + convertLDTToDate);
        LocalDateTime stringToLDT = convertStringToLDT("2022-07-31 23:23:23", LocalDateUtil.FORMAT_ALL);
        System.out.println("stringToLDT===============:" + stringToLDT);
        Date date = convertLDTToDate(stringToLDT, LocalDateTimeType.CTT);
        System.out.println("date===============:" + date);
    }
}

