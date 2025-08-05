public class LiveScoreDisplay implements ScoreListener {
    @Override
    public void scoreChanged(ScoreEvent e) {
        System.out.println("live result: " + e.getScore() + " <- แสดงผล");
    }
}