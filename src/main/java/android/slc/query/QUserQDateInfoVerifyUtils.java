package android.slc.query;

import android.slc.query.entity.QUserDateInfo;

/**
 * 用户日期信息验证工具类
 *
 * @author slc
 * @date 2022/03/12 下午 5:06
 */
public class QUserQDateInfoVerifyUtils extends QDateInfoVerifyUtils {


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

}
