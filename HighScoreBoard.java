import greenfoot.*;

public class HighScoreBoard extends Actor {
    private int highScore;
    private Color textColor = Color.BLACK;

    public HighScoreBoard(int initialHighScore) {
        highScore = initialHighScore;
        updateImage();
    }

    public void setHighScore(int newHighScore) {
        highScore = newHighScore;
        updateImage();
    }

    private void updateImage() {
        String txt = "Highscore: " + highScore;
        GreenfootImage image = new GreenfootImage(180, 32);

        image.setColor(new Color(0, 0, 0, 0));
        image.fill();

        Font font = new Font("Arial", true, false, 16);
        image.setFont(font);

        image.setColor(textColor);
        image.drawString(txt, 6, 20);

        setImage(image);
    }

    public void setTextColor(Color c) {
        if (c != null) {
            textColor = c;
            updateImage();
        }
    }
}
