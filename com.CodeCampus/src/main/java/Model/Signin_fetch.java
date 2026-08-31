package Model;

import java.sql.Date;

public class  Signin_fetch {

    private String fullName;
    private String fatherName;
    private String email;
    private String mobile;
    private String password;
    private String dob;
    private int age;
    private String gender;
    private String collegeName;
    private String aadhaarNumber;
    private String g_link;
    private String course;
    private String classTime;
    
    // ✅ FIXED: Changed from InputStream to byte[]
    // InputStream can only be read ONCE — after that it's empty
    // byte[] can be read unlimited times, safe to use across servlets
    private byte[] memoImage;
    private byte[] photoImage;
    private byte[] resumeImage;

    // ---------------- GETTERS & SETTERS ----------------

    public String getFullName() { return fullName; }
    public void setFullName(String fullName) { this.fullName = fullName; }

    public String getFatherName() { return fatherName; }
    public void setFatherName(String fatherName) { this.fatherName = fatherName; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getMobile() { return mobile; }
    public void setMobile(String mobile) { this.mobile = mobile; }

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }

    public String getDob() { return dob; }
    public void setDob(String dob) { this.dob = dob; }
    public void setDob(Date dob2) { this.dob = dob2.toString(); }

    public int getAge() { return age; }
    public void setAge(int age) { this.age = age; }

    public String getGender() { return gender; }
    public void setGender(String gender) { this.gender = gender; }

    public String getCollegeName() { return collegeName; }
    public void setCollegeName(String collegeName) { this.collegeName = collegeName; }

    public String getCourse() { return course; }
    public void setCourse(String course) { this.course = course; }

    public String getClassTime() { return classTime; }
    public void setClassTime(String classTime) { this.classTime = classTime; }

    public String getAadhaarNumber() { return aadhaarNumber; }
    public void setAadhaarNumber(String aadhaarNumber) { this.aadhaarNumber = aadhaarNumber; }

    public String getG_link() { return g_link; }
    public void setG_link(String g_link) { this.g_link = g_link; }

    // ✅ Photo - now byte[]
    public byte[] getPhotoImage() { return photoImage; }
    public void setPhotoImage(byte[] photoImage) { this.photoImage = photoImage; }

    // ✅ Memo - now byte[]
    public byte[] getMemoImage() { return memoImage; }
    public void setMemoImage(byte[] memoImage) { this.memoImage = memoImage; }

    // ✅ Resume - now byte[]
    public byte[] getResumeImage() { return resumeImage; }
    public void setResumeImage(byte[] resumeImage) { this.resumeImage = resumeImage; }
	public int getAttendance() {
		// TODO Auto-generated method stub
		return 0;
	}
}
