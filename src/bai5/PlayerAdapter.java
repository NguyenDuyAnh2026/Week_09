package bai5;

public class PlayerAdapter implements Player {

    // doi tuong can thich ung, giu bang composition
    private final OldPlayer oldPlayer;

    public PlayerAdapter(OldPlayer oldPlayer) {
        this.oldPlayer = oldPlayer;
    }

    @Override
    public void play(String name) {
        // chuyen play() sang playFile() cua lop cu
        oldPlayer.playFile(name);
    }
}