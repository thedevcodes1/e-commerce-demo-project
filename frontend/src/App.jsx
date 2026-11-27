import { useEffect, useState } from 'react'

const PRODUCT_API = import.meta.env.VITE_PRODUCT_API_URL

function App() {
  const [status, setStatus] = useState('checking...')

  useEffect(() => {
    fetch(`${PRODUCT_API}/actuator/health`)
      .then((response) => response.json())
      .then((data) => setStatus(data.status))
      .catch(() => setStatus('unreachable'))
  }, [])

  return (
    <main>
      <h1>Shopping App</h1>
      <p>Product service status: {status}</p>
      <p>API address: {String(PRODUCT_API)}</p>
    </main>
  )
}

export default App