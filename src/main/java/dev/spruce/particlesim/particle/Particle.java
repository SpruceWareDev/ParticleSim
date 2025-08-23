package dev.spruce.particlesim.particle;

import com.raylib.Raylib;
import dev.spruce.particlesim.Main;

public class Particle {

    private double x, y;
    private double vx, vy;
    private double ax, ay;
    private double mass;

    private double attractionStrength = 10;
    private double repulsionStrength = 10;

    private Raylib.Color color;

    public Particle(double x, double y, double mass) {
        this.x = x;
        this.y = y;
        this.mass = mass;
        this.vx = 0;
        this.vy = 0;
        this.ax = 0;
        this.ay = 0;
        this.color = Raylib.ColorFromHSV((float)((mass / Main.MAX_MASS) * 180), 0.8f, 0.9f);
    }

    public void applyForce(double fx, double fy) {
        this.ax += fx / mass;
        this.ay += fy / mass;
    }

    public void update(double dt) {
        vx += ax;
        vy += ay;
        x += vx * dt;
        y += vy * dt;
        ax = 0;
        ay = 0;
    }

    public double getX() {
        return x;
    }

    public void setX(double x) {
        this.x = x;
    }

    public double getY() {
        return y;
    }

    public void setY(double y) {
        this.y = y;
    }

    public double getVx() {
        return vx;
    }

    public void setVx(double vx) {
        this.vx = vx;
    }

    public double getVy() {
        return vy;
    }

    public void setVy(double vy) {
        this.vy = vy;
    }

    public double getAx() {
        return ax;
    }

    public void setAx(double ax) {
        this.ax = ax;
    }

    public double getAy() {
        return ay;
    }

    public void setAy(double ay) {
        this.ay = ay;
    }

    public double getMass() {
        return mass;
    }

    public void setMass(double mass) {
        this.mass = mass;
    }

    public Raylib.Color getColor() {
        return color;
    }

    public double getAttractionStrength() {
        return attractionStrength;
    }

    public void setAttractionStrength(double attractionStrength) {
        this.attractionStrength = attractionStrength;
    }

    public double getRepulsionStrength() {
        return repulsionStrength;
    }

    public void setRepulsionStrength(double repulsionStrength) {
        this.repulsionStrength = repulsionStrength;
    }
}
