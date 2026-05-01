public final class AudioBook extends MediaItem implements Describable,Playable {

	private final int chapters;
	private final int totalDurationSeconds;

	public AudioBook(String title, String author, int chapters, int totalDurationSeconds) {
		super(title, author);
		if (chapters <= 0) {
			throw new IllegalArgumentException("chapters must be positive");
		}
		if (totalDurationSeconds <= 0) {
			throw new IllegalArgumentException("totalDurationSeconds must be positive");
		}
		this.chapters = chapters;
		this.totalDurationSeconds = totalDurationSeconds;
	}


	@Override
	public String describe() {
		return title + " by " + artist + " — " + chapters + " chapters, "
						+ totalDurationSeconds + "s total";
	}

	@Override
	public String getMediaData() {
		return "AudioBook";
	}

	@Override
	public void play() {
		System.out.println("  Now reading: " + title);
		recordPlay();
	}

	@Override
	public void stop() {
		System.out.println("  Stopped: " + title);
	}

	@Override
	public int getDurationSeconds() {
		return totalDurationSeconds;
	}

	public int getChapters() {
		return chapters;
	}
}
