const BASE_URL = import.meta.env.VITE_PRODUCT_API_URL

export async function getProducts(page = 0, size = 10) {
  const response = await fetch(
    `${BASE_URL}/api/products/getAllProducts?page=${page}&size=${size}`
  )

  if (!response.ok) {
    const body = await response.json().catch(() => null)
    throw new Error(body?.message ?? `Request failed (${response.status})`)
  }

  return response.json()
}