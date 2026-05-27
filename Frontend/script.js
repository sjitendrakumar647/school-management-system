const url = "http://localhost:8080/teachers";
let editId = null;

window.addEventListener("load", () => {
  getData();
});

async function getData() {
  try {
    const response = await fetch(url);
    if (!response.ok) {
      throw new Error(`Response status: ${response.status}`);
    }
    const result = await response.json();
    displayData(result);
  } catch (error) {
    console.error(error.message);
  }
}

function displayData(teachers) {
  const tbody = document.getElementById("t-data");
  tbody.innerHTML = "";
  
  teachers.forEach((teacher) => {
    const row = document.createElement("tr");

    row.innerHTML = `
        <td class="p-3">${teacher.tid}</td>
        <td class="p-3">${teacher.name}</td>
        <td class="p-3">${teacher.dob}</td>
        <td class="p-3">${teacher.gender}</td>
        <td class="p-3">${teacher.email}</td>
        <td class="p-3">${teacher.phone}</td>
        <td class="p-3">${teacher.place}</td>
        <td class="p-3 flex gap-2">
            <button onclick="editdata(${teacher.tid})" 
                class="bg-blue-500 text-white px-2 py-1 rounded hover:bg-blue-600">
                Edit
            </button>

            <button onclick="deletedata(${teacher.tid})" 
                class="bg-red-500 text-white px-2 py-1 rounded hover:bg-red-600">
                Delete
            </button>
        </td>
    `;

    tbody.appendChild(row);
  });
  console.log(teachers);
}

function saveData(){
  const form = document.querySelector("form");
  
  // get form values
  const formData = new FormData(form);
  
  const teacher = {
    tid: formData.get("tid"),
    name: formData.get("name"),
    dob: formData.get("dob"),
    gender: formData.get("gender"),
    email: formData.get("email"),
    phone: formData.get("phone"),
    place: formData.get("place"),
  }

  if (!validateTeacher(teacher)) {
    return; // stop execution if validation fails
  }

  if(editId === null){
    storeData(teacher);
  }else{
    teacher.tid = editId;
    updateData(teacher);
  }
  console.log(teacher);
}

function validateTeacher(teacher) {

  // Id validation
  if(!teacher.tid || !Number.isInteger(Number(teacher.tid))){
    document.getElementById("tid").innerHTML = "required";
    alert("Id must be an Integer");
    return false;
  }

  // Name validation
  if (!teacher.name || teacher.name.trim().length < 3) {
    document.getElementById("name").innerHTML = "required";
    alert("Name must be at least 3 characters");
    return false;
  }

  // DOB validation
  if (!teacher.dob) {
    document.getElementById("dob").innerHTML = "required";
    alert("Please select Date of Birth");
    return false;
  }

  // Gender validation
  if (!teacher.gender) {
    document.getElementById("gender").innerHTML = "required";
    alert("Please select gender");
    return false;
  }

  // Email validation (regex)
  const emailPattern = /^[^ ]+@[^ ]+\.[a-z]{2,3}$/;
  if (!teacher.email || !emailPattern.test(teacher.email)) {
    document.getElementById("email").innerHTML = "required";
    alert("Enter a valid email");
    return false;
  }

  // Phone validation (10 digits)
  const phonePattern = /^[0-9]{10}$/;
  if (!teacher.phone || !phonePattern.test(teacher.phone)) {
    document.getElementById("phone").innerHTML = "required";
    alert("Enter a valid 10-digit phone number");
    return false;
  }

  // Place validation
  if (!teacher.place || teacher.place.trim() === "") {
    document.getElementById("place").innerHTML = "required";
    alert("Place is required");
    return false;
  }

  return true;
}

function storeData(teacher){
  fetch(url,{
    method: "POST",
    headers: { "Content-Type": "application/json" },
    body: JSON.stringify(teacher),
  })
  .then((response)=>response.text())  // backend return text
  .then((data)=>{
    window.alert(data);
    getData();
    document.querySelector("form").reset();
  })
  .catch((err)=>{
    window.alert("some error occurs while save the data");
  })
}

function updateData(teacher){
  fetch(`${url}/${editId}`,{
    method: "PUT",
    headers: { "Content-Type": "application/json" },
    body: JSON.stringify(teacher),
  })
  .then((response)=>response.text())  // backend return text
  .then((data)=>{
    window.alert(data);
    getData();
    document.querySelector("form").reset();
    document.getElementById("submitBtn").innerText = "Submit";
  })
  .catch((err)=>{
    window.alert("some error occurs while save the data");
  })
}

function editdata(id){
  editId = id; 
  fetch(`${url}/${id}`,{
    method: "GET",
    headers: { "Content-Type": "application/json" },
  })
    .then(res => res.json())
    .then(data => {
      const form = document.querySelector("form");

      form.tid.value = data.tid;
      form.name.value = data.name;
      form.dob.value = data.dob;
      form.email.value = data.email;
      form.phone.value = data.phone;
      form.place.value = data.place;

      // set gender radio
      const genders = document.getElementsByName("gender");
      genders.forEach(g => {
        if (g.value === data.gender) {
          g.checked = true;
        }
      });
      document.getElementById("submitBtn").innerText = "Update";
      // document.getElementById("submitBtn").style.backgroundColor = "green";
      form.tid.disabled = true;
    })
    .catch(err => console.error(err));
}

function deletedata(id){
  fetch(`${url}/${id}`,{
    method: "DELETE",
    headers: { "Content-Type": "application/json" },
  })
  .then((response)=>response.text())  // backend return text
  .then((data)=>{
    window.alert(data);
    getData();
  })
  .catch((err)=>{
    window.alert("some error occurs while update the data");
  })
}