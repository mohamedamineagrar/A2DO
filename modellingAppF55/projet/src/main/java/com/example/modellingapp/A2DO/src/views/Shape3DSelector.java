package com.example.modellingapp.A2DO.src.views;

import com.example.modellingapp.A2DO.src.models.ModelExporter;
import com.example.modellingapp.A2DO.src.models.SelectionManager;
import com.example.modellingapp.A2DO.src.shapes.Cone3D;
import com.example.modellingapp.A2DO.src.shapes.Cube3D;
import com.example.modellingapp.A2DO.src.shapes.Cylinder3D;
import com.example.modellingapp.A2DO.src.shapes.Shape3DBase;
import javafx.animation.PauseTransition;
import javafx.application.Application;
import javafx.geometry.Bounds;
import javafx.geometry.Insets;
import javafx.geometry.Point3D;
import javafx.geometry.Pos;
import javafx.scene.*;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.effect.Effect;
import javafx.scene.effect.Glow;
import javafx.scene.input.KeyCode;
import javafx.scene.input.MouseEvent;
import javafx.scene.input.ScrollEvent;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.paint.Material;
import javafx.scene.paint.PhongMaterial;
import javafx.scene.shape.Shape3D;
import javafx.scene.transform.Rotate;
import javafx.stage.FileChooser;
import javafx.stage.Stage;
import javafx.util.Duration;

import java.io.File;
import java.io.PrintWriter;
import java.util.*;
import java.util.stream.Collectors;
import java.io.File;
import java.io.PrintWriter;
import java.util.*;
import java.util.stream.Collectors;

public class Shape3DSelector{


    private final Group rootGroup = new Group();
    private final SelectionManager selectmanager = new SelectionManager();
    private Label status;
    private double anchorX, anchorY;

