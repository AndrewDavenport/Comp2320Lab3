package edu.westga.comp2320.resources;

import static edu.westga.comp2320.SimulationParameters.TABLET_CHECKOUT_DURATION;

/**
 * The Tablet class represents a Tablet resource in the resource center.
 * Each Tablet has a unique code and a defined checkout duration.
 *
 * @author COMP2320
 */
public class Tablet extends Resource {
    private static final String TYPE = "Tablet";

    private static int tabletCount = 0;
    private String code;

    /**
     * Creates a new Tablet with a unique code.
     */
    public Tablet() {
        int tabletCount = 0;
        tabletCount++;
        this.code = TYPE + "-" + tabletCount;
    }

    @Override
    public int getCheckoutDuration() {
        return TABLET_CHECKOUT_DURATION;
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
