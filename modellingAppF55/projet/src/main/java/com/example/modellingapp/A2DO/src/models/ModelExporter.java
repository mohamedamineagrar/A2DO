package com.example.modellingapp.A2DO.src.models;

import com.example.modellingapp.A2DO.src.shapes.Cone3D;
import com.example.modellingapp.A2DO.src.shapes.Cube3D;
import com.example.modellingapp.A2DO.src.shapes.Cylinder3D;
import javafx.scene.*;
import javafx.scene.paint.Color;
import javafx.scene.paint.PhongMaterial;
import javafx.scene.shape.*;
import javafx.scene.transform.*;
import javafx.geometry.Point3D;


import java.io.*;
import java.util.*;

public class ModelExporter {
    private int vertexOffset = 1;
    private int materialIndex = 0;
    private final PrintWriter objWriter;
    private PrintWriter mtlWriter;
    private final Map<Color, String> materials = new HashMap<>();
    private final Map<Node, String> objectNames = new HashMap<>();
    private int objectCounter = 1;

    public ModelExporter(PrintWriter objWriter, File mtlFile) throws IOException {
        this.objWriter = objWriter;
        this.mtlWriter = new PrintWriter(mtlFile);
        writeHeaders();
    }

    private void writeHeaders() {
        objWriter.println("# Exported from 3D Shape Selector");
        objWriter.println("mtllib " + getMtlFileName());

        mtlWriter.println("# Material library");
    }

    public void exportScene(Group rootGroup) {
        exportNode(rootGroup, "", 0);
        closeResources();
    }

    private void exportNode(Node node, String parentPath, int depth) {
        if (node instanceof Group) {
            String groupName = "Group_" + objectCounter++;
            String newPath = parentPath.isEmpty() ? groupName : parentPath + "/" + groupName;
            objWriter.println("g " + newPath);
            objWriter.println("s off");

            for (Node child : ((Group) node).getChildren()) {
                exportNode(child, newPath, depth + 1);
            }
        }
        else if (node instanceof Shape3D) {
            Shape3D shape = (Shape3D) node;
            String objectName = "Object_" + objectCounter++;
            objectNames.put(node, objectName);

            objWriter.println("o " + objectName);
            handleMaterials(shape);
            exportShapeGeometry(shape);
        }
    }

    private void handleMaterials(Shape3D shape) {
        if (shape.getMaterial() instanceof PhongMaterial) {
            PhongMaterial mat = (PhongMaterial) shape.getMaterial();
            Color color = (Color) mat.getDiffuseColor();

            if (!materials.containsKey(color)) {
                String mtlName = "material_" + materialIndex++;
                materials.put(color, mtlName);

                mtlWriter.printf("newmtl %s%n", mtlName);
                mtlWriter.printf("Kd %.3f %.3f %.3f%n",
                        color.getRed(), color.getGreen(), color.getBlue());
                mtlWriter.printf("d %.3f%n", color.getOpacity());
            }

            objWriter.println("usemtl " + materials.get(color));
        }
    }

    private void exportShapeGeometry(Shape3D shape) {
        try {
            List<Point3D> vertices = getShapeVertices(shape);
            List<int[]> faces = getShapeFaces(shape);

            writeVertices(shape, vertices);
            writeFaces(faces);
            vertexOffset += vertices.size(); // Correct increment
        } catch (UnsupportedShapeException e) {

        }
    }

    private void writeFaces(List<int[]> faces) {
        for (int[] face : faces) {
            objWriter.print("f");
            for (int index : face) {
                objWriter.printf(" %d", vertexOffset + index);
            }
            objWriter.println();
        }}

    private List<Point3D> getShapeVertices(Shape3D shape) throws UnsupportedShapeException {
        Object userData = shape.getUserData();

        if (userData instanceof Cube3D) {
            return getCubeVertices((Cube3D) userData);
        } else if (userData instanceof Cylinder3D) {
            return getCylinderVertices((Cylinder3D) userData);
        } else if (userData instanceof Cone3D) {
            return getConeVertices((Cone3D) userData);
        }
        throw new UnsupportedShapeException(shape.getClass().getSimpleName());
    }

    // Vertex generation methods for each shape type


    private void writeVertices(Shape3D shape, List<Point3D> localVertices) {
        Transform transform = shape.getLocalToSceneTransform();
        objWriter.println("# Vertices for " + objectNames.get(shape));

        for (Point3D local : localVertices) {
            try {
                Point3D world = transform.transform(local);
                objWriter.printf("v %.6f %.6f %.6f%n",
                        world.getX(),
                        world.getY(),
                        world.getZ()
                );
            } catch (Exception e) {
                System.err.println("Error transforming vertex: " + local);
                e.printStackTrace();
            }
        }
    }

    private void closeResources() {
        objWriter.close();
        mtlWriter.close();
    }

    private String getMtlFileName() {
        return "materials.mtl";
    }

