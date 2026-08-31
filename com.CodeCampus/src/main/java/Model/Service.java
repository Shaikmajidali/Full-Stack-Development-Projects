
package Model;

import java.io.ByteArrayInputStream;
import java.io.FileInputStream;
import java.io.InputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.time.LocalDate;
import java.util.Properties;
import java.util.Vector;

import javax.sql.rowset.JdbcRowSet;
import javax.sql.rowset.RowSetFactory;
import javax.sql.rowset.RowSetProvider;

import Model.Service;

public class Service {

    // ---------------- DATABASE CONNECTION ----------------

    public static Connection DBConnection() {

        Connection con = null;

        try {

            FileInputStream fis = new FileInputStream(
                    "C:\\Users\\Shafiya Anjum\\OneDrive\\Desktop\\Full Stack Development\\com.CodeCampus\\src\\main\\webapp\\OracleLoction.properties");

            Properties p = new Properties();
            p.load(fis);

            // Load Driver
            Class.forName(p.getProperty("key1"));

            // Create Connection
            con = DriverManager.getConnection(
                    p.getProperty("key2"),
                    p.getProperty("key3"),
                    p.getProperty("key4"));

            System.out.println("Database Connected ✅");

        }

        catch (Exception e) {

            System.out.println("❌ Database connection error");
            e.printStackTrace();

        }

        return con;
    }
    
    //---------------------Method--Demo1-----------------------------
    
    public static JdbcRowSet DEMO1()
    {
        JdbcRowSet jd = null;

        try
        {
            FileInputStream f = new FileInputStream(
            		"C:\\Users\\Shafiya Anjum\\OneDrive\\Desktop\\Full Stack Development\\com.CodeCampus\\src\\main\\webapp\\OracleLoction.properties"
            );

            Properties p = new Properties();
            p.load(f);

            Class.forName(p.getProperty("key1"));

            RowSetFactory rf = RowSetProvider.newFactory();
            jd = rf.createJdbcRowSet();

            jd.setUrl(p.getProperty("key2"));
            jd.setUsername(p.getProperty("key3"));
            jd.setPassword(p.getProperty("key4"));

        }
        catch (Exception e)
        {
            System.out.println("❌ DEMO1 FAILED");
            e.printStackTrace();   // IMPORTANT
        }

        return jd;
    }//close of method Demo1
    // ---------------- INSERT VIDEO----------------------------------------------------------------------

    public int UploadVideo(DataVideo data) {

        int rows = 0;

        String sql = "INSERT INTO CODECAMPUS_VIDEOS (TITLE, DESCRIPTION, VIDEO, UPLOAD_DATE, TIME_FOR_JOIN) "
                   + "VALUES (?, ?, ?, SYSDATE, ?)";

        if (data == null) {
            System.out.println("Data object is null ❌");
            return 0;
        }

        try {

            Connection con = DBConnection();

            if (con == null) {
                System.out.println("Database connection failed ❌");
                return 0;
            }

            PreparedStatement ps = con.prepareStatement(sql);

            // Set TITLE and DESCRIPTION
            ps.setString(1, data.getTitle());
            ps.setString(2, data.getDescription());

            // VIDEO (BLOB)
            InputStream videoStream = data.getVideo();
            if (videoStream != null) {
                ps.setBlob(3, videoStream);
            } else {
                ps.setNull(3, java.sql.Types.BLOB);
            }

            // TIME_FOR_JOIN
            if (data.getTimeForJoin() != null) {
                ps.setTimestamp(4, data.getTimeForJoin());
            } else {
                ps.setNull(4, java.sql.Types.TIMESTAMP);
            }

            // Execute
            rows = ps.executeUpdate();

            System.out.println("Rows inserted = " + rows);

            ps.close();
            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }

        return rows;
    }//close of method UploadVideo
    
// ----------------------------------------------Method--Register------------------------------------------------------------------------   
//    public int Register(codecampus_Data user) {
//        try {
//            Connection con = DBConnection();
//
//            String sql = "INSERT INTO CODECAMPUS_REGISTER "
//                    + "(FULL_NAME, FATHER_NAME, EMAIL, MOBILE, DOB, AGE, GENDER, COLLEGE_NAME, COURSE, MEMO_IMAGE, PHOTO_IMAGE, RESUME_IMAGE, AADHAAR_NUMBER, PASSWORD) "
//                    + "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
//
//            PreparedStatement ps = con.prepareStatement(sql);
//
//            ps.setString(1, user.getFullName());
//            ps.setString(2, user.getFatherName());
//            ps.setString(3, user.getEmail());
//            ps.setString(4, user.getMobile());
//            ps.setDate(5, java.sql.Date.valueOf(user.getDob()));
//            ps.setInt(6, user.getAge());
//            ps.setString(7, user.getGender());
//            ps.setString(8, user.getCollegeName());
//            ps.setString(9, user.getCourse());
//
//            ps.setBlob(10, user.getMemoImage());
//            ps.setBlob(11, user.getPhotoImage());
//            ps.setBlob(12, user.getResumeImage());
//
//            ps.setString(13, user.getAadhaarNumber());
//            ps.setString(14, user.getPassword()); // ✅ now correct
//
//            return ps.executeUpdate();
//
//        } catch (Exception e) {
//            e.printStackTrace();
//        }
//        return 0;
//    }//close of method Register
    
