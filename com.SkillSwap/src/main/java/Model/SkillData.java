package Model;


public class SkillData {
    private int    skillId;
    private String skillName;
    private String category;
    private String type;           // OFFER or WANT
    private String proficiencyLevel;
    private String description;

    // Getters & Setters
    public int    getSkillId()          { return skillId; }
    public void   setSkillId(int v)     { skillId = v; }

    public String getSkillName()        { return skillName; }
    public void   setSkillName(String v){ skillName = v; }

    public String getCategory()         { return category; }
    public void   setCategory(String v) { category = v; }

    public String getType()             { return type; }
    public void   setType(String v)     { type = v; }

    public String getProficiencyLevel()        { return proficiencyLevel; }
    public void   setProficiencyLevel(String v){ proficiencyLevel = v; }

    public String getDescription()        { return description; }
    public void   setDescription(String v){ description = v; }
}
