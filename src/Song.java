public final class Song extends MediaItem implements Playable,Describable {
	private final int durationSeconds;
	private final String genre;

	public Song(String title, String artist, int durationSeconds, String genre){
		super(title, artist);
		this.durationSeconds = durationSeconds;
		this.genre = genre;
	}

	@Override
	public String describe() {
		return title + " by " + artist + " — " + durationSeconds + "s, genre: " + genre;
	}

	@Override
	public void play() {
		System.out.println("  Now playing: " + title);
		recordPlay();
	}

	@Override
	public void stop() {
		System.out.println("  Stopped: " + title);
	}

	@Override
	public int getDurationSeconds() {
		return durationSeconds;
	}

	@Override
	public String getMediaData() {
		return "Song";
	}

	public String getGenre() {
		return genre;
	}
}
