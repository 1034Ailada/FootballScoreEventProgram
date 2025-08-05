import java.util.EventListener;

public interface ScoreListener extends EventListener {
    void scoreChanged(ScoreEvent e);
}