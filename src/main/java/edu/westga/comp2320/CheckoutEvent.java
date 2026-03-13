package edu.westga.comp2320;

import edu.westga.comp2320.events.Event;
import edu.westga.comp2320.manager.ResourceManager;
import edu.westga.comp2320.resources.Resource;

import static edu.westga.comp2320.SimulationParameters.PROBABILITY_OF_LAPTOP;
import static edu.westga.comp2320.SimulationParameters.PROBABILITY_OF_TABLET;

public class CheckoutEvent extends Event {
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
        int randomNumber = (int) (Math.random() * 100);
        String resourceType;

        if (randomNumber < PROBABILITY_OF_LAPTOP) {
            resourceType = "Laptop";
        } else if (randomNumber < PROBABILITY_OF_LAPTOP + PROBABILITY_OF_TABLET) {
            resourceType = "Tablet";
        } else { resourceType = "StudyRoom";

        }
        Resource resource = this.resourceManager.getResourceByType(resourceType);

        if (resource == null) {
            System.out.println("*** resource not available at time " + getTime());
            return null;
        } else {
            resource.borrow();
            System.out.println("Checkout of " + resource + " at time " + getTime());
            int returnTime = getTime() + (int) (Math.random() * (resource.getCheckoutDuration() - 19)) + 20;
            return new ReturnEvent(returnTime, resource);
        }
    }
}
