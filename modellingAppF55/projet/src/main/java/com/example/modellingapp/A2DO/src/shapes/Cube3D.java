package com.example.modellingapp.A2DO.src.shapes;

import com.example.modellingapp.A2DO.src.shapes.Shape3DBase;
import javafx.scene.paint.Color;
import javafx.scene.paint.PhongMaterial;
import javafx.scene.shape.Box;

public class Cube3D extends Shape3DBase {

    public Cube3D(double x, double y, double z) {
        Box cube = new Box(100, 100, 100);
        cube.setMaterial(new PhongMaterial(Color.CORNFLOWERBLUE));
        this.shape = cube;
        this.name = "Cube";
        this.shape.setUserData(this);
        setPosition(x, y, z);
    }
}
