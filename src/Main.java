
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.SQLException;
import java.util.List;

public class Main extends JFrame {

    private final PlayerDAO dao = new PlayerDAO();

    private final JTextField firstNameField = new JTextField();
    private final JTextField lastNameField = new JTextField();
    private final JTextField teamField = new JTextField();
    private final JTextField nationalityField = new JTextField();
    private final JTextField ageField = new JTextField();
    private final JTextField shirtNumberField = new JTextField();
    private final JTextField searchField = new JTextField();

    private final JComboBox<String> positionBox =
            new JComboBox<>(new String[]{
                    "Goalkeeper",
                    "Defender",
                    "Midfielder",
                    "Forward"
            });

    private final JLabel statusLabel = new JLabel("Готовност");
    private int selectedId = -1;

    private final DefaultTableModel model =
            new DefaultTableModel(
                    new String[]{
                            "ID", "Име", "Фамилия", "Отбор",
                            "Позиция", "Националност",
                            "Възраст", "Номер"
                    }, 0) {

                @Override
                public boolean isCellEditable(int row, int column) {
                    return false;
                }
            };

    private final JTable table = new JTable(model);

    public Main() {

        setTitle("Football Players Manager");
        setSize(1200, 700);
        setMinimumSize(new Dimension(950, 600));
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        createMenuBar();
        createInterface();
        loadPlayers();
    }

    // Създаване на главното меню
    private void createMenuBar() {
        JMenuBar menuBar = new JMenuBar();
        JMenu fileMenu = new JMenu("Файл");
        JMenu playersMenu = new JMenu("Футболисти");
        JMenu helpMenu = new JMenu("Помощ");

        JMenuItem refreshItem = new JMenuItem("Обнови");
        refreshItem.addActionListener(e -> {
            searchField.setText("");
            clearFields();
            loadPlayers();
        });
        JMenuItem exitItem = new JMenuItem("Изход");
        exitItem.addActionListener(e -> dispatchEvent(
                new java.awt.event.WindowEvent(this,
                        java.awt.event.WindowEvent.WINDOW_CLOSING)));
        fileMenu.add(refreshItem);
        fileMenu.addSeparator();
        fileMenu.add(exitItem);

        JMenuItem addItem = new JMenuItem("Добави");
        addItem.addActionListener(e -> addPlayer());
        JMenuItem updateItem = new JMenuItem("Редактирай");
        updateItem.addActionListener(e -> updatePlayer());
        JMenuItem deleteItem = new JMenuItem("Изтрий");
        deleteItem.addActionListener(e -> deletePlayer());
        JMenuItem searchItem = new JMenuItem("Търси");
        searchItem.addActionListener(e -> searchPlayers());
        JMenuItem clearItem = new JMenuItem("Изчисти");
        clearItem.addActionListener(e -> clearFields());
        playersMenu.add(addItem);
        playersMenu.add(updateItem);
        playersMenu.add(deleteItem);
        playersMenu.addSeparator();
        playersMenu.add(searchItem);
        playersMenu.add(clearItem);

        JMenuItem aboutItem = new JMenuItem("За програмата");
        aboutItem.addActionListener(e -> JOptionPane.showMessageDialog(
                this,
                "Тема: Система за управление на футболисти\n"
+ "Football Players Manager\n\n"
+ "Изготвил: Благовест Николаев Иванов\n"
+ "Факултетен номер: 24180040\n\n"
+ "Java Swing | JDBC | Microsoft SQL Server",
                "За програмата", JOptionPane.INFORMATION_MESSAGE));
        helpMenu.add(aboutItem);

        menuBar.add(fileMenu);
        menuBar.add(playersMenu);
        menuBar.add(helpMenu);
        setJMenuBar(menuBar);
    }