    public int Register(codecampus_Data user) {
        try {
            Connection con = DBConnection();

            String sql = "INSERT INTO CODECAMPUS_REGISTER "
                    + "(FULL_NAME, FATHER_NAME, EMAIL, MOBILE, DOB, AGE, GENDER, COLLEGE_NAME, COURSE, MEMO_IMAGE, PHOTO_IMAGE, RESUME_IMAGE, AADHAAR_NUMBER, PASSWORD) "
                    + "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, user.getFullName());
            ps.setString(2, user.getFatherName());
            ps.setString(3, user.getEmail());
            ps.setString(4, user.getMobile());
            ps.setDate(5, java.sql.Date.valueOf(user.getDob()));
            ps.setInt(6, user.getAge());
            ps.setString(7, user.getGender());
            ps.setString(8, user.getCollegeName());
            ps.setString(9, user.getCourse());

            ps.setBlob(10, user.getMemoImage());
            ps.setBlob(11, user.getPhotoImage());
            ps.setBlob(12, user.getResumeImage());

            ps.setString(13, user.getAadhaarNumber());
            ps.setString(14, user.getPassword());

            return ps.executeUpdate(); // ✅ success

        } 
        catch (java.sql.SQLIntegrityConstraintViolationException e) {

            String msg = e.getMessage();

            // 🔥 EMAIL DUPLICATE
            if (msg != null && msg.contains("EMAIL")) {
                return -1;
            }

            // 🔥 AADHAAR DUPLICATE
            else if (msg != null && msg.contains("AADHAAR")) {
                return -2;
            }

            return 0;
        } 
        catch (Exception e) {
            e.printStackTrace();
            return 0;
        }
    }
    
    
   
    
  //----------------------------------method--login-for-admin----------------------------------------------------------------------------------
      
