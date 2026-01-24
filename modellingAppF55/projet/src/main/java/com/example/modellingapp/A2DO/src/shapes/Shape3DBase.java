package com.example.modellingapp.A2DO.src.shapes;

import javafx.scene.paint.Material;
import javafx.scene.shape.Shape3D;


public abstract class Shape3DBase {
    protected Shape3D shape;
    protected String name;
    private Material originalMaterial;

    public Material getOriginalMaterial() {
        return originalMaterial;
    }


    public void setOriginalMaterial(Material material) {
        this.originalMaterial = material;
    }


    public String getName() {
        return name;
    }


    public Shape3D getShape() {
        return shape;
    }

    protected void setPosition(double x, double y, double z) {
        shape.setTranslateX(x);
        shape.setTranslateY(y);
        shape.setTranslateZ(z);
    }
}
