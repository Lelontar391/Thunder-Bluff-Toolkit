package com.thunder.bluff.utils;

/**
 * <b><code>TimeUtils</code></b>
 * <p/>
 * Description
 * <p/>
 * <b>Creation Time:</b> 2022/10/16 8:46 AM.
 *
 * @author zhennan.Xu
 * @since TerryXu-Tools
 */
public class TimeUtils {
    /**
     * @return 当前毫秒数
     */
    public static long nowMs() {
        return System.currentTimeMillis();
    }

    /**
     * 当前毫秒与起始毫秒差
     *
     * @param startMillis 开始纳秒数
     * @return 时间差
     */
    public static long diffMs(long startMillis) {
        return diffMs(startMillis, nowMs());
    }

    public static long diffMs(long startMillis, long endMIllis) {
        return endMIllis - startMillis;
    }
}