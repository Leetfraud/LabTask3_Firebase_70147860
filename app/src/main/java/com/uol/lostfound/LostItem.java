package com.uol.lostfound;

/**
 * Model class for one post on the board.
 * Firebase uses the getters to WRITE an object and the setters to READ it back,
 * so every field needs a public getter and setter, and the class needs a
 * public no-argument constructor.
 */
public class LostItem {

    private String id;        // the push() key, also stored inside the post
    private String itemName;
    private String type;      // "Lost" or "Found"
    private String location;
    private String contact;
    private String status;    // "Open" or "Returned"

    // Required by Firebase: it creates an empty object, then calls the setters
    public LostItem() {
    }

    // Sets every field at once (used when posting a new item)
    public LostItem(String id, String itemName, String type,
                    String location, String contact, String status) {
        this.id = id;
        this.itemName = itemName;
        this.type = type;
        this.location = location;
        this.contact = contact;
        this.status = status;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getItemName() {
        return itemName;
    }

    public void setItemName(String itemName) {
        this.itemName = itemName;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public String getContact() {
        return contact;
    }

    public void setContact(String contact) {
        this.contact = contact;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}
