import app.*;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import javafx.scene.control.*;
import javafx.scene.control.cell.TextFieldTableCell;
import javafx.util.converter.DoubleStringConverter;


import java.io.*;

public class Main extends Application {

    /*
     * Name of the file responsible for storing th information
     */
    private static final String MEMORY = "mem";

    /*
     * Application object
     */
    private AppManager app;


    /**
     * Main method responsible for starting the JavaFX application.
     * Loads persisted data and displays the login screen.
     *
     * @param stage primary stage where scenes will be displayed
     * @pre stage != null
     */
    @Override
    public void start(Stage stage) {
        app = load();

        stage.setTitle("Calculadora de Média");
        stage.setScene(new Scene(loginScene(stage), 400, 250));
        stage.show();
    }

    /**
     * Application entry point.
     * Launches the JavaFX runtime.
     *
     * @param args command-line arguments
     * @pre args != null
     */
    public static void main(String[] args) {
        launch(args);
    }


    /**
     * Creates and returns the application's login scene.
     * Allows selecting, adding, or removing users,
     * as well as logging into the system.
     *
     * @param stage primary stage where the new scene will be set
     * @return VBox containing all graphical elements of the login screen
     * @pre stage != null
     */
    private VBox loginScene(Stage stage) {
        Label label = new Label("Nome do utilizador:");
        TextField nameField = new TextField();

        Label usersLabel = new Label("Utilizadores disponíveis:");

        ListView<String> usersList = new ListView<>();
        usersList.getItems().addAll(app.getAllCrewMembersNames());
        usersList.setMaxHeight(120);

        usersList.setOnMouseClicked(e -> {
            String selected = usersList.getSelectionModel().getSelectedItem();
            if (selected != null) {
                nameField.setText(selected);
            }
        });

        Button addUser = new Button("Adicionar utilizador");
        addUser.setOnAction(e -> {
            String name = nameField.getText().trim();
            if (name.isEmpty()) {
                showAlert("Insere um nome válido");
                return;
            }
            if (app.hasCrewMember(name)) {
                showAlert("Esse utilizador já existe");
                return;
            }
            app.addNewCrewMember(name);
            usersList.getItems().add(name);
            nameField.clear();
        });

        Button removeUser = new Button("Remover utilizador");
        removeUser.setOnAction(e -> {
            String selected = usersList.getSelectionModel().getSelectedItem();

            if (selected == null) {
                showAlert("Seleciona um utilizador para remover");
                return;
            }

            Alert confirm = new Alert(Alert.AlertType.CONFIRMATION);
            confirm.setTitle("Confirmar remoção");
            confirm.setHeaderText("Remover utilizador");
            confirm.setContentText("Deseja mesmo remover o utilizador \"" + selected + "\"?");

            ButtonType yes = new ButtonType("Sim");
            ButtonType no = new ButtonType("Não", ButtonBar.ButtonData.CANCEL_CLOSE);

            confirm.getButtonTypes().setAll(yes, no);

            confirm.showAndWait().ifPresent(response -> {
                if (response == yes) {
                    app.deleteCrewMember(selected);
                    usersList.getItems().remove(selected);
                    nameField.clear();
                }
            });
        });

        Button login = new Button("Entrar");
        login.setOnAction(e -> {
            String name = nameField.getText();

            if (app.hasCrewMember(name)) {
                app.changeUser(name);
                stage.setScene(new Scene(menuScene(stage), 500, 400));
            } else {
                showAlert("Utilizador não existe");
            }
        });

        HBox buttons = new HBox(10, addUser, removeUser);

        return new VBox(
                10,
                label,
                nameField,
                usersLabel,
                usersList,
                buttons,
                login
        );
    }


    /**
     * Creates the main menu for the authenticated user.
     * Provides options to view the average, simulate grades,
     * update classifications, change user, or exit the application.
     *
     * @param stage primary stage where the scene will be displayed
     * @return VBox containing the main menu components
     * @pre stage != null && app.getUser() != null
     */
    private VBox menuScene(Stage stage) {
        Label label = new Label("Utilizador: " + app.getUser().getName());

        Button showAvg = new Button("Mostrar média");
        showAvg.setOnAction(e ->
                stage.setScene(new Scene(showGradesScene(stage), 600, 500))
        );

        Button simulateAvg = new Button("Simular média por semestre");
        simulateAvg.setOnAction(e ->
                stage.setScene(new Scene(simulationScene(stage), 700, 500))
        );

        Button updateGrades = new Button("Atualizar notas");
        updateGrades.setOnAction(e ->
                stage.setScene(new Scene(updateGradesScene(stage), 700, 500))
        );

        Button changeUser = new Button("Mudar de utilizador");
        changeUser.setOnAction(e ->
                stage.setScene(new Scene(loginScene(stage), 500, 400))
        );

        Button exit = new Button("Sair");
        exit.setOnAction(e -> {
            store(app);
            stage.close();
        });

        return new VBox(
                15,
                label,
                showAvg,
                simulateAvg,
                updateGrades,
                changeUser,
                exit
        );
    }

