interface Vehicle {
    int MAX_SPEED = 120;

    void start();

    default void stop() {
        System.out.println("Vehicle stopped");
    }
}
