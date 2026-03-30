import type { Metadata } from "next";
import "./globals.css";

export const metadata: Metadata = {
  title: "US Signals Desk",
  description: "Trump-focused US equities news and social monitoring desk."
};

export default function RootLayout({ children }: Readonly<{ children: React.ReactNode }>) {
  return (
    <html lang="en">
      <body>{children}</body>
    </html>
  );
}
