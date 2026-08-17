<!DOCTYPE html>
<html lang="en">
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1.0">
<title>Home Management System</title>

<style>
body{
    font-family: Arial, sans-serif;
    background:#f4f4f4;
    margin:0;
    padding:20px;
}

.container{
    width:80%;
    max-width:900px;
    margin:auto;
}

h1{
    text-align:center;
    color:#2c3e50;
}

.section{
    background:white;
    padding:20px;
    margin-top:20px;
    border-radius:10px;
    box-shadow:0 2px 8px rgba(0,0,0,0.1);
}

input, select{
    padding:10px;
    margin:5px;
}

button{
    padding:10px 15px;
    background:#3498db;
    color:white;
    border:none;
    border-radius:5px;
    cursor:pointer;
}

button:hover{
    background:#2980b9;
}

table{
    width:100%;
    border-collapse:collapse;
    margin-top:20px;
}

table, th, td{
    border:1px solid gray;
}

th, td{
    padding:10px;
    text-align:center;
}

.completed{
    text-decoration:line-through;
    color:green;
    font-weight:bold;
}

li{
    margin:10px 0;
}
</style>

</head>
<body>

<div class="container">

<h1>🏠 Home Management System</h1>

<div class="section">

<h2>Household Tasks</h2>

<input type="text" id="taskInput" placeholder="Enter household task">
<button onclick="addTask()">Add Task</button>

<ul id="taskList"></ul>

</div>

<div class="section">

<h2>Inventory Management</h2>

<input type="text" id="itemName" placeholder="Item Name">

<select id="category">
<option>Food</option>
<option>Snacks</option>
<option>Groceries</option>
<option>Cleaning Supplies</option>
<option>Kitchen</option>
</select>

<input type="number" id="quantity" placeholder="Quantity">

<button onclick="addInventory()">Add Item</button>

<table>

<thead>

<tr>
<th>Item</th>
<th>Category</th>
<th>Quantity</th>
<th>Update</th>
</tr>

</thead>

<tbody id="inventoryTable">

</tbody>

</table>

</div>

</div>

<script>

let tasks = [];
let inventory = [];

// ---------------- TASKS ----------------

function addTask(){

    let task = document.getElementById("taskInput").value.trim();

    if(task===""){
        alert("Please enter a task.");
        return;
    }

    tasks.push({
        name: task,
        completed: false
    });

    document.getElementById("taskInput").value="";

    displayTasks();

}

function displayTasks(){

    let list=document.getElementById("taskList");

    list.innerHTML="";

    tasks.forEach((task,index)=>{

        let li=document.createElement("li");

        li.innerHTML=`
            <span class="${task.completed?'completed':''}">
                ${task.name}
            </span>

            <button onclick="completeTask(${index})">
                Complete
            </button>
        `;

        list.appendChild(li);

    });

}

function completeTask(index){

    tasks[index].completed=true;

    displayTasks();

}

// ---------------- INVENTORY ----------------

function addInventory(){

    let name=document.getElementById("itemName").value.trim();
    let category=document.getElementById("category").value;
    let quantity=document.getElementById("quantity").value;

    if(name==="" || quantity===""){

        alert("Please complete all fields.");

        return;

    }

    inventory.push({

        name:name,
        category:category,
        quantity:quantity

    });

    document.getElementById("itemName").value="";
    document.getElementById("quantity").value="";

    displayInventory();

}

function displayInventory(){

    let table=document.getElementById("inventoryTable");

    table.innerHTML="";

    inventory.forEach((item,index)=>{

        table.innerHTML += `
        <tr>

            <td>${item.name}</td>

            <td>${item.category}</td>

            <td>${item.quantity}</td>

            <td>

                <button onclick="updateInventory(${index})">
                    Update
                </button>

            </td>

        </tr>
        `;

    });

}

function updateInventory(index){

    let qty=prompt("Enter new quantity:", inventory[index].quantity);

    if(qty!==null && qty!==""){

        inventory[index].quantity=qty;

        displayInventory();

    }

}

</script>

</body>
</html>