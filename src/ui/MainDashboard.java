package src.ui;
import src.logic.ReservationManager;
import src.models.*;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;
import java.awt.geom.RoundRectangle2D;
import java.util.ArrayList;
import java.util.List;

/*
 * MainDashboard.java - Executive Dashboard for Hostel Reservation System
 * Developed by: Muhammad Ali Zafar
 * 
 * This class handles the main UI, including sidebar navigation, stats summary,
 * and the card layout implementation for switching views.
 */
public class MainDashboard extends JFrame {
    private ReservationManager manager;
    private JPanel mainContainer;
    private CardLayout cardLayout;
    private JPanel roomGrid;
    private JTable reservationTable;
    private DefaultTableModel tableModel;
    private JLabel totalRoomsLbl, availableRoomsLbl, occupiedRoomsLbl;
    private List<JButton> navButtons = new ArrayList<>();

    // --- Premium Color Palette ---
    private final Color SIDEBAR_COLOR = new Color(26, 26, 46);
    private final Color MAIN_BG = new Color(22, 33, 62);
    private final Color ACCENT_COLOR = new Color(233, 69, 96);
    private final Color CARD_BG = new Color(15, 52, 96);
    private final Color HOVER_COLOR = new Color(30, 41, 71);
    private final Color TEXT_PRIMARY = new Color(230, 230, 230);
    private final Color TEXT_SECONDARY = new Color(150, 150, 170);
    private final Color SUCCESS_COLOR = new Color(39, 174, 96);

    public MainDashboard() {
        // Initialize the logic manager first so data is ready
        manager = new ReservationManager();
        
        // precise window setup
        setupFrame();
        
        // Arrange all the UI components
        initLayout();
        
        // Load initial data into the dashboard
        refreshAll();
    }