    /**
     * Creates the scene that allows updating the current user's grades
     * through an editable table.
     *
     * @param stage primary stage where the scene will be set
     * @return VBox containing the subjects table and control buttons
     * @pre stage != null && app.getUser() != null
     */
    private VBox updateGradesScene(Stage stage) {
        Label title = new Label("Atualizar notas do utilizador: " + app.getUser().getName());

        TableView<SubjectRow> table = new TableView<>();
        table.setEditable(true);

        TableColumn<SubjectRow, String> nameCol = new TableColumn<>("Disciplina");
        nameCol.setCellValueFactory(c ->
                new javafx.beans.property.SimpleStringProperty(c.getValue().getName())
        );

        TableColumn<SubjectRow, Integer> ectsCol = new TableColumn<>("ECTS");
        ectsCol.setCellValueFactory(c ->
                new javafx.beans.property.SimpleObjectProperty<>(c.getValue().getEcts())
        );

        TableColumn<SubjectRow, Double> gradeCol = new TableColumn<>("Nota");
        gradeCol.setCellValueFactory(c ->
                new javafx.beans.property.SimpleObjectProperty<>(c.getValue().getGrade())
        );

        gradeCol.setCellFactory(TextFieldTableCell.forTableColumn(new DoubleStringConverter()));
        gradeCol.setOnEditCommit(e -> {
            e.getRowValue().setGrade(e.getNewValue()); // altera na própria Subject
        });

        table.getColumns().addAll(nameCol, ectsCol, gradeCol);

        Subject[] allGrades = app.getAllGrades();
        for (Subject s : allGrades) {
            table.getItems().add(new SubjectRow(s));
        }

        Button confirm = new Button("Confirmar alterações");
        confirm.setOnAction(e -> {
            for (SubjectRow row : table.getItems()) {
                row.getSubject().setGrade(row.getGrade());
            }
            showAlert("Notas atualizadas com sucesso!");
        });

        Button back = new Button("Voltar");
        back.setOnAction(e ->
                stage.setScene(new Scene(menuScene(stage), 500, 400))
        );

        return new VBox(
                10,
                title,
                table,
                new HBox(10, confirm, back)
        );
    }


    /**
     * Displays a list of all subjects for the current user
     * and calculates the weighted average based on ECTS credits.
     *
     * @param stage primary stage where the scene will be displayed
     * @return VBox containing the subjects list and the calculated average
     * @pre stage != null && app.getUser() != null
     */
    private VBox showGradesScene(Stage stage) {
        ListView<String> list = new ListView<>();

        Subject[] subjects = app.getAllGrades();

        int ects = 0;
        double sum = 0;

        for (Subject s : subjects) {
            list.getItems().add( s.getName() + " | Nota: " + s.getGrade() + " | ECTS: " + s.getEcts() );
            sum += s.getGrade() * s.getEcts();
            ects += s.getEcts();
        }

        double avg = sum / ects;

        Label avgLabel = new Label("Média: " + String.format("%.2f", avg));

        Button back = new Button("Voltar");
        back.setOnAction(e ->
                stage.setScene(new Scene(menuScene(stage), 500, 400))
        );

        return new VBox(10, list, avgLabel, back);
    }


