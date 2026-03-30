package com.ussignalsdesk.api.source;

import com.ussignalsdesk.api.dto.FeedItem;
import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.List;
import org.springframework.stereotype.Component;

@Component
public class MockTruthSocialConnector implements SourceConnector {

    @Override
    public String source() {
        return "truth-social";
    }

    @Override
    public List<FeedItem> fetchItems() {
        Instant now = Instant.now();
        return List.of(
            new FeedItem(
                "truth-1",
                "social",
                "truth-social",
                "Truth Social",
                "Primary account post drives immediate pickup across election-watch lists",
                "A fresh post from Trump's Truth Social orbit is being reposted into market and political monitoring groups.",
                "@realDonaldTrump",
                "https://truthsocial.com/@realDonaldTrump/posts/example-1",
                now.minus(5, ChronoUnit.MINUTES),
                List.of("DJT", "RUM", "CFVI"),
                List.of("Donald Trump", "campaign messaging"),
                2240,
                100,
                "positive",
                null,
                null
            ),
            new FeedItem(
                "truth-2",
                "social",
                "truth-social",
                "Truth Social",
                "Follow-on reactions point to spillover into meme and media-linked tickers",
                "Smaller accounts are repackaging the post with ticker callouts, which often creates short-lived bursts in thin liquidity names.",
                "@electionpulse",
                "https://truthsocial.com/@electionpulse/posts/example-2",
                now.minus(13, ChronoUnit.MINUTES),
                List.of("DJT", "RUM"),
                List.of("Donald Trump", "media stocks"),
                1215,
                95,
                "mixed",
                null,
                null
            )
        );
    }
}
