package com.example.modellingapp.A2DO.src.shapes;

import com.example.modellingapp.A2DO.src.shapes.Shape3DBase;
import javafx.scene.paint.Color;
import javafx.scene.paint.PhongMaterial;
import javafx.scene.shape.Cylinder;


public class Cylinder3D extends Shape3DBase {

    public Cylinder3D(double x, double y, double z) {
        Cylinder cylinder = new Cylinder(50, 120);
        cylinder.setMaterial(new PhongMaterial(Color.LIGHTGREEN));
        this.shape = cylinder;
        this.name = "Cylindre";
        this.shape.setUserData(this);
        setPosition(x, y, z);

    }
}
