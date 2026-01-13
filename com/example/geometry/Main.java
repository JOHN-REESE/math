package com.example.geometry;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        if (args.length == 0) {
            System.out.println("Usage: java com.example.geometry.Main <path_to_obj_file>");
            return;
        }

        try {
            Mesh mesh = loadFromObjFile(args[0]);
            System.out.println("Surface Area: " + mesh.getSurfaceArea());
            System.out.println("Volume: " + mesh.getVolume());
        } catch (IOException e) {
            System.err.println("Error reading file: " + e.getMessage());
        }
    }

    public static Mesh loadFromObjFile(String filename) throws IOException {
        List<Vector3D> vertices = new ArrayList<>();
        List<Triangle> triangles = new ArrayList<>();

        try (BufferedReader reader = new BufferedReader(new FileReader(filename))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split("\\s+");
                switch (parts[0]) {
                    case "v":
                        double x = Double.parseDouble(parts[1]);
                        double y = Double.parseDouble(parts[2]);
                        double z = Double.parseDouble(parts[3]);
                        vertices.add(new Vector3D(x, y, z));
                        break;
                    case "f":
                        // OBJ format is 1-based, so we subtract 1 for 0-based indexing
                        int v1Index = Integer.parseInt(parts[1].split("/")[0]) - 1;
                        int v2Index = Integer.parseInt(parts[2].split("/")[0]) - 1;
                        int v3Index = Integer.parseInt(parts[3].split("/")[0]) - 1;

                        Vector3D v1 = vertices.get(v1Index);
                        Vector3D v2 = vertices.get(v2Index);
                        Vector3D v3 = vertices.get(v3Index);
                        triangles.add(new Triangle(v1, v2, v3));
                        break;
                }
            }
        }

        return new Mesh(triangles);
    }
}
