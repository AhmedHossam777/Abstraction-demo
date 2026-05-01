public class Main {
	public static void main(String[] args) {
		// 1. Create one of each kind.
		Song song = new Song("Bohemian Rhapsody", "Queen", 354, "Rock");
		Podcast podcast = new Podcast("Deep Dive into Java", "Jane Doe", 42, 1800);
		AudioBook book = new AudioBook("Effective Java", "Joshua Bloch", 12, 36000);

		// 2. Polymorphism via the abstract base class.
		System.out.println("=== MediaItem[] — toString() and describe() ===");
		MediaItem[] items = { song, podcast, book };
		for (MediaItem item : items) {
			System.out.println(item);          // calls overridden toString()
			((Describable) item).printDescription();
		}

		// 3. Polymorphism via the interface (upcasting).
		System.out.println("\n=== Playable[] — play() on each ===");
		Playable[] playables = { song, podcast, book };
		for (Playable p : playables) {
			p.play();
		}

		// 4. Static factory method on the interface.
		System.out.println("\n=== Playable.silent(30) ===");
		Playable silence = Playable.silent(30);
		silence.play();
		silence.stop();

		// 5. Default method inheritance.
		System.out.println("\n=== playTwice() default method ===");
		song.playTwice();

		// 6. Pattern matching with instanceof.
		System.out.println("\n=== genreInfo(MediaItem) ===");
		for (MediaItem item : items) {
			System.out.println(genreInfo(item));
		}

		// 7. Sealed hierarchy bonus — exhaustive switch expression.
		System.out.println("\n=== describeSealed(MediaItem) ===");
		for (MediaItem item : items) {
			System.out.println(describeSealed(item));
		}
	}

	// Pattern matching with instanceof (Java 16+).
	static String genreInfo(MediaItem item) {
		if (item instanceof Song s) {
			return "Music genre: " + s.getGenre();
		} else if (item instanceof Podcast p) {
			return "Podcast episode " + p.getEpisodeNumber();
		} else if (item instanceof AudioBook a) {
			return a.getChapters() + " chapters";
		} else {
			return "Unknown media";
		}
	}

	// Sealed bonus: exhaustive switch expression — no default needed.
	// The compiler verifies all permitted subclasses are covered.
	static String describeSealed(MediaItem item) {
		return switch (item) {
			case Song s      -> "Song: " + s.getTitle() + " (" + s.getGenre() + ")";
			case Podcast p   -> "Podcast: " + p.getTitle() + " #" + p.getEpisodeNumber();
			case AudioBook a -> "AudioBook: " + a.getTitle() + ", " + a.getChapters() + " chapters";
		};
	}
}