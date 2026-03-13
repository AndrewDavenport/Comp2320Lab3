package edu.westga.comp2320.resources;

/**
 * The studyroom class represents a studyroom resource in the resource center.
 * Each studyroom has a unique code and a defined checkout duration.
 *
 * @author COMP2320
 */
public class StudyRoom extends Resource {
    private static final String TYPE = "studyroom";

    private static int studyroomCount = 0;
    private String code;

    /**
     * Creates a new studyroom with a unique code.
     */
    public StudyRoom() {
        studyroomCount++;
        this.code = TYPE + "-" + studyroomCount;
    }

    @Override
    public String getCode() {
        return this.code;
    }

    @Override
    public String getType() {
        return TYPE;
    }
}
