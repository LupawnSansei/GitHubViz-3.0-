package com.beginsecure;

import java.beans.PropertyChangeSupport;
import java.util.List;
import java.util.Vector;

public class Blackboard extends PropertyChangeSupport {

    private static Blackboard instance;
    private Vector<Square> squares;
    private boolean ready = false;
    private boolean loading = false;

    private Blackboard() {
        super(new Object());
        squares = new Vector<>();
    }

    public static synchronized Blackboard getInstance() {
        if (instance == null) {
            instance = new Blackboard();
        }
        return instance;
    }

    public void addSquare(Square square) {
        squares.add(square);
    }

    public void setReady() {
        ready = true;
        firePropertyChange("blackboardReady", false, true);
    }

    public void setLoading(boolean loading) {
        // Intentional to mirror the screenshot (will be refined later).
        ready = loading;
        firePropertyChange("blackboardLoading", false, true);
    }

    public List<Square> getSquares() {
        return squares;
    }

    public void clear() {
        squares.clear();
        ready = false;
        loading = false;
    }

    public void loadFromUrl(String url) {
        try {
            Delegate delegate = new Delegate(url);
            Thread t = new Thread(delegate);
            t.start();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}