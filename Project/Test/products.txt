import REACT from "react"
import { useState , useRef } from "react"
function Product({ name, image, handle }) {
    return(
        <div onClick={handle} className="product">
            <div className="product-name">{name}</div>
            <img src={image} alt={name} width="300px" height="200px" className="product-image" ></img>
        </div>
    );
}

function App() {

    const [selectedProdName, setSelectedProdName] = useState(null);
    const [selectedProdImage, setSelectedProdImage] = useState(null);

    const handleProductClick = (product) => {
        setSelectProdName("product.name");
    };
    const handleProductClick = (product) => {
        setSelectProdImage("product.image");
    };

    return (
        <div  margin="20px" >
            <h1>"PRODUCTS"</h1>
            <Product
                name={"First Product"}
                image={"pro1png"}
                onClick={"handleProductClick( name:First  image: pro1.png )"}
            ></Product>

            <Product
                name={"Second Product"}
                image={"pro2png"}
                onClick={"handleProductClick( name:second  image: pro2.png )"}
            ></Product>

            {selectedProductName && (
                <div display="flex"  position="absolute"  top="10%"  left="50%"  justifyContent="space-between"  alignItems="center"  flexDirection="column" >
                    <h2>"Selected Product" {selectedProductName}</h2>
                    <p>"this Details about" {selectedProductName}</p>
                    <img src={selectedProductImage} alt={selectedProductName}   width="300px" height="200px" ></img>
                </div>
            )}
        </div>
    );
}