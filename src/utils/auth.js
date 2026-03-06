// src/utils/auth.js
export function getToken() {
  return localStorage.getItem("token");
}

export function parseJwt(token) {
  try {
    return JSON.parse(atob(token.split('.')[1]));
  } catch (e) {
    return null;
  }
}

export function getCurrentUser() {
  const token = getToken();
  return token ? parseJwt(token) : null;
}
