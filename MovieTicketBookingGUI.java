import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;
import java.util.*;

public class MovieTicketBookingGUI extends JFrame {

    Color bg = new Color(13, 15, 23);
    Color card = new Color(27, 30, 43);
    Color red = new Color(229, 45, 65);
    Color gold = new Color(255, 190, 65);
    Color white = Color.WHITE;

    ArrayList<String> movies = new ArrayList<>();

    LinkedHashMap<String, Booking> bookings =
            new LinkedHashMap<>();

    CardLayout layout = new CardLayout();
    JPanel screens = new JPanel(layout);

    JComboBox<String> timeBox;
    JTextField nameField, phoneField;
    JButton[] seatButtons = new JButton[20];

    String selectedMovie = "";
    int selectedSeat = 0;
    int nextId = 1;
    int price = 150;

    String[] times = {
        "10:00 AM", "2:00 PM", "6:00 PM", "9:00 PM"
    };

    class Booking {
        String id, movie, time, name, phone;
        int seat;

        Booking(String id, String movie, String time,
                String name, String phone, int seat) {
            this.id = id;
            this.movie = movie;
            this.time = time;
            this.name = name;
            this.phone = phone;
            this.seat = seat;
        }
    }

    MovieTicketBookingGUI() {

        movies.add("Pushpa 2");
        movies.add("Devara");
        movies.add("Kalki 2898 AD");

        setTitle("CINEMAX | Movie Booking");
        setSize(1100, 760);
        setMinimumSize(new Dimension(850, 650));
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        screens.add(homePage(), "HOME");
        screens.add(bookingPage(), "BOOK");
        screens.add(historyPage(), "HISTORY");

        add(screens);

        layout.show(screens, "HOME");
        setVisible(true);
    }

    // HEADER

    JPanel header() {

        JPanel bar = new JPanel(new BorderLayout());
        bar.setBackground(bg);
        bar.setBorder(new EmptyBorder(18, 35, 18, 35));

        JLabel logo = new JLabel("CINE");
        logo.setForeground(red);
        logo.setFont(new Font("Arial", Font.BOLD, 29));

        JLabel logo2 = new JLabel("MAX");
        logo2.setForeground(gold);
        logo2.setFont(new Font("Arial", Font.BOLD, 29));

        JPanel logoPanel = new JPanel(new FlowLayout(0, 0, 0));
        logoPanel.setBackground(bg);
        logoPanel.add(logo);
        logoPanel.add(logo2);

        JPanel nav = new JPanel(new FlowLayout(FlowLayout.RIGHT, 20, 5));
        nav.setBackground(bg);

        JButton home = navButton("HOME");
        JButton history = navButton("MY BOOKINGS");

        home.addActionListener(e ->
                layout.show(screens, "HOME"));

        history.addActionListener(e ->
                showHistory());

        nav.add(home);
        nav.add(history);

        bar.add(logoPanel, BorderLayout.WEST);
        bar.add(nav, BorderLayout.EAST);

        return bar;
    }

    JButton navButton(String text) {
        JButton b = new JButton(text);
        b.setForeground(white);
        b.setBackground(card);
        b.setFocusPainted(false);
        b.setBorder(new EmptyBorder(12, 18, 12, 18));
        return b;
    }

    // HOME PAGE

