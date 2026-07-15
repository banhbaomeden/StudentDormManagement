package model;

import java.sql.Timestamp;

public class Notification {
    private int notification_id;
    private String title;
    private String content;
    private Timestamp created_at;

    public Notification() {
    }

    public Notification(int notification_id, String title, String content, Timestamp created_at) {
        this.setNotification_id(notification_id);
        this.setTitle(title);
        this.setContent(content);
        this.setCreated_at(created_at);
    }

    public int getNotification_id() {
        return notification_id;
    }

    public void setNotification_id(int notification_id) {
        this.notification_id = notification_id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        if( title != null && !title.trim().isEmpty()){
            this.title = title;
        } else {
            this.title = "";
        }

    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        if( content != null && !content.trim().isEmpty()){
            this.content = content;
        } else {
            this.content = "";
        }
    }

    public Timestamp getCreated_at() {
        return created_at;
    }

    public void setCreated_at(Timestamp created_at) {
        this.created_at = created_at;
    }
}
