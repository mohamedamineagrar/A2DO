package com.example.modellingapp.A2DO.src.controllers;
import com.example.modellingapp.A2DO.src.models.ModelExporter;
import com.example.modellingapp.A2DO.src.models.SelectionManager;
import com.example.modellingapp.A2DO.src.shapes.Cone3D;
import com.example.modellingapp.A2DO.src.shapes.Cube3D;
import com.example.modellingapp.A2DO.src.shapes.Cylinder3D;
import com.example.modellingapp.A2DO.src.views.Shape3DSelector;
import com.example.modellingapp.A2DO.src.shapes.Shape3DBase;
import com.example.modellingapp.A2DO.ConnectBD2.UserRegistration;
import javafx.application.Platform;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.geometry.Bounds;
import javafx.geometry.Point3D;
import javafx.scene.Group;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.effect.Glow;
import javafx.scene.image.ImageView;
import javafx.scene.input.KeyCode;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.paint.PhongMaterial;
import javafx.scene.shape.Shape3D;
import javafx.scene.transform.Rotate;
import javafx.stage.FileChooser;
import javafx.stage.Stage;
import javafx.fxml.Initializable;

import java.io.File;
import java.io.IOException;
import java.io.PrintWriter;
import java.net.URL;
import java.util.*;
import java.util.stream.Collectors;


import java.util.ResourceBundle;

public class MainController implements Initializable {
    @FXML
    private Button File;

    @FXML
    private VBox fileMenu;
    @FXML
    private VBox viewMenu;
    @FXML
    private VBox editMenu;

    @FXML
    private Button Edit;

    @FXML
    private Button View;
    @FXML
    private Button signin;
    @FXML
    private Button signup;

    @FXML
    private Hyperlink Back1;

    @FXML
    private Hyperlink BackSignup;
    @FXML
    private Hyperlink BackLogin;
    @FXML
    private Hyperlink Back2;
    @FXML
    private TextField user;
    @FXML
    private TextField email;
    @FXML
    private PasswordField pwd;
    @FXML
    private Button signupB;
    @FXML
    private Label messageLabel;

    @FXML
    private VBox selectorContainer;
    @FXML
    private ImageView cubeImage;



        private Shape3DSelector shape3DSelector;

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        try {

            shape3DSelector = new Shape3DSelector();
            VBox selectorUI = shape3DSelector.createSelectorContainer();
            selectorContainer.getChildren().add(selectorUI);

            if (signin != null) {
                signin.setOnAction(this::SigninPage);
            } else {
                System.err.println("Sign-in button is null!");
            }

            if (signup != null) {
                signup.setOnAction(this::SignupPage);
            } else {
                System.err.println("Sign-up button is null!");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }


    }

    @FXML
    public void SigninPage(ActionEvent ev) {
        try {
            URL fxmlUrl = getClass().getResource("/com/example/modellingapp/sign_in.fxml");
            if (fxmlUrl == null) {
                throw new IOException("Cannot find sign_in.fxml at: /com/example/modellingapp/sign_in.fxml");
            }

            Parent signinRoot = FXMLLoader.load(fxmlUrl);
            Stage stage = getCurrentStage(ev);
            stage.setScene(new Scene(signinRoot, 600, 500));
            stage.centerOnScreen();
        } catch (IOException e) {
            e.printStackTrace();

        }
    }
    @FXML
    private void handleGroup(ActionEvent event) {
        shape3DSelector.group();
    }

    @FXML
    private void handleUngroup(ActionEvent event) {
        shape3DSelector.ungroup();
    }

    @FXML
    private void handleDelete(ActionEvent event) {
        shape3DSelector.delete();
    }

    @FXML
    private void handleZoomIn(ActionEvent event) {
        shape3DSelector.scale(1.1); // Scale up by 10%
    }

    @FXML
    private void handleZoomOut(ActionEvent event) {
        shape3DSelector.scale(0.9); // Scale down by 10%
    }

    @FXML
    public void SignupPage(ActionEvent ev) {
        try {
            URL fxmlUrl = getClass().getResource("/com/example/modellingapp/sign_up.fxml");
            if (fxmlUrl == null) {
                throw new IOException("Cannot find sign_up.fxml at: /com/example/modellingapp/sign_up.fxml");
            }

            Parent signupRoot = FXMLLoader.load(fxmlUrl);
            Stage stage = getCurrentStage(ev);
            stage.setScene(new Scene(signupRoot, 600, 500));
            stage.centerOnScreen();
        } catch (IOException e) {
            e.printStackTrace();

        }
    }

    private Stage getCurrentStage(ActionEvent event) {
        return (Stage) ((Node) event.getSource()).getScene().getWindow();
    }
        @FXML
        private void handleCubeClick(MouseEvent event) {
            shape3DSelector.add(new Cube3D(0, 0, 0));
        }

