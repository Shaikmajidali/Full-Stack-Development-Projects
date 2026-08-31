//package Model;
//
//import java.io.InputStream;
//import java.util.List;
//
///**
// * Data.java — AIMS Student Portal Model
// * Holds all data needed by the dashboard, including detail lists
// * from the six supporting tables.
// */
//public class Data {
//
//    // ── Core BCA fields ──
//    private String STUDENT_NAME, ROLL_NO, PHONE, EMAIL, PASSWORD;
//    private String GENDER, COLLEGE;
//    private String FEE, DUE, PADEFEE, ATTENDANCE;
//    private String SEM1, SEM2, SEM3, SEM4, SEM5, SEM6;
//
//    private InputStream PHOTO, MEMO;
//    private byte[]      PHOTO_BYTES, MEMO_BYTES;
//
//    // ── Detail lists from joined tables ──
//    private List<AttendanceRow>    attendanceList;
//    private List<SemesterResultRow> semesterResults;
//    private List<FeeRow>           feeDetails;
//    private List<NoticeRow>        notices;
//    private List<DocumentRow>      documents;
//    private List<GalleryItem>      galleryItems;
//
//    // ================================================================
//    //  INNER ROW CLASSES
//    // ================================================================
//
//    public static class AttendanceRow {
//        public int    year, month, presentDays, absentDays, lateDays, totalDays;
//        public double overallPct;
//    }
//
//    public static class SemesterResultRow {
//        public int    semNumber, marks, maxMarks, resultYear;
//        public String subjectName, grade;
//    }
//
//    public static class FeeRow {
//        public int    id;
//        public String description, status, feeDate;
//        public double amount;
//    }
//
//    public static class NoticeRow {
//        public int    id;
//        public String title, body, noticeType, postedBy, postedAt;
//    }
//
//    public static class DocumentRow {
//        public int    id, fileSizeKb;
//        public String docName, docType, uploadedAt;
//    }
//
//    public static class GalleryItem {
//        public int    id, photoYear, photoMonth;
//        public String photoName, caption, uploadedAt;
//    }
//
//    // ================================================================
//    //  GETTERS & SETTERS — core fields
//    // ================================================================
//    public String getSTUDENT_NAME()  { return STUDENT_NAME; }
//    public void   setSTUDENT_NAME(String v) { STUDENT_NAME = v; }
//
//    public String getROLL_NO()       { return ROLL_NO; }
//    public void   setROLL_NO(String v)      { ROLL_NO = v; }
//
//    public String getPHONE()         { return PHONE; }
//    public void   setPHONE(String v)        { PHONE = v; }
//
//    public String getEMAIL()         { return EMAIL; }
//    public void   setEMAIL(String v)        { EMAIL = v; }
//
//    public String getPASSWORD()      { return PASSWORD; }
//    public void   setPASSWORD(String v)     { PASSWORD = v; }
//
//    public String getGENDER()        { return GENDER; }
//    public void   setGENDER(String v)       { GENDER = v; }
//
//    public String getCOLLEGE()       { return COLLEGE; }
//    public void   setCOLLEGE(String v)      { COLLEGE = v; }
//
//    public String getFEE()           { return FEE; }
//    public void   setFEE(String v)          { FEE = v; }
//
//    public String getDUE()           { return DUE; }
//    public void   setDUE(String v)          { DUE = v; }
//
//    public String getPADEFEE()       { return PADEFEE; }
//    public void   setPADEFEE(String v)      { PADEFEE = v; }
//
//    public String getATTENDANCE()    { return ATTENDANCE; }
//    public void   setATTENDANCE(String v)   { ATTENDANCE = v; }
//
//    public String getSEM1() { return SEM1; } public void setSEM1(String v) { SEM1 = v; }
//    public String getSEM2() { return SEM2; } public void setSEM2(String v) { SEM2 = v; }
//    public String getSEM3() { return SEM3; } public void setSEM3(String v) { SEM3 = v; }
//    public String getSEM4() { return SEM4; } public void setSEM4(String v) { SEM4 = v; }
//    public String getSEM5() { return SEM5; } public void setSEM5(String v) { SEM5 = v; }
//    public String getSEM6() { return SEM6; } public void setSEM6(String v) { SEM6 = v; }
//
//    public InputStream getPHOTO()    { return PHOTO; }
//    public void   setPHOTO(InputStream v)   { PHOTO = v; }
//
//    public InputStream getMEMO()     { return MEMO; }
//    public void   setMEMO(InputStream v)    { MEMO = v; }
//
//    public byte[] getPHOTO_BYTES()   { return PHOTO_BYTES; }
//    public void   setPHOTO_BYTES(byte[] v)  { PHOTO_BYTES = v; }
//
//    public byte[] getMEMO_BYTES()    { return MEMO_BYTES; }
//    public void   setMEMO_BYTES(byte[] v)   { MEMO_BYTES = v; }
//
//    // ── List getters/setters ──
//    public List<AttendanceRow>     getAttendanceList()   { return attendanceList; }
//    public void setAttendanceList(List<AttendanceRow> v) { attendanceList = v; }
//
//    public List<SemesterResultRow> getSemesterResults()        { return semesterResults; }
//    public void setSemesterResults(List<SemesterResultRow> v)  { semesterResults = v; }
//
//    public List<FeeRow>  getFeeDetails()          { return feeDetails; }
//    public void setFeeDetails(List<FeeRow> v)     { feeDetails = v; }
//
//    public List<NoticeRow> getNotices()           { return notices; }
//    public void setNotices(List<NoticeRow> v)     { notices = v; }
//
//    public List<DocumentRow> getDocuments()       { return documents; }
//    public void setDocuments(List<DocumentRow> v) { documents = v; }
//
//    public List<GalleryItem> getGalleryItems()    { return galleryItems; }
//    public void setGalleryItems(List<GalleryItem> v) { galleryItems = v; }
//}


