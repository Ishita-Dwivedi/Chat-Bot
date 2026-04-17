package com.example.backend.model;

public class BotReply {
    private String reply;
    private String status;
    public BotReply() {}
 
    public BotReply(String reply, String status) {
        this.reply = reply;
        this.status = status;
    }
 
    public String getReply() { return reply; }
    public String getStatus() { return status; }
 
    public void setReply(String reply) { this.reply = reply; }
    public void setStatus(String status) { this.status = status; }
}