        @FXML
        private void handleCylinderClick(MouseEvent event) {
            shape3DSelector.add(new Cylinder3D(0, 0, 0));
        }

        @FXML
        private void handleConeClick(MouseEvent event) {
            shape3DSelector.add(new Cone3D(0, 0, 0));
        }
        @FXML
        private void handleUngroupClick(ActionEvent event) {
            shape3DSelector.ungroup();
        }
        @FXML
        private void handleDeleteClick(ActionEvent event) {
            shape3DSelector.delete();
        }
        @FXML
        public void handleGroupClick(ActionEvent actionEvent) {
        shape3DSelector.group();
        }
        @FXML
        public void handleZoomInClick(ActionEvent actionEvent) {
        shape3DSelector.scale(1.1);
         }
         @FXML
         public void handeleZoomOutClick(ActionEvent actionEvent) {
        shape3DSelector.scale(0.9);
         }

        @FXML
    public void OnClickFileMenu() {
        if (File != null) {
            File.setOnAction(e -> {
                boolean isVisible = fileMenu.isVisible();
                fileMenu.setVisible(!isVisible);
                fileMenu.setManaged(!isVisible);
                viewMenu.setVisible(false);
                viewMenu.setManaged(false);
                editMenu.setVisible(false);
                editMenu.setManaged(false);
            });
        }
    }

    @FXML
    public void OnClickViewMenu() {
        if (View != null) {
            View.setOnAction(e -> {
                boolean isVisible = viewMenu.isVisible();
                viewMenu.setVisible(!isVisible);
                viewMenu.setManaged(!isVisible);
                fileMenu.setVisible(false);
                fileMenu.setManaged(false);
                editMenu.setVisible(false);
                editMenu.setManaged(false);
            });
        }
    }

    @FXML
    public void OnClickEditMenu() {
        if (Edit != null) {
            Edit.setOnAction(e -> {
                boolean isVisible = editMenu.isVisible();
                editMenu.setVisible(!isVisible);
                editMenu.setManaged(!isVisible);
                fileMenu.setVisible(false);
                fileMenu.setManaged(false);
                viewMenu.setVisible(false);
                viewMenu.setManaged(false);
            });
        }
    }

