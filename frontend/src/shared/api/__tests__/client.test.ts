import { apiClient } from "../client";

describe("apiClient", () => {
  it("returns json payload", async () => {
    vi.stubGlobal("fetch", vi.fn().mockResolvedValue({
      ok: true,
      status: 200,
      json: async () => ({ ok: true })
    }));

    const result = await apiClient<{ ok: boolean }>("/health");
    expect(result.ok).toBe(true);
  });

  it("throws on API error", async () => {
    vi.stubGlobal("fetch", vi.fn().mockResolvedValue({
      ok: false,
      status: 400,
      text: async () => "bad request"
    }));

    await expect(apiClient("/broken")).rejects.toThrow("bad request");
  });
});
