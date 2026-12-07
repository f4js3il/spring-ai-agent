package com.api.springaiagent;

public record Panel(Review trackFit, Review audience, Review title) {

	public double averageScore() {
		return (trackFit.score() + audience.score() + title.score()) / 3.0;
	}

}
