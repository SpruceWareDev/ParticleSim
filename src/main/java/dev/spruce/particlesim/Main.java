package dev.spruce.particlesim;

import dev.spruce.particlesim.particle.Particle;

import java.lang.reflect.Parameter;
import java.util.ArrayList;
import java.util.List;

import static com.raylib.Colors.*;
import static com.raylib.Raylib.*;

public class Main {

    public static final double MAX_MASS = 50;
    public static final int MAX_PARTICLE_RADIUS = 30;

    private static List<Particle> particles;

    public static void main(String[] args) {
        InitWindow(1000, 1000, "ParticleSim");
        SetTargetFPS(120);

        particles = new ArrayList<>();

        spawnParticles(1, MAX_MASS, 1, 1);
        spawnParticles(5, MAX_MASS / 1.5, 1, 1);
        spawnParticles(20, MAX_MASS / 5, 1, 1);
        spawnParticles(200, MAX_MASS / 10, 1, 1);

        while (!WindowShouldClose()) {
            //Apply a force that makes all particles attracted to each other
            calculateForces();
            for (Particle p : particles) {
                p.update(GetFrameTime() * 60);
            }

            // Make sure particles stay within the window
            for (Particle p : particles) {
                if (p.getX() < 0) {
                    p.setX(0);
                    p.setVx(0);
                } else if (p.getX() > GetScreenWidth()) {
                    p.setX(GetScreenWidth());
                    p.setVx(0);
                }
                if (p.getY() < 0) {
                    p.setY(0);
                    p.setVy(0);
                } else if (p.getY() > GetScreenHeight()) {
                    p.setY(GetScreenHeight());
                    p.setVy(0);
                }
            }

            BeginDrawing();
            ClearBackground(BLACK);

            for (Particle p : particles) {
                DrawCircle((int) p.getX(), (int) p.getY(), calculateCircleRadius(p), p.getColor());
            }
            
            DrawFPS(20, 20);
            EndDrawing();
        }
        CloseWindow();
    }

    private static int calculateCircleRadius(Particle particle) {
        return (int) ((particle.getMass() / MAX_MASS) * MAX_PARTICLE_RADIUS);
    }

    private static void calculateForces() {
        for (int i = 0; i < particles.size(); i++) {
            Particle p1 = particles.get(i);
            for (int j = 0; j < particles.size(); j++) {
                if (i == j) continue;
                Particle p2 = particles.get(j);

                double dx = p2.getX() - p1.getX();
                double dy = p2.getY() - p1.getY();
                double distance = Math.sqrt(dx * dx + dy * dy);
                if (distance <= calculateCircleRadius(p1) + calculateCircleRadius(p2))
                    distance = calculateCircleRadius(p1) + calculateCircleRadius(p2);

                // Calculate attraction force
                double netForce = getNetForce(p1, p2, distance);

                // Apply the net force
                double fx = netForce * dx / distance;
                double fy = netForce * dy / distance;
                p1.applyForce(fx, fy);
            }
        }
    }

    private static double getNetForce(Particle p1, Particle p2, double distance) {
        double attractionForce = (p1.getAttractionStrength() * p2.getAttractionStrength()) / (distance);

        // Calculate repulsion force
        double repulsionForce = (p1.getRepulsionStrength() * p2.getRepulsionStrength()) / (distance);

        // Net force (attraction - repulsion)
        double netForce = attractionForce - repulsionForce;

        // Apply gravitational pull based on mass
        double massForce =  (p1.getMass() * p2.getMass()) / (distance * distance) * 0.1;
        if (massForce > 10) massForce = 10;
        netForce += massForce;
        return netForce;
    }

    private static void spawnParticles(int count, double mass, int attractionStrength, int repulsionStrength) {
        for (int i = 0; i < count; i++) {
            Particle p = new Particle(Math.random() * 800, Math.random() * 800, mass);
            p.setAttractionStrength(attractionStrength);
            p.setRepulsionStrength(repulsionStrength);
            particles.add(p);
        }
    }
}