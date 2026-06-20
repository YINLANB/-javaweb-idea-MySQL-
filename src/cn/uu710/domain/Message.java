package cn.uu710.domain;

/**
 * 消息实体类
 */
public class Message extends BaseDomainInfo {
    // 消息标题
    private String title;
    // 消息内容
    private String content;
    // 发送者ID
    private Integer sender;
    // 发送者名称
    private String senderName;
    // 接收者ID，0表示全体学生
    private Integer receiver;
    // 消息类型：1通知 2公告
    private Integer msgType;
    // 是否已读：0未读 1已读
    private Integer isRead;

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public Integer getSender() {
        return sender;
    }

    public void setSender(Integer sender) {
        this.sender = sender;
    }

    public String getSenderName() {
        return senderName;
    }

    public void setSenderName(String senderName) {
        this.senderName = senderName;
    }

    public Integer getReceiver() {
        return receiver;
    }

    public void setReceiver(Integer receiver) {
        this.receiver = receiver;
    }

    public Integer getMsgType() {
        return msgType;
    }

    public void setMsgType(Integer msgType) {
        this.msgType = msgType;
    }

    public Integer getIsRead() {
        return isRead;
    }

    public void setIsRead(Integer isRead) {
        this.isRead = isRead;
    }
}