    // Създаване на графичния интерфейс
    private void createInterface() {

        JPanel root = new JPanel(new BorderLayout(10, 10));
        root.setBorder(BorderFactory.createEmptyBorder(
                15, 15, 15, 15));

        setContentPane(root);

        // Заглавие
        JLabel title = new JLabel(
                "Система за управление на футболисти",
                SwingConstants.CENTER);

        title.setFont(new Font("SansSerif", Font.BOLD, 25));
        title.setForeground(new Color(25, 100, 65));

        // Панел за въвеждане на данни
        JPanel form = new JPanel(new GridLayout(4, 4, 10, 10));

        form.setBorder(BorderFactory.createTitledBorder(
                "Данни за футболиста"));

        form.add(new JLabel("Име:"));
        form.add(firstNameField);

        form.add(new JLabel("Фамилия:"));
        form.add(lastNameField);

        form.add(new JLabel("Отбор:"));
        form.add(teamField);

        form.add(new JLabel("Позиция:"));
        form.add(positionBox);

        form.add(new JLabel("Националност:"));
        form.add(nationalityField);

        form.add(new JLabel("Възраст:"));
        form.add(ageField);

        form.add(new JLabel("Номер на фланелка:"));
        form.add(shirtNumberField);

        // Бутони
        JButton addButton = new JButton("Добави");
        JButton updateButton = new JButton("Редактирай");
        JButton deleteButton = new JButton("Изтрий");
        JButton clearButton = new JButton("Изчисти");
        JButton refreshButton = new JButton("Обнови");

        JPanel buttons = new JPanel(new FlowLayout());

        buttons.add(addButton);
        buttons.add(updateButton);
        buttons.add(deleteButton);
        buttons.add(clearButton);
        buttons.add(refreshButton);

        // Панел за търсене
        JPanel searchPanel = new JPanel(new BorderLayout(10, 5));

        JButton searchButton = new JButton("Търси");

        searchPanel.add(new JLabel("Търсене:"),
                BorderLayout.WEST);

        searchPanel.add(searchField, BorderLayout.CENTER);
        searchPanel.add(searchButton, BorderLayout.EAST);

        // Горна част на прозореца
        JPanel topPanel = new JPanel(new BorderLayout(10, 10));

        topPanel.add(title, BorderLayout.NORTH);
        topPanel.add(form, BorderLayout.CENTER);
        topPanel.add(buttons, BorderLayout.SOUTH);

        // Настройки на таблицата
        table.setRowHeight(28);
        table.setFont(new Font("SansSerif", Font.PLAIN, 13));

        table.getTableHeader().setFont(
                new Font("SansSerif", Font.BOLD, 13));

        table.setSelectionMode(
                ListSelectionModel.SINGLE_SELECTION);

        table.setAutoCreateRowSorter(true);
        table.setFillsViewportHeight(true);

        JScrollPane scrollPane = new JScrollPane(table);

        JPanel centerPanel = new JPanel(new BorderLayout(10, 10));

        centerPanel.add(searchPanel, BorderLayout.NORTH);
        centerPanel.add(scrollPane, BorderLayout.CENTER);

        // Долна част на прозореца
        JPanel bottomPanel = new JPanel(new BorderLayout());

        statusLabel.setForeground(new Color(25, 100, 65));

        bottomPanel.add(statusLabel, BorderLayout.WEST);

        bottomPanel.add(
                new JLabel("Java Swing | Microsoft SQL Server"),
                BorderLayout.EAST);

        root.add(topPanel, BorderLayout.NORTH);
        root.add(centerPanel, BorderLayout.CENTER);
        root.add(bottomPanel, BorderLayout.SOUTH);

        // Действия на бутоните
        addButton.addActionListener(e -> addPlayer());
        updateButton.addActionListener(e -> updatePlayer());
        deleteButton.addActionListener(e -> deletePlayer());
        clearButton.addActionListener(e -> clearFields());

        refreshButton.addActionListener(e -> {
            searchField.setText("");
            clearFields();
            loadPlayers();
        });

        searchButton.addActionListener(e -> searchPlayers());
        searchField.addActionListener(e -> searchPlayers());

        // Избиране на футболист от таблицата
        table.getSelectionModel().addListSelectionListener(e -> {

            if (!e.getValueIsAdjusting()) {
                selectPlayer();
            }
        });
    }

    // Зареждане на всички футболисти
    private void loadPlayers() {

        try {
            displayPlayers(dao.getAllPlayers());

        } catch (SQLException e) {
            showError(e.getMessage());
        }
    }

    // Извеждане на футболистите в таблицата
    private void displayPlayers(List<Player> players) {

        clearFields();
        model.setRowCount(0);

        for (Player player : players) {

            model.addRow(new Object[]{
                    player.getId(),
                    player.getFirstName(),
                    player.getLastName(),
                    player.getTeam(),
                    player.getPosition(),
                    player.getNationality(),
                    player.getAge(),
                    player.getShirtNumber()
            });
        }

        statusLabel.setText(
                "Свързан с базата данни | Брой футболисти: "
                        + players.size());
    }

