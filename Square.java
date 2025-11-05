package com.beginsecure;

public class Square {
    private String path;
    private int lines;

    public Square(String path, int lines) {
        this.path = path;
        this.lines = lines;
    }

    public int getLinesOfCode() {
        return lines;
    }

    public String getPath() {
        return path;
    }

    public String getName() {
        String p = path.replace("\\", "/");
        int idx = p.lastIndexOf("/") ;
        return idx >= 0 ? p.substring(idx + 1) : p;
    }
}