import REACT from "react"
import {useState , useRef} from "react"
import Product from "./product"


const pure = React.createElement("h1", {width="300px"} , "hello this is content");

function MyComponent({para , pp}) {
    let name = "Ahmad";
    let count = <div item={"Att"} item2={Att2}> <h3 divAtt="attd" div2At3="atet">"Hello"</h3> </div>



    return (
        <div>
            <h1>"Hello" {name}</h1>
            <button onClick={handleClick}>"Click me"</button>


            <Product
                name={SecondProduct}
                image={"pro1.png"}
                onClick={"handleProductClick(Second)"}
            > </Product>


        </div>
    );
}

export default MyComponent;