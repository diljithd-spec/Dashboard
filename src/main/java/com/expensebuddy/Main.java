package com.expensebuddy;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.Stage;

public class Main extends Application {

    @Override
    public void start(Stage primaryStage) {
        primaryStage.setTitle("Expense Buddy");

        // Root layout
        BorderPane root = new BorderPane();
        root.setStyle("-fx-background-color: #f4f6f9;");

        // Top navigation bar
        HBox navbar = createNavbar();
        root.setTop(navbar);

        // Left sidebar
        VBox sidebar = createSidebar(root);
        root.setLeft(sidebar);

        // Main content — default to Dashboard
        VBox dashboard = createDashboard();
        root.setCenter(dashboard);

        Scene scene = new Scene(root, 1100, 700);
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    // ── Navigation Bar ──────────────────────────────
    private HBox createNavbar() {
        HBox navbar = new HBox();
        navbar.setPadding(new Insets(15, 20, 15, 20));
        navbar.setStyle("-fx-background-color: #2e7d32;");
        navbar.setAlignment(Pos.CENTER_LEFT);

        Label title = new Label("💰 Expense Buddy");
        title.setFont(Font.font("Arial", FontWeight.BOLD, 22));
        title.setTextFill(Color.WHITE);

        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);

        Label user = new Label("👤 Diljith");
        user.setFont(Font.font("Arial", 14));
        user.setTextFill(Color.WHITE);

        navbar.getChildren().addAll(title, spacer, user);
        return navbar;
    }

    // ── Sidebar ─────────────────────────────────────
    private VBox createSidebar(BorderPane root) {
        VBox sidebar = new VBox(10);
        sidebar.setPadding(new Insets(20, 10, 20, 10));
        sidebar.setStyle("-fx-background-color: #1b5e20;");
        sidebar.setPrefWidth(200);

        String[] menuItems = {
            "🏠  Dashboard",
            "📂  Import",
            "📋  Transactions",
            "📊  Categories",
            "⚙️   Settings"
        };

        for (String item : menuItems) {
            Button btn = new Button(item);
            btn.setPrefWidth(180);
            btn.setAlignment(Pos.CENTER_LEFT);
            btn.setStyle(
                "-fx-background-color: transparent;" +
                "-fx-text-fill: white;" +
                "-fx-font-size: 14px;" +
                "-fx-padding: 10 15 10 15;" +
                "-fx-cursor: hand;"
            );

            // Hover effect
            btn.setOnMouseEntered(e -> btn.setStyle(
                "-fx-background-color: #2e7d32;" +
                "-fx-text-fill: white;" +
                "-fx-font-size: 14px;" +
                "-fx-padding: 10 15 10 15;" +
                "-fx-cursor: hand;"
            ));
            btn.setOnMouseExited(e -> btn.setStyle(
                "-fx-background-color: transparent;" +
                "-fx-text-fill: white;" +
                "-fx-font-size: 14px;" +
                "-fx-padding: 10 15 10 15;" +
                "-fx-cursor: hand;"
            ));

            // Navigation actions
            btn.setOnAction(e -> {
                if (item.contains("Dashboard")) root.setCenter(createDashboard());
                if (item.contains("Import")) root.setCenter(createImportScreen());
                if (item.contains("Transactions")) root.setCenter(createTransactionsScreen());
                if (item.contains("Categories")) root.setCenter(createCategoriesScreen());
            });

            sidebar.getChildren().add(btn);
        }
        return sidebar;
    }

    // ── Dashboard Screen ─────────────────────────────
    private VBox createDashboard() {
        VBox dashboard = new VBox(20);
        dashboard.setPadding(new Insets(30));

        Label heading = new Label("Dashboard");
        heading.setFont(Font.font("Arial", FontWeight.BOLD, 24));
        heading.setTextFill(Color.web("#2e7d32"));

        // Summary cards row
        HBox cards = new HBox(20);
        cards.getChildren().addAll(
            createCard("💳 Total Spent",    "£3,240.00", "#e53935"),
            createCard("✅ Total Income",   "£5,000.00", "#2e7d32"),
            createCard("💰 Savings",        "£1,760.00", "#1565c0"),
            createCard("📂 Transactions",   "42",        "#6a1b9a")
        );

        // Recent transactions placeholder
        Label recentLabel = new Label("Recent Transactions");
        recentLabel.setFont(Font.font("Arial", FontWeight.BOLD, 16));

        TableView<String> table = createPlaceholderTable();

        dashboard.getChildren().addAll(heading, cards, recentLabel, table);
        return dashboard;
    }

