import { demoDashboard } from "./demo";
import { DashboardData } from "./types";

const apiBaseUrl = process.env.NEXT_PUBLIC_API_BASE_URL || "http://localhost:8080";

interface LoadDashboardParams {
  source?: string;
  onlyTrump?: boolean;
  search?: string;
}

export async function loadDashboard(params: LoadDashboardParams = {}): Promise<DashboardData> {
  const query = new URLSearchParams({
    source: params.source || "all",
    only_trump: String(params.onlyTrump ?? true),
    search: params.search || ""
  });

  try {
    const response = await fetch(`${apiBaseUrl}/api/v1/dashboard?${query.toString()}`, {
      next: { revalidate: 15 }
    });

    if (!response.ok) {
      throw new Error(`Dashboard request failed with ${response.status}`);
    }

    const payload = (await response.json()) as Omit<DashboardData, "meta">;
    return {
      ...payload,
      meta: {
        mode: "Live API",
        title: "Connected to Spring Boot dashboard payload",
        description: "The Web layer is reading `/api/v1/dashboard` successfully."
      }
    };
  } catch {
    return {
      ...demoDashboard,
      activeFilters: {
        source: (params.source as DashboardData["activeFilters"]["source"]) || "all",
        onlyTrump: params.onlyTrump ?? true,
        search: params.search || ""
      }
    };
  }
}
