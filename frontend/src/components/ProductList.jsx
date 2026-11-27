import { useEffect, useState } from 'react'
import { getProducts } from '../api/products'
import ProductRow from './ProductRow'

function ProductList() {
  const [products, setProducts] = useState([])
  const [loading, setLoading] = useState(true)
  const [error, setError] = useState('')

  useEffect(() => {
    let ignore = false

    async function load() {
      try {
        const data = await getProducts()
        if (!ignore) setProducts(data.content)
      } catch (err) {
        if (!ignore) setError(err.message)
      } finally {
        if (!ignore) setLoading(false)
      }
    }

    load()
    return () => {
      ignore = true
    }
  }, [])

  if (loading) return <p>Loading products...</p>
  if (error) return <p className="error">Could not load products: {error}</p>
  if (products.length === 0) return <p>No products yet.</p>

  return (
    <table>
      <thead>
        <tr>
          <th>ID</th>
          <th>Name</th>
          <th>Description</th>
          <th className="number">Price</th>
          <th className="number">Stock</th>
        </tr>
      </thead>
      <tbody>
        {products.map((product) => (
          <ProductRow key={product.id} product={product} />
        ))}
      </tbody>
    </table>
  )
}

export default ProductList