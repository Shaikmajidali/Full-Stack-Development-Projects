package Model;

public class RequestData {
    private int    requestId;
    private String fromEmail;
    private String toEmail;
    private String senderName;
    private String receiverName;
    private String offeredSkillName;
    private String wantedSkillName;
    private String message;
    private String status;
    private String createdAt;
    private String senderId;
    private String receiverId;

    // Getters & Setters
    public int    getRequestId()               { return requestId; }
    public void   setRequestId(int v)          { requestId = v; }

    public String getFromEmail()               { return fromEmail; }
    public void   setFromEmail(String v)       { fromEmail = v; }

    public String getToEmail()                 { return toEmail; }
    public void   setToEmail(String v)         { toEmail = v; }

    public String getSenderName()              { return senderName; }
    public void   setSenderName(String v)      { senderName = v; }

    public String getReceiverName()            { return receiverName; }
    public void   setReceiverName(String v)    { receiverName = v; }

    public String getOfferedSkillName()        { return offeredSkillName; }
    public void   setOfferedSkillName(String v){ offeredSkillName = v; }

    public String getWantedSkillName()         { return wantedSkillName; }
    public void   setWantedSkillName(String v) { wantedSkillName = v; }

    public String getMessage()                 { return message; }
    public void   setMessage(String v)         { message = v; }

    public String getStatus()                  { return status; }
    public void   setStatus(String v)          { status = v; }

    public String getCreatedAt()               { return createdAt; }
    public void   setCreatedAt(String v)       { createdAt = v; }

    public String getSenderId()                { return senderId; }
    public void   setSenderId(String v)        { senderId = v; }

    public String getReceiverId()              { return receiverId; }
    public void   setReceiverId(String v)      { receiverId = v; }
    
}