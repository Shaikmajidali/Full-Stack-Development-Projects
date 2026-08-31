//package Model;
//import java.io.InputStream;
//
//public class UserData {
//
//    private String fullName;
//    private String username;
//    private String email;
//    private String password;
//    private String location;
//    private String bio;
//
//    // Getters & Setters
//
//    public String getFullName() { return fullName; }
//    public void setFullName(String fullName) { this.fullName = fullName; }
//
//    public String getUsername() { return username; }
//    public void setUsername(String username) { this.username = username; }
//
//    public String getEmail() { return email; }
//    public void setEmail(String email) { this.email = email; }
//
//    public String getPassword() { return password; }
//    public void setPassword(String password) { this.password = password; }
//
//    public String getLocation() { return location; }
//    public void setLocation(String location) { this.location = location; }
//
//    public String getBio() { return bio; }
//    public void setBio(String bio) { this.bio = bio; }
//}

//===========================================================================================================================

package Model;

import java.util.List;

public class UserData {

    private String fullName;
    private String username;
    private String email;
    private String password;
    private String location;
    private String bio;

    // ── NEW fields needed for Browse & Dashboard ──
    private double          rating;
    private int             totalSwaps;
    private List<SkillData> offeredSkills;
    private List<SkillData> wantedSkills;

    // ── userId returns email (email is the unique ID) ──
    public String getUserId() { return email; }

    // ── Existing Getters & Setters ─────────────────
    public String getFullName()              { return fullName; }
    public void   setFullName(String v)      { this.fullName = v; }

    public String getUsername()              { return username; }
    public void   setUsername(String v)      { this.username = v; }

    public String getEmail()                 { return email; }
    public void   setEmail(String v)         { this.email = v; }

    public String getPassword()              { return password; }
    public void   setPassword(String v)      { this.password = v; }

    public String getLocation()              { return location; }
    public void   setLocation(String v)      { this.location = v; }

    public String getBio()                   { return bio; }
    public void   setBio(String v)           { this.bio = v; }

    // ── NEW Getters & Setters ──────────────────────
    public double getRating()                { return rating; }
    public void   setRating(double v)        { this.rating = v; }

    public int  getTotalSwaps()              { return totalSwaps; }
    public void setTotalSwaps(int v)         { this.totalSwaps = v; }

    public List<SkillData> getOfferedSkills()       { return offeredSkills; }
    public void setOfferedSkills(List<SkillData> v) { this.offeredSkills = v; }

    public List<SkillData> getWantedSkills()        { return wantedSkills; }
    public void setWantedSkills(List<SkillData> v)  { this.wantedSkills = v; }
}