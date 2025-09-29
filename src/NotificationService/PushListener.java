package NotificationService;

public class PushListener implements Listener {
    private final String username;
    
    public PushListener(String username) {
        this.username = username;
    }
    
    @Override
    public void update(EventTypes eventType) {
        // Handle push notification updates

    }
}
