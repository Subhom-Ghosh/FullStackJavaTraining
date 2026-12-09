//SPREAD OPERATOR

var obj1={
    id:1,
    nm:'SUMAN',
    phno:'487454'
}

var obj2={
    ...obj1,
    dept:'HR'
}

console.log(obj1);
console.log(obj2);


//REST PARAMETER
function fn(x,y,...data){
    console.log(x,y,...data);
    
}
fn(10,20);
fn(10,20,30,40);

/*function fn1()
{
    console.log("NORMAL FUNCTION");
    
}
fn1();*/

const fn1=()=>{
    console.log("ARROW FUNCTION");
    
}
fn1()


var arr=[100,200,300];
arr.forEach((element,index)=>{
    console.log(index,element);
    
});

//LET VS CONST VS VAR
function fns()
{
    if(true)
    {
        const x=250;
        console.log(x);
        x=40
    }
    console.log(x);
    
}
fns();