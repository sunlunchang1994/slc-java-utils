package android.slc.query;

import android.slc.query.entity.QUserDateInfo;

import java.time.LocalDate;

/**
 * 用户日期信息验证工具类
 *
 * @author slc
 * @date 2022/03/12 下午 5:06
 */
public class UserDateInfoVerifyUtils {
    /**
     * 验证是否存在查询条件
     *
     * @param qUserDateInfo
     */
    public static void verify(QUserDateInfo qUserDateInfo) {
        if (qUserDateInfo == null) {
            throw new RuntimeException("请选择查询条件");
        }
    }

    /**
     * 校验年月是否存在
     *
     * @param qUserDateInfo
     */
    public static void verifyYm(QUserDateInfo qUserDateInfo) {
        if (qUserDateInfo.getYear() == null) {
            throw new RuntimeException("请选择年份");
        }
        if (qUserDateInfo.getMonth() == null) {
            throw new RuntimeException("请选择月份");
        }
    }

    /**
     * 检验年月日是否存在
     *
     * @param qUserDateInfo
     */
    public static void verifyYmd(QUserDateInfo qUserDateInfo) {
        verifyYm(qUserDateInfo);
        if (qUserDateInfo.getDay() == null) {
            throw new RuntimeException("请选择日期");
        }
    }

    /**
     * 校验用户信息和年月
     *
     * @param qUserDateInfo
     */
    public static void verifyUserYm(QUserDateInfo qUserDateInfo) {
        if (qUserDateInfo.getUserId() == null) {
            throw new RuntimeException("请选择用户");
        }
        verifyYm(qUserDateInfo);
    }

    /**
     * 校验用户信息和年月日
     *
     * @param qUserDateInfo
     */
    public static void verifyUserYmd(QUserDateInfo qUserDateInfo) {
        if (qUserDateInfo.getUserId() == null) {
            throw new RuntimeException("请选择用户");
        }
        verifyYmd(qUserDateInfo);
    }

    /**
     * 校验年月日是否合法
     *
     * @param qUserDateInfo
     */
    public static void verifyYmdLicit(QUserDateInfo qUserDateInfo) {
        verifyYmdLicit(qUserDateInfo, "查询时间不得大于当前时间");
    }

    public static void verifyYmdLicit(QUserDateInfo qUserDateInfo, String errorMsg) {
        LocalDate currentLocalDate = LocalDate.now();
        LocalDate targetLocalDate = currentLocalDate.withYear(qUserDateInfo.getYear()).withMonth(qUserDateInfo.getMonth());
        if (qUserDateInfo.getDay() != null) {
            targetLocalDate.withDayOfMonth(qUserDateInfo.getDay());
        }
        if (targetLocalDate.isAfter(currentLocalDate)) {
            throw new RuntimeException(errorMsg);
        }
    }
}
