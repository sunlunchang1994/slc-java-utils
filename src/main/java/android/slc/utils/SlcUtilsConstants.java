package android.slc.utils;

public class SlcUtilsConstants {

    public static class Status {
        //处理数据库失败开始状态码
        public static final int STATUS_HANDLER_DB_FAIL_START = 0;
        //未删除flag
        public static final int STATUS_DEL_FLAG_UN = 0;
        public static final String STATUS_DEL_FLAG_UN_STR = STATUS_DEL_FLAG_UN + "";
        //删除flag
        public static final int STATUS_DEL_FLAG = 0;
        public static final String STATUS_DEL_FLAG_STR = STATUS_DEL_FLAG + "";
        //系统开关
        public static final int STATUS_SYS_NORMAL_DISABLE_ON = 0;//启用
        public static final int STATUS_SYS_NORMAL_DISABLE_OFF = 1;//停用
        public static final String STATUS_SYS_NORMAL_DISABLE_ON_STR = STATUS_SYS_NORMAL_DISABLE_ON + "";//启用
        public static final String STATUS_SYS_NORMAL_DISABLE_OFF_STR = STATUS_SYS_NORMAL_DISABLE_OFF + "";//停用

        //存在/不存在
        public static final Integer STATUS_EXIST = 1;
        public static final Integer STATUS_NOT_EXIST = 0;
        public static final String STATUS_EXIST_STR = STATUS_EXIST.toString();
        public static final String STATUS_NOT_EXIST_STR = STATUS_NOT_EXIST.toString();
    }

    public static class SqlConstants {
        public static final String SQL_LIMIT_1 = "limit 1";
    }
}
