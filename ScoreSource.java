import java.util.ArrayList;
import java.util.List;

public class ScoreSource {
    private List<ScoreListener> listeners = new ArrayList<>();

    public void addScoreListener(ScoreListener listener) {
        listeners.add(listener);
    }

    public void removeScoreListener(ScoreListener listener) {
        listeners.remove(listener);
    }

    public void setScore(String score) {
        ScoreEvent event = new ScoreEvent(this, score);
        for (ScoreListener listener : listeners) {
            listener.scoreChanged(event);
        }
    }
}