    JPanel homePage() {

        JPanel page = new JPanel(new BorderLayout());
        page.setBackground(bg);

        page.add(header(), BorderLayout.NORTH);

        JPanel content = new JPanel();
        content.setBackground(bg);
        content.setLayout(new BoxLayout(content, BoxLayout.Y_AXIS));
        content.setBorder(new EmptyBorder(30, 45, 35, 45));

        JLabel welcome = new JLabel(
                "YOUR NEXT MOVIE EXPERIENCE STARTS HERE");

        welcome.setForeground(gold);
        welcome.setFont(new Font("Arial", Font.BOLD, 13));

        JLabel title = new JLabel("Book Your Movie Tickets");
        title.setForeground(white);
        title.setFont(new Font("Arial", Font.BOLD, 36));

        JLabel subtitle = new JLabel(
                "Discover movies. Choose your seats. Enjoy the show.");

        subtitle.setForeground(Color.LIGHT_GRAY);
        subtitle.setFont(new Font("Arial", Font.PLAIN, 16));

        content.add(welcome);
        content.add(Box.createVerticalStrut(12));
        content.add(title);
        content.add(Box.createVerticalStrut(8));
        content.add(subtitle);
        content.add(Box.createVerticalStrut(35));

        JLabel section = new JLabel("NOW SHOWING");
        section.setForeground(white);
        section.setFont(new Font("Arial", Font.BOLD, 23));

        content.add(section);
        content.add(Box.createVerticalStrut(20));

        JPanel cards = new JPanel(new GridLayout(1, 3, 22, 0));
        cards.setBackground(bg);

        String[] genres = {
            "ACTION  |  DRAMA",
            "ACTION  |  THRILLER",
            "SCI-FI  |  ACTION"
        };

        String[] descriptions = {
            "A powerful action-packed journey.",
            "An exciting story of courage.",
            "A spectacular futuristic adventure."
        };

        Color[] posterColors = {
            new Color(115, 27, 36),
            new Color(20, 70, 100),
            new Color(66, 43, 115)
        };

        for (int i = 0; i < movies.size(); i++) {

            final String movie = movies.get(i);

            JPanel movieCard = new JPanel(new BorderLayout());
            movieCard.setBackground(card);
            movieCard.setBorder(new LineBorder(
                    new Color(55, 59, 76), 1));

            JPanel poster = new JPanel(new GridBagLayout());
            poster.setPreferredSize(new Dimension(220, 260));
            poster.setBackground(posterColors[i]);

            JLabel posterText = new JLabel(
                    "<html><center>" + movie +
                    "<br><br><font size='3'>CINEMAX</font></center></html>");

            posterText.setForeground(white);
            posterText.setFont(new Font("Arial", Font.BOLD, 27));
            poster.add(posterText);

            JPanel info = new JPanel();
            info.setBackground(card);
            info.setLayout(new BoxLayout(info, BoxLayout.Y_AXIS));
            info.setBorder(new EmptyBorder(16, 15, 16, 15));

            JLabel name = new JLabel(movie);
            name.setForeground(white);
            name.setFont(new Font("Arial", Font.BOLD, 20));

            JLabel genre = new JLabel(genres[i]);
            genre.setForeground(gold);
            genre.setFont(new Font("Arial", Font.BOLD, 11));

            JLabel desc = new JLabel(
                    "<html>" + descriptions[i] + "</html>");
            desc.setForeground(Color.LIGHT_GRAY);
            desc.setFont(new Font("Arial", Font.PLAIN, 12));

            JButton book = new JButton("BOOK TICKETS");
            book.setBackground(red);
            book.setForeground(white);
            book.setFocusPainted(false);
            book.setFont(new Font("Arial", Font.BOLD, 13));
            book.setAlignmentX(Component.LEFT_ALIGNMENT);

            book.addActionListener(e -> openBooking(movie));

            info.add(name);
            info.add(Box.createVerticalStrut(8));
            info.add(genre);
            info.add(Box.createVerticalStrut(12));
            info.add(desc);
            info.add(Box.createVerticalStrut(18));
            info.add(book);

            movieCard.add(poster, BorderLayout.CENTER);
            movieCard.add(info, BorderLayout.SOUTH);

            cards.add(movieCard);
        }

        content.add(cards);
        page.add(new JScrollPane(content), BorderLayout.CENTER);

        return page;
    }

    // BOOKING PAGE

