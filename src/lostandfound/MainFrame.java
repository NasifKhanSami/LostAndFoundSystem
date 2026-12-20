
package lostandfound;

import javax.swing.*;
import javax.swing.table.*;
import java.awt.*;
import java.util.ArrayList;

public class MainFrame extends JFrame {

    private LostFoundManager manager = new LostFoundManager();

    private CardLayout cardLayout;
    private JPanel contentPanel;

    private JTextField nameField, locationField;
    private JTextField dateField, contactField;
    private JTextField searchField, findField;
    private JComboBox<String> typeBox;
    private JTextArea descriptionArea;

    private JTable lostTable, foundTable, findTable;

    private DefaultTableModel lostModel, foundModel, findModel;

    private JLabel totalLabel, lostLabel;
    private JLabel foundLabel, returnedLabel;

    private final Color NAVY = new Color(23, 43, 77);
    private final Color SIDEBAR = new Color(30, 50, 82);
    private final Color BLUE = new Color(37, 99, 235);
    private final Color BG = new Color(245, 247, 250);
    private final Color GREEN = new Color(22, 163, 74);
    private final Color ORANGE = new Color(234, 88, 12);
    private final Color PURPLE = new Color(124, 58, 237);

    public MainFrame() {

        setTitle("Lost and Found Management System");
        setSize(1350, 850);
        setMinimumSize(new Dimension(1050, 700));
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel main = new JPanel(new BorderLayout());
        main.setBackground(BG);

        // SIDEBAR

        JPanel sidebar = new JPanel();
        sidebar.setPreferredSize(new Dimension(235, 0));
        sidebar.setBackground(SIDEBAR);
        sidebar.setLayout(new BoxLayout(sidebar, BoxLayout.Y_AXIS));
        sidebar.setBorder(
            BorderFactory.createEmptyBorder(25, 15, 20, 15)
        );

        JLabel logo = new JLabel("  LOST & FOUND");
        logo.setFont(new Font("Arial", Font.BOLD, 21));
        logo.setForeground(Color.WHITE);

        JLabel subtitle = new JLabel("  UNIVERSITY CAMPUS");
        subtitle.setFont(new Font("Arial", Font.PLAIN, 11));
        subtitle.setForeground(new Color(190, 205, 225));

        sidebar.add(logo);
        sidebar.add(Box.createVerticalStrut(5));
        sidebar.add(subtitle);
        sidebar.add(Box.createVerticalStrut(50));

        JLabel menu = new JLabel("  MAIN MENU");
        menu.setFont(new Font("Arial", Font.BOLD, 12));
        menu.setForeground(new Color(180, 195, 215));

        sidebar.add(menu);
        sidebar.add(Box.createVerticalStrut(15));

        JButton dashboardBtn = menuButton("Dashboard");
        JButton reportBtn = menuButton("Report Item");
        JButton findBtn = menuButton("Find Item");
        JButton lostBtn = menuButton("Lost Items");
        JButton foundBtn = menuButton("Found Items");

        sidebar.add(dashboardBtn);
        sidebar.add(Box.createVerticalStrut(10));
        sidebar.add(reportBtn);
        sidebar.add(Box.createVerticalStrut(10));
        sidebar.add(findBtn);
        sidebar.add(Box.createVerticalStrut(10));
        sidebar.add(lostBtn);
        sidebar.add(Box.createVerticalStrut(10));
        sidebar.add(foundBtn);

        sidebar.add(Box.createVerticalGlue());

        JLabel footer = new JLabel("  Lost & Found System v3.0");
        footer.setForeground(new Color(180, 195, 215));
        footer.setFont(new Font("Arial", Font.PLAIN, 11));

        sidebar.add(footer);

        // CONTENT PAGES

        cardLayout = new CardLayout();
        contentPanel = new JPanel(cardLayout);
        contentPanel.setBackground(BG);

        contentPanel.add(createDashboard(), "Dashboard");
        contentPanel.add(createReportPage(), "Report");
        contentPanel.add(createFindPage(), "Find");
        contentPanel.add(createLostPage(), "Lost");
        contentPanel.add(createFoundPage(), "Found");

        // NAVIGATION

        dashboardBtn.addActionListener(e -> {
            updateStatistics();
            cardLayout.show(contentPanel, "Dashboard");
        });

        reportBtn.addActionListener(e ->
            cardLayout.show(contentPanel, "Report")
        );

        findBtn.addActionListener(e -> {
            findField.setText("");
            refreshFindTable(manager.getAllItems());
            cardLayout.show(contentPanel, "Find");
        });

        lostBtn.addActionListener(e -> {
            refreshLostTable();
            cardLayout.show(contentPanel, "Lost");
        });

        foundBtn.addActionListener(e -> {
            refreshFoundTable();
            cardLayout.show(contentPanel, "Found");
        });

        main.add(sidebar, BorderLayout.WEST);
        main.add(contentPanel, BorderLayout.CENTER);

        add(main);

        updateStatistics();
        setVisible(true);
    }

