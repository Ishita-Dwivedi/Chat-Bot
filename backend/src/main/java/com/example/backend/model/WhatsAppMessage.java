package com.example.backend.model;

public class WhatsAppMessage {
    private String sender;
    private String message;
    public WhatsAppMessage(){}
    public WhatsAppMessage(String sender, String message){
        this.sender=sender;
        this.message=message;
    }
    public String getSender(){
        return sender;
    }
    public String getMessage(){
        return message;
    }
    public void setSender(String sender){
        this.sender=sender;
    }
    public void setMessage(String message){
        this.message=message;
    }
    @Override
    public String toString(){
        return "WhatsAppMessage{sender='" +sender+ "',message='" +message+ "'}";
    }
}