    JPanel bookingPage() {

        JPanel page = new JPanel(new BorderLayout());
        page.setBackground(bg);

        page.add(header(), BorderLayout.NORTH);

        JPanel main = new JPanel();
        main.setBackground(bg);
        main.setLayout(new BoxLayout(main, BoxLayout.Y_AXIS));
        main.setBorder(new EmptyBorder(20, 45, 20, 45));

        JLabel heading = new JLabel("Complete Your Booking");
        heading.setForeground(white);
        heading.setFont(new Font("Arial", Font.BOLD, 29));

        JLabel movieLabel = new JLabel("Selected Movie: ");
        movieLabel.setForeground(gold);
        movieLabel.setFont(new Font("Arial", Font.BOLD, 17));
        movieLabel.setName("selectedMovie");

        JPanel form = new JPanel(new GridLayout(1, 2, 15, 10));
        form.setBackground(bg);

        JPanel customer = new JPanel(new GridLayout(2, 2, 10, 10));
        customer.setBackground(card);
        customer.setBorder(new EmptyBorder(15, 20, 15, 20));

        nameField = new JTextField();
        phoneField = new JTextField();

        customer.add(createField("CUSTOMER NAME"));
        customer.add(nameField);
        customer.add(createField("PHONE NUMBER"));
        customer.add(phoneField);

        JPanel show = new JPanel(new GridLayout(2, 1, 5, 5));
        show.setBackground(card);
        show.setBorder(new EmptyBorder(15, 20, 15, 20));

        timeBox = new JComboBox<>(times);

        show.add(createField("SELECT SHOW TIME"));
        show.add(timeBox);

        form.add(customer);
        form.add(show);

        JLabel seatHeading = new JLabel("SELECT YOUR SEATS");
        seatHeading.setForeground(white);
        seatHeading.setFont(new Font("Arial", Font.BOLD, 21));

        JPanel screenBar = new JPanel();
        screenBar.setBackground(new Color(65, 73, 93));
        screenBar.setBorder(new EmptyBorder(10, 10, 10, 10));

        JLabel screenText = new JLabel("SCREEN THIS WAY");
        screenText.setForeground(white);
        screenText.setFont(new Font("Arial", Font.BOLD, 14));
        screenBar.add(screenText);

        JPanel grid = new JPanel(new GridLayout(4, 5, 12, 12));
        grid.setBackground(bg);
        grid.setBorder(new EmptyBorder(15, 40, 15, 40));

        for (int i = 0; i < 20; i++) {

            final int seat = i + 1;

            JButton button = new JButton("S" + seat);
            button.setFont(new Font("Arial", Font.BOLD, 13));
            button.setFocusPainted(false);

            seatButtons[i] = button;

            button.addActionListener(e -> {
                if (isBooked(seat)) {
                    JOptionPane.showMessageDialog(
                            this, "This seat is already booked!");
                } else {
                    selectedSeat = seat;
                    refreshSeats();
                }
            });

            grid.add(button);
        }

        JPanel seatArea = new JPanel(new BorderLayout());
        seatArea.setBackground(bg);
        seatArea.add(screenBar, BorderLayout.NORTH);
        seatArea.add(grid, BorderLayout.CENTER);

        JPanel legend = new JPanel(new FlowLayout());
        legend.setBackground(bg);
        legend.add(legendLabel("Available", Color.GREEN));
        legend.add(legendLabel("Selected", gold));
        legend.add(legendLabel("Booked", red));

        JButton confirm = new JButton("CONFIRM BOOKING");
        confirm.setBackground(red);
        confirm.setForeground(white);
        confirm.setFont(new Font("Arial", Font.BOLD, 14));

        JButton back = new JButton("BACK TO HOME");
        back.addActionListener(e ->
                layout.show(screens, "HOME"));

        confirm.addActionListener(e -> confirmBooking());

        JPanel actions = new JPanel();
        actions.setBackground(bg);
        actions.add(back);
        actions.add(confirm);

        main.add(heading);
        main.add(Box.createVerticalStrut(12));
        main.add(movieLabel);
        main.add(Box.createVerticalStrut(15));
        main.add(form);
        main.add(Box.createVerticalStrut(22));
        main.add(seatHeading);
        main.add(Box.createVerticalStrut(10));
        main.add(seatArea);
        main.add(legend);
        main.add(actions);

        page.add(new JScrollPane(main), BorderLayout.CENTER);

        timeBox.addActionListener(e -> {
            selectedSeat = 0;
            refreshSeats();
        });

        return page;
    }

    JLabel createField(String text) {
        JLabel label = new JLabel(text);
        label.setForeground(gold);
        label.setFont(new Font("Arial", Font.BOLD, 12));
        return label;
    }

    JLabel legendLabel(String text, Color color) {
        JLabel label = new JLabel("  " + text + "  ");
        label.setForeground(color);
        return label;
    }

    // OPEN MOVIE

    void openBooking(String movie) {

        selectedMovie = movie;
        selectedSeat = 0;

        JPanel page = (JPanel) screens.getComponent(1);
        updateMovieLabel(page);

        nameField.setText("");
        phoneField.setText("");

        refreshSeats();
        layout.show(screens, "BOOK");
    }

    void updateMovieLabel(Container parent) {

        for (Component c : parent.getComponents()) {

            if (c instanceof JLabel &&
                    "selectedMovie".equals(c.getName())) {
                ((JLabel) c).setText(
                        "Selected Movie: " + selectedMovie);
            }

            if (c instanceof Container) {
                updateMovieLabel((Container) c);
            }
        }
    }

    // CHECK BOOKING

    boolean isBooked(int seat) {

        String time = timeBox.getSelectedItem().toString();

        for (Booking b : bookings.values()) {

            if (b.movie.equals(selectedMovie)
                    && b.time.equals(time)
                    && b.seat == seat) {
                return true;
            }
        }

        return false;
    }

    // SEAT COLOURS

    void refreshSeats() {

        for (int i = 0; i < 20; i++) {

            int seat = i + 1;

            if (isBooked(seat)) {
                seatButtons[i].setBackground(red);
                seatButtons[i].setForeground(white);

            } else if (selectedSeat == seat) {
                seatButtons[i].setBackground(gold);
                seatButtons[i].setForeground(Color.BLACK);

            } else {
                seatButtons[i].setBackground(
                        new Color(55, 160, 105));
                seatButtons[i].setForeground(white);
            }
        }
    }

