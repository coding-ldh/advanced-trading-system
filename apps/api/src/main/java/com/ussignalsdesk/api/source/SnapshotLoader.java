package com.ussignalsdesk.api.source;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.ussignalsdesk.api.dto.CollectorSnapshot;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class SnapshotLoader {

    private final ObjectMapper objectMapper;
    private final Path snapshotPath;

    public SnapshotLoader(
        ObjectMapper objectMapper,
        @Value("${app.snapshot.path:/data/feed-snapshot.json}") String snapshotPath
    ) {
        this.objectMapper = objectMapper;
        this.snapshotPath = Path.of(snapshotPath);
    }

    public Optional<CollectorSnapshot> load() {
        if (!Files.exists(snapshotPath)) {
            return Optional.empty();
        }

        try {
            return Optional.of(objectMapper.readValue(snapshotPath.toFile(), CollectorSnapshot.class));
        } catch (IOException exception) {
            throw new IllegalStateException("Failed to read collector snapshot from " + snapshotPath, exception);
        }
    }
}
