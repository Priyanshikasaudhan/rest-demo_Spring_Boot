package com.thinkconstructive.rest_demo.model;

public class CloudVender {
    private String venderID;
    private String venderName;
    private String venderAddress;
    private String venderContact;
// default constructor
   
  public CloudVender(){

  }

// constructor
    public CloudVender(String venderID, String venderName, String venderAddress, String venderContact) {
        this.venderID = venderID;
        this.venderName = venderName;
        this.venderAddress = venderAddress;
        this.venderContact = venderContact;
    }
// getter and setter methods
    public String getVenderID() {
        return venderID;
    }

    public void setVenderID(String venderID) {
        this.venderID = venderID;
    }

    public String getVenderName() {
        return venderName;
    }

    public void setVenderName(String venderName) {
        this.venderName = venderName;
    }

    public String getVenderAddress() {
        return venderAddress;
    }

    public void setVenderAddress(String venderAddress) {
        this.venderAddress = venderAddress;
    }

    public String getVenderContact() {
        return venderContact;
    }

    public void setVenderContact(String venderContact) {
        this.venderContact = venderContact;
    }

}
