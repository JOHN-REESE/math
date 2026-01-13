package com.example.geometry;

import java.util.List;

public class Mesh {
    private final List<Triangle> triangles;

    public Mesh(List<Triangle> triangles) {
        this.triangles = triangles;
    }

    public double getSurfaceArea() {
        double totalArea = 0;
        for (Triangle t : triangles) {
            totalArea += t.getArea();
        }
        return totalArea;
    }

    /**
     * Calculates the volume of the mesh using the Divergence Theorem.
     * The formula sums the signed volumes of the tetrahedra formed by each triangle
     * and the origin (0,0,0). The absolute value is taken to ensure a positive volume,
     * regardless of the triangle winding order.
     * Formula: V = (1/6) * |sum(v1 . (v2 x v3))| for all triangles.
     * @return The total volume of the mesh.
     */
    public double getVolume() {
        double totalVolume = 0;
        for (Triangle t : triangles) {
            totalVolume += t.v1.dot(Vector3D.cross(t.v2, t.v3));
        }
        return Math.abs(totalVolume / 6.0);
    }
}
