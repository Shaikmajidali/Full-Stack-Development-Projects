package Model;

import java.io.InputStream;
import java.sql.Date;

public class codecampus_Data 
{
    private String fullName;
    private String fatherName;
    private String email;
    private String mobile;
    private String password;

    private String dob;
    private int age;
    private String gender; 
    private String collegeName;

    private InputStream memoImage;
    private InputStream photoImage;
    private InputStream resumeImage;

    private String aadhaarNumber;
    private String g_link;

    // ✅ COURSE
    private String course;

    // ✅ NEW FIELD - CLASS TIME
    private String classTime;
    
    //----------ATTENDANCE ----------------
    private int  ATTENDANCE;
    
    private int   LAST_ATTENDANCE_DATE;
    

    public int getATTENDANCE() {
		return ATTENDANCE;
	}
	public void setATTENDANCE(int aTTENDANCE) {
		ATTENDANCE = aTTENDANCE;
	}
	public int getLAST_ATTENDANCE_DATE() {
		return LAST_ATTENDANCE_DATE;
	}
	public void setLAST_ATTENDANCE_DATE(int lAST_ATTENDANCE_DATE) {
		LAST_ATTENDANCE_DATE = lAST_ATTENDANCE_DATE;
	}
	public String getPassword() {
        return password;
    }
    public void setPassword(String password) {
        this.password = password;
    }

    public String getG_link() {
        return g_link;
    }
    public void setG_link(String g_link) {
        this.g_link = g_link;
    }

    // 🔹 Full Name
    public String getFullName() {
        return fullName;
    }
    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    // 🔹 Father Name
    public String getFatherName() {
        return fatherName;
    }
    public void setFatherName(String fatherName) {
        this.fatherName = fatherName;
    }

    // 🔹 Email
    public String getEmail() {
        return email;
    }
    public void setEmail(String email) {
        this.email = email;
    }

    // 🔹 Mobile
    public String getMobile() {
        return mobile;
    }
    public void setMobile(String mobile) {
        this.mobile = mobile;
    }

    // 🔹 DOB (String version)
    public String getDob() {
        return dob;
    }
    public void setDob(String dob) {
        this.dob = dob;
    }

    // 🔹 DOB (Date version - FIXED)
    public void setDob(Date dob2) {
        this.dob = dob2.toString();
    }

    // 🔹 Age
    public int getAge() {
        return age;
    }
    public void setAge(int age) {
        this.age = age;
    }

    // 🔹 Gender
    public String getGender() {
        return gender;
    }
    public void setGender(String gender) {
        this.gender = gender;
    }

    // 🔹 College
    public String getCollegeName() {
        return collegeName;
    }
    public void setCollegeName(String collegeName) {
        this.collegeName = collegeName;
    }

    // 🔹 Course
    public String getCourse() {
        return course;
    }
    public void setCourse(String course) {
        this.course = course;
    }

    // 🔹 CLASS TIME ✅
    public String getClassTime() {
        return classTime;
    }
    public void setClassTime(String classTime) {
        this.classTime = classTime;
    }

    // 🔹 Memo Image
    public InputStream getMemoImage() {
        return memoImage;
    }
    public void setMemoImage(InputStream memoImage) {
        this.memoImage = memoImage;
    }

    // 🔹 Photo Image
    public InputStream getPhotoImage() {
        return photoImage;
    }
    public void setPhotoImage(InputStream photoImage) {
        this.photoImage = photoImage;
    }

    // 🔹 Resume Image
    public InputStream getResumeImage() {
        return resumeImage;
    }
    public void setResumeImage(InputStream resumeImage) {
        this.resumeImage = resumeImage;
    }

    // 🔹 Aadhaar
    public String getAadhaarNumber() {
        return aadhaarNumber;
    }
    public void setAadhaarNumber(String aadhaarNumber) {
        this.aadhaarNumber = aadhaarNumber;
    }
}