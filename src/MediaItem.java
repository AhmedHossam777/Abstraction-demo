public sealed abstract class MediaItem permits AudioBook, Podcast, Song {
	protected final String title;
	protected final String artist;
	protected int playCount = 0;

	public MediaItem(String title, String artist){
		if (title == null || title.isBlank()) {
			throw new IllegalArgumentException("title must not be null or blank");
		}
		if (artist == null || artist.isBlank()) {
			throw new IllegalArgumentException("artist must not be null or blank");
		}
		this.title = title;
		this.artist = artist;
	}

	public String getArtist() {
		return artist;
	}

	public String getTitle() {
		return title;
	}

	public int getPlayCount() {
		return playCount;
	}

	public abstract String getMediaData();

	public void recordPlay() {
		playCount++;
		System.out.println("Played " + title + " (total: " + playCount + ")");
	}

	@Override
	public String toString() {
		return "[" + getMediaData() + "] " + title + " by " + artist;
	}
}
