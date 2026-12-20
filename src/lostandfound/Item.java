
package lostandfound;

public class Item {

    private int itemId;
    private String itemName;
    private String itemType;
    private String location;
    private String date;
    private String contact;
    private String description;
    private String status;

    public Item(
        int itemId,
        String itemName,
        String itemType,
        String location,
        String date,
        String contact,
        String description,
        String status
    ) {

        this.itemId = itemId;
        this.itemName = itemName;
        this.itemType = itemType;
        this.location = location;
        this.date = date;
        this.contact = contact;
        this.description = description;
        this.status = status;
    }

    public int getItemId() {
        return itemId;
    }

    public String getItemName() {
        return itemName;
    }

    public void setItemName(String itemName) {
        this.itemName = itemName;
    }

    public String getItemType() {
        return itemType;
    }

    public void setItemType(String itemType) {
        this.itemType = itemType;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public String getContact() {
        return contact;
    }

    public void setContact(String contact) {
        this.contact = contact;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}
