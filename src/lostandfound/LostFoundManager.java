
package lostandfound;

import java.util.ArrayList;

public class LostFoundManager {

    private ArrayList<Item> items;

    private int nextId = 1;

    public LostFoundManager() {

        items = new ArrayList<>();
    }

    public void addItem(
        String name,
        String type,
        String location,
        String date,
        String contact,
        String description
    ) {

        Item newItem = new Item(
            nextId,
            name,
            type,
            location,
            date,
            contact,
            description,
            "OPEN"
        );

        items.add(newItem);

        nextId++;
    }

    public ArrayList<Item> getAllItems() {

        return items;
    }

    public Item findById(int id) {

        for (Item item : items) {

            if (item.getItemId() == id) {
                return item;
            }
        }

        return null;
    }

    public ArrayList<Item> searchItems(String keyword) {

        ArrayList<Item> results = new ArrayList<>();

        keyword = keyword.toLowerCase().trim();

        for (Item item : items) {

            boolean matchName =
                item.getItemName().toLowerCase().contains(keyword);

            boolean matchType =
                item.getItemType().toLowerCase().contains(keyword);

            boolean matchLocation =
                item.getLocation().toLowerCase().contains(keyword);

            boolean matchDescription =
                item.getDescription().toLowerCase().contains(keyword);

            boolean matchContact =
                item.getContact().toLowerCase().contains(keyword);

            boolean matchStatus =
                item.getStatus().toLowerCase().contains(keyword);

            if (
                matchName ||
                matchType ||
                matchLocation ||
                matchDescription ||
                matchContact ||
                matchStatus
            ) {

                results.add(item);
            }
        }

        return results;
    }

    public boolean markFound(int id) {

        Item item = findById(id);

        if (item != null) {

            if (
                item.getItemType().equalsIgnoreCase("LOST") &&
                item.getStatus().equalsIgnoreCase("OPEN")
            ) {

                item.setItemType("FOUND");
                item.setStatus("OPEN");

                return true;
            }
        }

        return false;
    }

    public boolean markReturned(int id) {

        Item item = findById(id);

        if (item != null) {

            if (
                item.getItemType().equalsIgnoreCase("FOUND") &&
                item.getStatus().equalsIgnoreCase("OPEN")
            ) {

                item.setStatus("RETURNED");

                return true;
            }
        }

        return false;
    }

    public int getTotalItems() {

        return items.size();
    }

    public int getLostItemsCount() {

        int count = 0;

        for (Item item : items) {

            if (
                item.getItemType().equalsIgnoreCase("LOST") &&
                item.getStatus().equalsIgnoreCase("OPEN")
            ) {

                count++;
            }
        }

        return count;
    }

    public int getFoundItemsCount() {

        int count = 0;

        for (Item item : items) {

            if (
                item.getItemType().equalsIgnoreCase("FOUND") &&
                item.getStatus().equalsIgnoreCase("OPEN")
            ) {

                count++;
            }
        }

        return count;
    }

    public int getReturnedItemsCount() {

        int count = 0;

        for (Item item : items) {

            if (item.getStatus().equalsIgnoreCase("RETURNED")) {

                count++;
            }
        }

        return count;
    }

}
