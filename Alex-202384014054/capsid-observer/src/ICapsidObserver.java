// Alex 202384014054

/**
 * The OBSERVER interface. Anything that wants to hear about the capsid
 * implements this one method, like WeatherObserver.update(...) in the
 * iluwatar example.
 *
 * The capsid only knows this interface, never the real classes
 * (ScoreBoard, SoundEffects, MissAlarm). To add a new kind of observer,
 * write a new class; Capsid does not change.
 */
@FunctionalInterface
public interface ICapsidObserver {
    void update(CapsidEvent event);
}
