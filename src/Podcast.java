public final class Podcast extends MediaItem implements Playable, Describable {

	private final int episodeNumber;
	private final int totalDurationSeconds;

	public Podcast(String title, String host, int episodeNumber, int durationSeconds) {
		super(title, host);
		if (episodeNumber <= 0) {
			throw new IllegalArgumentException("episodeNumber must be positive");
		}
		if (durationSeconds <= 0) {
			throw new IllegalArgumentException("durationSeconds must be positive");
		}
		this.episodeNumber = episodeNumber;
		this.totalDurationSeconds = durationSeconds;
	}

	@Override
	public void play() {
		System.out.println("  Episode " + episodeNumber + ": " + title);
		recordPlay();
	}

	@Override
	public void stop() {
		System.out.println("  Stopped episode " + episodeNumber);
	}

	@Override
	public int getDurationSeconds() {
		return totalDurationSeconds;
	}


	@Override
	public String describe() {
		return "Episode " + episodeNumber + ": " + title + " — hosted by " + artist;
	}

	public int getEpisodeNumber() {
		return episodeNumber;
	}

	@Override
	public String getMediaData() {
		return "Podcast";
	}
}