//=====================================================================================================================================

package Model;

import java.io.InputStream;
import java.util.List;

/**
 * Data.java — AIMS Student Portal Model
 * Holds all data needed by the dashboard, including detail lists
 */
public class Data {

    // ── Core BCA fields ──
    private String STUDENT_NAME, ROLL_NO, PHONE, EMAIL, PASSWORD;
    private String GENDER, COLLEGE;
    private String FEE, DUE, PADEFEE, ATTENDANCE;
    private String SEM1, SEM2, SEM3, SEM4, SEM5, SEM6;

    // ✅ NEW FIELD ADDED
    private String NOTES;

    // ── Binary fields ──
    private InputStream PHOTO, MEMO;
    private byte[] PHOTO_BYTES, MEMO_BYTES;

    // ── Detail lists from joined tables ──
    private List<AttendanceRow> attendanceList;
    private List<SemesterResultRow> semesterResults;
    private List<FeeRow> feeDetails;
    private List<NoticeRow> notices;
    private List<DocumentRow> documents;
    private List<GalleryItem> galleryItems;

    // ================================================================
    // INNER ROW CLASSES
    // ================================================================

    public static class AttendanceRow {
        public int year, month, presentDays, absentDays, lateDays, totalDays;
        public double overallPct;
    }

    public static class SemesterResultRow {
        public int semNumber, marks, maxMarks, resultYear;
        public String subjectName, grade;
    }

    public static class FeeRow {
        public int id;
        public String description, status, feeDate;
        public double amount;
    }

    public static class NoticeRow {
        public int id;
        public String title, body, noticeType, postedBy, postedAt;
    }

    public static class DocumentRow {
        public int id, fileSizeKb;
        public String docName, docType, uploadedAt;
    }

    public static class GalleryItem {
        public int id, photoYear, photoMonth;
        public String photoName, caption, uploadedAt;
    }

    // ================================================================
    // GETTERS & SETTERS (CORE FIELDS)
    // ================================================================

    public String getSTUDENT_NAME() { return STUDENT_NAME; }
    public void setSTUDENT_NAME(String v) { STUDENT_NAME = v; }

    public String getROLL_NO() { return ROLL_NO; }
    public void setROLL_NO(String v) { ROLL_NO = v; }

    public String getPHONE() { return PHONE; }
    public void setPHONE(String v) { PHONE = v; }

    public String getEMAIL() { return EMAIL; }
    public void setEMAIL(String v) { EMAIL = v; }

    public String getPASSWORD() { return PASSWORD; }
    public void setPASSWORD(String v) { PASSWORD = v; }

    public String getGENDER() { return GENDER; }
    public void setGENDER(String v) { GENDER = v; }

    public String getCOLLEGE() { return COLLEGE; }
    public void setCOLLEGE(String v) { COLLEGE = v; }

    public String getFEE() { return FEE; }
    public void setFEE(String v) { FEE = v; }

    public String getDUE() { return DUE; }
    public void setDUE(String v) { DUE = v; }

    public String getPADEFEE() { return PADEFEE; }
    public void setPADEFEE(String v) { PADEFEE = v; }

    public String getATTENDANCE() { return ATTENDANCE; }
    public void setATTENDANCE(String v) { ATTENDANCE = v; }

    public String getSEM1() { return SEM1; }
    public void setSEM1(String v) { SEM1 = v; }

    public String getSEM2() { return SEM2; }
    public void setSEM2(String v) { SEM2 = v; }

    public String getSEM3() { return SEM3; }
    public void setSEM3(String v) { SEM3 = v; }

    public String getSEM4() { return SEM4; }
    public void setSEM4(String v) { SEM4 = v; }

    public String getSEM5() { return SEM5; }
    public void setSEM5(String v) { SEM5 = v; }

    public String getSEM6() { return SEM6; }
    public void setSEM6(String v) { SEM6 = v; }

    // ✅ NOTES GETTER & SETTER
    public String getNOTES() { return NOTES; }
    public void setNOTES(String v) { NOTES = v; }

    // ── Binary data ──
    public InputStream getPHOTO() { return PHOTO; }
    public void setPHOTO(InputStream v) { PHOTO = v; }

    public InputStream getMEMO() { return MEMO; }
    public void setMEMO(InputStream v) { MEMO = v; }

    public byte[] getPHOTO_BYTES() { return PHOTO_BYTES; }
    public void setPHOTO_BYTES(byte[] v) { PHOTO_BYTES = v; }

    public byte[] getMEMO_BYTES() { return MEMO_BYTES; }
    public void setMEMO_BYTES(byte[] v) { MEMO_BYTES = v; }

    // ── List getters/setters ──

    public List<AttendanceRow> getAttendanceList() { return attendanceList; }
    public void setAttendanceList(List<AttendanceRow> v) { attendanceList = v; }

    public List<SemesterResultRow> getSemesterResults() { return semesterResults; }
    public void setSemesterResults(List<SemesterResultRow> v) { semesterResults = v; }

    public List<FeeRow> getFeeDetails() { return feeDetails; }
    public void setFeeDetails(List<FeeRow> v) { feeDetails = v; }

    public List<NoticeRow> getNotices() { return notices; }
    public void setNotices(List<NoticeRow> v) { notices = v; }

    public List<DocumentRow> getDocuments() { return documents; }
    public void setDocuments(List<DocumentRow> v) { documents = v; }

    public List<GalleryItem> getGalleryItems() { return galleryItems; }
    public void setGalleryItems(List<GalleryItem> v) { galleryItems = v; }
}