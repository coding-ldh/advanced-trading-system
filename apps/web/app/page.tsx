import { loadDashboard } from "../lib/api";
import { DashboardData, FeedItem, SourceStatus, Watchlist } from "../lib/types";

function formatRelativeTime(isoDate: string) {
  const minutes = Math.max(1, Math.round((Date.now() - new Date(isoDate).getTime()) / 60000));
  if (minutes < 60) {
    return `${minutes}m ago`;
  }
  return `${Math.round(minutes / 60)}h ago`;
}

function alertClass(alertLevel: FeedItem["alertLevel"]) {
  if (alertLevel === "high") return "alert alertHigh";
  if (alertLevel === "medium") return "alert alertMedium";
  return "alert alertWatch";
}

function SummaryPanel({ dashboard }: { dashboard: DashboardData }) {
  const topSymbol = dashboard.summary.topSymbols[0]?.symbol ?? "--";
  const cards = [
    { label: "Total Headlines", value: dashboard.summary.headlineCount },
    { label: "Trump-linked", value: dashboard.summary.trumpHeadlineCount },
    { label: "Top Symbol", value: topSymbol }
  ];

  return (
    <section className="panel panelGlow">
      <div className="panelHeader">
        <div>
          <p className="panelKicker">Live Summary</p>
          <h2>Signal Density</h2>
        </div>
        <p className="lastUpdated">
          {new Date(dashboard.summary.lastUpdatedAt).toLocaleString("en-US", {
            hour12: false
          })}
        </p>
      </div>
      <div className="summaryGrid">
        {cards.map((item) => (
          <article key={item.label} className="summaryCard">
            <span className="label">{item.label}</span>
            <strong>{item.value}</strong>
          </article>
        ))}
      </div>
      <div className="sourceBreakdown">
        {dashboard.summary.sourceBreakdown.map((item) => (
          <div key={item.source} className="sourcePill">
            {item.source} <strong>{item.count}</strong>
          </div>
        ))}
      </div>
    </section>
  );
}

function FiltersPanel({ filters }: { filters: DashboardData["activeFilters"] }) {
  return (
    <section className="panel">
      <div className="panelHeader">
        <div>
          <p className="panelKicker">Filters</p>
          <h2>Desk Controls</h2>
        </div>
      </div>
      <form className="filters" action="/" method="get">
        <label className="filterCard">
          <span className="label">Source</span>
          <select name="source" defaultValue={filters.source} className="input">
            <option value="all">All sources</option>
            <option value="news">News</option>
            <option value="x">X</option>
            <option value="truth-social">Truth Social</option>
          </select>
        </label>
        <label className="filterCard">
          <span className="label">Search</span>
          <input
            className="input"
            type="text"
            name="search"
            defaultValue={filters.search}
            placeholder="Trump, tariffs, China, NVDA"
          />
        </label>
        <label className="filterCard checkboxCard">
          <span className="label">Trump-first mode</span>
          <select name="onlyTrump" defaultValue={String(filters.onlyTrump)} className="input">
            <option value="true">On</option>
            <option value="false">Off</option>
          </select>
          <strong>{filters.onlyTrump ? "Enabled" : "Disabled"}</strong>
          <button type="submit" className="submitButton">
            Apply filters
          </button>
        </label>
      </form>
    </section>
  );
}

function FeedPanel({ feed }: { feed: FeedItem[] }) {
  return (
    <section className="panel">
      <div className="panelHeader">
        <div>
          <p className="panelKicker">Timeline</p>
          <h2>Aggregated Feed</h2>
        </div>
      </div>
      <div className="feedList">
        {feed.map((item) => (
          <article key={item.id} className="feedCard">
            <div className="feedTopline">
              <div className="feedMeta">
                <span className="chip">{item.platform}</span>
                <span className="chip">{item.author}</span>
                <span className="chip">{formatRelativeTime(item.publishedAt)}</span>
              </div>
              <span className={alertClass(item.alertLevel)}>{item.alertLevel} alert</span>
            </div>
            <h3>{item.title}</h3>
            <p>{item.body}</p>
            <div className="tagRow">
              <span className="chip">Trump score {item.trumpScore}</span>
              <span className="chip">Rank {item.rankScore}</span>
              <span className="chip">Sentiment {item.sentiment}</span>
              {item.symbols.map((symbol) => (
                <span key={`${item.id}-${symbol}`} className="chip">
                  {symbol}
                </span>
              ))}
            </div>
            <a className="feedLink" href={item.url} target="_blank" rel="noreferrer">
              Open source
            </a>
          </article>
        ))}
      </div>
    </section>
  );
}