    // ── Summary Card ─────────────────────────────────
    private VBox createCard(String title, String value, String color) {
        VBox card = new VBox(8);
        card.setPadding(new Insets(20));
        card.setPrefWidth(200);
        card.setStyle(
            "-fx-background-color: white;" +
            "-fx-background-radius: 10;" +
            "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.1), 8, 0, 0, 2);"
        );

        Label titleLabel = new Label(title);
        titleLabel.setFont(Font.font("Arial", 13));
        titleLabel.setTextFill(Color.GRAY);

        Label valueLabel = new Label(value);
        valueLabel.setFont(Font.font("Arial", FontWeight.BOLD, 22));
        valueLabel.setTextFill(Color.web(color));

        card.getChildren().addAll(titleLabel, valueLabel);
        return card;
    }

    // ── Import Screen ────────────────────────────────
    private VBox createImportScreen() {
        VBox screen = new VBox(20);
        screen.setPadding(new Insets(30));

        Label heading = new Label("Import Transactions");
        heading.setFont(Font.font("Arial", FontWeight.BOLD, 24));
        heading.setTextFill(Color.web("#2e7d32"));

        Label subtitle = new Label(
            "Upload your bank statement in CSV or PDF format"
        );
        subtitle.setFont(Font.font("Arial", 14));
        subtitle.setTextFill(Color.GRAY);

        // Drop zone
        VBox dropZone = new VBox(15);
        dropZone.setAlignment(Pos.CENTER);
        dropZone.setPrefHeight(200);
        dropZone.setStyle(
            "-fx-background-color: white;" +
            "-fx-border-color: #2e7d32;" +
            "-fx-border-style: dashed;" +
            "-fx-border-width: 2;" +
            "-fx-border-radius: 10;" +
            "-fx-background-radius: 10;"
        );

        Label dropIcon = new Label("📂");
        dropIcon.setFont(Font.font(48));

        Label dropText = new Label("Drag & Drop your file here");
        dropText.setFont(Font.font("Arial", 14));
        dropText.setTextFill(Color.GRAY);

        Button browseBtn = new Button("Browse File");
        browseBtn.setStyle(
            "-fx-background-color: #2e7d32;" +
            "-fx-text-fill: white;" +
            "-fx-font-size: 14px;" +
            "-fx-padding: 10 25 10 25;" +
            "-fx-background-radius: 5;" +
            "-fx-cursor: hand;"
        );

        dropZone.getChildren().addAll(dropIcon, dropText, browseBtn);
        screen.getChildren().addAll(heading, subtitle, dropZone);
        return screen;
    }

    // ── Transactions Screen ──────────────────────────
    private VBox createTransactionsScreen() {
        VBox screen = new VBox(20);
        screen.setPadding(new Insets(30));

        Label heading = new Label("Transactions");
        heading.setFont(Font.font("Arial", FontWeight.BOLD, 24));
        heading.setTextFill(Color.web("#2e7d32"));

        TableView<String> table = createPlaceholderTable();
        screen.getChildren().addAll(heading, table);
        return screen;
    }

    // ── Categories Screen ────────────────────────────
    private VBox createCategoriesScreen() {
        VBox screen = new VBox(20);
        screen.setPadding(new Insets(30));

        Label heading = new Label("Spending Categories");
        heading.setFont(Font.font("Arial", FontWeight.BOLD, 24));
        heading.setTextFill(Color.web("#2e7d32"));

        // Category cards
        HBox categories = new HBox(15);
        categories.getChildren().addAll(
            createCard("🍔 Food & Dining",   "£640.00",  "#e53935"),
            createCard("🚗 Transport",        "£320.00",  "#f57c00"),
            createCard("🏠 Housing",          "£1,200.00","#1565c0"),
            createCard("🎬 Entertainment",    "£180.00",  "#6a1b9a")
        );

        screen.getChildren().addAll(heading, categories);
        return screen;
    }

    // ── Placeholder Table ────────────────────────────
    private TableView<String> createPlaceholderTable() {
        TableView<String> table = new TableView<>();
        table.setPlaceholder(
            new Label("No transactions yet — import a CSV or PDF file")
        );

        TableColumn<String, String> dateCol = new TableColumn<>("Date");
        dateCol.setPrefWidth(150);
        TableColumn<String, String> descCol = new TableColumn<>("Description");
        descCol.setPrefWidth(300);
        TableColumn<String, String> catCol  = new TableColumn<>("Category");
        catCol.setPrefWidth(150);
        TableColumn<String, String> amtCol  = new TableColumn<>("Amount");
        amtCol.setPrefWidth(120);

        table.getColumns().addAll(dateCol, descCol, catCol, amtCol);
        return table;
    }

    public static void main(String[] args) {
        launch(args);
    }
}
