export type SourceType = "news" | "x" | "truth-social";
export type FeedKind = "news" | "social";
export type Sentiment = "positive" | "negative" | "neutral" | "mixed";
export type AlertLevel = "watch" | "medium" | "high";

export interface FeedItem {
  id: string;
  kind: FeedKind;
  source: SourceType;
  platform: string;
  title: string;
  body: string;
  author: string;
  url: string;
  publishedAt: string;
  symbols: string[];
  entities: string[];
  engagement: number;
  trumpScore: number;
  sentiment: Sentiment;
  rankScore: number;
  alertLevel: AlertLevel;
}

export interface SourceBreakdown {
  source: SourceType;
  count: number;
}

export interface SymbolMention {
  symbol: string;
  mentions: number;
}

export interface FeedSummary {
  headlineCount: number;
  trumpHeadlineCount: number;
  sourceBreakdown: SourceBreakdown[];
  topSymbols: SymbolMention[];
  lastUpdatedAt: string;
}

export interface Watchlist {
  id: string;
  name: string;
  description: string;
  rules: string[];
  priority: "critical" | "high" | "medium";
}

export interface SourceStatus {
  source: SourceType;
  collectorMode: string;
  status: string;
  collectedAt: string;
  itemCount: number;
  note: string;
}

export interface DashboardMeta {
  mode: string;
  title: string;
  description: string;
}

export interface ActiveFilters {
  source: "all" | SourceType;
  onlyTrump: boolean;
  search: string;
}

export interface DashboardData {
  meta: DashboardMeta;
  summary: FeedSummary;
  feed: FeedItem[];
  watchlists: Watchlist[];
  sourceStatuses: SourceStatus[];
  activeFilters: ActiveFilters;
}