    private static class UnsupportedShapeException extends Exception {
        public UnsupportedShapeException(String shapeType) {
            super("Shape type not supported: " + shapeType);
        }
    }
    private List<Point3D> getCubeVertices(Cube3D cube) {
        Box box = (Box) cube.getShape();
        double w = box.getWidth();
        double h = box.getHeight();
        double d = box.getDepth();

        return List.of(
                new Point3D(-w/2, -h/2, -d/2),
                new Point3D(w/2, -h/2, -d/2),
                new Point3D(w/2, h/2, -d/2),
                new Point3D(-w/2, h/2, -d/2),
                new Point3D(-w/2, -h/2, d/2),
                new Point3D(w/2, -h/2, d/2),
                new Point3D(w/2, h/2, d/2),
                new Point3D(-w/2, h/2, d/2)
        );
    }

    private List<Point3D> getCylinderVertices(Cylinder3D cylinder) {
        Cylinder cyl = (Cylinder) cylinder.getShape();
        double radius = cyl.getRadius();
        double height = cyl.getHeight();
        int divisions = 32;
        List<Point3D> vertices = new ArrayList<>();

        // Bottom center
        vertices.add(new Point3D(0, 0, -height/2));
        // Top center
        vertices.add(new Point3D(0, 0, height/2));

        for (int i = 0; i < divisions; i++) {
            double theta = 2 * Math.PI * i / divisions;
            double x = radius * Math.cos(theta);
            double y = radius * Math.sin(theta);
            // Bottom ring
            vertices.add(new Point3D(x, y, -height/2));
            // Top ring
            vertices.add(new Point3D(x, y, height/2));
        }

        return vertices;
    }

    private List<Point3D> getConeVertices(Cone3D cone) throws UnsupportedShapeException {
        try {
            MeshView meshView = (MeshView) cone.getShape();
            TriangleMesh mesh = (TriangleMesh) meshView.getMesh();
            float[] points = mesh.getPoints().toArray(new float[0]);

            System.out.println("Cone mesh points: " + Arrays.toString(points));

            List<Point3D> vertices = new ArrayList<>();
            for (int i = 0; i < points.length; i += 3) {
                if (i + 2 >= points.length) {
                    throw new UnsupportedShapeException("Invalid cone mesh structure");
                }
                vertices.add(new Point3D(
                        points[i],
                        points[i+1],
                        points[i+2]
                ));
            }
            return vertices;
        } catch (Exception e) {
            throw new UnsupportedShapeException("Invalid cone mesh: " + e.getMessage());
        }
    }

    // Face generation method (called from exportShapeGeometry)
    private List<int[]> getShapeFaces(Shape3D shape) throws UnsupportedShapeException {
        Object userData = shape.getUserData();

        if (userData instanceof Cube3D) {
            return getCubeFaces();
        } else if (userData instanceof Cylinder3D) {
            return getCylinderFaces();
        } else if (userData instanceof Cone3D) {
            return getConeFaces();
        }
        throw new UnsupportedShapeException(shape.getClass().getSimpleName());
    }

    private List<int[]> getCubeFaces() {
        // Cube faces (12 triangles)
        return List.of(
                new int[]{0, 1, 2}, new int[]{2, 3, 0},  // Front
                new int[]{4, 5, 6}, new int[]{6, 7, 4},  // Back
                new int[]{0, 3, 7}, new int[]{7, 4, 0},  // Left
                new int[]{1, 5, 6}, new int[]{6, 2, 1},  // Right
                new int[]{0, 1, 5}, new int[]{5, 4, 0},  // Bottom
                new int[]{2, 3, 7}, new int[]{7, 6, 2}   // Top
        );
    }

    private List<int[]> getCylinderFaces() {
        List<int[]> faces = new ArrayList<>();
        int divisions = 32;

        // Bottom cap
        for (int i = 0; i < divisions; i++) {
            int next = (i + 1) % divisions;
            faces.add(new int[]{0, 2 + i*2, 2 + next*2});
        }

        // Top cap
        for (int i = 0; i < divisions; i++) {
            int next = (i + 1) % divisions;
            faces.add(new int[]{1, 3 + i*2, 3 + next*2});
        }

        // Sides
        for (int i = 0; i < divisions; i++) {
            int next = (i + 1) % divisions;
            faces.add(new int[]{2 + i*2, 2 + next*2, 3 + next*2});
            faces.add(new int[]{3 + next*2, 3 + i*2, 2 + i*2});
        }

        return faces;
    }

    private List<int[]> getConeFaces() {
        int segments = 32;
        List<int[]> faces = new ArrayList<>();

        // Base faces (connect base center to perimeter)
        for (int i = 0; i < segments; i++) {
            int next = (i + 1) % segments;
            faces.add(new int[]{0, 2 + i, 2 + next});
        }

        // Side faces (connect perimeter to tip)
        for (int i = 0; i < segments; i++) {
            int next = (i + 1) % segments;
            faces.add(new int[]{2 + i, 2 + next, 1});
        }

        return faces;
    }
}