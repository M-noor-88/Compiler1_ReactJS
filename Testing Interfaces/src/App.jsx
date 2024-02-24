import React from "react"

import  { useState } from "react";

function Product({ name, image, onClick }) {
  return (
    <div className="product" onClick={onClick}>
      <div className="product-name">{name}</div>
      <img src={image} style={{ width: "300px", height: "200px" }} alt={name} className="product-image" />
    </div>
  );
}

function App() {
  const [selectedProductName, setSelectedProductName] = useState(null);
  
  const [selectedProductImage, setSelectedProductImage] = useState(null);

  
  const handleProductClick = (product) => {
    setSelectedProductName(product.name);
    setSelectedProductImage(product.image);
  };

  return (
    <div style={{ margin: "20px" }} >
      <h1>PRODUCTS</h1>
      <Product
        name={"First Product"}
        image={'pro2.png'}
        onClick={() => handleProductClick({ name: "First", image: 'pro2.png' })}
      />
      <Product
        name={"Second Product"}
        image={'pro1.png'}
        onClick={() => handleProductClick({ name: "second", image: 'pro1.png' })}
      />

      {selectedProductName && (
        <div style={{display: "flex" , position:"absolute" , top:"10%" , left:"50%" , justifyContent:"space-between" , alignItems:"center" , flexDirection:"column"}} >
          <h2>Selected Product: {selectedProductName}</h2>
          <p>this Details about {selectedProductName}</p>
          <img src={selectedProductImage} style={{ width: "300px", height: "200px" }} alt={selectedProductName} />
        </div>
      )}
    </div>
  );
}

export default App;