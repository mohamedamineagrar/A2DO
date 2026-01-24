package com.example.modellingapp.A2DO.src.shapes;

import javafx.scene.paint.Color;
import javafx.scene.paint.PhongMaterial;
import javafx.scene.shape.MeshView;
import javafx.scene.shape.TriangleMesh;

public class Cone3D extends Shape3DBase {


    public Cone3D(double x, double y, double z) {
        MeshView cone = createCone(60, 120);
        this.shape = createCone(50, 120);
        cone.setMaterial(new PhongMaterial(Color.CORAL));
        this.name = "Cône";
        this.shape.setUserData(this);
        setPosition(x, y, z);
    }

    private MeshView createCone(float radius, float height) {
        int segments = 32;
        TriangleMesh mesh = new TriangleMesh();

        mesh.getPoints().addAll(0, 0, -height / 2, 0, 0, height / 2);
        for (int i = 0; i < segments; i++) {
            double angle = 2 * Math.PI * i / segments;
            float x = (float) (radius * Math.cos(angle));
            float y = (float) (radius * Math.sin(angle));
            mesh.getPoints().addAll(x, y, height / 2);
        }

        mesh.getTexCoords().addAll(0, 0);

        for (int i = 0; i < segments; i++) {
            int p1 = i + 2;
            int p2 = (i + 1) % segments + 2;
            mesh.getFaces().addAll(0, 0, p1, 0, p2, 0);
            mesh.getFaces().addAll(1, 0, p2, 0, p1, 0);
        }

        return new MeshView(mesh);
    }
}
