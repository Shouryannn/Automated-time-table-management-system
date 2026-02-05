const express = require('express');
const mysql = require('mysql2');
const cors = require('cors');

// Set up Express app
const app = express();
app.use(cors());
app.use(express.json());  // for parsing JSON request bodies

// MySQL connection
const db = mysql.createConnection({
  host: 'localhost',
  user: 'root',   // replace with your MySQL username
  password: 'Yash@#123',   // replace with your MySQL password
  database: 'timetable_db'  // replace with your database name
});

db.connect(err => {
  if (err) {
    console.error('Database connection failed: ' + err.stack);
    return;
  }
  console.log('Connected to the database');
});

// Routes for fetching data
app.get('/schedule/student/:batchName', (req, res) => {
  const batchName = req.params.batchName;
  const query = `
    SELECT * FROM student_schedule WHERE batch_name = ?
  `;
  db.query(query, [batchName], (err, results) => {
    if (err) {
      res.status(500).json({ error: err.message });
    } else {
      res.json(results);
    }
  });
});

app.get('/schedule/teacher/:teacherName', (req, res) => {
  const teacherName = req.params.teacherName;
  const query = `
    SELECT * FROM teacher_schedule WHERE teacher_name = ?
  `;
  db.query(query, [teacherName], (err, results) => {
    if (err) {
      res.status(500).json({ error: err.message });
    } else {
      res.json(results);
    }
  });
});

app.get('/schedule/classroom/:classroomName', (req, res) => {
  const classroomName = req.params.classroomName;
  const query = `
    SELECT * FROM classroom_schedule WHERE classroom_name = ?
  `;
  db.query(query, [classroomName], (err, results) => {
    if (err) {
      res.status(500).json({ error: err.message });
    } else {
      res.json(results);
    }
  });
});

// Start the server
const PORT = process.env.PORT || 5000;
app.listen(PORT, () => {
  console.log(`Server is running on port ${PORT}`);
});