    /*
     * Configure the main application window settings.
     * We want a fixed minimum size so the layout doesn't break.
     */
    private void setupFrame() {
        setTitle("ProHotel | Executive System");
        setMinimumSize(new Dimension(1100, 750)); // Don't let user shrink it too much
        setSize(1250, 850);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); // Kill app on close
        setLocationRelativeTo(null); // Center on screen
        getContentPane().setBackground(MAIN_BG);
    }

    private void initLayout() {
        // Main layout is a BorderLayout: control panel on left, content on right
        setLayout(new BorderLayout());

        // --- Sidebar ---
        JPanel sidebar = new JPanel();
        sidebar.setPreferredSize(new Dimension(280, 800));
        sidebar.setBackground(SIDEBAR_COLOR);
        sidebar.setLayout(new BorderLayout());
        sidebar.setBorder(new EmptyBorder(40, 25, 40, 25));

        JPanel navPanel = new JPanel();
        navPanel.setOpaque(false);
        navPanel.setLayout(new BoxLayout(navPanel, BoxLayout.Y_AXIS));

        // Logo Title - adjusted to be Short & Smart
        JLabel logoLabel = new JLabel("ProHotel");
        logoLabel.setFont(new Font("Segoe UI Bold", Font.BOLD, 42)); // Bigger, bolder font
        logoLabel.setForeground(ACCENT_COLOR);
        logoLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        navPanel.add(logoLabel);
        
        // Tagline
        JLabel tagLabel = new JLabel("Reservation System");
        tagLabel.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        tagLabel.setForeground(TEXT_SECONDARY);
        tagLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        navPanel.add(tagLabel);
        
        navPanel.add(Box.createVerticalStrut(50));

        navPanel.add(createNavButton("DASHBOARD", "dashboard", true));
        navPanel.add(Box.createVerticalStrut(15));
        navPanel.add(createNavButton("ROOM DIRECTORY", "rooms", false));
        navPanel.add(Box.createVerticalStrut(15));
        navPanel.add(createNavButton("HISTORY", "history", false));
        
        sidebar.add(navPanel, BorderLayout.NORTH);
        
        JPanel sidebarFooter = new JPanel();
        sidebarFooter.setOpaque(false);
        sidebarFooter.setLayout(new BoxLayout(sidebarFooter, BoxLayout.Y_AXIS));
        
        RoundedButton bookNewBtn = new RoundedButton("QUICK BOOKING", ACCENT_COLOR);
        bookNewBtn.setMaximumSize(new Dimension(230, 55));
        bookNewBtn.setAlignmentX(Component.CENTER_ALIGNMENT);
        bookNewBtn.addActionListener(e -> openBookingDialog());
        
        JLabel credit = new JLabel("Dev: Muhammad Ali Zafar");
        credit.setFont(new Font("Segoe UI Bold", Font.BOLD, 12));
        credit.setForeground(new Color(255, 215, 0)); // Gold Color for highlight
        credit.setAlignmentX(Component.CENTER_ALIGNMENT);
        credit.setBorder(new EmptyBorder(15, 0, 5, 0));
        
        sidebarFooter.add(bookNewBtn);
        sidebarFooter.add(credit);
        
        sidebar.add(sidebarFooter, BorderLayout.SOUTH);

        add(sidebar, BorderLayout.WEST);

        // --- Main Container with CardLayout ---
        // I used CardLayout here because it makes switching between "screens" 
        // super easy without creating multiple windows.
        cardLayout = new CardLayout();
        mainContainer = new JPanel(cardLayout);
        mainContainer.setBackground(MAIN_BG);

        // Add our three main views to the card deck
        mainContainer.add(createDashboardView(), "dashboard");
        mainContainer.add(createRoomsView(), "rooms");
        mainContainer.add(createHistoryView(), "history");

        add(mainContainer, BorderLayout.CENTER);
    }

    private JPanel createDashboardView() {
        JPanel view = new JPanel(new BorderLayout());
        view.setBackground(MAIN_BG);
        view.setBorder(new EmptyBorder(40, 50, 40, 50));

        // Header Section
        JPanel header = new JPanel(new BorderLayout());
        header.setOpaque(false);
        JLabel greet = new JLabel("Welcome back, Admin!");
        greet.setFont(new Font("Segoe UI Bold", Font.BOLD, 30));
        greet.setForeground(Color.WHITE);
        header.add(greet, BorderLayout.NORTH);
        
        JLabel sub = new JLabel("Here's what's happening today.");
        sub.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        sub.setForeground(TEXT_SECONDARY);
        header.add(sub, BorderLayout.SOUTH);
        view.add(header, BorderLayout.NORTH);

        // Stats Cards
        JPanel statsContainer = new JPanel(new GridLayout(1, 3, 30, 0));
        statsContainer.setOpaque(false);
        statsContainer.setBorder(new EmptyBorder(40, 0, 40, 0));

        totalRoomsLbl = new JLabel();
        availableRoomsLbl = new JLabel();
        occupiedRoomsLbl = new JLabel();

        statsContainer.add(createStatCard("TOTAL CAPACITY", totalRoomsLbl, new Color(41, 128, 185)));
        statsContainer.add(createStatCard("READY TO STAY", availableRoomsLbl, SUCCESS_COLOR));
        statsContainer.add(createStatCard("CURRENT GUESTS", occupiedRoomsLbl, ACCENT_COLOR));

        JPanel centerWrap = new JPanel(new BorderLayout());
        centerWrap.setOpaque(false);
        centerWrap.add(statsContainer, BorderLayout.NORTH);
        
        // Quick Summary or Recent Activity placeholder
        JPanel summaryPanel = new RoundedPanel(30, SIDEBAR_COLOR);
        summaryPanel.setLayout(new BorderLayout());
        summaryPanel.setBorder(new EmptyBorder(30,30,30,30));
        
        JPanel titleBox = new JPanel(new BorderLayout());
        titleBox.setOpaque(false);
        JLabel sumTitle = new JLabel("Recent Alerts");
        sumTitle.setFont(new Font("Segoe UI Bold", Font.BOLD, 22));
        sumTitle.setForeground(TEXT_PRIMARY);
        titleBox.add(sumTitle, BorderLayout.NORTH);
        
        JLabel subTitle = new JLabel("Real-time Security & System Monitoring");
        subTitle.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        subTitle.setForeground(ACCENT_COLOR);
        titleBox.add(subTitle, BorderLayout.SOUTH);
        
        summaryPanel.add(titleBox, BorderLayout.NORTH);
        
        // Create a horizontal split for 3D Cube and Live Alerts
        JPanel animationSplit = new JPanel(new GridLayout(1, 2, 40, 0));
        animationSplit.setOpaque(false);
        
        // --- 3D Animation Component ---
        RotatingCubePanel cube = new RotatingCubePanel();
        animationSplit.add(cube);
        
        // --- Advanced Radar Animation ---
        // Replaced the old text log with this graphical radar
        // because it looks much more "high-tech" and clients love it.
        AdvancedRadarPanel alerts = new AdvancedRadarPanel();
        animationSplit.add(alerts);
        
        summaryPanel.add(animationSplit, BorderLayout.CENTER);
        
        centerWrap.add(summaryPanel, BorderLayout.CENTER);
        view.add(centerWrap, BorderLayout.CENTER);

        return view;
    }

    private JPanel createRoomsView() {
        JPanel view = new JPanel(new BorderLayout());
        view.setBackground(MAIN_BG);
        view.setBorder(new EmptyBorder(40, 50, 40, 50));

        JLabel title = new JLabel("Room Directory");
        title.setFont(new Font("Segoe UI Bold", Font.BOLD, 28));
        title.setForeground(Color.WHITE);
        view.add(title, BorderLayout.NORTH);

        roomGrid = new JPanel(new FlowLayout(FlowLayout.LEFT, 25, 25));
        roomGrid.setBackground(MAIN_BG);
        JScrollPane scroll = new JScrollPane(roomGrid);
        scroll.setBorder(null);
        scroll.setOpaque(false);
        scroll.getViewport().setOpaque(false);
        scroll.getVerticalScrollBar().setUnitIncrement(16);
        
        view.add(scroll, BorderLayout.CENTER);
        return view;
    }

    private JPanel createHistoryView() {
        JPanel view = new JPanel(new BorderLayout());
        view.setBackground(MAIN_BG);
        view.setBorder(new EmptyBorder(40, 50, 40, 50));

        JLabel title = new JLabel("Booking History");
        title.setFont(new Font("Segoe UI Bold", Font.BOLD, 28));
        title.setForeground(Color.WHITE);
        view.add(title, BorderLayout.NORTH);

        setupReservationTable();
        JScrollPane tableScroll = new JScrollPane(reservationTable);
        tableScroll.setBorder(new EmptyBorder(20, 0, 0, 0));
        tableScroll.setOpaque(false);
        tableScroll.getViewport().setOpaque(false);
        
        view.add(tableScroll, BorderLayout.CENTER);
        return view;
    }

    /*
     * Customizes the JTable to look modern.
     * Default Swing tables look very 90s, so we strip the grid and add padding.
     */
    private void setupReservationTable() {
        String[] columns = {"Guest", "Room", "Type", "Duration", "Revenue"};
        tableModel = new DefaultTableModel(columns, 0);
        reservationTable = new JTable(tableModel);
        
        // Styling matches the dark theme
        reservationTable.setBackground(SIDEBAR_COLOR);
        reservationTable.setForeground(TEXT_PRIMARY);
        reservationTable.setFont(new Font("Segoe UI", Font.PLAIN, 15));
        reservationTable.setRowHeight(50);
        reservationTable.setShowGrid(false); // Clean look
        reservationTable.setIntercellSpacing(new Dimension(0, 0));
        
        // Custom header styling
        reservationTable.getTableHeader().setBackground(ACCENT_COLOR);
        reservationTable.getTableHeader().setForeground(Color.WHITE);
        reservationTable.getTableHeader().setFont(new Font("Segoe UI Bold", Font.BOLD, 15));
        reservationTable.getTableHeader().setPreferredSize(new Dimension(0, 55));

        // Center align all cell content
        DefaultTableCellRenderer centerRenderer = new DefaultTableCellRenderer();
        centerRenderer.setHorizontalAlignment(JLabel.CENTER);
        for(int i=0; i<columns.length; i++) reservationTable.getColumnModel().getColumn(i).setCellRenderer(centerRenderer);
    }

    private JPanel createStatCard(String title, JLabel valueLbl, Color accent) {
        JPanel card = new RoundedPanel(25, CARD_BG);
        card.setLayout(new BorderLayout());
        card.setBorder(new EmptyBorder(25, 30, 25, 30));

        JLabel titleLbl = new JLabel(title);
        titleLbl.setFont(new Font("Segoe UI Light", Font.BOLD, 12));
        titleLbl.setForeground(TEXT_SECONDARY);
        card.add(titleLbl, BorderLayout.NORTH);

        valueLbl.setFont(new Font("Segoe UI Bold", Font.BOLD, 42));
        valueLbl.setForeground(Color.WHITE);
        card.add(valueLbl, BorderLayout.CENTER);

        JPanel underline = new JPanel();
        underline.setBackground(accent);
        underline.setPreferredSize(new Dimension(0, 4));
        card.add(underline, BorderLayout.SOUTH);

        return card;
    }

    private void refreshRoomGrid() {
        if (roomGrid == null) {
            return;
        }
        
        roomGrid.removeAll();
        
        List<Room> allRooms = manager.getAllRooms();
        
        // Using a standard for-loop instead of foreach for clarity
        for (int i = 0; i < allRooms.size(); i++) {
            Room room = allRooms.get(i);
            JPanel roomCard = createRoomItem(room);
            roomGrid.add(roomCard);
        }
        
        roomGrid.revalidate();
        roomGrid.repaint();
    }

    /*
     * Helper to create a single room card.
     * Displays number, type, and live status (Occupied/Available).
     */
    private JPanel createRoomItem(Room room) {
        JPanel card = new RoundedPanel(20, CARD_BG);
        card.setPreferredSize(new Dimension(220, 180));
        card.setLayout(new BorderLayout());
        card.setBorder(new EmptyBorder(25, 25, 25, 25));

        // Room Number (Big and Bold)
        JLabel numLbl = new JLabel(room.getRoomNumber());
        numLbl.setFont(new Font("Segoe UI Bold", Font.BOLD, 30));
        numLbl.setForeground(Color.WHITE);
        card.add(numLbl, BorderLayout.NORTH);

        // Room Type
        JLabel typeLbl = new JLabel(room.getRoomType());
        typeLbl.setFont(new Font("Segoe UI Semibold", Font.PLAIN, 16));
        typeLbl.setForeground(TEXT_SECONDARY);
        card.add(typeLbl, BorderLayout.CENTER);

        // Status Indicator with color coding
        JLabel statusLbl = new JLabel(room.isOccupied() ? "● OCCUPIED" : "● AVAILABLE");
        statusLbl.setFont(new Font("Segoe UI Semibold", Font.BOLD, 12));
        statusLbl.setForeground(room.isOccupied() ? ACCENT_COLOR : SUCCESS_COLOR);
        card.add(statusLbl, BorderLayout.SOUTH);

        return card;
    }

    private void refreshAll() {
        int total = manager.getAllRooms().size();
        int available = manager.getAvailableRooms().size();
        int occupied = total - available;

        if (totalRoomsLbl != null) totalRoomsLbl.setText(String.valueOf(total));
        if (availableRoomsLbl != null) availableRoomsLbl.setText(String.valueOf(available));
        if (occupiedRoomsLbl != null) occupiedRoomsLbl.setText(String.valueOf(occupied));

        refreshRoomGrid();
    }

    private JButton createNavButton(String text, String cardName, boolean active) {
        JButton btn = new JButton(text);
        btn.setMaximumSize(new Dimension(240, 55));
        btn.setFont(new Font("Segoe UI Semibold", Font.BOLD, 13));
        
        // Manual color assignment
        if(active) {
            btn.setForeground(ACCENT_COLOR);
        } else {
            btn.setForeground(TEXT_SECONDARY);
        }
        
        btn.setBackground(SIDEBAR_COLOR);
        btn.setContentAreaFilled(false);
        btn.setBorderPainted(false);
        btn.setFocusPainted(false);
        btn.setHorizontalAlignment(SwingConstants.LEFT);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        
        // Using explicit ActionListener
        btn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                cardLayout.show(mainContainer, cardName);
                updateNavSelection(btn);
            }
        });

        // Explicit MouseAdapter for hover effects
        btn.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) { 
                if(!btn.getForeground().equals(ACCENT_COLOR)) {
                    btn.setForeground(TEXT_PRIMARY); 
                }
            }
            
            @Override
            public void mouseExited(MouseEvent e) { 
                if(!btn.getForeground().equals(ACCENT_COLOR)) {
                    btn.setForeground(TEXT_SECONDARY); 
                }
            }
        });

        navButtons.add(btn);
        return btn;
    }

    private void updateNavSelection(JButton activeBtn) {
        // Reset all buttons first
        for(int i = 0; i < navButtons.size(); i++) {
            JButton btn = navButtons.get(i);
            btn.setForeground(TEXT_SECONDARY);
        }
        // Then highlight the active one
        activeBtn.setForeground(ACCENT_COLOR);
    }

    /*
     * Opens a modal dialog for new bookings.
     * Uses GridBagLayout for the form because it handles the resizing better than GridLayout.
     */
    private void openBookingDialog() {
        JDialog dialog = new JDialog(this, true); // Modal = true blocks other windows
        dialog.setUndecorated(true);
        dialog.setSize(550, 700);
        dialog.setShape(new RoundRectangle2D.Double(0, 0, 550, 700, 35, 35));
        dialog.setLocationRelativeTo(this);
        
        JPanel container = new JPanel(new BorderLayout());
        container.setBackground(SIDEBAR_COLOR);
        container.setBorder(new EmptyBorder(50, 50, 50, 50));

        // -- Header with Close Button --
        JPanel header = new JPanel(new BorderLayout());
        header.setOpaque(false);
        JLabel title = new JLabel("Reservation Portal");
        title.setFont(new Font("Segoe UI Bold", Font.BOLD, 32));
        title.setForeground(Color.WHITE);
        header.add(title, BorderLayout.WEST);
        
        JLabel close = new JLabel("✕");
        close.setForeground(TEXT_SECONDARY);
        close.setFont(new Font("Segoe UI", Font.BOLD, 22));
        close.setCursor(new Cursor(Cursor.HAND_CURSOR));
        // Explicit MouseAdapter for close button
        close.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                dialog.dispose();
            }
        });
        header.add(close, BorderLayout.EAST);
        
        container.add(header, BorderLayout.NORTH);

        // -- The Booking Form --
        JPanel form = new JPanel(new GridBagLayout());
        form.setOpaque(false);
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(12, 0, 12, 0); // Spacing between rows
        gbc.weightx = 1.0;
        gbc.gridx = 0;

        JTextField guestName = createModernField("Guest Full Name");
        JTextField guestContact = createModernField("Mobile Number");
        JTextField guestId = createModernField("CNIC / Passport Number");
        
        // Populate room dropdown only with available rooms
        JComboBox<Room> roomCmb = new JComboBox<>();
        roomCmb.setBackground(CARD_BG);
        roomCmb.setForeground(TEXT_PRIMARY);
        roomCmb.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        roomCmb.setFocusable(false);
        roomCmb.setPreferredSize(new Dimension(0, 55));
        
        List<Room> freeRooms = manager.getAvailableRooms();
        for(int i = 0; i < freeRooms.size(); i++) {
            roomCmb.addItem(freeRooms.get(i));
        }

        JTextField nights = createModernField("Duration of Stay (Nights)");

        // Add fields to form
        int row = 0;
        form.add(createLabel("IDENTIFICATION"), addGbc(gbc, row++));
        form.add(guestName, addGbc(gbc, row++));
        form.add(guestContact, addGbc(gbc, row++));
        form.add(guestId, addGbc(gbc, row++));
        form.add(createLabel("ROOM ALLOCATION"), addGbc(gbc, row++));
        form.add(roomCmb, addGbc(gbc, row++));
        form.add(nights, addGbc(gbc, row++));

        container.add(form, BorderLayout.CENTER);

        // -- Action Buttons --
        RoundedButton confirmBtn = new RoundedButton("BOOK NOW", ACCENT_COLOR);
        confirmBtn.setPreferredSize(new Dimension(0, 60));
        
        // Using explicit ActionListener for button click
        confirmBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    // 1. Validate Inputs first
                    String name = guestName.getText();
                    if(name.isEmpty()) {
                        throw new Exception("Name is empty");
                    }
                    
                    Room selectedRoom = (Room) roomCmb.getSelectedItem();
                    if(selectedRoom == null) {
                        throw new Exception("No room selected");
                    }
                    
                    int stayDuration = 0;
                    try {
                        stayDuration = Integer.parseInt(nights.getText());
                    } catch (NumberFormatException nfe) {
                        throw new Exception("Invalid number of nights");
                    }
                    
                    // 2. Create local variables for clarity
                    String contact = guestContact.getText();
                    String cnic = guestId.getText();
                    
                    Customer customer = new Customer(name, contact, cnic);
                    
                    // 3. Attempt Booking
                    Reservation reservation = manager.bookRoom(customer, selectedRoom, stayDuration);
                    
                    if(reservation != null) {
                        // 4. Update Table
                        Object[] rowData = {
                            customer.getName(), 
                            selectedRoom.getRoomNumber(), 
                            selectedRoom.getRoomType(), 
                            stayDuration + " Nights", 
                            "$" + reservation.getTotalPrice()
                        };
                        tableModel.addRow(rowData);
                        
                        // 5. Send Notification
                        src.logic.SMSService.sendBookingConfirmation(
                            customer.getContactNumber(), 
                            selectedRoom.getRoomNumber(), 
                            reservation.getTotalPrice()
                        );
                        
                        refreshAll(); // Update stats
                        dialog.dispose();
                        showCustomAlert("Success", "Stay confirmed. SMS notification triggered.");
                    }
                } catch(Exception ex) {
                    // Catch validation errors
                    showCustomAlert("Error", "Validation failed. Please check entries.");
                }
            }
        });
        container.add(confirmBtn, BorderLayout.SOUTH);

        dialog.add(container);
        dialog.setVisible(true);
    }

    private GridBagConstraints addGbc(GridBagConstraints gbc, int row) {
        gbc.gridy = row;
        return gbc;
    }

    private JLabel createLabel(String text) {
        JLabel l = new JLabel(text);
        l.setFont(new Font("Segoe UI Black", Font.BOLD, 12));
        l.setForeground(ACCENT_COLOR);
        l.setBorder(new EmptyBorder(10, 0, 5, 0));
        return l;
    }

    private JTextField createModernField(String hint) {
        JTextField tf = new JTextField();
        tf.setBackground(CARD_BG);
        tf.setForeground(TEXT_PRIMARY);
        tf.setCaretColor(ACCENT_COLOR);
        tf.setFont(new Font("Segoe UI", Font.PLAIN, 17));
        tf.setPreferredSize(new Dimension(0, 55));
        tf.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createMatteBorder(0, 0, 3, 0, HOVER_COLOR),
            BorderFactory.createEmptyBorder(12, 20, 12, 20)
        ));
        
        // Placeholder-like tooltip
        tf.setToolTipText(hint);
        if(tf.getText().isEmpty()) {
            // Simulated placeholder logic could be complex in Swing, using Tooltip for simplicity
        }

        tf.addFocusListener(new FocusAdapter() {
            public void focusGained(FocusEvent e) { tf.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(0, 0, 3, 0, ACCENT_COLOR),
                BorderFactory.createEmptyBorder(12, 20, 12, 20)
            )); }
            public void focusLost(FocusEvent e) { tf.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(0, 0, 3, 0, HOVER_COLOR),
                BorderFactory.createEmptyBorder(12, 20, 12, 20)
            )); }
        });
        return tf;
    }

    private void showCustomAlert(String type, String message) {
        JDialog alert = new JDialog(this, true);
        alert.setUndecorated(true);
        alert.setSize(400, 220);
        alert.setShape(new RoundRectangle2D.Double(0, 0, 400, 220, 30, 30));
        alert.setLocationRelativeTo(this);
        
        JPanel p = new JPanel(new BorderLayout());
        p.setBackground(CARD_BG);
        p.setBorder(new EmptyBorder(35, 35, 35, 35));
        
        JLabel t = new JLabel(type.toUpperCase());
        t.setFont(new Font("Segoe UI Black", Font.BOLD, 16));
        t.setForeground(type.equals("Error") ? ACCENT_COLOR : SUCCESS_COLOR);
        p.add(t, BorderLayout.NORTH);
        
        JLabel m = new JLabel("<html><body style='width: 250px'>" + message + "</body></html>");
        m.setFont(new Font("Segoe UI Semibold", Font.PLAIN, 16));
        m.setForeground(TEXT_PRIMARY);
        p.add(m, BorderLayout.CENTER);
        
        RoundedButton b = new RoundedButton("GOT IT", SIDEBAR_COLOR);
        b.setPreferredSize(new Dimension(100, 45));
        b.addActionListener(e -> alert.dispose());
        JPanel bp = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        bp.setOpaque(false);
        bp.add(b);
        p.add(bp, BorderLayout.SOUTH);
        
        alert.add(p);
        alert.setVisible(true);
    }

    // --- Custom Components ---
    class RoundedPanel extends JPanel {
        private int radius;
        private Color bgColor;

        public RoundedPanel(int radius, Color bgColor) {
            this.radius = radius;
            this.bgColor = bgColor;
            setOpaque(false);
        }

        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setColor(bgColor);
            g2.fill(new RoundRectangle2D.Double(0, 0, getWidth(), getHeight(), radius, radius));
            g2.dispose();
            super.paintComponent(g);
        }
    }

    class RoundedButton extends JButton {
        private Color color;
        public RoundedButton(String text, Color color) {
            super(text);
            this.color = color;
            setOpaque(false);
            setContentAreaFilled(false);
            setFocusPainted(false);
            setBorderPainted(false);
            setForeground(Color.WHITE);
            setFont(new Font("Segoe UI Bold", Font.BOLD, 15));
            setCursor(new Cursor(Cursor.HAND_CURSOR));
        }

        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setColor(getModel().isPressed() ? color.darker() : color);
            g2.fill(new RoundRectangle2D.Double(0, 0, getWidth(), getHeight(), 25, 25));
            g2.dispose();
            super.paintComponent(g);
        }
    }

    // --- High-Tech Radar Alert Component ---
    /*
     * Custom Panel for Radar Animation
     * This draws a cool sonar-like scanning effect to show the system is active.
     */
    class AdvancedRadarPanel extends JPanel {
        private float angle = 0;
        private Timer timer;
        private List<Point> blips = new ArrayList<>();
        private List<Float> blipAlphas = new ArrayList<>();
        private float pulseScale = 1.0f;
        private int pulseDir = 1;

        public AdvancedRadarPanel() {
            setOpaque(false);
            // Randomly create some "blips" (simulated targets) to make it look busy
            for(int i=0; i<3; i++) {
                blips.add(new Point((int)(Math.random()*150 - 75), (int)(Math.random()*150 - 75)));
                blipAlphas.add((float)Math.random());
            }

            // Animation loop running at ~30 FPS
            timer = new Timer(30, new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    // Rotate the scanner
                    angle = angle + 0.05f;
                    if (angle > Math.PI * 2) {
                        angle = 0;
                    }

                    // Make the text pulse/breathe
                    pulseScale = pulseScale + (0.01f * pulseDir);
                    if(pulseScale >= 1.2f || pulseScale <= 0.8f) {
                        pulseDir = pulseDir * -1;
                    }

                    // Fade blips in and out randomly
                    for(int i = 0; i < blipAlphas.size(); i++) {
                        float currentAlpha = blipAlphas.get(i);
                        currentAlpha = currentAlpha - 0.01f;
                        
                        if(currentAlpha <= 0) {
                            // Reset blip to a new random position
                            currentAlpha = 1.0f;
                            int randomX = (int)(Math.random() * 160) - 80;
                            int randomY = (int)(Math.random() * 160) - 80;
                            blips.set(i, new Point(randomX, randomY));
                        }
                        
                        blipAlphas.set(i, currentAlpha);
                    }
                    repaint(); // Redraw everything
                }
            });
            timer.start();
        }

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            
            // Draw Darker Background for contrast
            g2.setColor(new Color(0, 0, 0, 80));
            g2.fillRoundRect(10, 10, getWidth()-20, getHeight()-20, 20, 20);

            int cx = getWidth() / 2;
            int cy = getHeight() / 2;
            int r = Math.min(getWidth(), getHeight()) / 2 - 40;

            // Draw Background Grid (Brighter)
            g2.setStroke(new BasicStroke(1.0f));
            g2.setColor(new Color(255, 255, 255, 30));
            for(int i=-r; i<=r; i+=20) {
                g2.drawLine(cx-r, cy+i, cx+r, cy+i);
                g2.drawLine(cx+i, cy-r, cx+i, cy+r);
            }

            // Draw Concentric Circles (Brighter)
            g2.setStroke(new BasicStroke(2.0f));
            for(int i=1; i<=4; i++) {
                int cr = (r * i) / 4;
                g2.drawOval(cx - cr, cy - cr, cr * 2, cr * 2);
            }

            // Draw Blips
            for(int i=0; i<blips.size(); i++) {
                Point p = blips.get(i);
                float a = blipAlphas.get(i);
                g2.setColor(new Color(ACCENT_COLOR.getRed(), ACCENT_COLOR.getGreen(), ACCENT_COLOR.getBlue(), (int)(a * 255)));
                g2.fillOval(cx + p.x - 5, cy + p.y - 5, 10, 10);
            }

            // Draw the Sonar Beam (the rotating gradient thing)
            float endX = (float)(cx + r * Math.cos(angle));
            float endY = (float)(cy + r * Math.sin(angle));
            
            GradientPaint sweepGrad = new GradientPaint(
                cx, cy, 
                new Color(ACCENT_COLOR.getRed(), ACCENT_COLOR.getGreen(), ACCENT_COLOR.getBlue(), 0),
                endX, endY, 
                new Color(ACCENT_COLOR.getRed(), ACCENT_COLOR.getGreen(), ACCENT_COLOR.getBlue(), 220)
            );
            g2.setPaint(sweepGrad);
            g2.setStroke(new BasicStroke(4.0f));
            g2.drawLine(cx, cy, (int)endX, (int)endY);
            
            // Draw the trailing arc
            int startAngle = -(int)Math.toDegrees(angle);
            g2.fillArc(cx-r, cy-r, r*2, r*2, startAngle, -45);

            // Draw "SYSTEM SECURE" Glowing Text
            g2.setFont(new Font("Segoe UI Bold", Font.BOLD, 18));
            String text = "NO URGENT THREATS";
            FontMetrics fm = g2.getFontMetrics();
            int tx = (getWidth() - fm.stringWidth(text)) / 2;
            int ty = cy + r + 35;

            // Stronger Glow effect
            g2.setColor(new Color(SUCCESS_COLOR.getRed(), SUCCESS_COLOR.getGreen(), SUCCESS_COLOR.getBlue(), (int)(100 * pulseScale)));
            g2.drawString(text, tx - 1, ty - 1);
            g2.drawString(text, tx + 1, ty + 1);
            g2.drawString(text, tx - 1, ty + 1);
            g2.drawString(text, tx + 1, ty - 1);
            
            g2.setColor(SUCCESS_COLOR);
            g2.drawString(text, tx, ty);

            // Live status dot
            g2.setColor(SUCCESS_COLOR);
            g2.fillOval(tx - 25, ty - 14, 12, 12);

            g2.dispose();
        }
    }

    /*
     * 3D Cube Animation
     * Calculates 3D points and projects them onto 2D screen.
     */
    class RotatingCubePanel extends JPanel {
        private double angleX = 0, angleY = 0, angleZ = 0;
        private Timer timer;

        public RotatingCubePanel() {
            setOpaque(false);
            timer = new Timer(30, e -> {
                angleX += 0.02;
                angleY += 0.03;
                angleZ += 0.01;
                repaint();
            });
            timer.start();
        }

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

            int width = getWidth();
            int height = getHeight();
            int size = Math.min(width, height) / 4;
            int centerX = width / 2;
            int centerY = height / 2;

            // Define 8 vertices of a cube
            double[][] points = {
                {-1, -1, 1}, {1, -1, 1}, {1, 1, 1}, {-1, 1, 1},
                {-1, -1, -1}, {1, -1, -1}, {1, 1, -1}, {-1, 1, -1}
            };

            // Project and Rotate
            Point[] projected = new Point[8];
            for (int i = 0; i < 8; i++) {
                double x = points[i][0];
                double y = points[i][1];
                double z = points[i][2];

                // 1. Rotate around X-axis
                double tempY = y * Math.cos(angleX) - z * Math.sin(angleX);
                double tempZ = y * Math.sin(angleX) + z * Math.cos(angleX);
                y = tempY; 
                z = tempZ;

                // 2. Rotate around Y-axis
                double tempX = x * Math.cos(angleY) + z * Math.sin(angleY);
                tempZ = -x * Math.sin(angleY) + z * Math.cos(angleY);
                x = tempX; 
                z = tempZ;

                // 3. Rotate around Z-axis
                tempX = x * Math.cos(angleZ) - y * Math.sin(angleZ);
                tempY = x * Math.sin(angleZ) + y * Math.cos(angleZ);
                x = tempX; 
                y = tempY;

                // 4. Project 3D point to 2D screen
                double fov = 200;
                double scale = fov / (z + 4);
                
                int screenX = (int) (x * size * scale / 100 + centerX);
                int screenY = (int) (y * size * scale / 100 + centerY);
                
                projected[i] = new Point(screenX, screenY);
            }

            // Draw edges with glowing effect
            g2.setStroke(new BasicStroke(2.0f));
            g2.setColor(ACCENT_COLOR);
            
            int[][] edges = {
                {0,1}, {1,2}, {2,3}, {3,0}, // Front
                {4,5}, {5,6}, {6,7}, {7,4}, // Back
                {0,4}, {1,5}, {2,6}, {3,7}  // Connectors
            };

            for (int[] edge : edges) {
                // Drawing glow
                g2.setColor(new Color(ACCENT_COLOR.getRed(), ACCENT_COLOR.getGreen(), ACCENT_COLOR.getBlue(), 50));
                g2.setStroke(new BasicStroke(6.0f));
                g2.drawLine(projected[edge[0]].x, projected[edge[0]].y, projected[edge[1]].x, projected[edge[1]].y);
                
                // Main line
                g2.setColor(ACCENT_COLOR);
                g2.setStroke(new BasicStroke(2.0f));
                g2.drawLine(projected[edge[0]].x, projected[edge[0]].y, projected[edge[1]].x, projected[edge[1]].y);
            }

            g2.dispose();
        }
    }

    public static void main(String[] args) {
        // First show Splash
        SplashScreen splash = new SplashScreen(3000);
        splash.showSplash();
        
        // Then show Dashboard
        SwingUtilities.invokeLater(() -> new MainDashboard().setVisible(true));
    }
}
