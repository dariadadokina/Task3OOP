package com.cgvsu.affinetransformation;

import com.cgvsu.math.Vector3f;
import com.cgvsu.model.Model;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;


class AffineTransformationTest {

    @Test
    public void testScale() {
        Model model = new Model();
        model.vertices.add(new Vector3f(1.0f, 2.0f, 3.0f));

        AffineTransformation.scale(model, 2.0f, 3.0f, 4.0f);

        Vector3f result = model.getVertices().get(0);
        Vector3f expected = new Vector3f(2.0f, 6.0f, 12.0f);

        Assertions.assertEquals(expected.getX(), result.getX(), 0.0001f);
        Assertions.assertEquals(expected.getY(), result.getY(), 0.0001f);
        Assertions.assertEquals(expected.getZ(), result.getZ(), 0.0001f);
    }

    @Test
    public void testTranslate() {
        Model model = new Model();
        model.vertices.add(new Vector3f(1.0f, 2.0f, 3.0f));

        AffineTransformation.translate(model, 5.0f, -2.0f, 3.0f);

        Vector3f result = model.getVertices().get(0);
        Vector3f expected = new Vector3f(6.0f, 0.0f, 6.0f);

        Assertions.assertEquals(expected.getX(), result.getX(), 0.0001f);
        Assertions.assertEquals(expected.getY(), result.getY(), 0.0001f);
        Assertions.assertEquals(expected.getZ(), result.getZ(), 0.0001f);
    }

    @Test
    public void testRotateX() {
        Model model = new Model();
        model.vertices.add(new Vector3f(0.0f, 1.0f, 0.0f));

        AffineTransformation.rotateX(model, 90.0f);

        Vector3f result = model.getVertices().get(0);
        Assertions.assertEquals(0.0f, result.getX(), 0.0001f);
        Assertions.assertEquals(0.0f, result.getY(), 0.0001f);
        Assertions.assertTrue(Math.abs(result.getZ()) > 0.999f);
    }

    @Test
    public void testRotateY() {
        Model model = new Model();
        model.vertices.add(new Vector3f(0.0f, 0.0f, 1.0f));
        AffineTransformation.rotateY(model, 90.0f);

        Vector3f result = model.getVertices().get(0);
        Assertions.assertEquals(1.0f, result.getX(), 0.0001f);
        Assertions.assertEquals(0.0f, result.getY(), 0.0001f);
        Assertions.assertEquals(0.0f, result.getZ(), 0.0001f);
    }

    @Test
    public void testMultipleVertices() {
        Model model = new Model();
        model.vertices.add(new Vector3f(1.0f, 0.0f, 0.0f));
        model.vertices.add(new Vector3f(0.0f, 1.0f, 0.0f));
        model.vertices.add(new Vector3f(0.0f, 0.0f, 1.0f));

        AffineTransformation.scale(model, 2.0f, 2.0f, 2.0f);

        Assertions.assertEquals(3, model.getVertices().size());
        Assertions.assertEquals(2.0f, model.getVertices().get(0).getX(), 0.0001f);
        Assertions.assertEquals(2.0f, model.getVertices().get(1).getY(), 0.0001f);
        Assertions.assertEquals(2.0f, model.getVertices().get(2).getZ(), 0.0001f);
    }
}