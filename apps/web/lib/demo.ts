import { DashboardData } from "./types";

export const demoDashboard: DashboardData = {
  meta: {
    mode: "Demo Fallback",
    title: "Rendering against the shared API contract",
    description:
      "If the FastAPI service is not running yet, the UI falls back to seeded dashboard data."
  },
  summary: {
    headlineCount: 7,
    trumpHeadlineCount: 5,
    sourceBreakdown: [
      { source: "news", count: 3 },
      { source: "x", count: 2 },
      { source: "truth-social", count: 2 }
    ],
    topSymbols: [
      { symbol: "DJT", mentions: 2 },
      { symbol: "RUM", mentions: 2 },
      { symbol: "NVDA", mentions: 2 },
      { symbol: "XOM", mentions: 1 },
      { symbol: "CAT", mentions: 1 }
    ],
    lastUpdatedAt: new Date().toISOString()
  },
  watchlists: [
    {
      id: "wl-1",
      name: "Trump Pulse",
      description: "Only keep high-signal Trump-linked items from X, Truth Social and market news.",
      rules: ["trumpScore >= 90", "source in [x, truth-social, news]"],
      priority: "critical"
    },
    {
      id: "wl-2",
      name: "Election Sensitive Sectors",
      description:
        "Highlight energy, defense, media and industrial names when election-linked narratives accelerate.",
      rules: ["symbols intersects [XOM, HAL, LMT, DJT, CAT]", "engagement >= 80"],
      priority: "high"
    },
    {
      id: "wl-3",
      name: "China / Tariff Shock",
      description:
        "Track tariff and China-policy narratives that can impact semiconductors, logistics and exporters.",
      rules: ["entities contains trade", "symbols intersects [AAPL, NVDA, FXI, UPS]"],
      priority: "high"
    }
  ],
  sourceStatuses: [
    {
      source: "news",
      collectorMode: "seed",
      status: "ok",
      collectedAt: new Date().toISOString(),
      itemCount: 3,
      note: "Seed collector is active. Replace this connector with a live source client next."
    },
    {
      source: "x",
      collectorMode: "seed",
      status: "ok",
      collectedAt: new Date().toISOString(),
      itemCount: 2,
      note: "Seed collector is active. Replace this connector with a live source client next."
    },
    {
      source: "truth-social",
      collectorMode: "seed",
      status: "ok",
      collectedAt: new Date().toISOString(),
      itemCount: 2,
      note: "Seed collector is active. Replace this connector with a live source client next."
    }
  ],
  activeFilters: {
    source: "all",
    onlyTrump: true,
    search: ""
  },
  feed: [
    {
      id: "truth-1",
      kind: "social",
      source: "truth-social",
      platform: "Truth Social",
      title: "Primary account post drives immediate pickup across election-watch lists",
      body: "A fresh post from Trump's Truth Social orbit is being reposted into market and political monitoring groups.",
      author: "@realDonaldTrump",
      url: "https://truthsocial.com/@realDonaldTrump/posts/example-1",
      publishedAt: new Date(Date.now() - 5 * 60 * 1000).toISOString(),
      symbols: ["DJT", "RUM", "CFVI"],
      entities: ["Donald Trump", "campaign messaging"],
      engagement: 2240,
      trumpScore: 100,
      sentiment: "positive",
      rankScore: 95,
      alertLevel: "high"
    },
    {
      id: "x-1",
      kind: "social",
      source: "x",
      platform: "X",
      title: "Large discussion cluster around Trump's latest comments on China policy",
      body: "Accounts focused on macro and policy are amplifying clips and reacting to possible cross-border trade implications.",
      author: "@policyflow",
      url: "https://x.com/example/status/1001",
      publishedAt: new Date(Date.now() - 8 * 60 * 1000).toISOString(),
      symbols: ["AAPL", "NVDA", "FXI"],
      entities: ["Donald Trump", "China policy", "trade"],
      engagement: 1490,
      trumpScore: 97,
      sentiment: "negative",
      rankScore: 90,
      alertLevel: "high"
    },
    {
      id: "news-1",
      kind: "news",
      source: "news",
      platform: "MarketWatch",
      title: "Trump tariff rhetoric returns to the tape as industrial names turn active",
      body: "Early market coverage tracks renewed tariff comments, with industrial and shipping names reacting during the pre-market session.",
      author: "Desk Wire",
      url: "https://example.com/news/trump-tariff-rhetoric",
      publishedAt: new Date(Date.now() - 18 * 60 * 1000).toISOString(),
      symbols: ["CAT", "DE", "UPS"],
      entities: ["Donald Trump", "tariffs", "industrial stocks"],
      engagement: 122,
      trumpScore: 98,
      sentiment: "mixed",
      rankScore: 76,
      alertLevel: "high"
    }
  ]
};
