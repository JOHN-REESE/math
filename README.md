# Irregular Geometric Solid Calculator

This Java program calculates the volume and surface area of an irregular geometric solid described in a Wavefront `.obj` file. The program represents the solid as a mesh of triangles and then calculates the total volume and surface area.

## How to Use

### 1. Prepare Your `.obj` File
You will need a `.obj` file that defines the geometry of your solid. The file should specify the vertices (`v`) and the triangular faces (`f`) of the mesh. A sample `cube.obj` is included in this repository.

### 2. Compile the Code
Navigate to the root directory of the project in your terminal and use the following command to compile the Java source files:

```bash
javac com/example/geometry/*.java
```

### 3. Run the Program
Once the code is compiled, you can run it from the root directory by providing the path to your `.obj` file as a command-line argument:

```bash
java com.example.geometry.Main <path_to_your_file.obj>
```

For example, to run the calculation on the provided `cube.obj` file, you would use:

```bash
java com.example.geometry.Main cube.obj
```

### Expected Output
When you run the program with the `cube.obj` file, you will see the following output, representing the surface area and volume of a unit cube:

```
Surface Area: 6.0
Volume: 1.0
```
