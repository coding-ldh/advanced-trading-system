package com.ussignalsdesk.api.source;

import com.ussignalsdesk.api.dto.FeedItem;
import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.List;
import org.springframework.stereotype.Component;

@Component
public class MockXConnector implements SourceConnector {

    @Override
    public String source() {
        return "x";
    }

    @Override
    public List<FeedItem> fetchItems() {
        Instant now = Instant.now();
        return List.of(
            new FeedItem(
                "x-1",
                "social",
                "x",
                "X",
                "Large discussion cluster around Trump's latest comments on China policy",
                "Accounts focused on macro and policy are amplifying clips and reacting to possible cross-border trade implications.",
                "@policyflow",
                "https://x.com/example/status/1001",
                now.minus(8, ChronoUnit.MINUTES),
                List.of("AAPL", "NVDA", "FXI"),
                List.of("Donald Trump", "China policy", "trade"),
                1490,
                97,
                "negative",
                null,
                null
            ),
            new FeedItem(
                "x-2",
                "social",
                "x",
                "X",
                "Retail traders track Trump's campaign stop for energy messaging",
                "Energy-focused accounts connect campaign language to near-term momentum in oil services and pipeline names.",
                "@tapeaction",
                "https://x.com/example/status/1002",
                now.minus(25, ChronoUnit.MINUTES),
                List.of("SLB", "HAL", "XOM"),
                List.of("Donald Trump", "energy policy"),
                930,
                92,
                "positive",
                null,
                null
            )
        );
    }
}
