package com.thunder.bluff.utils;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/**
 * <b><code>CheckUtils</code></b>
 * <p/>
 * Description
 * <p/>
 * <b>Creation Time:</b> 2022/10/19 10:25 AM.
 *
 * @author zhennan.Xu
 * @since TerryXu-Tools
 */
public class CheckUtils {

    private List<Check> checks = new ArrayList<>();

    private CheckUtils() {
    }

    public static CheckUtils create() {
        return new CheckUtils();
    }

    public static void checkNull(Object value, String msg) {
        Check check = new Check(CheckType.NULL, value, msg);
        if (check.check()) {
            throw new RuntimeException();
        }
    }

    public static void checkNull(Object value, Integer code, String msg) {
        Check check = new Check(CheckType.NULL, value, code, msg);
        if (check.check()) {
            throw new RuntimeException();
        }
    }

    public static void checkEmpty(Object value, String msg) {
        Check check = new Check(CheckType.EMPTY, value, msg);
        if (check.check()) {
            throw new RuntimeException();
        }
    }

    public static void checkEmpty(Object value, Integer code, String msg) {
        Check check = new Check(CheckType.EMPTY, value, code, msg);
        if (check.check()) {
            throw new RuntimeException();
        }
    }

    public static void checkBlank(Object value, String msg) {
        Check check = new Check(CheckType.BLANK, value, msg);
        if (check.check()) {
            throw new RuntimeException();
        }
    }

    public static void checkBlank(Object value, Integer code, String msg) {
        Check check = new Check(CheckType.BLANK, value, code, msg);
        if (check.check()) {
            throw new RuntimeException();
        }
    }

    public CheckUtils addCheckNull(Object value, String msg) {
        this.checks.add(new Check(CheckType.NULL, value, msg));
        return this;
    }

    public CheckUtils addCheckNull(Object value, Integer code, String msg) {
        this.checks.add(new Check(CheckType.NULL, value, code, msg));
        return this;
    }

    public CheckUtils addCheckEmpty(Object value, String msg) {
        this.checks.add(new Check(CheckType.EMPTY, value, msg));
        return this;
    }

    public CheckUtils addCheckEmpty(Object value, Integer code, String msg) {
        this.checks.add(new Check(CheckType.EMPTY, value, code, msg));
        return this;
    }

    public CheckUtils addCheckBlank(String value, String msg) {
        this.checks.add(new Check(CheckType.BLANK, value, msg));
        return this;
    }

    public CheckUtils addCheckBlank(String value, Integer code, String msg) {
        this.checks.add(new Check(CheckType.BLANK, value, code, msg));
        return this;
    }

    public void check() {
        if (!this.checks.isEmpty()) {
            Iterator var1 = this.checks.iterator();
            Check check;
            do {
                if (!var1.hasNext()) {
                    return;
                }
                check = (Check) var1.next();
            } while (!check.check());
            throw new RuntimeException();
        }
    }

    public List<String> checkBatch() {
        List<String> msgList = new ArrayList<>();
        if (this.checks.isEmpty()) {
            return msgList;
        } else {
            Iterator var2 = this.checks.iterator();

            while (var2.hasNext()) {
                Check check = (Check) var2.next();
                if (check.check()) {
                    msgList.add(check.getMsg());
                }
            }
            return msgList;
        }
    }

    public static class Check {

        private CheckType type;
        private Object value;
        private Integer code;
        private String msg;

        public Check(CheckType type, Object value, String msg) {
            this(type, value, Integer.valueOf(600), msg);
        }

        public Check(CheckType type, Object value, Integer code, String msg) {
            this.type = type;
            this.value = value;
            this.code = code;
            this.msg = msg;
        }

        public Integer getCode() {
            return this.code;
        }

        public String getMsg() {
            return this.msg;
        }

        public boolean check() {
            switch (this.type) {
                case NULL:
                    return ObjUtils.isNull(this.value);
                case EMPTY:
                    return ObjUtils.isEmpty(this.value);
                case BLANK:
                    return ObjUtils.isBlank(this.value);
                default:
                    return false;
            }
        }
    }

    public static enum CheckType {
        NULL,
        EMPTY,
        BLANK;

        private CheckType() {
        }
    }
}