    public codecampus_Data Login_Page(String EMAIL, String PASSWORD) {

        codecampus_Data D = null;

        try {
            // ✅ Step 1: Check admin credentials (hardcoded)
            String ADMIN_EMAIL = "admin@gmail.com";
            String ADMIN_PASSWORD = "admin123";

            if (!EMAIL.equals(ADMIN_EMAIL) || !PASSWORD.equals(ADMIN_PASSWORD)) {
                System.out.println("❌ Invalid Admin Credentials");
                return null;
            }

            // ✅ Step 2: If admin login success → fetch full data
            JdbcRowSet g = DEMO1();

            g.setCommand("SELECT * FROM CODECAMPUS_REGISTER");
            g.execute();

            // (Optional) You can return only a flag object or handle separately
            if (g.next()) {

                D = new codecampus_Data();

                D.setFullName(g.getString("FULL_NAME"));
                D.setFatherName(g.getString("FATHER_NAME"));
                D.setEmail(g.getString("EMAIL"));
                D.setMobile(g.getString("MOBILE"));
                D.setPassword(g.getString("PASSWORD"));
                D.setGender(g.getString("GENDER"));
                D.setCollegeName(g.getString("COLLEGE_NAME"));

                D.setDob(g.getString("DOB"));
                D.setAge(g.getInt("AGE"));
                D.setG_link(g.getString("G_LINK"));

                D.setAadhaarNumber(g.getString("AADHAAR_NUMBER"));

                InputStream memoStream = g.getBinaryStream("MEMO_IMAGE");
                if (memoStream != null) D.setMemoImage(memoStream);

                InputStream photoStream = g.getBinaryStream("PHOTO_IMAGE");
                if (photoStream != null) D.setPhotoImage(photoStream);

                InputStream resumeStream = g.getBinaryStream("RESUME_IMAGE");
                if (resumeStream != null) D.setResumeImage(resumeStream);
                
            }

        } catch (Exception e) {
            System.out.println("Error in Admin Login: " + e);
            e.printStackTrace();
        }

        return D;
    }//close of method Login_Page
 //--------------------------------------------To-See-Full-Data-------------------------------------------------------------------   
    public Vector<codecampus_Data> Fetch_Full_Data() {
        Vector<codecampus_Data> v = new Vector<>();

        try (JdbcRowSet J = Service.DEMO1()) {

            if (J == null) {
                throw new IllegalStateException("Service.DEMO1() returned null JdbcRowSet");
            }

            J.setCommand("SELECT FULL_NAME, FATHER_NAME, EMAIL, MOBILE, DOB, AGE, GENDER, PASSWORD, COLLEGE_NAME, COURSE, MEMO_IMAGE, PHOTO_IMAGE, RESUME_IMAGE, AADHAAR_NUMBER, G_LINK, CLASS_TIME  FROM CODECAMPUS_REGISTER");
            J.execute();

            while (J.next()) {
                codecampus_Data d = new codecampus_Data();

                d.setFullName(J.getString("FULL_NAME"));
                d.setFatherName(J.getString("FATHER_NAME"));
                d.setEmail(J.getString("EMAIL"));
                d.setMobile(J.getString("MOBILE"));
                d.setDob(J.getString("DOB"));  
                d.setAge(J.getInt("AGE"));
                d.setGender(J.getString("GENDER"));
                d.setPassword(J.getString("PASSWORD"));
                d.setCollegeName(J.getString("COLLEGE_NAME"));
                d.setCourse(J.getString("COURSE"));
                d.setAadhaarNumber(J.getString("AADHAAR_NUMBER"));
                d.setG_link(J.getString("G_LINK"));
                d.setClassTime(J.getString("CLASS_TIME"));

                // BLOB handling
                byte[] memoBytes = J.getBytes("MEMO_IMAGE");
                if (memoBytes != null) {
                    d.setMemoImage(new ByteArrayInputStream(memoBytes));
                }

                byte[] photoBytes = J.getBytes("PHOTO_IMAGE");
                if (photoBytes != null) {
                    d.setPhotoImage(new ByteArrayInputStream(photoBytes));
                }

                byte[] resumeBytes = J.getBytes("RESUME_IMAGE");
                if (resumeBytes != null) {
                    d.setResumeImage(new ByteArrayInputStream(resumeBytes));
                }

                v.add(d);
            }

        } catch (Exception e) {
            System.out.println("Error in fetchdata(): " + e.getMessage());
        }

        return v;
    }//close of method Fetch_Full_Data
    
