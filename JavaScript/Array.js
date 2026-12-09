var arr=[100,200,300];
console.log(arr);
console.log(typeof arr);
//ADD LAST ITEM
arr.push(50);
console.log(arr);

//Remove the last item
arr.pop()
console.log(arr);

//ADD ITEM FIRST POSITION
arr.unshift(25)
console.log(arr);
//REMOVE THE FIRST ELEMENT
arr.shift()
console.log(arr);
//Remove any index position
arr.splice(2,1)
console.log(arr);

//insert into any position
arr.splice(2,0,300);
console.log(arr);

//FOR EACH LOOP
arr.forEach(function(element,index){
    console.log(index,element);
    
})
//MAP FUNCTION
var newarr=arr.map(function(element,index){
    return element*20;
})
console.log(newarr);

//FILTER FUNCTION
var newarr1=arr.filter(function(element,index){
    return element>200;
})
console.log(newarr1);


