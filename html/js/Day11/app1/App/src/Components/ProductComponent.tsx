import type { Product } from "../type/Product"

function ProductComponent(product:Product) {
  return (
    <div>
        <p>pid :{product.pid} </p>
        <p>Name :{product.name} </p>
        <p>price :{product.price} </p>
    </div>
  )
}

export default ProductComponent