    //--------------------------------------------------Password--Generator---------------------------------------------------------------------------------
//    public String updateCourseDetails(codecampus_Data enp) {
//        String S = null;
//
//        try {
//            Connection c = DBConnection();
//
//            String sql = "UPDATE CODECAMPUS_REGISTER SET CLASS_TIME = ?, G_LINK = ? WHERE LOWER(COURSE)=LOWER(?)";
//            PreparedStatement ps = c.prepareStatement(sql);
//
//            ps.setString(1, enp.getClassTime().trim());
//            ps.setString(2, enp.getG_link().trim());
//            ps.setString(3, enp.getCourse().trim());
//
//            int rowsUpdated = ps.executeUpdate();
//
//            if (rowsUpdated > 0) {
//                S = "✅ Course updated for " + rowsUpdated + " students";
//            } else {
//                S = "❌ Course not found!";
//            }
//
//            ps.close();
//            c.close();
//
//        } catch (Exception e) {
//            e.printStackTrace();
//            S = "❌ Update failed!";
//        }
//
//        return S;
//    }
   //------------------------------------------------------------------------------------------------------- 
    public String updateCourseDetails(codecampus_Data enp) {

        String S = null;

        try {
            Connection c = DBConnection();

            String sql = "UPDATE CODECAMPUS_REGISTER SET CLASS_TIME = ?, G_LINK = ? WHERE LOWER(COURSE)=LOWER(?)";
            PreparedStatement ps = c.prepareStatement(sql);

            /* ───────── FIX TIME FORMAT HERE ───────── */
            String rawTime = enp.getClassTime();

            String fixedTime = "00:00";

            if (rawTime != null && !rawTime.trim().isEmpty()) {

                rawTime = rawTime.trim();

                try {
                    // ✅ Convert "7:00 PM" → "19:00"
                    java.text.SimpleDateFormat sdf12 = new java.text.SimpleDateFormat("hh:mm a");
                    java.text.SimpleDateFormat sdf24 = new java.text.SimpleDateFormat("HH:mm");

                    sdf12.setLenient(false);

                    java.util.Date date = sdf12.parse(rawTime.toUpperCase());
                    fixedTime = sdf24.format(date);

                } catch (Exception e1) {

                    try {
                        // ✅ Already 24-hour format (like "19:00" or "19:00:00")
                        String slice = rawTime.length() >= 5 ? rawTime.substring(0, 5) : rawTime;

                        java.text.SimpleDateFormat sdf = new java.text.SimpleDateFormat("HH:mm");
                        sdf.setLenient(false);
                        sdf.parse(slice);

                        fixedTime = slice;

                    } catch (Exception e2) {
                        System.out.println("⚠️ Invalid time format: " + rawTime);
                        fixedTime = "00:00";
                    }
                }
            }

            /* ───────── SET VALUES ───────── */
            ps.setString(1, fixedTime);
            ps.setString(2, enp.getG_link().trim());
            ps.setString(3, enp.getCourse().trim());

            int rowsUpdated = ps.executeUpdate();

            if (rowsUpdated > 0) {
                S = "✅ Course updated for " + rowsUpdated + " students (Time saved as " + fixedTime + ")";
            } else {
                S = "❌ Course not found!";
            }

            ps.close();
            c.close();

        } catch (Exception e) {
            e.printStackTrace();
            S = "❌ Update failed!";
        }

        return S;
    }
    //-------------------------------------------------Delete-detils-specfic--data-------------------------------------------------------------------
    public String Delete_Detils(codecampus_Data ff) {
        String result = "";
        Connection conn = null;
        PreparedStatement ps = null;

        try {
            conn = DBConnection();

            // ✅ Check required fields (FULL_NAME + EMAIL)
            if (ff.getFullName() == null || ff.getFullName().trim().isEmpty() ||
                ff.getEmail() == null || ff.getEmail().trim().isEmpty()) {
                return "Please provide Full Name and Email.";
            }

            // ✅ Updated query (removed PHONE)
            String sql = "DELETE FROM CODECAMPUS_REGISTER WHERE FULL_NAME= ? AND EMAIL= ?";
            ps = conn.prepareStatement(sql);

            ps.setString(1, ff.getFullName()); // FULL NAME
            ps.setString(2, ff.getEmail());        // EMAIL

            int rowsDeleted = ps.executeUpdate();

            if (rowsDeleted > 0) {
                result = rowsDeleted + " record(s) deleted successfully!";
            } else {
                result = "No record found with given Name & Email.";
            }

        } catch (Exception e) {
            e.printStackTrace();
            result = "Delete failed: " + e.getMessage();
        } finally {
            try { if (ps != null) ps.close(); } catch (Exception e) {}
            try { if (conn != null) conn.close(); } catch (Exception e) {}
        }

        return result;
    }//close of method Delete_Detils
    //------------------------------------------------------Deleteing--Full--Data------------------------------------------------------
    public String Delete_Full_Data() {
        String result = "";
        Connection conn = null;
        PreparedStatement ps = null;

        try {
            conn = DBConnection();

            // ✅ Delete ALL rows from table
            String sql = "DELETE FROM CODECAMPUS_REGISTER";
            ps = conn.prepareStatement(sql);

            int rowsDeleted = ps.executeUpdate();

            if (rowsDeleted > 0) {
                result = "🗑 All data deleted successfully! Total rows deleted: " + rowsDeleted;
            } else {
                result = "⚠ Table is already empty.";
            }

        } catch (Exception e) {
            e.printStackTrace();
            result = "❌ Delete failed: " + e.getMessage();
        } finally {
            try { if (ps != null) ps.close(); } catch (Exception e) {}
            try { if (conn != null) conn.close(); } catch (Exception e) {}
        }

        return result;
    }//close of method Delete_Full_Data
 //---------------------------------------------Sign--In-----------------------------------------------------------------------   

