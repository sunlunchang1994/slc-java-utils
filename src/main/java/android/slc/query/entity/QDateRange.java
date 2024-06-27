package android.slc.query.entity;

import java.io.Serializable;
import java.time.LocalDate;

/**
 * 请假时长明细数据传输对象实体类
 *
 * @author BladeX
 * @since 2021-11-24
 */
public class QDateRange implements Serializable {
    private static final long serialVersionUID = 1L;
    protected String timeStart;
    protected String timeEnd;

    private LocalDate timeStartByLocalDate;

    private LocalDate timeEndByLocalDate;

    public String getTimeStart() {
        return timeStart;
    }

    public void setTimeStart(String timeStart) {
        this.timeStart = timeStart;
    }

    public String getTimeEnd() {
        return timeEnd;
    }

    public void setTimeEnd(String timeEnd) {
        this.timeEnd = timeEnd;
    }

    public LocalDate getTimeStartByLocalDate() {
        return timeStartByLocalDate;
    }

    public void setTimeStartByLocalDate(LocalDate timeStartByLocalDate) {
        this.timeStartByLocalDate = timeStartByLocalDate;
    }

    public LocalDate getTimeEndByLocalDate() {
        return timeEndByLocalDate;
    }

    public void setTimeEndByLocalDate(LocalDate timeEndByLocalDate) {
        this.timeEndByLocalDate = timeEndByLocalDate;
    }
}
