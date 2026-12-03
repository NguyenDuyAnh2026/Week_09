package bai9;

public class Main {
    public static void main(String[] args) {

        // Tạo các player cụ thể
        AudioPlayer audio = new AudioPlayer();
        VideoPlayer video = new VideoPlayer();

        // Tiêm phụ thuộc vào MediaPlayer
        MediaPlayer player = new MediaPlayer(audio, video);

        // Phát Audio và Video
        player.playAudio("music.mp3");
        player.playVideo("movie.mp4");
    }
}