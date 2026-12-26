import axios from "axios";

const DEV_USER_ID = "1";

export const api = axios.create({
  baseURL: import.meta.env.VITE_API_URL,
});

api.interceptors.request.use((config) => {
  config.headers["X-User-Id"] = DEV_USER_ID;
  return config;
});