    // Проверка и извличане на въведените данни
    private Player readForm(int id) {

        String firstName = firstNameField.getText().trim();
        String lastName = lastNameField.getText().trim();
        String team = teamField.getText().trim();

        String position =
                (String) positionBox.getSelectedItem();

        String nationality =
                nationalityField.getText().trim();

        if (firstName.isEmpty() || lastName.isEmpty()
                || team.isEmpty() || nationality.isEmpty()
                || ageField.getText().trim().isEmpty()
                || shirtNumberField.getText().trim().isEmpty()) {

            throw new IllegalArgumentException(
                    "Моля, попълнете всички полета!");
        }

        int age;
        int shirtNumber;

        try {
            age = Integer.parseInt(ageField.getText().trim());

            shirtNumber = Integer.parseInt(
                    shirtNumberField.getText().trim());

        } catch (NumberFormatException e) {

            throw new IllegalArgumentException(
                    "Възрастта и номерът трябва да бъдат цели числа!");
        }

        if (age < 1 || age > 100) {

            throw new IllegalArgumentException(
                    "Въведете валидна възраст!");
        }

        if (shirtNumber < 1 || shirtNumber > 99) {

            throw new IllegalArgumentException(
                    "Номерът трябва да бъде между 1 и 99!");
        }

        return new Player(
                id, firstName, lastName, team,
                position, nationality, age, shirtNumber);
    }

    // Добавяне на футболист
    private void addPlayer() {

        try {

            Player player = readForm(0);

            if (dao.addPlayer(player)) {

                searchField.setText("");
                clearFields();
                loadPlayers();

                JOptionPane.showMessageDialog(this,
                        "Футболистът е добавен успешно!");

            } else {
                showError("Записът не беше добавен.");
            }

        } catch (SQLException | IllegalArgumentException e) {
            showError(e.getMessage());
        }
    }

    // Редактиране на футболист
    private void updatePlayer() {

        if (selectedId == -1) {

            showError("Изберете футболист от таблицата!");
            return;
        }

        try {

            Player player = readForm(selectedId);

            if (dao.updatePlayer(player)) {

                searchField.setText("");
                clearFields();
                loadPlayers();

                JOptionPane.showMessageDialog(this,
                        "Футболистът е редактиран успешно!");

            } else {
                showError("Записът не беше намерен.");
            }

        } catch (SQLException | IllegalArgumentException e) {
            showError(e.getMessage());
        }
    }

    // Изтриване на футболист
    private void deletePlayer() {

        if (selectedId == -1) {

            showError("Изберете футболист от таблицата!");
            return;
        }

        int answer = JOptionPane.showConfirmDialog(
                this,
                "Сигурни ли сте, че искате да изтриете футболиста?",
                "Потвърждение",
                JOptionPane.YES_NO_OPTION);

        if (answer != JOptionPane.YES_OPTION) {
            return;
        }

        try {

            if (dao.deletePlayer(selectedId)) {

                searchField.setText("");
                clearFields();
                loadPlayers();

                JOptionPane.showMessageDialog(this,
                        "Футболистът е изтрит успешно!");

            } else {
                showError("Записът не беше намерен.");
            }

        } catch (SQLException e) {
            showError(e.getMessage());
        }
    }

    // Търсене на футболисти
    private void searchPlayers() {

        try {

            String keyword = searchField.getText().trim();

            if (keyword.isEmpty()) {
                loadPlayers();
            } else {
                displayPlayers(dao.searchPlayers(keyword));
            }

        } catch (SQLException e) {
            showError(e.getMessage());
        }
    }

    // Зареждане на избрания футболист в полетата
    private void selectPlayer() {

        int row = table.getSelectedRow();

        if (row == -1) {
            selectedId = -1;
            return;
        }

        row = table.convertRowIndexToModel(row);

        selectedId = (Integer) model.getValueAt(row, 0);

        firstNameField.setText(
                model.getValueAt(row, 1).toString());

        lastNameField.setText(
                model.getValueAt(row, 2).toString());

        teamField.setText(
                model.getValueAt(row, 3).toString());

        positionBox.setSelectedItem(
                model.getValueAt(row, 4));

        nationalityField.setText(
                model.getValueAt(row, 5).toString());

        ageField.setText(
                model.getValueAt(row, 6).toString());

        shirtNumberField.setText(
                model.getValueAt(row, 7).toString());
    }

    // Изчистване на полетата
    private void clearFields() {

        selectedId = -1;

        firstNameField.setText("");
        lastNameField.setText("");
        teamField.setText("");
        nationalityField.setText("");
        ageField.setText("");
        shirtNumberField.setText("");

        positionBox.setSelectedIndex(0);

        table.clearSelection();
    }

    // Извеждане на съобщение за грешка
    private void showError(String message) {

        JOptionPane.showMessageDialog(
                this,
                message,
                "Грешка",
                JOptionPane.ERROR_MESSAGE);
    }

    // Стартиране на приложението
    public static void main(String[] args) {

        try {

            UIManager.setLookAndFeel(
                    UIManager.getSystemLookAndFeelClassName());

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

        SwingUtilities.invokeLater(() -> {
            new Main().setVisible(true);
        });
    }
}

