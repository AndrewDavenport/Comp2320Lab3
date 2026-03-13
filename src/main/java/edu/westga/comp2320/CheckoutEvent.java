package edu.westga.comp2320;

import edu.westga.comp2320.events.Event;
import edu.westga.comp2320.manager.ResourceManager;
import edu.westga.comp2320.resources.Resource;

public class CheckoutEvent  extends Event {
    private ResourceManager resourceManager;

    /**
     * Creates a new CheckoutEvent at the specified time with access
     * to the ResourceManager.
     *
     * @param time The time the event occurs
     * @param resourceManager The ResourceManager from which a
     * resource is checked out
     */

    public CheckoutEvent(int time, ResourceManager resourceManager) {
        super(time);
        this.resourceManager = resourceManager;
    }

    @Override
    public Event processEvent() {
        Resource resource = this.resourceManager.getResource();

        if (resource == null) {
            System.out.println("*** resource not available at time " + getTime());
            return null;
        } else {
            System.out.println("Checkout of " + resource + " at time " + getTime());
            int returnTime = getTime() + (int) (Math.random() * 41) + 20;
            return new ReturnEvent(returnTime, resource);
        }
    }
}
