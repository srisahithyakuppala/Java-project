package LeaveManagementSystem;

import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;

public class HolidayCalendarGUI extends JFrame {

    public HolidayCalendarGUI() {
        setTitle("Public Holidays Calendar");
        setSize(650, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout());

        // ===== HEADER =====
        JPanel headerPanel = new JPanel(new BorderLayout());
        headerPanel.setBackground(new Color(34, 139, 34));
        headerPanel.setBorder(new EmptyBorder(15, 20, 15, 20));

        JLabel titleLabel = new JLabel("📅 Public Holidays Calendar");
        titleLabel.setForeground(Color.WHITE);
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 24));
        titleLabel.setHorizontalAlignment(SwingConstants.CENTER);

        headerPanel.add(titleLabel, BorderLayout.CENTER);
        add(headerPanel, BorderLayout.NORTH);

        // ===== MAIN CONTENT =====
        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new BoxLayout(mainPanel, BoxLayout.Y_AXIS));
        mainPanel.setBackground(new Color(245, 250, 245));
        mainPanel.setBorder(new EmptyBorder(20, 20, 20, 20));

        addHolidayCard(mainPanel, "January 1", "New Year", "Start of the new year celebration");
        addHolidayCard(mainPanel, "January 26", "Republic Day", "National holiday of India");
        addHolidayCard(mainPanel, "March 29", "Holi", "Festival of colors (date may vary)");
        addHolidayCard(mainPanel, "August 15", "Independence Day", "Celebration of India's independence");
        addHolidayCard(mainPanel, "October 2", "Gandhi Jayanti", "Birth anniversary of Mahatma Gandhi");
        addHolidayCard(mainPanel, "October 31", "Diwali", "Festival of lights (date may vary)");
        addHolidayCard(mainPanel, "December 25", "Christmas", "Holiday celebrating Christmas");

        JLabel noteLabel = new JLabel("<html><br><b>Note:</b> These holidays can be changed according to your organization policy.</html>");
        noteLabel.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        noteLabel.setForeground(new Color(60, 60, 60));
        noteLabel.setBorder(new EmptyBorder(10, 10, 10, 10));
        mainPanel.add(noteLabel);

        JScrollPane scrollPane = new JScrollPane(mainPanel);
        scrollPane.setBorder(null);
        add(scrollPane, BorderLayout.CENTER);

        // ===== FOOTER =====
        JPanel footerPanel = new JPanel();
        footerPanel.setBackground(Color.WHITE);
        footerPanel.setBorder(new EmptyBorder(10, 10, 10, 10));

        JButton closeBtn = new JButton("Close");
        closeBtn.setBackground(new Color(220, 53, 69));
        closeBtn.setForeground(Color.WHITE);
        closeBtn.setFocusPainted(false);
        closeBtn.setFont(new Font("Segoe UI", Font.BOLD, 14));
        closeBtn.setPreferredSize(new Dimension(120, 35));
        closeBtn.addActionListener(e -> dispose());

        footerPanel.add(closeBtn);
        add(footerPanel, BorderLayout.SOUTH);

        setVisible(true);
    }

    private void addHolidayCard(JPanel parent, String date, String holidayName, String description) {
        JPanel card = new JPanel(new BorderLayout());
        card.setBackground(Color.WHITE);
        card.setBorder(new CompoundBorder(
                new LineBorder(new Color(200, 220, 200), 1, true),
                new EmptyBorder(15, 15, 15, 15)
        ));
        card.setMaximumSize(new Dimension(Integer.MAX_VALUE, 90));

        JLabel dateLabel = new JLabel(date);
        dateLabel.setFont(new Font("Segoe UI", Font.BOLD, 18));
        dateLabel.setForeground(new Color(34, 139, 34));

        JLabel nameLabel = new JLabel(holidayName);
        nameLabel.setFont(new Font("Segoe UI", Font.BOLD, 17));
        nameLabel.setForeground(new Color(20, 20, 20));

        JLabel descLabel = new JLabel(description);
        descLabel.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        descLabel.setForeground(new Color(90, 90, 90));

        JPanel textPanel = new JPanel();
        textPanel.setLayout(new BoxLayout(textPanel, BoxLayout.Y_AXIS));
        textPanel.setBackground(Color.WHITE);

        textPanel.add(dateLabel);
        textPanel.add(Box.createVerticalStrut(4));
        textPanel.add(nameLabel);
        textPanel.add(Box.createVerticalStrut(2));
        textPanel.add(descLabel);

        card.add(textPanel, BorderLayout.CENTER);

        parent.add(card);
        parent.add(Box.createVerticalStrut(12));
    }
}