    /**
     * Creates the average simulation scene.
     * Allows the user to select a period and temporarily modify grades
     * to predict the resulting average.
     *
     * @param stage primary stage where the scene will be displayed
     * @return VBox containing simulation controls and the subjects table
     * @pre stage != null && app.getUser() != null
     */
    private VBox simulationScene(Stage stage) {
        Label title = new Label("Simulação de média");
        Label avgLabel = new Label("Média: -");
        ComboBox<SemesterOption> semesterBox = new ComboBox<>();
        semesterBox.getItems().addAll(
                new SemesterOption(1, "1 - Primeiro Semestre"),
                new SemesterOption(2, "2 - Primeiro Trimestre"),
                new SemesterOption(3, "3 - Segundo Semestre"),
                new SemesterOption(4, "4 - Terceiro Semestre"),
                new SemesterOption(5, "5 - Segundo Trimestre"),
                new SemesterOption(6, "6 - Quarto Semestre"),
                new SemesterOption(7, "7 - Quinto Semestre"),
                new SemesterOption(8, "8 - Terceiro Trimestre"),
                new SemesterOption(9, "9 - Sexto Semestre")
        );
        semesterBox.setPromptText("Seleciona o período");

        RadioButton onlyThis = new RadioButton("Só este período");
        RadioButton untilThis = new RadioButton("Até este período");
        ToggleGroup modeGroup = new ToggleGroup();
        onlyThis.setToggleGroup(modeGroup);
        untilThis.setToggleGroup(modeGroup);
        onlyThis.setSelected(true);

        HBox selectionBox = new HBox(15, semesterBox, onlyThis, untilThis);

        TableView<SubjectRow> table = new TableView<>();
        table.setEditable(true);

        TableColumn<SubjectRow, String> nameCol = new TableColumn<>("Disciplina");
        nameCol.setCellValueFactory(c ->
                new javafx.beans.property.SimpleStringProperty(c.getValue().getName())
        );

        TableColumn<SubjectRow, Integer> ectsCol = new TableColumn<>("ECTS");
        ectsCol.setCellValueFactory(c ->
                new javafx.beans.property.SimpleObjectProperty<>(c.getValue().getEcts())
        );

        TableColumn<SubjectRow, Double> gradeCol = new TableColumn<>("Nota");
        gradeCol.setCellValueFactory(c ->
                new javafx.beans.property.SimpleObjectProperty<>(c.getValue().getGrade())
        );

        gradeCol.setCellFactory(TextFieldTableCell.forTableColumn(new DoubleStringConverter()));
        gradeCol.setOnEditCommit(e -> {
            e.getRowValue().setGrade(e.getNewValue());
            updateAverage(table, avgLabel);
        });

        table.getColumns().addAll(nameCol, ectsCol, gradeCol);

        Runnable loadSubjects = () -> {
            SemesterOption option = semesterBox.getValue();
            if (option == null) return;

            try {
                table.getItems().clear();

                if (onlyThis.isSelected()) {
                    Subject[] subs = app.getSpecificGradesToTest(option.getId());
                    for (Subject s : subs) {
                        table.getItems().add(new SubjectRow(s));
                    }
                } else {
                    int lastIndex = app.indexTillSemesterCalculator(option.getId());
                    Subject[] all = app.getAllGradesToTest();

                    for (int i = 0; i < lastIndex; i++) {
                        table.getItems().add(new SubjectRow(all[i]));
                    }
                }

                updateAverage(table, avgLabel);

            } catch (Exception ex) {
                showAlert("Erro ao carregar disciplinas");
            }
        };

        semesterBox.setOnAction(e -> loadSubjects.run());
        onlyThis.setOnAction(e -> loadSubjects.run());
        untilThis.setOnAction(e -> loadSubjects.run());

        Button back = new Button("Voltar");
        back.setOnAction(e ->
                stage.setScene(new Scene(menuScene(stage), 500, 400))
        );

        return new VBox(
                10,
                title,
                selectionBox,
                table,
                avgLabel,
                back
        );
    }

    /**
     * Calculates and updates the weighted average of the subjects present
     * in the table and displays the result in the provided label.
     *
     * @param table table containing the subjects to be considered
     * @param avgLabel label where the calculated average will be shown
     * @pre table != null && avgLabel != null
     */
    private void updateAverage(TableView<SubjectRow> table, Label avgLabel) {
        double sum = 0;
        int ects = 0;

        for (SubjectRow r : table.getItems()) {
            sum += r.getGrade() * r.getEcts();
            ects += r.getEcts();
        }

        if (ects == 0) {
            avgLabel.setText("Média: -");
        } else {
            double avg = sum / ects;
            avgLabel.setText(String.format("Média: %.2f", avg));
        }
    }

    /**
     * Represents a semester option used in the average simulation.
     * Contains an identifier and a textual description.
     */
    public static class SemesterOption {
        private final int id;
        private final String label;

        public SemesterOption(int id, String label) {
            this.id = id;
            this.label = label;
        }

        public int getId() {
            return id;
        }

        @Override
        public String toString() {
            return label;
        }
    }

    /**
     * Auxiliary class representing a row in the subjects table.
     * Acts as an adapter between the graphical interface and the Subject object.
     */
    public static class SubjectRow {
        private final Subject subject;

        public SubjectRow(Subject subject) {
            this.subject = subject;
        }

        public String getName() {
            return subject.getName();
        }

        public int getEcts() {
            return subject.getEcts();
        }

        public double getGrade() {
            return subject.getGrade();
        }

        public void setGrade(double grade) {
            subject.setGrade(grade);
        }

        public Subject getSubject() {
            return subject;
        }
    }


    /**
     * Saves the current state of the application to a file,
     * enabling data persistence between executions.
     *
     * @param app application manager instance to be serialized
     * @pre app != null
     */
    private void store(AppManager app) {
        try (ObjectOutputStream out =
                     new ObjectOutputStream(new FileOutputStream(MEMORY))) {
            out.writeObject(app);
        } catch (IOException ignored) {}
    }


    /**
     * Loads the application state from the memory file.
     * If the file does not exist or an error occurs during reading,
     * a new instance is created.
     *
     * @return AppManager loaded from the file or a new instance if loading fails
     */
    private AppManager load() {
        try (ObjectInputStream in =
                     new ObjectInputStream(new FileInputStream(MEMORY))) {
            return (AppManager) in.readObject();
        } catch (IOException | ClassNotFoundException e) {
            return new AppManagerClass();
        }
    }

    /**
     * Displays an alert dialog with an error message.
     *
     * @param msg message to be shown to the user
     * @pre msg != null && !msg.isEmpty()
     */
    private void showAlert(String msg) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setContentText(msg);
        alert.showAndWait();
    }
}
