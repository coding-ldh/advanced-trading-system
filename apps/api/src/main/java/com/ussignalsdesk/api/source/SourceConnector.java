package com.ussignalsdesk.api.source;

import com.ussignalsdesk.api.dto.FeedItem;
import java.util.List;

public interface SourceConnector {

    String source();

    List<FeedItem> fetchItems();
}
