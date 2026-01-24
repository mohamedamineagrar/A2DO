package com.example.modellingapp.A2DO.src.models;

import com.example.modellingapp.A2DO.src.shapes.Shape3DBase;
import javafx.scene.Group;
import javafx.scene.Node;
import javafx.scene.effect.Glow;
import javafx.scene.paint.Color;
import javafx.scene.paint.PhongMaterial;
import javafx.scene.shape.Shape3D;

import java.util.HashSet;
import java.util.Set;

public class SelectionManager {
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