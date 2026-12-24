import javax.swing.*;
import java.awt.*;

public class MainFrame extends JFrame {

    private JPanel contentPanel;
    private Room[] rooms;

    public MainFrame() {
        setTitle("Smart Hotel Management System");
        setSize(900, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        createRooms();
        createMenuBar();
        createMainLayout();

        setVisible(true);
    }

    private void createRooms() {
        rooms = new Room[100];

        for (int i = 0; i < rooms.length; i++) {
            int roomNumber = 101 + i;

            if (roomNumber <= 150) {
                rooms[i] = new Room(roomNumber, "AC", 5000);
            } else if (roomNumber <= 180) {
                rooms[i] = new Room(roomNumber, "Non-AC", 2500);
            } else {
                rooms[i] = new Room(roomNumber, "Suite", 10000);
            }
        }
    }

    private void createMainLayout() {
        setLayout(new BorderLayout());

        JLabel header = new JLabel("Welcome To The Hotel Management System");
        header.setFont(new Font("Arial", Font.BOLD, 24));
        header.setForeground(Color.WHITE);
        header.setBackground(Color.BLACK);
        header.setOpaque(true);
        header.setHorizontalAlignment(SwingConstants.CENTER);
        header.setPreferredSize(new Dimension(900, 60));

        add(header, BorderLayout.NORTH);

        contentPanel = new JPanel(new GridBagLayout());
        add(contentPanel, BorderLayout.CENTER);

        showDashboard();
    }

    private void createMenuBar() {
        JMenuBar menuBar = new JMenuBar();

        JMenu hotelMenu = new JMenu("Hotel");
        JMenu customerMenu = new JMenu("Customer");
        JMenu roomMenu = new JMenu("Rooms");
        JMenu bookingMenu = new JMenu("Booking");
        JMenu helpMenu = new JMenu("Help");

        JMenuItem dashboardItem = new JMenuItem("Dashboard");
        JMenuItem exitItem = new JMenuItem("Exit");
        JMenuItem customerItem = new JMenuItem("Customer Details");
        JMenuItem showRoomsItem = new JMenuItem("Show Rooms");
        JMenuItem smartAccessItem = new JMenuItem("Smart Access");
        JMenuItem bookRoomItem = new JMenuItem("Book Room");
        JMenuItem checkoutItem = new JMenuItem("Check Out");
        JMenuItem aboutItem = new JMenuItem("About");

        dashboardItem.addActionListener(e -> showDashboard());
        exitItem.addActionListener(e -> System.exit(0));
        customerItem.addActionListener(e -> showCustomerDetailsScreen());
        showRoomsItem.addActionListener(e -> showRoomsScreen());
        JMenuItem availableRoomsItem = new JMenuItem("Available Rooms");
        availableRoomsItem.addActionListener(e -> showAvailableRoomsScreen());
        smartAccessItem.addActionListener(e -> showSmartAccessScreen());
        bookRoomItem.addActionListener(e -> showBookingScreen());
        checkoutItem.addActionListener(e -> showCheckoutScreen());
        aboutItem.addActionListener(e -> showAbout());

        hotelMenu.add(dashboardItem);
        hotelMenu.addSeparator();
        hotelMenu.add(exitItem);

        customerMenu.add(customerItem);

        roomMenu.add(showRoomsItem);
        roomMenu.add(availableRoomsItem);
        roomMenu.add(smartAccessItem);

        bookingMenu.add(bookRoomItem);
        bookingMenu.add(checkoutItem);

        helpMenu.add(aboutItem);

        menuBar.add(hotelMenu);
        menuBar.add(customerMenu);
        menuBar.add(roomMenu);
        menuBar.add(bookingMenu);
        menuBar.add(helpMenu);

        setJMenuBar(menuBar);
    }

    private void showDashboard() {
        contentPanel.removeAll();
        contentPanel.setLayout(new GridBagLayout());

        JPanel dashboard = new JPanel();
        dashboard.setLayout(new BoxLayout(dashboard, BoxLayout.Y_AXIS));

        JLabel title = new JLabel("Hotel Management Dashboard");
        title.setFont(new Font("Arial", Font.BOLD, 22));
        title.setAlignmentX(Component.CENTER_ALIGNMENT);

        int occupied = 0;
        for (Room room : rooms) {
            if (room.isOccupied()) {
                occupied++;
            }
        }

        JLabel totalLabel = new JLabel("Total Rooms: " + rooms.length);
        JLabel availableLabel = new JLabel("Available Rooms: " + (rooms.length - occupied));
        JLabel occupiedLabel = new JLabel("Occupied Rooms: " + occupied);

        Font infoFont = new Font("Arial", Font.PLAIN, 16);
        totalLabel.setFont(infoFont);
        availableLabel.setFont(infoFont);
        occupiedLabel.setFont(infoFont);

        totalLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        availableLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        occupiedLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        JButton showButton = createDashboardButton("Show Rooms");
        JButton bookButton = createDashboardButton("Book Room");
        JButton checkoutButton = createDashboardButton("Check Out Room");
        JButton smartButton = createDashboardButton("Smart Access Room");

        showButton.addActionListener(e -> showRoomsScreen());
        bookButton.addActionListener(e -> showBookingScreen());
        checkoutButton.addActionListener(e -> showCheckoutScreen());
        smartButton.addActionListener(e -> showSmartAccessScreen());

        dashboard.add(title);
        dashboard.add(Box.createVerticalStrut(15));
        dashboard.add(totalLabel);
        dashboard.add(Box.createVerticalStrut(5));
        dashboard.add(availableLabel);
        dashboard.add(Box.createVerticalStrut(5));
        dashboard.add(occupiedLabel);
        dashboard.add(Box.createVerticalStrut(25));
        dashboard.add(showButton);
        dashboard.add(Box.createVerticalStrut(10));
        dashboard.add(bookButton);
        dashboard.add(Box.createVerticalStrut(10));
        dashboard.add(checkoutButton);
        dashboard.add(Box.createVerticalStrut(10));
        dashboard.add(smartButton);

        contentPanel.add(dashboard);
        refreshPanel();
    }

    private JButton createDashboardButton(String text) {
        JButton button = new JButton(text);
        Dimension size = new Dimension(220, 42);
        button.setPreferredSize(size);
        button.setMaximumSize(size);
        button.setMinimumSize(size);
        button.setAlignmentX(Component.CENTER_ALIGNMENT);
        return button;
    }

    private void showRoomsScreen() {
        contentPanel.removeAll();
        contentPanel.setLayout(new BorderLayout(10, 10));

        JLabel title = new JLabel("Room Management");
        title.setFont(new Font("Arial", Font.BOLD, 24));
        title.setHorizontalAlignment(SwingConstants.CENTER);

        String[] columns = {"Room Number", "Room Type", "Price", "Status"};
        String[][] data = new String[rooms.length][4];

        for (int i = 0; i < rooms.length; i++) {
            data[i][0] = String.valueOf(rooms[i].getRoomNum());
            data[i][1] = rooms[i].getRoomType();
            data[i][2] = "₹" + rooms[i].getRoomPrice();
            data[i][3] = rooms[i].isOccupied() ? "Occupied" : "Available";
        }

        JTable table = new JTable(data, columns) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        table.setRowHeight(25);
        table.setAutoCreateRowSorter(true);

        JPanel bottom = new JPanel();
        JButton backButton = new JButton("Back to Dashboard");
        backButton.addActionListener(e -> showDashboard());
        bottom.add(backButton);

        contentPanel.add(title, BorderLayout.NORTH);
        contentPanel.add(new JScrollPane(table), BorderLayout.CENTER);
        contentPanel.add(bottom, BorderLayout.SOUTH);

        refreshPanel();
    }

    private void showAvailableRoomsScreen() {
        contentPanel.removeAll();
        contentPanel.setLayout(new BorderLayout(10, 10));

        String[] columns = {"Room Number", "Room Type", "Price", "Status"};
        javax.swing.table.DefaultTableModel model = new javax.swing.table.DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        for (Room room : rooms) {
            if (!room.isOccupied()) {
                model.addRow(new Object[]{room.getRoomNum(), room.getRoomType(), "₹" + room.getRoomPrice(), "Available"});
            }
        }

        JLabel title = new JLabel("Available Rooms", SwingConstants.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 24));
        JTable table = new JTable(model);
        table.setRowHeight(25);
        table.setAutoCreateRowSorter(true);

        JButton backButton = new JButton("Back to Dashboard");
        backButton.addActionListener(e -> showDashboard());
        JPanel bottom = new JPanel();
        bottom.add(backButton);

        contentPanel.add(title, BorderLayout.NORTH);
        contentPanel.add(new JScrollPane(table), BorderLayout.CENTER);
        contentPanel.add(bottom, BorderLayout.SOUTH);
        refreshPanel();
    }