    public codecampus_Data Sign_In(String EMAIL, String PASSWORD) {

        codecampus_Data D = null;

        try {
            JdbcRowSet g = DEMO1();

            g.setCommand("SELECT * FROM CODECAMPUS_REGISTER WHERE EMAIL=? AND PASSWORD=?");

            g.setString(1, EMAIL);
            g.setString(2, PASSWORD);

            g.execute();

            if (g.next()) {

                D = new codecampus_Data();

                // ✅ Basic fields
                D.setFullName(g.getString("FULL_NAME"));
                D.setFatherName(g.getString("FATHER_NAME"));
                D.setEmail(g.getString("EMAIL"));
                D.setMobile(g.getString("MOBILE"));
                D.setPassword(g.getString("PASSWORD"));
                D.setGender(g.getString("GENDER"));
                D.setCollegeName(g.getString("COLLEGE_NAME"));
                D.setDob(g.getString("DOB"));
                D.setAge(g.getInt("AGE"));
                D.setAadhaarNumber(g.getString("AADHAAR_NUMBER"));

                // ✅ Class schedule fields (needed for dashboard)
                D.setClassTime(g.getString("CLASS_TIME"));
                D.setG_link(g.getString("G_LINK"));

                // ✅ FIXED: Read all bytes immediately while DB connection is open
                // ❌ Old way: stream dies after connection closes → photo shows blank

                InputStream memoStream = g.getBinaryStream("MEMO_IMAGE");
                if (memoStream != null) {
                    D.setMemoImage(new java.io.ByteArrayInputStream(memoStream.readAllBytes()));
                }

                InputStream photoStream = g.getBinaryStream("PHOTO_IMAGE");
                if (photoStream != null) {
                    D.setPhotoImage(new java.io.ByteArrayInputStream(photoStream.readAllBytes()));
                }

                InputStream resumeStream = g.getBinaryStream("RESUME_IMAGE");
                if (resumeStream != null) {
                    D.setResumeImage(new java.io.ByteArrayInputStream(resumeStream.readAllBytes()));
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return D;

    }// close of method Sign_In
//----------------------------------------------Forgot-----Password-------------------------------------------------------------------------------
    
    public codecampus_Data findByEmail(String EMAIL) {

        codecampus_Data D = null;

        try {
            JdbcRowSet g = DEMO1();

            g.setCommand("SELECT * FROM CODECAMPUS_REGISTER WHERE EMAIL=?");

            g.setString(1, EMAIL);

            g.execute();

            if (g.next()) {

                D = new codecampus_Data();

                D.setFullName(g.getString("FULL_NAME"));
                D.setFatherName(g.getString("FATHER_NAME"));
                D.setEmail(g.getString("EMAIL"));
                D.setMobile(g.getString("MOBILE"));
                D.setPassword(g.getString("PASSWORD"));
                D.setGender(g.getString("GENDER"));
                D.setCollegeName(g.getString("COLLEGE_NAME"));
                D.setDob(g.getString("DOB"));
                D.setAge(g.getInt("AGE"));
                D.setAadhaarNumber(g.getString("AADHAAR_NUMBER"));

                D.setClassTime(g.getString("CLASS_TIME"));
                D.setG_link(g.getString("G_LINK"));

                InputStream memoStream = g.getBinaryStream("MEMO_IMAGE");
                if (memoStream != null) {
                    D.setMemoImage(new java.io.ByteArrayInputStream(memoStream.readAllBytes()));
                }

                InputStream photoStream = g.getBinaryStream("PHOTO_IMAGE");
                if (photoStream != null) {
                    D.setPhotoImage(new java.io.ByteArrayInputStream(photoStream.readAllBytes()));
                }

                InputStream resumeStream = g.getBinaryStream("RESUME_IMAGE");
                if (resumeStream != null) {
                    D.setResumeImage(new java.io.ByteArrayInputStream(resumeStream.readAllBytes()));
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return D;

    }// close of method findByEmail

    public codecampus_Data findByNameAndEmail(String FULL_NAME, String EMAIL) {

        codecampus_Data D = null;

        try {
            JdbcRowSet g = DEMO1();

            g.setCommand("SELECT * FROM CODECAMPUS_REGISTER WHERE LOWER(FULL_NAME)=LOWER(?) AND LOWER(EMAIL)=LOWER(?)");

            g.setString(1, FULL_NAME);
            g.setString(2, EMAIL);

            g.execute();

            if (g.next()) {

                D = new codecampus_Data();

                D.setFullName(g.getString("FULL_NAME"));
                D.setFatherName(g.getString("FATHER_NAME"));
                D.setEmail(g.getString("EMAIL"));
                D.setMobile(g.getString("MOBILE"));
                D.setPassword(g.getString("PASSWORD"));
                D.setGender(g.getString("GENDER"));
                D.setCollegeName(g.getString("COLLEGE_NAME"));
                D.setDob(g.getString("DOB"));
                D.setAge(g.getInt("AGE"));
                D.setAadhaarNumber(g.getString("AADHAAR_NUMBER"));

                D.setClassTime(g.getString("CLASS_TIME"));
                D.setG_link(g.getString("G_LINK"));

                InputStream memoStream = g.getBinaryStream("MEMO_IMAGE");
                if (memoStream != null) {
                    D.setMemoImage(new java.io.ByteArrayInputStream(memoStream.readAllBytes()));
                }

                InputStream photoStream = g.getBinaryStream("PHOTO_IMAGE");
                if (photoStream != null) {
                    D.setPhotoImage(new java.io.ByteArrayInputStream(photoStream.readAllBytes()));
                }

                InputStream resumeStream = g.getBinaryStream("RESUME_IMAGE");
                if (resumeStream != null) {
                    D.setResumeImage(new java.io.ByteArrayInputStream(resumeStream.readAllBytes()));
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return D;

    }// close of method findByNameAndEmail

    public boolean updatePassword(String EMAIL, String NEW_PASSWORD) {
    	 
        boolean updated = false;
 
        try {
            Connection con = DBConnection();
 
            PreparedStatement ps = con.prepareStatement(
                "UPDATE CODECAMPUS_REGISTER SET PASSWORD=? WHERE EMAIL=?"
            );
 
            ps.setString(1, NEW_PASSWORD);
            ps.setString(2, EMAIL);
 
            int rows = ps.executeUpdate();
 
            if (rows > 0) {
                updated = true;
                System.out.println("updatePassword: SUCCESS — updated password for " + EMAIL);
            } else {
                System.out.println("updatePassword: no row found for EMAIL=" + EMAIL);
            }
 
            ps.close();
            con.close();
 
        } catch (Exception e) {
            System.out.println("updatePassword ERROR: " + e.getMessage());
            e.printStackTrace();
        }
 
        return updated;
 
    }// close of method updatePassword
    
//--------------------------------------------using--for--to--see--Videos--Data-------------------------------------------------------------------
       

       public Vector<DataVideo> fetchVideos() {
    	    Vector<DataVideo> list = new Vector<>();

    	    try {
    	        JdbcRowSet g = DEMO1();

    	        g.setCommand("SELECT * FROM CODECAMPUS_VIDEOS");
    	        g.execute();

    	        while (g.next()) {

    	            DataVideo v = new DataVideo();

    	            v.setTitle(g.getString("TITLE"));
    	            v.setDescription(g.getString("DESCRIPTION"));

    	            // VIDEO (BLOB)
    	            v.setVideo(g.getBinaryStream("VIDEO"));

    	            // UPLOAD_DATE
    	            v.setUploadDate(g.getTimestamp("UPLOAD_DATE"));

    	            // TIME_FOR_JOIN
    	            v.setTimeForJoin(g.getTimestamp("TIME_FOR_JOIN"));

    	            list.add(v);
    	            
    	        }

    	    } catch (Exception e) {
    	        e.printStackTrace();
    	    }

    	    return list;
    	}//close of method
   //----------------------------------------------------method-for--video------------------------------------------------------------------  
       public InputStream getVideoByTitle(String title) {

    	    InputStream videoStream = null;

    	    try {
    	        JdbcRowSet g = DEMO1();

    	        g.setCommand("SELECT VIDEO FROM CODECAMPUS_VIDEOS WHERE TITLE = ?");
    	        g.setString(1, title);

    	        g.execute();

    	        if (g.next()) {
    	            videoStream = g.getBinaryStream("VIDEO");
    	        }

    	    } catch (Exception e) {
    	        e.printStackTrace();
    	    }

    	    return videoStream;
    	}//close of method 
   //----------------------------------------------Delete--Videos---------------------------------------------------------------------  
       public boolean deleteVideo(String title) {

    	    boolean status = false;

    	    try {
    	        Connection con = DBConnection();

    	        String sql = "DELETE FROM CODECAMPUS_VIDEOS WHERE title=?";
    	        PreparedStatement ps = con.prepareStatement(sql);

    	        ps.setString(1, title);

    	        int rows = ps.executeUpdate();

    	        if (rows > 0) {
    	            status = true;
    	        }

    	    } catch (Exception e) {
    	        e.printStackTrace();
    	    }

    	    return status;
    	}//close of deleteVideo
    //------------------------------------------------using--to--chake---email---for--sing-in------------------------------------------
       public codecampus_Data getUserByEmail(String email)
       {
           codecampus_Data c = null;

           try {
               Connection con = DBConnection();

               String sql = "SELECT * FROM CODECAMPUS_REGISTER WHERE EMAIL = ?";

               PreparedStatement ps = con.prepareStatement(sql);
               ps.setString(1, email);

               ResultSet rs = ps.executeQuery();

               if (rs.next()) {

                   c = new codecampus_Data();

                   c.setFullName(rs.getString("FULL_NAME"));
                   c.setFatherName(rs.getString("FATHER_NAME"));
                   c.setEmail(rs.getString("EMAIL"));
                   c.setMobile(rs.getString("MOBILE"));

                // DOB (String in your model)
                   java.sql.Date dob = rs.getDate("DOB");
                   if (dob != null) {
                       c.setDob(dob.toString());  // ✅ convert to String
                   }

                   // Other fields
                   c.setAge(rs.getInt("AGE"));
                   c.setGender(rs.getString("GENDER"));
                   c.setCollegeName(rs.getString("COLLEGE_NAME"));
                   c.setAadhaarNumber(rs.getString("AADHAAR_NUMBER"));

                   // BLOBS → InputStream
                   java.sql.Blob memo = rs.getBlob("MEMO_IMAGE");
                   if (memo != null) {
                       c.setMemoImage(memo.getBinaryStream());
                   }

                   java.sql.Blob photo = rs.getBlob("PHOTO_IMAGE");
                   if (photo != null) {
                       c.setPhotoImage(photo.getBinaryStream());
                   }

                   java.sql.Blob resume = rs.getBlob("RESUME_IMAGE");
                   if (resume != null) {
                       c.setResumeImage(resume.getBinaryStream());
                   }
               }

           } catch (Exception e) {
               e.printStackTrace();
           }

           return c;
       }//close of method  getUserByEmail
       
  //-----------------------------------Auto--generatePassword------------------------------------------------------------------
       public String generatePassword() {
    	    String chars = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789@#";
    	    StringBuilder pass = new StringBuilder();

    	    for(int i=0; i<8; i++){
    	        int index = (int)(Math.random() * chars.length());
    	        pass.append(chars.charAt(index));
    	    }
    	    return pass.toString();
    	}//close of method generatePassword
       
   //-------------------------------------fetchUserForDashboard------------------------------------------------------------
     
     public Signin_fetch fetchUserForDashboard(String email) {

         Signin_fetch D = null;

         try {
             JdbcRowSet g = DEMO1();

             // ✅ Fetch by EMAIL only — no password needed, already logged in
             g.setCommand("SELECT * FROM CODECAMPUS_REGISTER WHERE EMAIL = ?");
             g.setString(1, email);
             g.execute();

             if (g.next()) {

                 D = new Signin_fetch();

                 // ✅ All basic fields
                 D.setFullName(g.getString("FULL_NAME"));
                 D.setFatherName(g.getString("FATHER_NAME"));
                 D.setEmail(g.getString("EMAIL"));
                 D.setMobile(g.getString("MOBILE"));
                 D.setPassword(g.getString("PASSWORD"));
                 D.setGender(g.getString("GENDER"));
                 D.setCollegeName(g.getString("COLLEGE_NAME"));
                 D.setDob(g.getString("DOB"));
                 D.setAge(g.getInt("AGE"));
                 D.setAadhaarNumber(g.getString("AADHAAR_NUMBER"));
                 D.setCourse(g.getString("COURSE"));

                 // ✅ Dashboard fields — class time and Google Meet link
                 D.setClassTime(g.getString("CLASS_TIME"));
                 D.setG_link(g.getString("G_LINK"));

                 // ✅ Photo as byte[] — read immediately while connection is open
                 // g.getBytes() reads the full BLOB safely before connection closes
                 byte[] memoBytes = g.getBytes("MEMO_IMAGE");
                 if (memoBytes != null) D.setMemoImage(memoBytes);

                 byte[] photoBytes = g.getBytes("PHOTO_IMAGE");
                 if (photoBytes != null) D.setPhotoImage(photoBytes);

                 byte[] resumeBytes = g.getBytes("RESUME_IMAGE");
                 if (resumeBytes != null) D.setResumeImage(resumeBytes);

                 // ✅ Debug logs — check server console to confirm data loaded
                 System.out.println("✅ fetchUserForDashboard: " + D.getFullName());
                 System.out.println("✅ ClassTime: " + D.getClassTime());
                 System.out.println("✅ G_Link: " + D.getG_link());
                 System.out.println("✅ Photo bytes: " + (photoBytes != null ? photoBytes.length : 0));

             } else {
                 System.out.println("❌ fetchUserForDashboard: No user found for email=" + email);
             }

         } catch (Exception e) {
             System.out.println("❌ fetchUserForDashboard error: " + e.getMessage());
             e.printStackTrace();
         }

         return D;
     }// close of fetchUserForDashboard
     
   //---------------------------------------------------markAttendance----------------------------------------------------------------
//     public boolean markAttendance(String email, String classTime) {
//    	    try (java.sql.Connection conn = DBConnection()) {
//
//    	        // ── Guard: check the last attended date directly in CODECAMPUS_REGISTER ──
//    	        String checkSql =
//    	            "SELECT LAST_ATTENDANCE_DATE FROM CODECAMPUS_REGISTER WHERE EMAIL = ?";
//
//    	        try (java.sql.PreparedStatement ps = conn.prepareStatement(checkSql)) {
//    	            ps.setString(1, email);
//    	            try (java.sql.ResultSet rs = ps.executeQuery()) {
//    	                if (rs.next()) {
//    	                    java.sql.Date lastDate = rs.getDate("LAST_ATTENDANCE_DATE");
//    	                    if (lastDate != null) {
//    	                        // Compare with today's date
//    	                        java.sql.Date today = new java.sql.Date(System.currentTimeMillis());
//    	                        if (lastDate.toString().equals(today.toString())) {
//    	                            System.out.println("ℹ️ Already marked attendance today for: " + email);
//    	                            return false; // already marked today
//    	                        }
//    	                    }
//    	                } else {
//    	                    System.out.println("❌ No student found with email: " + email);
//    	                    return false;
//    	                }
//    	            }
//    	        }
//
//    	        // ── Update attendance count + store today's date in CODECAMPUS_REGISTER ──
//    	        String updateSql =
//    	            "UPDATE CODECAMPUS_REGISTER " +
//    	            "SET ATTENDANCE = ATTENDANCE + 1, " +
//    	            "    LAST_ATTENDANCE_DATE = TRUNC(SYSDATE), " +
//    	            "    CLASS_TIME = ? " +
//    	            "WHERE EMAIL = ?";
//
//    	        try (java.sql.PreparedStatement ps = conn.prepareStatement(updateSql)) {
//    	            ps.setString(1, classTime);
//    	            ps.setString(2, email);
//    	            int rows = ps.executeUpdate();
//    	            if (rows == 0) {
//    	                System.out.println("❌ markAttendance: no rows updated for email=" + email);
//    	                return false;
//    	            }
//    	        }
//
//    	        conn.commit();
//    	        System.out.println("✅ Attendance marked for: " + email + " at " + classTime);
//    	        return true;
//
//    	    } catch (Exception e) {
//    	        System.out.println("❌ markAttendance error: " + e.getMessage());
//    	        e.printStackTrace();
//    	        return false;
//    	    }
//    	}
//   
//     
     
     public boolean markAttendance(String email) {
    	    try (java.sql.Connection conn = DBConnection()) {

    	        String updateSql =
    	            "UPDATE CODECAMPUS_REGISTER " +
    	            "SET ATTENDANCE = NVL(ATTENDANCE,0) + 1 " +
    	            "WHERE EMAIL = ?";

    	        try (java.sql.PreparedStatement ps = conn.prepareStatement(updateSql)) {
    	            ps.setString(1, email);

    	            int rows = ps.executeUpdate();

    	            if (rows == 0) {
    	                System.out.println("❌ No user found: " + email);
    	                return false;
    	            }
    	        }

    	        // ❌ REMOVE THIS
    	        // conn.commit();

    	        System.out.println("✅ Attendance marked for: " + email);
    	        return true;

    	    } catch (Exception e) {
    	        System.out.println("❌ markAttendance error: " + e.getMessage());
    	        e.printStackTrace();
    	        return false;
    	    }
    	}
     
 
}//close of class
