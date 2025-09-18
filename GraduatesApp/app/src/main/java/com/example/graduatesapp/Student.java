package com.example.graduatesapp;

public class Student {
    private String name;
    private String group;
    private String program;
    private String curator;
    private int gradYear;

    public Student(String name, String group, String program, String curator, int gradYear) {
        this.name = name;
        this.group = group;
        this.program = program;
        this.curator = curator;
        this.gradYear = gradYear;
    }

    public String getName() { return name; }
    public String getGroup() { return group; }
    public String getProgram() { return program; }
    public String getCurator() { return curator; }
    public int getGradYear() { return gradYear; }
}