function WatchlistsPanel({ watchlists }: { watchlists: Watchlist[] }) {
  return (
    <section className="panel panelDark">
      <div className="panelHeader">
        <div>
          <p className="panelKicker">Priority Lenses</p>
          <h2>Watchlists</h2>
        </div>
      </div>
      <div className="watchlists">
        {watchlists.map((item) => (
          <article key={item.id} className="watchCard">
            <strong>{item.name}</strong>
            <p>{item.description}</p>
            <div className="tagRow">
              {item.rules.map((rule) => (
                <span key={`${item.id}-${rule}`} className="chip">
                  {rule}
                </span>
              ))}
            </div>
            <span className="priority">{item.priority}</span>
          </article>
        ))}
      </div>
    </section>
  );
}

function SourcesPanel({ sourceStatuses }: { sourceStatuses: SourceStatus[] }) {
  return (
    <section className="panel panelDark">
      <div className="panelHeader">
        <div>
          <p className="panelKicker">Collector</p>
          <h2>Source Health</h2>
        </div>
      </div>
      <div className="watchlists">
        {sourceStatuses.map((item) => (
          <article key={item.source} className="watchCard">
            <div className="feedTopline">
              <strong>{item.source}</strong>
              <span className="chip">{item.status}</span>
            </div>
            <p>{item.note}</p>
            <div className="tagRow">
              <span className="chip">{item.collectorMode}</span>
              <span className="chip">{item.itemCount} items</span>
              <span className="chip">{formatRelativeTime(item.collectedAt)}</span>
            </div>
          </article>
        ))}
      </div>
    </section>
  );
}

function NotesPanel() {
  return (
    <section className="panel panelDark">
      <div className="panelHeader">
        <div>
          <p className="panelKicker">Why this shape</p>
          <h2>V1 Boundaries</h2>
        </div>
      </div>
      <ul className="notes">
        <li>All sources normalize into one feed item shape before ranking.</li>
        <li>The Python collector writes snapshots that the Java API serves.</li>
        <li>The Web desk now supports source filter, search, and Trump-only mode.</li>
      </ul>
    </section>
  );
}

interface PageProps {
  searchParams?: Promise<Record<string, string | string[] | undefined>>;
}

function getSingleValue(value: string | string[] | undefined) {
  if (Array.isArray(value)) {
    return value[0] || "";
  }
  return value || "";
}

export default async function Page({ searchParams }: PageProps) {
  const params = (await searchParams) || {};
  const source = getSingleValue(params.source) || "all";
  const search = getSingleValue(params.search);
  const onlyTrumpParam = getSingleValue(params.onlyTrump);
  const onlyTrump = onlyTrumpParam === "" ? true : onlyTrumpParam === "true";
  const dashboard = await loadDashboard({ source, search, onlyTrump });

  return (
    <main className="page-shell">
      <header className="hero">
        <div className="heroCopy">
          <p className="eyebrow">US Political Market Signals</p>
          <h1>US Signals Desk</h1>
          <p className="heroText">
            A first-pass monitoring surface for Trump-linked market news, X chatter, and
            Truth Social activity.
          </p>
        </div>
        <div className="heroPanel">
          <div>
            <div className="heroStat">
              <span className="label">Focus</span>
              <strong>Trump-driven market narratives</strong>
            </div>
            <div className="heroStat">
              <span className="label">Sources</span>
              <strong>News, X, Truth Social</strong>
            </div>
          </div>
          <div className="banner">
            <p className="notice">{dashboard.meta.mode}</p>
            <strong>{dashboard.meta.title}</strong>
            <p className="panelText">{dashboard.meta.description}</p>
          </div>
        </div>
      </header>

      <div className="layout">
        <section className="leftColumn">
          <SummaryPanel dashboard={dashboard} />
          <FiltersPanel filters={dashboard.activeFilters} />
          <FeedPanel feed={dashboard.feed} />
        </section>
        <aside className="rightColumn">
          <SourcesPanel sourceStatuses={dashboard.sourceStatuses} />
          <WatchlistsPanel watchlists={dashboard.watchlists} />
          <NotesPanel />
        </aside>
      </div>
    </main>
  );
}
