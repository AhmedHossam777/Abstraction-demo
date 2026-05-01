public interface Playable {
	void play();
	void stop();
	int getDurationSeconds();

	default void playTwice(){
		play();
		System.out.println("  --- separator ---");
		play();
	}

	static Playable silent(int durationSeconds){
		return new Playable() {
			@Override
			public void play() {
				System.out.println("  silence for " + durationSeconds + " seconds");
			}

			@Override
			public void stop() {
				System.out.println("  silence stopped");
			}

			@Override
			public int getDurationSeconds() {
				return durationSeconds;
			}
		};
	}
}
