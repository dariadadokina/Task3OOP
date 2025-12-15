package com.cgvsu;

import com.cgvsu.affinetransformation.AffineTransformation;
import com.cgvsu.model.Model;
import com.cgvsu.objreader.ObjReader;
import com.cgvsu.objwriter.ObjWriter;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class Main {

    public static void main(String[] args)  throws IOException{

        String inputFilePath = "/Users/daradadokina/Developer/Java/ToPass/OOP/3DModels/Faceform/WrapBody.obj";
        Path fileName = Path.of(inputFilePath);
        String fileContent = Files.readString(fileName);

        System.out.println("Loading model...");
        Model model = ObjReader.read(fileContent);

        System.out.println("Before transformation:");
        printModelStats(model);

        AffineTransformation.rotateX(model, 45.0f);
        AffineTransformation.translate(model, 2.0f, 0.0f, 0.0f);
        AffineTransformation.scale(model, 1.5f, 1.5f, 1.5f);

        String outputFilePath = "/Users/daradadokina/Developer/Java/ToPass/OOP/3DModels/Faceform/WrapBody_transformed.obj";
        System.out.println("\nSaving transformed model to: " + outputFilePath);
        ObjWriter.write(model, outputFilePath);

        System.out.println("\nAfter transformation:");
        printModelStats(model);
    }

    private static void printModelStats(Model model) {
        System.out.println("Vertices: " + model.vertices.size());
        System.out.println("Texture vertices: " + model.textureVertices.size());
        System.out.println("Normals: " + model.normals.size());
        System.out.println("Polygons: " + model.polygons.size());
    }
}