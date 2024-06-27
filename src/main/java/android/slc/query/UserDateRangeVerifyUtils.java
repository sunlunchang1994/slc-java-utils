package android.slc.query;

import android.slc.utils.SlcTimeUtils;
import android.slc.query.entity.QUserDateRange;
import cn.hutool.core.date.DatePattern;
import cn.hutool.core.date.DateUtil;
import org.apache.commons.lang3.StringUtils;

/**
 * 用户日期信息验证工具类
 *
 * @author slc
 * @date 2022/03/12 下午 5:06
 */
public class UserDateRangeVerifyUtils {
    /**
     * 验证是否存在查询条件
     *
     * @param qUserDateRange
     */
    public static void verify(QUserDateRange qUserDateRange) {
        if (qUserDateRange == null) {
            throw new RuntimeException("请选择查询条件");
        }
    }

    /**
     * 校验开始时间是否存在
     *
     * @param qUserDateRange
     */
    public static void verifyTimeStart(QUserDateRange qUserDateRange) {
        verify(qUserDateRange);
        if (StringUtils.isEmpty(qUserDateRange.getTimeStart())) {
            throw new RuntimeException("请选择开始时间");
        }
    }


    /**
     * 校验结束时间是否存在
     *
     * @param qUserDateRange
     */
    public static void verifyTimeEnd(QUserDateRange qUserDateRange) {
        verify(qUserDateRange);
        if (StringUtils.isEmpty(qUserDateRange.getTimeEnd())) {
            throw new RuntimeException("请选择结束时间");
        }
    }

    /**
     * 检验开始和结束时间是否存在
     *
     * @param qUserDateRange
     */
    public static void verifyTime(QUserDateRange qUserDateRange) {
        verifyTimeStart(qUserDateRange);
        verifyTimeEnd(qUserDateRange);
    }

    /**
     * 校验用户信息和时间
     *
     * @param qUserDateRange
     */
    public static void verifyUserStart(QUserDateRange qUserDateRange) {
        verify(qUserDateRange);
        if (qUserDateRange.getUserId() == null) {
            throw new RuntimeException("请选择用户");
        }
        verifyTimeStart(qUserDateRange);
    }

    /**
     * 校验用户信息和时间
     *
     * @param qUserDateRange
     */
    public static void verifyUserEnd(QUserDateRange qUserDateRange) {
        verify(qUserDateRange);
        if (qUserDateRange.getUserId() == null) {
            throw new RuntimeException("请选择用户");
        }
        verifyTimeEnd(qUserDateRange);
    }

    /**
     * 校验用户信息和时间
     *
     * @param qUserDateRange
     */
    public static void verifyUserTime(QUserDateRange qUserDateRange) {
        verify(qUserDateRange);
        if (qUserDateRange.getUserId() == null) {
            throw new RuntimeException("请选择用户");
        }
        verifyTime(qUserDateRange);
    }

    /**
     * 校验年月日是否合法
     *
     * @param qUserDateRange
     */
    public static void verifyTimeLicit(QUserDateRange qUserDateRange) {
        verifyYmdLicit(qUserDateRange, "开始时间不得大于结束时间");
    }

    public static void verifyYmdLicit(QUserDateRange qUserDateRange, String errorMsg) {
        verifyTime(qUserDateRange);
        try {
            long timeStartM = DateUtil.parse(qUserDateRange.getTimeStart(), DatePattern.NORM_DATE_PATTERN).getTime();
            long timeEndM = DateUtil.parse(qUserDateRange.getTimeEnd(), DatePattern.NORM_DATE_PATTERN).getTime();
            if (timeStartM > timeEndM) {
                throw new RuntimeException(errorMsg);
            }
        } catch (Exception e) {
            throw new RuntimeException("时间格式错误");
        }
    }

    /**
     * 格式化时间
     *
     * @param qUserDateRange
     */
    public static void formatTime2Local(QUserDateRange qUserDateRange) {
        formatTime2Local(qUserDateRange, DatePattern.NORM_DATE_PATTERN);
    }

    public static void formatTime2Local(QUserDateRange qUserDateRange, String pattern) {
        try {
            if (StringUtils.isNotEmpty(qUserDateRange.getTimeStart())) {
                qUserDateRange.setTimeStartByLocalDate(SlcTimeUtils.date2LocalDate(DateUtil.parse(qUserDateRange.getTimeStart(), pattern)));
            }
            if (StringUtils.isNotEmpty(qUserDateRange.getTimeEnd())) {
                qUserDateRange.setTimeEndByLocalDate(SlcTimeUtils.date2LocalDate(DateUtil.parse(qUserDateRange.getTimeEnd(), pattern)));
            }
        } catch (Exception e) {
            throw new RuntimeException("时间格式错误");
        }
    }
}
