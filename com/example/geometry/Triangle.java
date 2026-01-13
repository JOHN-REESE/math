package com.example.geometry;

public class Triangle {
    public final Vector3D v1, v2, v3;

    public Triangle(Vector3D v1, Vector3D v2, Vector3D v3) {
        this.v1 = v1;
        this.v2 = v2;
        this.v3 = v3;
    }

    public double getArea() {
        Vector3D edge1 = Vector3D.subtract(v2, v1);
        Vector3D edge2 = Vector3D.subtract(v3, v1);
        Vector3D crossProduct = Vector3D.cross(edge1, edge2);
        return 0.5 * crossProduct.magnitude();
    }
}
