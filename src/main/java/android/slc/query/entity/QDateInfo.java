package android.slc.query.entity;

import java.io.Serializable;

/**
 * @author slc
 * @date 2022/03/15 上午 9:18
 */
public class QDateInfo implements Serializable {

    protected Integer year;

    protected Integer month;

    protected Integer day;

    public Integer getYear() {
        return year;
    }

    public void setYear(Integer year) {
        this.year = year;
    }

    public Integer getMonth() {
        return month;
    }

    public void setMonth(Integer month) {
        this.month = month;
    }

    public Integer getDay() {
        return day;
    }

    public void setDay(Integer day) {
        this.day = day;
    }
}
