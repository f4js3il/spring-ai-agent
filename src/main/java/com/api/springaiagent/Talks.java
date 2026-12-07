package com.api.springaiagent;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.Resource;
import org.springframework.stereotype.Component;
import tools.jackson.core.type.TypeReference;
import tools.jackson.databind.json.JsonMapper;

import java.io.IOException;
import java.util.List;

@Component
public class Talks {

	private final List<Talk> talks;

	public Talks(JsonMapper jsonMapper, @Value("classpath:data/talks.json") Resource talksJson) throws IOException {
		this.talks = jsonMapper.readValue(talksJson.getInputStream(), new TypeReference<List<Talk>>() {});
	}

	public List<Talk> all() {
		return talks;
	}

	public Talk get(int index) {
		return talks.get(index);
	}

}