    @FXML
    private void BackLinks(ActionEvent event) {
        Hyperlink clicked = (Hyperlink) event.getSource();
        try {
            if (clicked == Back1 || clicked == Back2) {
                Parent root = FXMLLoader.load(Objects.requireNonNull(getClass().getResource("/com/example/modellingapp/style1.fxml")));
                Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
                stage.setScene(new Scene(root, 1000, 700));
                stage.centerOnScreen();
                stage.show();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @FXML
    private void BackLogin(ActionEvent event) {
        try {
            Parent root = FXMLLoader.load(Objects.requireNonNull(getClass().getResource("/com/example/modellingapp/sign_in.fxml")));
            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            stage.setScene(new Scene(root, 600, 500));
            stage.centerOnScreen();
            stage.show();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @FXML
    private void BackSignup(ActionEvent event) {
        try {
            Parent root = FXMLLoader.load(Objects.requireNonNull(getClass().getResource("/com/example/modellingapp/sign_up.fxml")));
            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            stage.setScene(new Scene(root, 600, 500));
            stage.centerOnScreen();
            stage.show();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @FXML
    public void Register(ActionEvent event) {
        String Email = email.getText().trim();
        String User = user.getText().trim();
        String Pwd = pwd.getText();

        if (User.isEmpty() || Email.isEmpty() || Pwd.isEmpty()) {
            messageLabel.setStyle("-fx-text-fill: red;");
            messageLabel.setText("Please fill in all required fields.");
            return;
        }

        boolean success = UserRegistration.registerUser(User, Email, Pwd);

        if (success) {
            messageLabel.setStyle("-fx-text-fill: green;");
            messageLabel.setText("Registration successful! You can now log in.");
        } else {
            messageLabel.setStyle("-fx-text-fill: red;");
            messageLabel.setText("Registration failed. Please try again.");
        }
    }
    @FXML private VBox root;                // this is the VBox in selector3D.fxml
    private final Group rootGroup = new Group();
    private final SelectionManager selectmanager = new SelectionManager();
    private Label status;
    private double anchorX, anchorY;

    public void add(Shape3DBase sb) {
        Shape3D s = sb.getShape();
        s.setUserData(sb);
        rootGroup.getChildren().add(s);
        enableInteraction(s);
    }

    public void enableInteraction(Node n) {
        n.setOnMousePressed(this::onPress);
        n.setOnMouseDragged(this::onDrag);
    }

    public void onPress(MouseEvent e) {
        Node n = findNode((Node) e.getSource());
        if (e.isControlDown()) selectmanager.toggle(n);
        else selectmanager.selectPrimary(n);
        refreshStatus();
        anchorX = e.getSceneX();
        anchorY = e.getSceneY();
        e.consume();
    }

    public void onDrag(MouseEvent e) {
        if (!e.isControlDown()) {
            Set<Node> selected = selectmanager.getSelected();
            if (!selected.isEmpty()) {
                double dx = e.getSceneX() - anchorX;
                double dy = e.getSceneY() - anchorY;
                for (Node n : selected) {
                    n.setTranslateX(n.getTranslateX() + dx);
                    n.setTranslateY(n.getTranslateY() + dy);
                }
                anchorX = e.getSceneX();
                anchorY = e.getSceneY();
            }
        }
        e.consume();
    }

    public Node findNode(Node n) {
        Node lastGroupOrShape = null;
        while (n != null && n != rootGroup) {
            if (n instanceof Shape3D || n instanceof Group) {
                lastGroupOrShape = n;
            }
            n = n.getParent();
        }
        return lastGroupOrShape;
    }

    public void refreshStatus() {
        int cnt = selectmanager.getSelected().size();
        if (cnt == 0) status.setText("Aucune sélection");
        else if (cnt == 1) {
            Node p = selectmanager.getPrimary();
            if (p instanceof Shape3D)
                status.setText("Sélection : " + ((Shape3DBase) p.getUserData()).getName());
            else {
                status.setText("Groupe de " + ((Group) p).getChildren().size() + " formes");
            }
        } else status.setText("Sélection multiple : " + cnt + " formes");
    }

    public void delete() {
        Node p = selectmanager.getPrimary();
        if (p != null) rootGroup.getChildren().remove(p);
        selectmanager.clearAll();
        refreshStatus();
    }

    public void group() {
        var sel = selectmanager.getSelected();
        if (sel.size() < 2) return;
        Group g = new Group();
        double avgX = sel.stream().mapToDouble(Node::getTranslateX).average().orElse(0);
        double avgY = sel.stream().mapToDouble(Node::getTranslateY).average().orElse(0);
        double avgZ = sel.stream().mapToDouble(Node::getTranslateZ).average().orElse(0);
        g.setTranslateX(avgX);
        g.setTranslateY(avgY);
        g.setTranslateZ(avgZ);
        for (Node n : sel) {
            rootGroup.getChildren().remove(n);
            n.setTranslateX(n.getTranslateX() - avgX);
            n.setTranslateY(n.getTranslateY() - avgY);
            n.setTranslateZ(n.getTranslateZ() - avgZ);
            g.getChildren().add(n);
        }
        rootGroup.getChildren().add(g);
        enableInteraction(g);
        selectmanager.clearAll();
        selectmanager.selectPrimary(g);
        refreshStatus();
    }

    public void ungroup() {
        Node p = selectmanager.getPrimary();
        if (!(p instanceof Group)) return;
        Group g = (Group) p;
        double gx = g.getTranslateX(), gy = g.getTranslateY(), gz = g.getTranslateZ();
        List<Node> children = List.copyOf(g.getChildren());
        rootGroup.getChildren().remove(g);
        for (Node c : children) {
            c.setTranslateX(c.getTranslateX() + gx);
            c.setTranslateY(c.getTranslateY() + gy);
            c.setTranslateZ(c.getTranslateZ() + gz);
            rootGroup.getChildren().add(c);
            enableInteraction(c);
        }
        selectmanager.clearAll();
        refreshStatus();
    }

    public void scale(double f) {
        for (Node n : selectmanager.getSelected()) {
            n.setScaleX(n.getScaleX() * f);
            n.setScaleY(n.getScaleY() * f);
            n.setScaleZ(n.getScaleZ() * f);
        }
    }

    public void handleKeyboard(Scene scene) {
        scene.setOnKeyPressed(e -> {
            Set<Node> selected = selectmanager.getSelected();
            if (selected.isEmpty()) return;

            if (e.getCode() == KeyCode.DELETE) {
                delete();
                return;
            }

            double delta = 10;
            switch (e.getCode()) {
                case W -> selected.forEach(n -> n.setTranslateY(n.getTranslateY() - delta));
                case S -> selected.forEach(n -> n.setTranslateY(n.getTranslateY() + delta));
                case A -> selected.forEach(n -> n.setTranslateX(n.getTranslateX() - delta));
                case D -> selected.forEach(n -> n.setTranslateX(n.getTranslateX() + delta));
            }

            if (e.getCode().isArrowKey()) {
                double ang = 10;
                for (Node p : selected) {
                    Point3D axis = getRotationAxis(e.getCode(), e.isShiftDown());
                    int direction = getRotationDirection(e.getCode(), e.isShiftDown());

                    Rotate rotation = findRotationByAxis(p, axis);
                    Bounds bounds = p.getBoundsInLocal();

                    if (rotation != null) {
                        rotation.setAngle(rotation.getAngle() + (ang * direction));
                    } else {
                        rotation = new Rotate(ang * direction,
                                bounds.getMinX() + bounds.getWidth() / 2,
                                bounds.getMinY() + bounds.getHeight() / 2,
                                bounds.getMinZ() + bounds.getDepth() / 2,
                                axis);
                        p.getTransforms().add(rotation);
                    }
                }
            }
        });
    }

    public Rotate findRotationByAxis(Node node, Point3D axis) {
        return (Rotate) node.getTransforms().stream()
                .filter(t -> t instanceof Rotate)
                .map(t -> (Rotate) t)
                .filter(r -> r.getAxis().equals(axis))
                .findFirst()
                .orElse(null);
    }

    public Point3D getRotationAxis(KeyCode code, boolean shiftDown) {
        if (shiftDown) return Rotate.Z_AXIS;
        return switch (code) {
            case LEFT, RIGHT -> Rotate.Y_AXIS;
            case UP, DOWN -> Rotate.X_AXIS;
            default -> Rotate.Y_AXIS;
        };
    }

    public int getRotationDirection(KeyCode code, boolean shiftDown) {
        if (shiftDown) return code == KeyCode.LEFT ? 1 : -1;
        return switch (code) {
            case RIGHT, DOWN -> 1;
            case LEFT, UP -> -1;
            default -> 1;
        };
    }

    public void exportModel() {
        try {
            FileChooser fileChooser = new FileChooser();
            fileChooser.setTitle("Save 3D Model");
            fileChooser.getExtensionFilters().addAll(
                    new FileChooser.ExtensionFilter("Wavefront OBJ", "*.obj")
            );

            java.io.File objFile = fileChooser.showSaveDialog(null);
            if (objFile == null) return;

            String baseName = objFile.getName().replaceFirst("[.][^.]+$", "");
            File mtlFile = new File(objFile.getParent(), baseName + ".mtl");

            try (PrintWriter objWriter = new PrintWriter(objFile);
                 PrintWriter mtlWriter = new PrintWriter(mtlFile)) {

                ModelExporter exporter = new ModelExporter(objWriter, mtlFile);
                exporter.exportScene(rootGroup);
            }
        } catch (Exception e) {
            showExportError(e);
        }
    }

    public void showExportError(Exception e) {
        String stackTrace = Arrays.stream(e.getStackTrace())
                .limit(5)
                .map(StackTraceElement::toString)
                .collect(Collectors.joining("\n"));

        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("Export Error");
        alert.setHeaderText("Failed to export model");
        alert.setContentText("Error: " + e.getMessage() + "\n\nStack trace:\n" + stackTrace);
        alert.setResizable(true);
        alert.showAndWait();
    }

    public static double randX() { return Math.random() * 400 - 200; }
    public static  double randY() { return Math.random() * 200 - 100; }

    private final PhongMaterial highlightMaterial = new PhongMaterial(Color.YELLOW);
    private final Glow highlightEffect = new Glow(0.7);

    private final Set<Node> selected = new HashSet<>();
    private Node primary = null;

    public void toggle(Node node) {
        if (selected.contains(node)) {
            deselect(node);
        } else {
            select(node);
            if (primary == null) primary = node;
        }
    }



    public void selectPrimary(Node node) {
        clearAll();
        select(node);
        primary = node;
    }

    private void select(Node node) {
        applyHighlight(node);
        selected.add(node);
    }

    private void deselect(Node node) {
        removeHighlight(node);
        selected.remove(node);
        if (node == primary) {
            primary = selected.isEmpty() ? null : selected.iterator().next();
        }
    }

    public void clearAll() {
        for (Node n : new HashSet<>(selected)) {
            removeHighlight(n);
        }
        selected.clear();
        primary = null;
    }

    private void applyHighlight(Node node) {
        if (node instanceof Shape3D) {
            Shape3D s = (Shape3D) node;
            Shape3DBase base = (Shape3DBase) s.getUserData();
            base.setOriginalMaterial(s.getMaterial());
            s.setMaterial(highlightMaterial);
            s.setEffect(highlightEffect);
        } else if (node instanceof Group) {
            for (Node c : ((Group) node).getChildren()) applyHighlight(c);
        }
    }

    private void removeHighlight(Node node) {
        if (node instanceof Shape3D) {
            Shape3D s = (Shape3D) node;
            Shape3DBase base = (Shape3DBase) s.getUserData();
            s.setMaterial(base.getOriginalMaterial());
            s.setEffect(null);
        } else if (node instanceof Group) {
            for (Node c : ((Group) node).getChildren()) removeHighlight(c);
        }
    }


    public Set<Node> getSelected() { return new HashSet<>(selected); }
    public Node getPrimary() { return primary; }



}