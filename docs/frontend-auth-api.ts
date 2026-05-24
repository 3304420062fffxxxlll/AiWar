const API_BASE_URL = process.env.NEXT_PUBLIC_API_BASE_URL || "http://localhost:8080";

export type AuthUser = {
  id: number;
  username: string;
  email: string | null;
  role: "USER" | "ADMIN" | "GUEST";
};

export type AuthData = {
  accessToken: string;
  tokenType: "Bearer";
  expiresInSeconds: number;
  user: AuthUser;
};

type ApiResponse<T> = {
  success: boolean;
  message: string;
  data: T;
  timestamp: string;
};

async function request<T>(path: string, options: RequestInit = {}): Promise<T> {
  const res = await fetch(`${API_BASE_URL}${path}`, {
    ...options,
    headers: {
      "Content-Type": "application/json",
      ...(options.headers || {}),
    },
  });

  const result = (await res.json()) as ApiResponse<T>;
  if (!res.ok || !result.success) {
    throw new Error(result.message || "Request failed");
  }
  return result.data;
}

export async function loginApi(email: string, password: string, remember: boolean) {
  const data = await request<AuthData>("/api/auth/login", {
    method: "POST",
    body: JSON.stringify({ email, password, remember }),
  });
  localStorage.setItem("accessToken", data.accessToken);
  return data;
}

export async function registerApi(username: string, email: string, password: string) {
  const data = await request<AuthData>("/api/auth/register", {
    method: "POST",
    body: JSON.stringify({ username, email, password }),
  });
  localStorage.setItem("accessToken", data.accessToken);
  return data;
}

export async function guestLoginApi() {
  const data = await request<AuthData>("/api/auth/guest", {
    method: "POST",
  });
  localStorage.setItem("accessToken", data.accessToken);
  return data;
}

export async function getCurrentUserApi() {
  const token = localStorage.getItem("accessToken");
  return request<AuthUser>("/api/auth/me", {
    method: "GET",
    headers: {
      Authorization: `Bearer ${token}`,
    },
  });
}

export function logoutLocal() {
  localStorage.removeItem("accessToken");
}
