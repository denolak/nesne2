import javax.swing.*;
import java.awt.*;

public class ParkingApp extends JFrame {

    private ParkingService parkingService;

    private JTextArea txtOutput;

    public ParkingApp() {
        this.parkingService = new ParkingService(10); // kapasite: 10

        setTitle("Parking Management System");
        setSize(600, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        initComponents();
        setLocationRelativeTo(null);
    }

    private void initComponents() {
        JPanel panel = new JPanel(new BorderLayout());

        JPanel topPanel = new JPanel();
        JButton btnEnter = new JButton("Araç Girişi");
        JButton btnExit = new JButton("Araç Çıkışı");
        JButton btnStatus = new JButton("Aktif Araçlar");

        topPanel.add(btnEnter);
        topPanel.add(btnExit);
        topPanel.add(btnStatus);

        txtOutput = new JTextArea();
        txtOutput.setEditable(false);
        JScrollPane scrollPane = new JScrollPane(txtOutput);

        panel.add(topPanel, BorderLayout.NORTH);
        panel.add(scrollPane, BorderLayout.CENTER);

        add(panel);

        // Lambda ile actionListener
        btnEnter.addActionListener(e -> handleEnter());
        btnExit.addActionListener(e -> handleExit());
        btnStatus.addActionListener(e -> handleStatus());
    }

    private void handleEnter() {
        String plate = JOptionPane.showInputDialog(this, "Plaka:");
        if (plate == null || plate.isBlank()) return;

        String[] options = {"Car", "Motorcycle"};
        int choice = JOptionPane.showOptionDialog(
                this,
                "Araç tipi:",
                "Araç Tipi Seç",
                JOptionPane.DEFAULT_OPTION,
                JOptionPane.QUESTION_MESSAGE,
                null,
                options,
                options[0]
        );
        if (choice < 0) return;

        VehicleType type = (choice == 0) ? VehicleType.CAR : VehicleType.MOTORCYCLE;

        try {
            var ticket = parkingService.enterParking(plate, type);
            txtOutput.append("Giriş yapıldı: " + ticket + "\n");
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Hata", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void handleExit() {
        String plate = JOptionPane.showInputDialog(this, "Çıkış yapacak plaka:");
        if (plate == null || plate.isBlank()) return;

        try {
            var ticket = parkingService.exitParking(plate);
            txtOutput.append("Çıkış yapıldı: " + ticket + "\n");
            JOptionPane.showMessageDialog(this,
                    "Toplam ücret: " + ticket.getTotalFee(),
                    "Ücret Bilgisi",
                    JOptionPane.INFORMATION_MESSAGE);
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Hata", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void handleStatus() {
        var active = parkingService.getActiveTickets();
        txtOutput.append("----- Aktif Araçlar -----\n");
        if (active.isEmpty()) {
            txtOutput.append("Aktif araç yok.\n");
        } else {
            active.forEach(t -> txtOutput.append(t.toString() + "\n"));
        }
    }
}