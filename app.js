

// document.getElementById("fetch-timetable").addEventListener("click", function() {
//     const userType = document.getElementById("user-type").value;
//     const userInput = document.getElementById("user-input").value.trim();

//     if (!userInput) {
//         alert("Please enter a name or batch.");
//         return;
//     }

//     let apiUrl = "";
//     if (userType === "teacher") {
//         apiUrl = `http://localhost:5000/schedule/teacher/${userInput}`;  // Corrected port and route
//     } else if (userType === "student") {
//         apiUrl = `http://localhost:5000/schedule/student/${userInput}`;  // Corrected port and route
//     }

//     // Fetch data from the backend
//     fetch(apiUrl)
//         .then(response => response.json())
//         .then(data => {
//             // Clear existing timetable data
//             const timetableTable = document.getElementById("timetable-table").getElementsByTagName('tbody')[0];
//             timetableTable.innerHTML = "";

//             if (data.length === 0) {
//                 alert("No data found.");
//                 return;
//             }

//             // Populate the timetable
//             data.forEach(item => {
//                 const row = timetableTable.insertRow();
//                 row.insertCell(0).textContent = item.day;
//                 row.insertCell(1).textContent = item.time_slot;
//                 row.insertCell(2).textContent = item.classroom_name;
//                 row.insertCell(3).textContent = item.teacher_name;
//             });
//         })
//         .catch(error => {
//             console.error("Error fetching timetable data:", error);
//             alert("Error fetching data. Please try again later.");
//         });
// });

document.getElementById("fetch-timetable").addEventListener("click", function() {
    const userType = document.getElementById("user-type").value;
    const userInput = document.getElementById("user-input").value.trim();

    if (!userInput) {
        alert("Please enter a name or batch.");
        return;
    }

    let apiUrl = "";
    
    // Check if the user is selecting 'teacher', 'student', or 'classroom'
    if (userType === "teacher") {
        apiUrl = `http://localhost:5000/schedule/teacher/${userInput}`;
    } else if (userType === "student") {
        apiUrl = `http://localhost:5000/schedule/student/${userInput}`;
    } else if (userType === "classroom") {  // Handle classroom input
        apiUrl = `http://localhost:5000/schedule/classroom/${userInput}`;
    }

    // Fetch data from the backend
    fetch(apiUrl)
        .then(response => response.json())
        .then(data => {
            // Clear existing timetable data
            const timetableTable = document.getElementById("timetable-table").getElementsByTagName('tbody')[0];
            timetableTable.innerHTML = "";

            if (data.length === 0) {
                alert("No data found.");
                return;
            }

            // Populate the timetable
            data.forEach(item => {
                const row = timetableTable.insertRow();
                row.insertCell(0).textContent = item.day;
                row.insertCell(1).textContent = item.time_slot;
                row.insertCell(2).textContent = item.classroom_name;
                row.insertCell(3).textContent = item.teacher_name;
                row.insertCell(4).textContent = item.batch_name;
            });
        })
        .catch(error => {
            console.error("Error fetching timetable data:", error);
            alert("Error fetching data. Please try again later.");
        });
});