    // SIDEBAR BUTTON

    private JButton menuButton(String text) {

        JButton button = new JButton(text);

        button.setMaximumSize(new Dimension(205, 45));
        button.setPreferredSize(new Dimension(205, 45));
        button.setAlignmentX(Component.LEFT_ALIGNMENT);

        button.setFont(new Font("Arial", Font.BOLD, 14));
        button.setForeground(Color.WHITE);
        button.setBackground(SIDEBAR);

        button.setBorder(
            BorderFactory.createEmptyBorder(10, 15, 10, 10)
        );

        button.setFocusPainted(false);
        button.setHorizontalAlignment(SwingConstants.LEFT);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));

        button.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent e) {
                button.setBackground(BLUE);
            }

            public void mouseExited(java.awt.event.MouseEvent e) {
                button.setBackground(SIDEBAR);
            }
        });

        return button;
    }

    // DASHBOARD

    private JPanel createDashboard() {

        JPanel panel = new JPanel(new BorderLayout(20, 20));
        panel.setBackground(BG);
        panel.setBorder(
            BorderFactory.createEmptyBorder(30, 30, 30, 30)
        );

        JPanel heading = new JPanel();
        heading.setLayout(new BoxLayout(heading, BoxLayout.Y_AXIS));
        heading.setBackground(BG);

        JLabel title = new JLabel("Dashboard");
        title.setFont(new Font("Arial", Font.BOLD, 28));
        title.setForeground(NAVY);

        JLabel sub = new JLabel(
            "Manage and track lost and found items on campus."
        );
        sub.setForeground(Color.GRAY);
        sub.setFont(new Font("Arial", Font.PLAIN, 14));

        heading.add(title);
        heading.add(Box.createVerticalStrut(8));
        heading.add(sub);

        JPanel cards = new JPanel(new GridLayout(1, 4, 15, 15));
        cards.setBackground(BG);

        cards.add(statCard("TOTAL ITEMS", BLUE, 1));
        cards.add(statCard("LOST ITEMS", ORANGE, 2));
        cards.add(statCard("FOUND ITEMS", GREEN, 3));
        cards.add(statCard("RETURNED", PURPLE, 4));

        JButton reportBtn = actionButton("+ Report New Item", BLUE);
        JButton lostBtn = actionButton("View Lost Items", ORANGE);
        JButton foundBtn = actionButton("View Found Items", GREEN);
        JButton findBtn = actionButton("Find an Item", NAVY);

        reportBtn.addActionListener(e ->
            cardLayout.show(contentPanel, "Report")
        );

        lostBtn.addActionListener(e -> {
            refreshLostTable();
            cardLayout.show(contentPanel, "Lost");
        });

        foundBtn.addActionListener(e -> {
            refreshFoundTable();
            cardLayout.show(contentPanel, "Found");
        });

        findBtn.addActionListener(e -> {
            findField.setText("");
            refreshFindTable(manager.getAllItems());
            cardLayout.show(contentPanel, "Find");
        });

        JPanel actions = new JPanel(
            new FlowLayout(FlowLayout.LEFT, 8, 10)
        );
        actions.setBackground(BG);

        actions.add(reportBtn);
        actions.add(lostBtn);
        actions.add(foundBtn);
        actions.add(findBtn);

        JPanel info = new JPanel(new GridLayout(1, 2, 15, 15));
        info.setBackground(BG);

        info.add(infoCard(
            "How it works",
            "1. Report a lost or found item.\n" +
            "2. Search for matching items.\n" +
            "3. Mark lost items as found.\n" +
            "4. Mark found items as returned."
        ));

        info.add(infoCard(
            "Important Reminder",
            "Always verify the item's owner before returning " +
            "any belongings. Contact the person using the " +
            "provided contact information."
        ));

        JPanel center = new JPanel(new BorderLayout(20, 20));
        center.setBackground(BG);

        JPanel top = new JPanel(new BorderLayout());
        top.setBackground(BG);
        top.add(cards, BorderLayout.NORTH);
        top.add(actions, BorderLayout.SOUTH);

        center.add(top, BorderLayout.NORTH);
        center.add(info, BorderLayout.CENTER);

        panel.add(heading, BorderLayout.NORTH);
        panel.add(center, BorderLayout.CENTER);

        return panel;
    }

    // STATISTICS CARD

    private JPanel statCard(String title, Color color, int number) {

        JPanel card = new JPanel();
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
        card.setBackground(Color.WHITE);

        card.setBorder(
            BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(0, 4, 0, 0, color),
                BorderFactory.createEmptyBorder(18, 15, 18, 10)
            )
        );

        JLabel name = new JLabel(title);
        name.setFont(new Font("Arial", Font.BOLD, 12));
        name.setForeground(Color.GRAY);

        JLabel value = new JLabel("0");
        value.setFont(new Font("Arial", Font.BOLD, 30));
        value.setForeground(color);

        if (number == 1) totalLabel = value;
        if (number == 2) lostLabel = value;
        if (number == 3) foundLabel = value;
        if (number == 4) returnedLabel = value;

        card.add(name);
        card.add(Box.createVerticalStrut(10));
        card.add(value);

        return card;
    }

    // INFORMATION CARD

    private JPanel infoCard(String title, String description) {

        JPanel card = new JPanel();
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
        card.setBackground(Color.WHITE);

        card.setBorder(
            BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(
                    new Color(230, 235, 242)
                ),
                BorderFactory.createEmptyBorder(20, 20, 20, 20)
            )
        );

        JLabel heading = new JLabel(title);
        heading.setFont(new Font("Arial", Font.BOLD, 16));
        heading.setForeground(NAVY);

        JTextArea text = new JTextArea(description);
        text.setFont(new Font("Arial", Font.PLAIN, 13));
        text.setForeground(Color.GRAY);
        text.setBackground(Color.WHITE);
        text.setEditable(false);
        text.setLineWrap(true);
        text.setWrapStyleWord(true);

        card.add(heading);
        card.add(Box.createVerticalStrut(12));
        card.add(text);

        return card;
    }

    // REPORT ITEM PAGE

    private JPanel createReportPage() {

        JPanel panel = new JPanel(new BorderLayout(20, 20));
        panel.setBackground(BG);
        panel.setBorder(
            BorderFactory.createEmptyBorder(30, 40, 30, 40)
        );

        JLabel title = new JLabel("Report Lost / Found Item");
        title.setFont(new Font("Arial", Font.BOLD, 26));
        title.setForeground(NAVY);

        JLabel sub = new JLabel(
            "Provide the details of the item you want to report."
        );
        sub.setForeground(Color.GRAY);

        JPanel heading = new JPanel();
        heading.setLayout(new BoxLayout(heading, BoxLayout.Y_AXIS));
        heading.setBackground(BG);
        heading.add(title);
        heading.add(Box.createVerticalStrut(8));
        heading.add(sub);

        JPanel form = new JPanel(new GridBagLayout());
        form.setBackground(Color.WHITE);
        form.setBorder(
            BorderFactory.createEmptyBorder(25, 25, 25, 25)
        );

        nameField = new JTextField(25);
        locationField = new JTextField(25);
        dateField = new JTextField(25);
        contactField = new JTextField(25);
        typeBox = new JComboBox<>(new String[]{"LOST", "FOUND"});

        descriptionArea = new JTextArea(5, 25);
        descriptionArea.setLineWrap(true);
        descriptionArea.setWrapStyleWord(true);

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 8, 10, 8);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        addFormRow(form, gbc, 0, "Item Name *", nameField);
        addFormRow(form, gbc, 1, "Item Type *", typeBox);
        addFormRow(form, gbc, 2, "Location *", locationField);
        addFormRow(form, gbc, 3, "Date (YYYY-MM-DD) *", dateField);
        addFormRow(form, gbc, 4, "Contact Number *", contactField);
        addFormRow(form, gbc, 5, "Description",
            new JScrollPane(descriptionArea));

        JButton submit = actionButton("Submit Report", BLUE);
        JButton clear = actionButton("Clear Form", NAVY);

        submit.addActionListener(e -> addItem());
        clear.addActionListener(e -> clearForm());

        JPanel buttons = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        buttons.setBackground(Color.WHITE);
        buttons.add(clear);
        buttons.add(submit);

        gbc.gridx = 1;
        gbc.gridy = 6;
        gbc.weightx = 1;
        form.add(buttons, gbc);

        panel.add(heading, BorderLayout.NORTH);
        panel.add(form, BorderLayout.CENTER);

        return panel;
    }

    private void addFormRow(
        JPanel panel,
        GridBagConstraints gbc,
        int row,
        String label,
        JComponent field
    ) {

        gbc.gridy = row;
        gbc.gridx = 0;
        gbc.weightx = 0.3;

        JLabel jLabel = new JLabel(label);
        jLabel.setFont(new Font("Arial", Font.BOLD, 13));
        jLabel.setForeground(NAVY);

        panel.add(jLabel, gbc);

        gbc.gridx = 1;
        gbc.weightx = 1;

        field.setFont(new Font("Arial", Font.PLAIN, 14));

        if (field instanceof JTextField) {
            field.setPreferredSize(new Dimension(250, 38));
        }

        panel.add(field, gbc);
    }

    // LOST ITEMS PAGE

    private JPanel createLostPage() {

        JPanel panel = createItemsPage("Lost Items", ORANGE);

        lostModel = createModel();
        lostTable = createTable(lostModel);

        replaceItemsTable(panel, lostTable, "LOST");

        return panel;
    }

    // FOUND ITEMS PAGE

    private JPanel createFoundPage() {

        JPanel panel = createItemsPage("Found Items", GREEN);

        foundModel = createModel();
        foundTable = createTable(foundModel);

        replaceItemsTable(panel, foundTable, "FOUND");

        return panel;
    }

    // COMMON ITEMS PAGE LAYOUT

    private JPanel createItemsPage(String title, Color color) {

        JPanel panel = new JPanel(new BorderLayout(15, 15));
        panel.setBackground(BG);
        panel.setBorder(
            BorderFactory.createEmptyBorder(30, 30, 30, 30)
        );

        JLabel heading = new JLabel(title);
        heading.setFont(new Font("Arial", Font.BOLD, 26));
        heading.setForeground(NAVY);

        panel.add(heading, BorderLayout.NORTH);

        return panel;
    }

    // TABLE AND ACTION BUTTONS

    private void replaceItemsTable(
        JPanel panel,
        JTable target,
        String type
    ) {

        JPanel center = new JPanel(new BorderLayout(10, 10));
        center.setBackground(BG);

        JLabel subtitle = new JLabel(
            type.equals("LOST")
                ? "Items reported as lost. Mark an item as found when it is located."
                : "Items reported as found. Mark an item as returned after giving it to the owner."
        );

        subtitle.setForeground(Color.GRAY);
        center.add(subtitle, BorderLayout.NORTH);

        JScrollPane scroll = new JScrollPane(target);
        scroll.setHorizontalScrollBarPolicy(
            JScrollPane.HORIZONTAL_SCROLLBAR_AS_NEEDED
        );

        center.add(scroll, BorderLayout.CENTER);

        JButton action = actionButton(
            type.equals("LOST") ? "Mark as Found" : "Mark as Returned",
            type.equals("LOST") ? ORANGE : GREEN
        );

        action.addActionListener(e -> {
            if (type.equals("LOST")) {
                markSelectedLost();
            } else {
                markSelectedFound();
            }
        });

        JPanel bottom = new JPanel(
            new FlowLayout(FlowLayout.RIGHT)
        );
        bottom.setBackground(BG);
        bottom.add(action);

        center.add(bottom, BorderLayout.SOUTH);

        panel.add(center, BorderLayout.CENTER);
    }

    // FIND ITEM PAGE

    private JPanel createFindPage() {

        JPanel panel = new JPanel(new BorderLayout(15, 15));
        panel.setBackground(BG);
        panel.setBorder(
            BorderFactory.createEmptyBorder(30, 30, 30, 30)
        );

        JLabel title = new JLabel("Find Item");
        title.setFont(new Font("Arial", Font.BOLD, 26));
        title.setForeground(NAVY);

        JLabel subtitle = new JLabel(
            "Search by item name, location or description."
        );
        subtitle.setForeground(Color.GRAY);

        JPanel heading = new JPanel();
        heading.setLayout(new BoxLayout(heading, BoxLayout.Y_AXIS));
        heading.setBackground(BG);
        heading.add(title);
        heading.add(Box.createVerticalStrut(8));
        heading.add(subtitle);

        findField = new JTextField(22);
        findField.setPreferredSize(new Dimension(250, 38));

        JButton search = actionButton("Search", BLUE);
        JButton showAll = actionButton("Show All", NAVY);

        search.addActionListener(e -> searchFindItems());
        findField.addActionListener(e -> searchFindItems());

        showAll.addActionListener(e -> {
            findField.setText("");
            refreshFindTable(manager.getAllItems());
        });

        JPanel searchPanel = new JPanel(
            new FlowLayout(FlowLayout.LEFT)
        );
        searchPanel.setBackground(BG);
        searchPanel.add(new JLabel("Search:"));
        searchPanel.add(findField);
        searchPanel.add(search);
        searchPanel.add(showAll);

        JPanel top = new JPanel(new BorderLayout());
        top.setBackground(BG);
        top.add(heading, BorderLayout.NORTH);
        top.add(searchPanel, BorderLayout.SOUTH);

        findModel = createModel();
        findTable = createTable(findModel);

        JScrollPane scroll = new JScrollPane(findTable);

        panel.add(top, BorderLayout.NORTH);
        panel.add(scroll, BorderLayout.CENTER);

        return panel;
    }

    // TABLE MODEL

    private DefaultTableModel createModel() {

        String[] columns = {
            "ID", "Item Name", "Type", "Location",
            "Date", "Contact", "Description", "Status"
        };

        return new DefaultTableModel(columns, 0) {

            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
    }

    // TABLE DESIGN WITH DESCRIPTION WRAPPING

    private JTable createTable(DefaultTableModel model) {

        JTable table = new JTable(model);

        table.setFont(new Font("Arial", Font.PLAIN, 13));
        table.setForeground(NAVY);
        table.setBackground(Color.WHITE);
        table.setRowHeight(35);

        table.setSelectionBackground(BLUE);
        table.setSelectionForeground(Color.WHITE);

        table.setGridColor(new Color(230, 235, 242));
        table.setShowGrid(true);
        table.setFillsViewportHeight(true);

        table.setRowSelectionAllowed(true);
        table.setColumnSelectionAllowed(false);
        table.setSelectionMode(
            ListSelectionModel.SINGLE_SELECTION
        );

        table.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);

        table.getTableHeader().setFont(
            new Font("Arial", Font.BOLD, 12)
        );
        table.getTableHeader().setBackground(NAVY);
        table.getTableHeader().setForeground(Color.WHITE);
        table.getTableHeader().setPreferredSize(
            new Dimension(0, 40)
        );

        int[] widths = {
            50, 130, 75, 130, 100, 120, 350, 110
        };

        for (int i = 0; i < widths.length; i++) {
            table.getColumnModel()
                .getColumn(i)
                .setPreferredWidth(widths[i]);
        }

        // WRAPPING RENDERER FOR DESCRIPTION

        table.getColumnModel().getColumn(6)
            .setCellRenderer(new DescriptionRenderer());

        // ALTERNATING ROW COLORS

        for (int i = 0; i < table.getColumnCount(); i++) {

            if (i == 6) continue;

            table.getColumnModel().getColumn(i)
                .setCellRenderer(new DefaultTableCellRenderer() {

                    @Override
                    public Component getTableCellRendererComponent(
                        JTable table,
                        Object value,
                        boolean selected,
                        boolean focus,
                        int row,
                        int column
                    ) {

                        Component c = super
                            .getTableCellRendererComponent(
                                table, value, selected,
                                focus, row, column
                            );

                        if (selected) {
                            c.setBackground(BLUE);
                            c.setForeground(Color.WHITE);
                        } else {
                            c.setBackground(
                                row % 2 == 0
                                    ? Color.WHITE
                                    : new Color(245, 247, 250)
                            );
                            c.setForeground(NAVY);
                        }

                        setBorder(
                            BorderFactory.createEmptyBorder(5, 8, 5, 8)
                        );

                        return c;
                    }
                });
        }

        return table;
    }

    // DESCRIPTION WRAPPING RENDERER

    class DescriptionRenderer extends JTextArea
        implements TableCellRenderer {

        public DescriptionRenderer() {

            setLineWrap(true);
            setWrapStyleWord(true);
            setFont(new Font("Arial", Font.PLAIN, 13));
            setBorder(
                BorderFactory.createEmptyBorder(7, 8, 7, 8)
            );
        }

        @Override
        public Component getTableCellRendererComponent(
            JTable table,
            Object value,
            boolean selected,
            boolean focus,
            int row,
            int column
        ) {

            setText(value == null ? "" : value.toString());

            if (selected) {
                setBackground(BLUE);
                setForeground(Color.WHITE);
            } else {
                setBackground(
                    row % 2 == 0
                        ? Color.WHITE
                        : new Color(245, 247, 250)
                );
                setForeground(NAVY);
            }

            // AUTOMATIC ROW HEIGHT

            int width = table.getColumnModel()
                .getColumn(column).getWidth();

            setSize(width, Short.MAX_VALUE);

            int preferredHeight = getPreferredSize().height;

            if (table.getRowHeight(row) != preferredHeight) {
                table.setRowHeight(
                    row, Math.max(40, preferredHeight)
                );
            }

            return this;
        }
    }

    // ADD ITEM

    private void addItem() {

        String name = nameField.getText().trim();
        String type = (String) typeBox.getSelectedItem();
        String location = locationField.getText().trim();
        String date = dateField.getText().trim();
        String contact = contactField.getText().trim();
        String description = descriptionArea.getText().trim();

        if (name.isEmpty() || location.isEmpty()
                || date.isEmpty() || contact.isEmpty()) {

            JOptionPane.showMessageDialog(
                this, "Please fill in all required fields!"
            );
            return;
        }

        manager.addItem(
            name, type, location,
            date, contact, description
        );

        JOptionPane.showMessageDialog(
            this, "Item reported successfully!"
        );

        clearForm();
        updateStatistics();

        refreshLostTable();
        refreshFoundTable();
        refreshFindTable(manager.getAllItems());
    }

    // CLEAR FORM

    private void clearForm() {

        nameField.setText("");
        locationField.setText("");
        dateField.setText("");
        contactField.setText("");
        descriptionArea.setText("");
        typeBox.setSelectedIndex(0);
    }

    // REFRESH LOST TABLE

    private void refreshLostTable() {

        if (lostModel == null) return;

        lostModel.setRowCount(0);

        for (Item item : manager.getAllItems()) {

            if (item.getItemType().equalsIgnoreCase("LOST")
                    && item.getStatus().equalsIgnoreCase("OPEN")) {

                addRow(lostModel, item);
            }
        }
    }

    // REFRESH FOUND TABLE

    private void refreshFoundTable() {

        if (foundModel == null) return;

        foundModel.setRowCount(0);

        for (Item item : manager.getAllItems()) {

            if (item.getItemType().equalsIgnoreCase("FOUND")
                    && item.getStatus().equalsIgnoreCase("OPEN")) {

                addRow(foundModel, item);
            }
        }
    }

    // ADD ROW TO TABLE

    private void addRow(DefaultTableModel model, Item item) {

        Object[] row = {

            item.getItemId(),
            item.getItemName(),
            item.getItemType(),
            item.getLocation(),
            item.getDate(),
            item.getContact(),
            item.getDescription(),
            item.getStatus()
        };

        model.addRow(row);
    }

    // REFRESH FIND TABLE

    private void refreshFindTable(ArrayList<Item> items) {

        if (findModel == null) return;

        findModel.setRowCount(0);

        for (Item item : items) {
            addRow(findModel, item);
        }
    }

    // SEARCH FIND ITEM

    private void searchFindItems() {

        String keyword = findField.getText().trim();

        if (keyword.isEmpty()) {

            JOptionPane.showMessageDialog(
                this, "Please enter a search keyword!"
            );
            return;
        }

        ArrayList<Item> results =
            manager.searchItems(keyword);

        refreshFindTable(results);

        if (results.isEmpty()) {

            JOptionPane.showMessageDialog(
                this, "No matching item found!"
            );
        }
    }

    // MARK LOST ITEM AS FOUND

    private void markSelectedLost() {

        int row = lostTable.getSelectedRow();

        if (row == -1) {

            JOptionPane.showMessageDialog(
                this, "Please select a lost item first!"
            );
            return;
        }

        int id = Integer.parseInt(
            lostModel.getValueAt(row, 0).toString()
        );

        int confirm = JOptionPane.showConfirmDialog(
            this,
            "Are you sure this lost item has been found?",
            "Confirm",
            JOptionPane.YES_NO_OPTION
        );

        if (confirm != JOptionPane.YES_OPTION) return;

        if (manager.markFound(id)) {

            JOptionPane.showMessageDialog(
                this, "Item successfully marked as FOUND!"
            );

        } else {

            JOptionPane.showMessageDialog(
                this, "Unable to update item status!"
            );
        }

        refreshLostTable();
        refreshFoundTable();
        refreshFindTable(manager.getAllItems());
        updateStatistics();
    }

    // MARK FOUND ITEM AS RETURNED

    private void markSelectedFound() {

        int row = foundTable.getSelectedRow();

        if (row == -1) {

            JOptionPane.showMessageDialog(
                this, "Please select a found item first!"
            );
            return;
        }

        int id = Integer.parseInt(
            foundModel.getValueAt(row, 0).toString()
        );

        int confirm = JOptionPane.showConfirmDialog(
            this,
            "Have you returned this item to its owner?",
            "Confirm Return",
            JOptionPane.YES_NO_OPTION
        );

        if (confirm != JOptionPane.YES_OPTION) return;

        if (manager.markReturned(id)) {

            JOptionPane.showMessageDialog(
                this, "Item successfully marked as RETURNED!"
            );

        } else {

            JOptionPane.showMessageDialog(
                this, "Unable to update item status!"
            );
        }

        refreshFoundTable();
        refreshLostTable();
        refreshFindTable(manager.getAllItems());
        updateStatistics();
    }

    // DASHBOARD STATISTICS

    private void updateStatistics() {

        if (totalLabel == null) return;

        int total = 0;
        int lost = 0;
        int found = 0;
        int returned = 0;

        for (Item item : manager.getAllItems()) {

            total++;

            if (item.getItemType().equalsIgnoreCase("LOST")
                    && item.getStatus().equalsIgnoreCase("OPEN")) {
                lost++;
            }

            if (item.getItemType().equalsIgnoreCase("FOUND")
                    && item.getStatus().equalsIgnoreCase("OPEN")) {
                found++;
            }

            if (item.getStatus().equalsIgnoreCase("RETURNED")) {
                returned++;
            }
        }

        totalLabel.setText(String.valueOf(total));
        lostLabel.setText(String.valueOf(lost));
        foundLabel.setText(String.valueOf(found));
        returnedLabel.setText(String.valueOf(returned));
    }

    // BUTTON DESIGN

    private JButton actionButton(String text, Color color) {

        JButton button = new JButton(text);

        button.setFont(new Font("Arial", Font.BOLD, 13));
        button.setForeground(Color.WHITE);
        button.setBackground(color);
        button.setFocusPainted(false);

        button.setBorder(
            BorderFactory.createEmptyBorder(10, 18, 10, 18)
        );

        button.setCursor(
            new Cursor(Cursor.HAND_CURSOR)
        );

        return button;
    }
}