    // CONFIRM BOOKING

    void confirmBooking() {

        String name = nameField.getText().trim();
        String phone = phoneField.getText().trim();
        String time = timeBox.getSelectedItem().toString();

        if (name.isEmpty() || phone.isEmpty()) {
            JOptionPane.showMessageDialog(
                    this, "Please enter customer details!");
            return;
        }

        if (!phone.matches("[0-9]{10}")) {
            JOptionPane.showMessageDialog(
                    this, "Enter a valid 10-digit phone number!");
            return;
        }

        if (selectedSeat == 0) {
            JOptionPane.showMessageDialog(
                    this, "Please select a seat!");
            return;
        }

        if (isBooked(selectedSeat)) {
            JOptionPane.showMessageDialog(
                    this, "Seat already booked!");
            refreshSeats();
            return;
        }

        String id = "CIN" + nextId++;

        Booking b = new Booking(
                id, selectedMovie, time,
                name, phone, selectedSeat);

        bookings.put(id, b);

        JOptionPane.showMessageDialog(
                this,
                "       BOOKING CONFIRMED!\n\n"
                + "Booking ID : " + id
                + "\nCustomer : " + name
                + "\nMovie : " + selectedMovie
                + "\nShow : " + time
                + "\nSeat : " + selectedSeat
                + "\nTotal Amount : Rs." + price,
                "CINEMAX TICKET",
                JOptionPane.INFORMATION_MESSAGE);

        selectedSeat = 0;
        nameField.setText("");
        phoneField.setText("");

        refreshSeats();
    }

    // HISTORY PAGE

    JPanel historyPage() {

        JPanel page = new JPanel(new BorderLayout());
        page.setBackground(bg);
        page.add(header(), BorderLayout.NORTH);

        JLabel title = new JLabel(
                "MY BOOKING HISTORY", JLabel.CENTER);

        title.setForeground(white);
        title.setFont(new Font("Arial", Font.BOLD, 27));

        JTextArea area = new JTextArea();
        area.setEditable(false);
        area.setBackground(card);
        area.setForeground(white);
        area.setFont(new Font("Monospaced", Font.PLAIN, 15));
        area.setBorder(new EmptyBorder(20, 20, 20, 20));
        area.setName("history");

        JButton back = new JButton("BACK TO HOME");
        back.addActionListener(e ->
                layout.show(screens, "HOME"));

        JPanel center = new JPanel(new BorderLayout(10, 10));
        center.setBackground(bg);
        center.setBorder(new EmptyBorder(25, 40, 25, 40));
        center.add(title, BorderLayout.NORTH);
        center.add(new JScrollPane(area), BorderLayout.CENTER);
        center.add(back, BorderLayout.SOUTH);

        page.add(center, BorderLayout.CENTER);

        return page;
    }

    void showHistory() {

        JPanel page = (JPanel) screens.getComponent(2);
        JTextArea area = findHistoryArea(page);

        StringBuilder result = new StringBuilder();

        if (bookings.isEmpty()) {
            result.append("No bookings available.");
        }

        for (Booking b : bookings.values()) {

            result.append("\nBOOKING ID: ").append(b.id);
            result.append("\nCUSTOMER: ").append(b.name);
            result.append("\nMOVIE: ").append(b.movie);
            result.append("\nTIME: ").append(b.time);
            result.append("\nSEAT: ").append(b.seat);
            result.append("\nPRICE: Rs.").append(price);
            result.append("\n--------------------------------\n");
        }

        area.setText(result.toString());
        layout.show(screens, "HISTORY");
    }

    JTextArea findHistoryArea(Container parent) {

        for (Component c : parent.getComponents()) {

            if (c instanceof JTextArea &&
                    "history".equals(c.getName())) {
                return (JTextArea) c;
            }

            if (c instanceof Container) {
                JTextArea found =
                        findHistoryArea((Container) c);

                if (found != null) return found;
            }
        }

        return null;
    }

    // CANCEL BOOKING

    void cancelBooking() {

        String id = JOptionPane.showInputDialog(
                this, "Enter Booking ID:");

        if (id == null || id.trim().isEmpty()) {
            return;
        }

        if (bookings.containsKey(id.trim())) {

            bookings.remove(id.trim());
            selectedSeat = 0;
            refreshSeats();

            JOptionPane.showMessageDialog(
                    this, "Ticket Cancelled Successfully!");

        } else {

            JOptionPane.showMessageDialog(
                    this, "Booking ID not found!");
        }
    }

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() ->
                new MovieTicketBookingGUI());
    }
}