package NotificationService;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
public class NotificationService {
    private final Map<EventTypes, List<Listener>> listeners = new HashMap<>();

    public NotificationService() {
        Arrays.stream(EventTypes.values()).forEach(eventType -> 
            listeners.put(eventType, new java.util.ArrayList<>())
        );
    }
    public void subscribe(EventTypes eventType, Listener listener) {
        listeners.get(eventType).add(listener);
    }
    
    public void subscribe(EventTypes eventType, List<Listener> listenerList) {
        listeners.put(eventType, listenerList);
    }
    public void unsubscribe(EventTypes eventType) {
        listeners.remove(eventType);

    }
    public void notify(EventTypes eventTypes){
        for (Listener listener : listeners.get(eventTypes)) {
            listener.update(eventTypes);
        }
    }


}
    