package com.cgvsu.affinetransformation;

import com.cgvsu.math.*;
import com.cgvsu.model.Model;
import java.util.List;

public class AffineTransformation {

    //Масштабирование
    public static void scale(Model model, float sx, float sy, float sz) {
        Matrix4x4 scaleMatrix = Matrix4x4.createScaleMatrix(sx, sy, sz);
        applyTransformation(model, scaleMatrix);
    }

    // Поворот вокруг x
    public static void rotateX(Model model, float angle) {
        float radians = (float) Math.toRadians(angle);
        Matrix4x4 rotationMatrix = Matrix4x4.createRotationXMatrix(radians);
        applyTransformation(model, rotationMatrix);
    }

    //Поворот y
    public static void rotateY(Model model, float angle) {
        float radians = (float) Math.toRadians(angle);
        Matrix4x4 rotationMatrix = Matrix4x4.createRotationYMatrix(radians);
        applyTransformation(model, rotationMatrix);
    }

    //Поворот z
    public static void rotateZ(Model model, float angle) {
        float radians = (float) Math.toRadians(angle);
        Matrix4x4 rotationMatrix = Matrix4x4.createRotationZMatrix(radians);
        applyTransformation(model, rotationMatrix);
    }

    // перенос
    public static void translate(Model model, float tx, float ty, float tz) {
        Matrix4x4 translationMatrix = Matrix4x4.createTranslationMatrix(tx, ty, tz);
        applyTransformation(model, translationMatrix);
    }
    //применение матрицы к модели
    private static void applyTransformation(Model model, Matrix4x4 transformationMatrix) {
        List<Vector3f> vertices = model.getVertices();

        for (int i = 0; i < vertices.size(); i++) {
            Vector4f vertex4D = new Vector4f(vertices.get(i));
            Vector4f transformed4D = transformationMatrix.multiply(vertex4D);
            Vector3f transformed3D = transformed4D.toVector3f();
            vertices.set(i, transformed3D);
        }
    }

}