    private void showCustomerDetailsScreen() {
        contentPanel.removeAll();
        contentPanel.setLayout(new BorderLayout(10, 10));

        String[] columns = {"Room Number", "Customer Name", "Phone Number", "ID Proof"};
        javax.swing.table.DefaultTableModel model = new javax.swing.table.DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        for (Room room : rooms) {
            if (room.isOccupied() && room.getCustomer() != null) {
                Customer customer = room.getCustomer();
                model.addRow(new Object[]{room.getRoomNum(), customer.getName(), customer.getPhoneNum(), customer.getIdProof()});
            }
        }

        JLabel title = new JLabel("Customer Details", SwingConstants.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 24));
        JTable table = new JTable(model);
        table.setRowHeight(25);
        table.setAutoCreateRowSorter(true);

        JButton backButton = new JButton("Back to Dashboard");
        backButton.addActionListener(e -> showDashboard());
        JPanel bottom = new JPanel();
        bottom.add(backButton);

        contentPanel.add(title, BorderLayout.NORTH);
        contentPanel.add(new JScrollPane(table), BorderLayout.CENTER);
        contentPanel.add(bottom, BorderLayout.SOUTH);
        refreshPanel();
    }

    private void showBookingScreen() {
        contentPanel.removeAll();
        contentPanel.setLayout(new GridBagLayout());

        JPanel panel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(7, 7, 7, 7);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        JLabel title = new JLabel("Book Room");
        title.setFont(new Font("Arial", Font.BOLD, 24));

        JTextField roomField = new JTextField(15);
        JTextField nameField = new JTextField(15);
        JTextField phoneField = new JTextField(15);
        JTextField idField = new JTextField(15);

        JButton bookButton = new JButton("Book Room");
        JButton clearButton = new JButton("Clear");
        JButton backButton = new JButton("Back to Dashboard");

        addField(panel, gbc, 0, 0, title, null);
        addField(panel, gbc, 0, 1, new JLabel("Room Number:"), roomField);
        addField(panel, gbc, 0, 2, new JLabel("Customer Name:"), nameField);
        addField(panel, gbc, 0, 3, new JLabel("Phone Number:"), phoneField);
        addField(panel, gbc, 0, 4, new JLabel("ID Proof:"), idField);

        gbc.gridy = 5;
        gbc.gridx = 0;
        panel.add(bookButton, gbc);
        gbc.gridx = 1;
        panel.add(clearButton, gbc);

        gbc.gridy = 6;
        gbc.gridx = 0;
        gbc.gridwidth = 2;
        panel.add(backButton, gbc);

        bookButton.addActionListener(e -> {
            String roomText = roomField.getText().trim();
            String name = nameField.getText().trim();
            String phone = phoneField.getText().trim();
            String id = idField.getText().trim().toUpperCase();

            if (roomText.isEmpty() || name.isEmpty() || phone.isEmpty() || id.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please fill all fields.", "Missing Information", JOptionPane.WARNING_MESSAGE);
                return;
            }

            int roomNumber;
            try {
                roomNumber = Integer.parseInt(roomText);
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Room number must be a number.", "Invalid Room Number", JOptionPane.ERROR_MESSAGE);
                return;
            }

            Room room = findRoom(roomNumber);

            if (room == null) {
                JOptionPane.showMessageDialog(this, "Room does not exist.", "Invalid Room", JOptionPane.ERROR_MESSAGE);
                return;
            }

            if (room.isOccupied()) {
                JOptionPane.showMessageDialog(this, "Room is already occupied.", "Room Unavailable", JOptionPane.WARNING_MESSAGE);
                return;
            }

            try {
                room.bookRoom(name, phone, id);
                JOptionPane.showMessageDialog(this, "Room booked successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
                roomField.setText("");
                nameField.setText("");
                phoneField.setText("");
                idField.setText("");
            } catch (IllegalArgumentException ex) {
                JOptionPane.showMessageDialog(this, ex.getMessage(), "Invalid Customer Details", JOptionPane.ERROR_MESSAGE);
            }
        });

        clearButton.addActionListener(e -> {
            roomField.setText("");
            nameField.setText("");
            phoneField.setText("");
            idField.setText("");
        });

        backButton.addActionListener(e -> showDashboard());

        contentPanel.add(panel);
        refreshPanel();
    }

    private void addField(JPanel panel, GridBagConstraints gbc, int x, int y, JComponent label, JComponent field) {
        gbc.gridy = y;
        gbc.gridwidth = 1;

        if (field == null) {
            gbc.gridx = 0;
            gbc.gridwidth = 2;
            panel.add(label, gbc);
            gbc.gridwidth = 1;
        } else {
            gbc.gridx = x;
            panel.add(label, gbc);
            gbc.gridx = 1;
            panel.add(field, gbc);
        }
    }

    private void showCheckoutScreen() {
        contentPanel.removeAll();
        contentPanel.setLayout(new GridBagLayout());

        JPanel panel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 8, 8, 8);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        JLabel title = new JLabel("Check Out Room");
        title.setFont(new Font("Arial", Font.BOLD, 24));
        JTextField roomField = new JTextField(15);

        JButton checkoutButton = new JButton("Check Out");
        JButton clearButton = new JButton("Clear");
        JButton backButton = new JButton("Back to Dashboard");

        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        panel.add(title, gbc);

        gbc.gridwidth = 1;
        gbc.gridx = 0;
        gbc.gridy = 1;
        panel.add(new JLabel("Room Number:"), gbc);
        gbc.gridx = 1;
        panel.add(roomField, gbc);

        gbc.gridx = 0;
        gbc.gridy = 2;
        panel.add(checkoutButton, gbc);
        gbc.gridx = 1;
        panel.add(clearButton, gbc);

        gbc.gridx = 0;
        gbc.gridy = 3;
        gbc.gridwidth = 2;
        panel.add(backButton, gbc);

        checkoutButton.addActionListener(e -> {
            String text = roomField.getText().trim();

            if (text.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Enter a room number.", "Missing Information", JOptionPane.WARNING_MESSAGE);
                return;
            }

            int roomNumber;
            try {
                roomNumber = Integer.parseInt(text);
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Room number must be a number.", "Invalid Room Number", JOptionPane.ERROR_MESSAGE);
                return;
            }

            Room room = findRoom(roomNumber);

            if (room == null) {
                JOptionPane.showMessageDialog(this, "Room does not exist.", "Invalid Room", JOptionPane.ERROR_MESSAGE);
                return;
            }

            if (!room.isOccupied()) {
                JOptionPane.showMessageDialog(this, "Room is already empty.", "Check Out", JOptionPane.WARNING_MESSAGE);
                return;
            }

            room.checkOut();
            JOptionPane.showMessageDialog(this, "Customer checked out successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
            roomField.setText("");
        });

        clearButton.addActionListener(e -> roomField.setText(""));
        backButton.addActionListener(e -> showDashboard());

        contentPanel.add(panel);
        refreshPanel();
    }

    private void showSmartAccessScreen() {
        contentPanel.removeAll();
        contentPanel.setLayout(new GridBagLayout());

        JPanel panel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 8, 8, 8);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        JLabel title = new JLabel("Smart Room Access");
        title.setFont(new Font("Arial", Font.BOLD, 24));

        JTextField roomField = new JTextField(15);
        JTextField keyField = new JTextField(15);

        JButton accessButton = new JButton("Access Room");
        JButton clearButton = new JButton("Clear");
        JButton backButton = new JButton("Back to Dashboard");

        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        panel.add(title, gbc);

        gbc.gridwidth = 1;
        gbc.gridx = 0;
        gbc.gridy = 1;
        panel.add(new JLabel("Room Number:"), gbc);
        gbc.gridx = 1;
        panel.add(roomField, gbc);

        gbc.gridx = 0;
        gbc.gridy = 2;
        panel.add(new JLabel("Room Key:"), gbc);
        gbc.gridx = 1;
        panel.add(keyField, gbc);

        gbc.gridx = 0;
        gbc.gridy = 3;
        panel.add(accessButton, gbc);
        gbc.gridx = 1;
        panel.add(clearButton, gbc);

        gbc.gridx = 0;
        gbc.gridy = 4;
        gbc.gridwidth = 2;
        panel.add(backButton, gbc);

        accessButton.addActionListener(e -> {
            String roomText = roomField.getText().trim();
            String keyText = keyField.getText().trim();

            if (roomText.isEmpty() || keyText.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Enter room number and room key.", "Missing Information", JOptionPane.WARNING_MESSAGE);
                return;
            }

            int roomNumber;
            int key;

            try {
                roomNumber = Integer.parseInt(roomText);
                key = Integer.parseInt(keyText);
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Room number and key must be numbers.", "Invalid Input", JOptionPane.ERROR_MESSAGE);
                return;
            }

            Room room = findRoom(roomNumber);

            if (room == null) {
                JOptionPane.showMessageDialog(this, "Room does not exist.", "Invalid Room", JOptionPane.ERROR_MESSAGE);
                return;
            }

            if (!room.isOccupied()) {
                JOptionPane.showMessageDialog(this, "Room is not occupied. Access denied.", "Access Denied", JOptionPane.WARNING_MESSAGE);
                return;
            }

            if (key != room.getRoomNum()) {
                JOptionPane.showMessageDialog(this, "Wrong key. Access denied.", "Access Denied", JOptionPane.ERROR_MESSAGE);
                return;
            }

            JOptionPane.showMessageDialog(this, "Correct Key!\nLights ON\nAC Started\nWelcome To Your Room", "Access Granted", JOptionPane.INFORMATION_MESSAGE);
        });

        clearButton.addActionListener(e -> {
            roomField.setText("");
            keyField.setText("");
        });

        backButton.addActionListener(e -> showDashboard());

        contentPanel.add(panel);
        refreshPanel();
    }

    private Room findRoom(int roomNumber) {
        for (Room room : rooms) {
            if (room.getRoomNum() == roomNumber) {
                return room;
            }
        }
        return null;
    }

    private void showAbout() {
        JOptionPane.showMessageDialog(
                this,
                "Smart Hotel Management System\nPRJV Project",
                "About",
                JOptionPane.INFORMATION_MESSAGE
        );
    }

    private void refreshPanel() {
        contentPanel.revalidate();
        contentPanel.repaint();
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new MainFrame());
    }
}
