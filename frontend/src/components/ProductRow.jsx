function ProductRow({ product }) {
  return (
    <tr>
      <td>{product.id}</td>
      <td>{product.name}</td>
      <td>{product.description}</td>
      <td className="number">
        {Number(product.price).toLocaleString('en-IN', {
          style: 'currency',
          currency: 'INR',
        })}
      </td>
      <td className="number">{product.stock}</td>
    </tr>
  )
}

export default ProductRow