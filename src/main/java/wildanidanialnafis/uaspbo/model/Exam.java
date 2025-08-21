package wildanidanialnafis.uaspbo.model;

import java.sql.Date;

public class Exam {

    private Long examId;

    private String examTitle;

    private Date dateFrom;

    private Date dateTo;

    private int hourFrom;

    private int hourTo;

    private int minuteFrom;

    private int minuteTo;

    private int timeMinute;

    private String status;

    private Long adminId;

    public Exam() {
    }

    public Exam(String examTitle, Date dateFrom, Date dateTo, int hourFrom, int hourTo, int minuteFrom, int minuteTo, int timeMinute, String status, Long adminId) {
        this.examTitle = examTitle;
        this.dateFrom = dateFrom;
        this.dateTo = dateTo;
        this.hourFrom = hourFrom;
        this.hourTo = hourTo;
        this.minuteFrom = minuteFrom;
        this.minuteTo = minuteTo;
        this.timeMinute = timeMinute;
        this.status = status;
        this.adminId = adminId;
    }

    public Long getExamId() {
        return examId;
    }

    public void setExamId(Long examId) {
        this.examId = examId;
    }

    public String getExamTitle() {
        return examTitle;
    }

    public void setExamTitle(String examTitle) {
        this.examTitle = examTitle;
    }

    public Date getDateFrom() {
        return dateFrom;
    }

    public void setDateFrom(Date dateFrom) {
        this.dateFrom = dateFrom;
    }

    public Date getDateTo() {
        return dateTo;
    }

    public void setDateTo(Date dateTo) {
        this.dateTo = dateTo;
    }

    public int getHourFrom() {
        return hourFrom;
    }

    public void setHourFrom(int hourFrom) {
        this.hourFrom = hourFrom;
    }

    public int getHourTo() {
        return hourTo;
    }

    public void setHourTo(int hourTo) {
        this.hourTo = hourTo;
    }

    public int getMinuteFrom() {
        return minuteFrom;
    }

    public void setMinuteFrom(int minuteFrom) {
        this.minuteFrom = minuteFrom;
    }

    public int getMinuteTo() {
        return minuteTo;
    }

    public void setMinuteTo(int minuteTo) {
        this.minuteTo = minuteTo;
    }

    public int getTimeMinute() {
        return timeMinute;
    }

    public void setTimeMinute(int timeMinute) {
        this.timeMinute = timeMinute;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public Long getAdminId() {
        return adminId;
    }

    public void setAdminId(Long adminId) {
        this.adminId = adminId;
    }
}
