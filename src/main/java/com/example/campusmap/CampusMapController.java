package com.example.campusmap;

import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.geometry.Insets;
import javafx.scene.control.*;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Pane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.shape.Rectangle;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;

import java.net.URL;
import java.util.ArrayList;
import java.util.List;
import java.util.ResourceBundle;

public class CampusMapController implements Initializable {

    @FXML
    private Pane mapPane;

    @FXML
    private VBox controlPanel;

    @FXML
    private Label allStudentsInfo;

    @FXML
    private Label studyGroupInfo;

    private List<Dorm> dorms;
    private List<Student> studyGroup;
    private Circle allStudentsCenter;
    private Circle studyGroupCenter;
    private Text allStudentsCenterText;
    private Text studyGroupCenterText;
    private Text allStudentsCoordsText;
    private Text studyGroupCoordsText;

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        initializeData();
        setupControlPanel();
        drawCampus();
        calculateAndDrawCenters();
    }

    private void initializeData() {
        dorms = new ArrayList<>();
        dorms.add(new Dorm("Dorm Norte", 150, 100, 150, Color.LIGHTBLUE));
        dorms.add(new Dorm("Dorm Sur", 300, 450, 200, Color.LIGHTCORAL));
        dorms.add(new Dorm("Dorm Este", 600, 200, 180, Color.LIGHTYELLOW));
        dorms.add(new Dorm("Dorm Oeste", 100, 300, 160, Color.LIGHTPINK));

        studyGroup = new ArrayList<>();
        studyGroup.add(new Student("Ana García", dorms.get(0)));
        studyGroup.add(new Student("Carlos López", dorms.get(1)));
        studyGroup.add(new Student("María Rodríguez", dorms.get(1)));
        studyGroup.add(new Student("Pedro Martínez", dorms.get(2)));
        studyGroup.add(new Student("Laura Sánchez", dorms.get(3)));
    }

    private void setupControlPanel() {
        controlPanel.setSpacing(15);
        controlPanel.setPadding(new Insets(15));


        Label title = new Label("Control de Dormitorios");
        title.setStyle("-fx-font-size: 18px; -fx-font-weight: bold;");
        controlPanel.getChildren().add(title);


        for (Dorm dorm : dorms) {
            VBox dormControl = createDormControl(dorm);
            controlPanel.getChildren().add(dormControl);
        }


        Separator separator = new Separator();
        separator.setPadding(new Insets(10, 0, 10, 0));
        controlPanel.getChildren().add(separator);


        Label studyGroupTitle = new Label("Grupo de Estudio:");
        studyGroupTitle.setStyle("-fx-font-size: 16px; -fx-font-weight: bold;");
        controlPanel.getChildren().add(studyGroupTitle);

        VBox studyGroupBox = new VBox(5);
        for (Student student : studyGroup) {
            Label studentLabel = new Label("• " + student.getName() + " (" + student.getDorm().getName() + ")");
            studentLabel.setStyle("-fx-font-size: 12px;");
            studyGroupBox.getChildren().add(studentLabel);
        }
        controlPanel.getChildren().add(studyGroupBox);


        Separator separator2 = new Separator();
        separator2.setPadding(new Insets(10, 0, 10, 0));
        controlPanel.getChildren().add(separator2);


        Label centersTitle = new Label("Información de Centros:");
        centersTitle.setStyle("-fx-font-size: 16px; -fx-font-weight: bold;");
        controlPanel.getChildren().add(centersTitle);

        allStudentsInfo = new Label();
        allStudentsInfo.setStyle("-fx-font-size: 12px; -fx-text-fill: red;");
        controlPanel.getChildren().add(allStudentsInfo);

        studyGroupInfo = new Label();
        studyGroupInfo.setStyle("-fx-font-size: 12px; -fx-text-fill: blue;");
        controlPanel.getChildren().add(studyGroupInfo);
    }

    private VBox createDormControl(Dorm dorm) {
        VBox control = new VBox(8);
        control.setStyle("-fx-border-color: #cccccc; -fx-border-radius: 8; -fx-padding: 12; -fx-background-color: #f9f9f9; -fx-background-radius: 8;");


        Label nameLabel = new Label(dorm.getName());
        nameLabel.setStyle("-fx-font-size: 14px; -fx-font-weight: bold;");


        HBox popBox = new HBox(8);
        popBox.setAlignment(javafx.geometry.Pos.CENTER_LEFT);
        Label popLabel = new Label("Población:");
        Spinner<Integer> popSpinner = new Spinner<>(50, 500, dorm.getPopulation(), 10);
        popSpinner.setPrefWidth(80);
        popSpinner.setEditable(true);

        popSpinner.valueProperty().addListener((obs, oldVal, newVal) -> {
            if (newVal != null) {
                dorm.setPopulation(newVal);
                updateDormDisplay(dorm);
                calculateAndDrawCenters();
            }
        });

        popBox.getChildren().addAll(popLabel, popSpinner);


        Label posLabel = new Label("Posición:");
        HBox posBox = new HBox(8);
        posBox.setAlignment(javafx.geometry.Pos.CENTER_LEFT);

        Label xLabel = new Label("X:");
        Spinner<Integer> xSpinner = new Spinner<>(50, 750, (int)dorm.getX(), 10);
        xSpinner.setPrefWidth(70);
        xSpinner.setEditable(true);

        Label yLabel = new Label("Y:");
        Spinner<Integer> ySpinner = new Spinner<>(50, 550, (int)dorm.getY(), 10);
        ySpinner.setPrefWidth(70);
        ySpinner.setEditable(true);

        xSpinner.valueProperty().addListener((obs, oldVal, newVal) -> {
            if (newVal != null) {
                dorm.setX(newVal);
                updateDormDisplay(dorm);
                calculateAndDrawCenters();
            }
        });

        ySpinner.valueProperty().addListener((obs, oldVal, newVal) -> {
            if (newVal != null) {
                dorm.setY(newVal);
                updateDormDisplay(dorm);
                calculateAndDrawCenters();
            }
        });

        posBox.getChildren().addAll(xLabel, xSpinner, yLabel, ySpinner);

        control.getChildren().addAll(nameLabel, popBox, posLabel, posBox);

        return control;
    }

    private void drawCampus() {
        mapPane.getChildren().clear();


        drawCampusBuildings();


        for (Dorm dorm : dorms) {
            drawDorm(dorm);
        }


        createCenterPoints();
    }

    private void drawCampusBuildings() {

        Rectangle library = new Rectangle(350, 80, 100, 80);
        library.setFill(Color.LIGHTGRAY);
        library.setStroke(Color.DARKGRAY);
        library.setStrokeWidth(2);
        Text libraryText = new Text(375, 125, "BIBLIOTECA");
        libraryText.setFont(Font.font("Arial", FontWeight.BOLD, 12));


        Rectangle gym = new Rectangle(500, 350, 150, 100);
        gym.setFill(Color.DARKGREEN);
        gym.setStroke(Color.BLACK);
        gym.setStrokeWidth(2);
        Text gymText = new Text(550, 405, "GIMNASIO");
        gymText.setFont(Font.font("Arial", FontWeight.BOLD, 14));
        gymText.setFill(Color.WHITE);


        Rectangle studentCenter = new Rectangle(250, 250, 120, 80);
        studentCenter.setFill(Color.ORANGE);
        studentCenter.setStroke(Color.DARKORANGE);
        studentCenter.setStrokeWidth(2);
        Text scText = new Text(270, 295, "CENTRO\nESTUDIANTIL");
        scText.setFont(Font.font("Arial", FontWeight.BOLD, 11));


        Rectangle cafeteria = new Rectangle(450, 150, 80, 60);
        cafeteria.setFill(Color.YELLOW);
        cafeteria.setStroke(Color.ORANGE);
        cafeteria.setStrokeWidth(2);
        Text cafText = new Text(470, 185, "CAFETERÍA");
        cafText.setFont(Font.font("Arial", FontWeight.BOLD, 10));

        mapPane.getChildren().addAll(
                library, libraryText,
                gym, gymText,
                studentCenter, scText,
                cafeteria, cafText
        );
    }

    private void drawDorm(Dorm dorm) {

        Rectangle rect = new Rectangle(dorm.getX() - 40, dorm.getY() - 30, 80, 60);
        rect.setFill(dorm.getColor());
        rect.setStroke(Color.BLACK);
        rect.setStrokeWidth(3);
        rect.setArcWidth(10);
        rect.setArcHeight(10);


        Text nameText = new Text(dorm.getX() - 35, dorm.getY() - 10, dorm.getName());
        nameText.setFont(Font.font("Arial", FontWeight.BOLD, 12));


        Text popText = new Text(dorm.getX() - 30, dorm.getY() + 8, "Población: " + dorm.getPopulation());
        popText.setFont(Font.font("Arial", 10));


        Circle centerDot = new Circle(dorm.getX(), dorm.getY(), 3, Color.BLACK);


        makeDormDraggable(dorm, rect, nameText, popText, centerDot);

        dorm.setVisualElements(rect, nameText, popText, centerDot);
        mapPane.getChildren().addAll(rect, nameText, popText, centerDot);
    }


    private void makeDormDraggable(Dorm dorm, Rectangle rect, Text nameText, Text popText, Circle centerDot) {
        final double[] dragContext = new double[2]; // [offsetX, offsetY]

        // Cambiar cursor al pasar por encima
        rect.setOnMouseEntered(e -> {
            rect.getScene().setCursor(javafx.scene.Cursor.HAND);
            rect.setStroke(Color.DARKBLUE);
            rect.setStrokeWidth(4);
        });

        rect.setOnMouseExited(e -> {
            rect.getScene().setCursor(javafx.scene.Cursor.DEFAULT);
            rect.setStroke(Color.BLACK);
            rect.setStrokeWidth(3);
        });


        rect.setOnMousePressed(e -> {

            dragContext[0] = e.getSceneX() - dorm.getX();
            dragContext[1] = e.getSceneY() - dorm.getY();


            rect.setStroke(Color.RED);
            rect.setStrokeWidth(5);
            rect.getScene().setCursor(javafx.scene.Cursor.MOVE);
        });


        rect.setOnMouseDragged(e -> {

            double newX = e.getSceneX() - dragContext[0];
            double newY = e.getSceneY() - dragContext[1];


            double minX = 50;
            double maxX = mapPane.getWidth() - 50;
            double minY = 80;
            double maxY = mapPane.getHeight() - 50;

            newX = Math.max(minX, Math.min(maxX, newX));
            newY = Math.max(minY, Math.min(maxY, newY));


            dorm.setX(newX);
            dorm.setY(newY);


            updateDormVisualPosition(dorm, rect, nameText, popText, centerDot);


            calculateAndDrawCenters();


            updateSpinnersForDorm(dorm);
        });


        rect.setOnMouseReleased(e -> {
            rect.setStroke(Color.BLACK);
            rect.setStrokeWidth(3);
            rect.getScene().setCursor(javafx.scene.Cursor.DEFAULT);
        });
    }


    private void updateDormVisualPosition(Dorm dorm, Rectangle rect, Text nameText, Text popText, Circle centerDot) {
        rect.setX(dorm.getX() - 40);
        rect.setY(dorm.getY() - 30);

        nameText.setX(dorm.getX() - 35);
        nameText.setY(dorm.getY() - 10);

        popText.setX(dorm.getX() - 30);
        popText.setY(dorm.getY() + 8);

        centerDot.setCenterX(dorm.getX());
        centerDot.setCenterY(dorm.getY());
    }


    private void updateSpinnersForDorm(Dorm dorm) {
        // Buscar los spinners correspondientes en el panel de control
        for (javafx.scene.Node node : controlPanel.getChildren()) {
            if (node instanceof VBox) {
                VBox dormControl = (VBox) node;
                // Verificar si este control corresponde al dormitorio
                for (javafx.scene.Node child : dormControl.getChildren()) {
                    if (child instanceof Label) {
                        Label label = (Label) child;
                        if (dorm.getName().equals(label.getText())) {
                            // Encontrado el control correcto, actualizar spinners
                            updateSpinnersInControl(dormControl, dorm);
                            break;
                        }
                    }
                }
            }
        }
    }


    private void updateSpinnersInControl(VBox dormControl, Dorm dorm) {
        for (javafx.scene.Node child : dormControl.getChildren()) {
            if (child instanceof HBox) {
                HBox hbox = (HBox) child;
                for (javafx.scene.Node hChild : hbox.getChildren()) {
                    if (hChild instanceof Spinner<?>) {
                        @SuppressWarnings("unchecked")
                        Spinner<Integer> spinner = (Spinner<Integer>) hChild;


                        javafx.scene.Node prevNode = null;
                        for (javafx.scene.Node sibling : hbox.getChildren()) {
                            if (sibling == spinner) {
                                break;
                            }
                            prevNode = sibling;
                        }

                        if (prevNode instanceof Label) {
                            Label label = (Label) prevNode;
                            if ("X:".equals(label.getText())) {
                                spinner.getValueFactory().setValue((int) dorm.getX());
                            } else if ("Y:".equals(label.getText())) {
                                spinner.getValueFactory().setValue((int) dorm.getY());
                            }
                        }
                    }
                }
            }
        }
    }

    private void createCenterPoints() {

        allStudentsCenter = new Circle(8, Color.RED);
        allStudentsCenter.setStroke(Color.DARKRED);
        allStudentsCenter.setStrokeWidth(2);


        studyGroupCenter = new Circle(8, Color.BLUE);
        studyGroupCenter.setStroke(Color.DARKBLUE);
        studyGroupCenter.setStrokeWidth(2);


        allStudentsCenterText = new Text("Centro de Masa\n(Todos los estudiantes)");
        allStudentsCenterText.setFont(Font.font("Arial", FontWeight.BOLD, 11));
        allStudentsCenterText.setFill(Color.RED);

        studyGroupCenterText = new Text("Centro Geométrico\n(Grupo de Estudio)");
        studyGroupCenterText.setFont(Font.font("Arial", FontWeight.BOLD, 11));
        studyGroupCenterText.setFill(Color.BLUE);


        allStudentsCoordsText = new Text();
        allStudentsCoordsText.setFont(Font.font("Arial", FontWeight.BOLD, 10));
        allStudentsCoordsText.setFill(Color.DARKRED);

        studyGroupCoordsText = new Text();
        studyGroupCoordsText.setFont(Font.font("Arial", FontWeight.BOLD, 10));
        studyGroupCoordsText.setFill(Color.DARKBLUE);

        mapPane.getChildren().addAll(
                allStudentsCenter, studyGroupCenter,
                allStudentsCenterText, studyGroupCenterText,
                allStudentsCoordsText, studyGroupCoordsText
        );
    }

    private void updateDormDisplay(Dorm dorm) {
        if (dorm.getRectangle() != null) {
            dorm.getRectangle().setX(dorm.getX() - 40);
            dorm.getRectangle().setY(dorm.getY() - 30);

            dorm.getNameText().setX(dorm.getX() - 35);
            dorm.getNameText().setY(dorm.getY() - 10);

            dorm.getPopText().setX(dorm.getX() - 30);
            dorm.getPopText().setY(dorm.getY() + 8);
            dorm.getPopText().setText("Población: " + dorm.getPopulation());

            if (dorm.getCenterDot() != null) {
                dorm.getCenterDot().setCenterX(dorm.getX());
                dorm.getCenterDot().setCenterY(dorm.getY());
            }
        }
    }

    private void calculateAndDrawCenters() {
        // Calcular centro de masa de todos los estudiantes (weighted by population)
        double totalMass = 0;
        double weightedX = 0;
        double weightedY = 0;

        for (Dorm dorm : dorms) {
            totalMass += dorm.getPopulation();
            weightedX += dorm.getX() * dorm.getPopulation();
            weightedY += dorm.getY() * dorm.getPopulation();
        }

        double allStudentsCenterX = weightedX / totalMass;
        double allStudentsCenterY = weightedY / totalMass;

        // Calcular centro geométrico del grupo de estudio
        double studyGroupX = 0;
        double studyGroupY = 0;

        for (Student student : studyGroup) {
            studyGroupX += student.getDorm().getX();
            studyGroupY += student.getDorm().getY();
        }

        studyGroupX /= studyGroup.size();
        studyGroupY /= studyGroup.size();

        // Actualizar posiciones de los centros
        allStudentsCenter.setCenterX(allStudentsCenterX);
        allStudentsCenter.setCenterY(allStudentsCenterY);

        studyGroupCenter.setCenterX(studyGroupX);
        studyGroupCenter.setCenterY(studyGroupY);

        // Actualizar etiquetas (posicionamiento inteligente)
        allStudentsCenterText.setX(allStudentsCenterX + 15);
        allStudentsCenterText.setY(allStudentsCenterY - 15);

        studyGroupCenterText.setX(studyGroupX + 15);
        studyGroupCenterText.setY(studyGroupY - 15);

        // Actualizar coordenadas
        allStudentsCoordsText.setX(allStudentsCenterX + 15);
        allStudentsCoordsText.setY(allStudentsCenterY + 15);
        allStudentsCoordsText.setText(String.format("(%.1f, %.1f)", allStudentsCenterX, allStudentsCenterY));

        studyGroupCoordsText.setX(studyGroupX + 15);
        studyGroupCoordsText.setY(studyGroupY + 15);
        studyGroupCoordsText.setText(String.format("(%.1f, %.1f)", studyGroupX, studyGroupY));

        // Actualizar información en el panel
        allStudentsInfo.setText("Centro de Masa: (" + String.format("%.1f", allStudentsCenterX) +
                ", " + String.format("%.1f", allStudentsCenterY) + ")");
        studyGroupInfo.setText("Centro Grupo: (" + String.format("%.1f", studyGroupX) +
                ", " + String.format("%.1f", studyGroupY) + ")");
    }
}