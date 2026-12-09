var product={
    pid:'P1',
    pname:'TV',
    pqty:5,
    price:32000.00
}
console.log(product.pid,product.pname,product.pqty,product.price);
//ADD A NEW VALUE INTO THE EXISTING OBJECT
product.company='SNOW';
console.log(product);

//REMOVE ANY ITEM FROM OBJECT
delete product.company;
console.log(product);

//NESTED OBJECT MEANS OBJECT WITH NO OBJECTS
var employee={
    eid:1,
    ename:'AYAN',
    address:{
        plotno:'AD10',
        streetnm:'SALTLAKE',
        area:{
            ps:'BIDHANNAGAR',
            pincode:700064
        }
    } 
}
console.log(employee.ename,employee.address.area,employee.address.area.ps);