    public VBox createSelectorContainer() {
        VBox container = new VBox();
        container.setSpacing(5);
        container.setPadding(new Insets(0));
        container.setAlignment(Pos.CENTER);


        SubScene subScene = create3DScene();
        HBox toolbar = createToolbar();
        container.getChildren().addAll(subScene, toolbar);
        return container;
    }
    public SubScene create3DScene() {
        SubScene sub = new SubScene(rootGroup, 800, 550, true, SceneAntialiasing.BALANCED);
        sub.setFill(Color.LIGHTGRAY);
        PerspectiveCamera cam = new PerspectiveCamera(true);
        cam.setTranslateZ(-1000);
        cam.setNearClip(0.1);
        cam.setFarClip(5000);
        Rotate rx = new Rotate(0, Rotate.X_AXIS);
        Rotate ry = new Rotate(0, Rotate.Y_AXIS);
        cam.getTransforms().addAll(ry, rx);
        sub.setCamera(cam);

        sub.setOnMouseDragged(e -> {
            if (e.isSecondaryButtonDown()) {
                ry.setAngle(ry.getAngle() + e.getX() / 10);
                rx.setAngle(rx.getAngle() - e.getY() / 10);
            }
        });

        sub.addEventHandler(ScrollEvent.SCROLL, e -> {
            Set<Node> selected = selectmanager.getSelected();
            if (selected.isEmpty()) return;

            if (!e.isControlDown() && !e.isShiftDown()) {
                cam.setTranslateZ(cam.getTranslateZ() + e.getDeltaY() * 2);
                e.consume();
                return;
            }

            if (e.isControlDown()) {
                double delta = e.getDeltaY() * 0.5;
                Rotate rotation;
                if (e.isShiftDown()) {
                    rotation = new Rotate(delta, Rotate.X_AXIS);
                } else {
                    rotation = new Rotate(delta, Rotate.Y_AXIS);
                }

                for (Node node : selected) {
                    rotation.setPivotX(node.getBoundsInLocal().getWidth() / 2);
                    rotation.setPivotY(node.getBoundsInLocal().getHeight() / 2);
                    rotation.setPivotZ(node.getBoundsInLocal().getDepth() / 2);
                    node.getTransforms().add(rotation);
                }
                applyRotationFlash();
                e.consume();
            }
        });

        sub.setFocusTraversable(true);

        sub.setOnKeyPressed(e -> {
            Set<Node> selected = selectmanager.getSelected();
            if (selected.isEmpty()) return;

            // Handle deletion
            if (e.getCode() == KeyCode.DELETE) {
                delete();
                return;
            }

            // Handle translation
            double delta = 10;
            switch (e.getCode()) {
                case W -> selected.forEach(n -> n.setTranslateY(n.getTranslateY() - delta));
                case S -> selected.forEach(n -> n.setTranslateY(n.getTranslateY() + delta));
                case A -> selected.forEach(n -> n.setTranslateX(n.getTranslateX() - delta));
                case D -> selected.forEach(n -> n.setTranslateX(n.getTranslateX() + delta));
            }

            // Handle rotation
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
                                bounds.getMinX() + bounds.getWidth()/2,
                                bounds.getMinY() + bounds.getHeight()/2,
                                bounds.getMinZ() + bounds.getDepth()/2,
                                axis);
                        p.getTransforms().add(rotation);
                    }
                }
            }
        });
        return sub;
    }

    public void applyRotationFlash() {
        PhongMaterial flashMaterial = new PhongMaterial(Color.GOLD);
        Glow flashGlow = new Glow(0.9);
        Set<Node> selected = selectmanager.getSelected();

        Map<Node, Material> originalMaterials = new HashMap<>();
        Map<Node, Effect> originalEffects = new HashMap<>();

        for (Node node : selected) {
            applyFlashToNode(node, flashMaterial, flashGlow, originalMaterials, originalEffects);
        }

        PauseTransition flash = new PauseTransition(Duration.millis(150));
        flash.setOnFinished(event -> {
            for (Node node : selected) {
                revertFlashFromNode(node, originalMaterials, originalEffects);
            }
        });
        flash.play();
    }

    public void applyFlashToNode(Node node, PhongMaterial material, Glow glow,
                                  Map<Node, Material> materials, Map<Node, Effect> effects) {
        if (node instanceof Group) {
            for (Node child : ((Group) node).getChildren()) {
                applyFlashToNode(child, material, glow, materials, effects);
            }
        } else if (node instanceof Shape3D shape) {
            materials.put(node, shape.getMaterial());
            effects.put(node, shape.getEffect());
            shape.setMaterial(material);
            shape.setEffect(glow);
        }
    }

    public void revertFlashFromNode(Node node, Map<Node, Material> materials, Map<Node, Effect> effects) {
        if (node instanceof Group) {
            for (Node child : ((Group) node).getChildren()) {
                revertFlashFromNode(child, materials, effects);
            }
        } else if (node instanceof Shape3D shape) {
            shape.setMaterial(materials.get(node));
            shape.setEffect(effects.get(node));
        }
    }

    public HBox createToolbar() {
        Button cube = new Button("Cube"); cube.setOnAction(e -> add(new Cube3D(randX(), randY(), 0)));
        Button cyl = new Button("Cylindre"); cyl.setOnAction(e -> add(new Cylinder3D(randX(), randY(), 0)));
        Button cone = new Button("Cône"); cone.setOnAction(e -> add(new Cone3D(randX(), randY(), 0)));
        Button del = new Button("Supprimer"); del.setOnAction(e -> delete());
        Button grp = new Button("Grouper"); grp.setOnAction(e -> group());
        Button ungrp = new Button("Dégrouper"); ungrp.setOnAction(e -> ungroup());
        Button zoomIn = new Button("+"); zoomIn.setOnAction(e -> scale(1.1));
        Button zoomOut = new Button("-"); zoomOut.setOnAction(e -> scale(0.9));
        Button exportBtn = new Button("Export");
        exportBtn.setOnAction(e -> exportModel());

        status = new Label("Aucune sélection");
        HBox box = new HBox(10, cube, cyl, cone, del, grp, ungrp, zoomIn, zoomOut, status, exportBtn);
        box.setAlignment(Pos.CENTER);
        box.setPadding(new Insets(5));
        return box;
    }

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
                status.setText("Sélection : " + ((Shape3DBase) p.getUserData()).getName());
            else {
                status.setText("Groupe de " + ((Group) p).getChildren().size() + " formes");
            }
        } else status.setText("Sélection multiple : " + cnt + " formes");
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

            File objFile = fileChooser.showSaveDialog(null);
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

}
