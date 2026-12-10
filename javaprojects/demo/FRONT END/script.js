const API_URL = "http://localhost:8080/api/students";

// Page load ஆனதும் students load பண்ணு
window.onload = loadStudents;

function loadStudents() {
  fetch(API_URL)
    .then(res => res.json())
    .then(data => {
      const tbody = document.getElementById("studentTableBody");
      tbody.innerHTML = "";

      data.forEach(student => {
        tbody.innerHTML += `
          <tr>
            <td>${student.id}</td>
            <td>${student.name}</td>
            <td>${student.age}</td>
            <td>${student.course}</td>
            <td>
              <button class="edit-btn" onclick="editStudent(${student.id}, '${student.name}', ${student.age}, '${student.course}')">Edit</button>
              <button class="delete-btn" onclick="deleteStudent(${student.id})">Delete</button>
            </td>
          </tr>
        `;
      });
    });
}

function saveStudent() {
  const id = document.getElementById("studentId").value;
  const name = document.getElementById("name").value;
  const age = document.getElementById("age").value;
  const course = document.getElementById("course").value;

  if (!name || !age || !course) {
    alert("Please fill all fields!");
    return;
  }

  const studentData = { name, age, course };

  if (id) {
    // Update existing student
    fetch(`${API_URL}/${id}`, {
      method: "PUT",
      headers: { "Content-Type": "application/json" },
      body: JSON.stringify(studentData)
    }).then(() => {
      resetForm();
      loadStudents();
    });
  } else {
    // Add new student
    fetch(API_URL, {
      method: "POST",
      headers: { "Content-Type": "application/json" },
      body: JSON.stringify(studentData)
    }).then(() => {
      resetForm();
      loadStudents();
    });
  }
}

function editStudent(id, name, age, course) {
  document.getElementById("studentId").value = id;
  document.getElementById("name").value = name;
  document.getElementById("age").value = age;
  document.getElementById("course").value = course;
}

function deleteStudent(id) {
  if (confirm("Delete this student?")) {
    fetch(`${API_URL}/${id}`, { method: "DELETE" })
      .then(() => loadStudents());
  }
}

function resetForm() {
  document.getElementById("studentId").value = "";
  document.getElementById("name").value = "";
  document.getElementById("age").value = "";
  document.getElementById("course").value = "";
}