
import { useState } from "react";
import "./App.css";

function App() {

  const [tasks, setTasks] = useState([
    { id: 1, name: "task 1", completed: true },
    { id: 2, name: "task 2", completed: false },
    { id: 3, name: "task 3", completed: false },
    { id: 4, name: "task 3", completed: false }
  ]);

  const [taskInput, setTaskInput] = useState("");
  const [search, setSearch] = useState("");

  // Add Task
  const addTask = () => {
    if (taskInput.trim() === "") {
      return;
    }

    const newTask = {
      id: Date.now(),
      name: taskInput,
      completed: false
    };

    setTasks([...tasks, newTask]);
    setTaskInput("");
  };

  // Complete or Undo Task
  const toggleTask = (id) => {
    setTasks(
      tasks.map((task) =>
        task.id === id
          ? { ...task, completed: !task.completed }
          : task
      )
    );
  };

  // Delete Task
  const deleteTask = (id) => {
    setTasks(tasks.filter((task) => task.id !== id));
  };

  // Clear All Tasks
  const clearAll = () => {
    setTasks([]);
  };

  // Search Task
  const filteredTasks = tasks.filter((task) =>
    task.name.toLowerCase().includes(search.toLowerCase())
  );

  // Task Count
  const totalTask = tasks.length;

  const completedTask = tasks.filter(
    (task) => task.completed
  ).length;

  const pendingTask = totalTask - completedTask;

  return (
    <div className="container">

      <h1>To Do App</h1>

      <h3>Total Task : {totalTask}</h3>

      <h3>Total Completed Task: {completedTask}</h3>

      <h3>Total Pending Task: {pendingTask}</h3>

      <hr />

      {/* Search Input */}
      <div>
        <input
          type="text"
          placeholder="enter a search"
          value={search}
          onChange={(e) => setSearch(e.target.value)}
        />
      </div>

      {/* Add Task Input */}
      <div>
        <input
          type="text"
          placeholder="enter a task"
          value={taskInput}
          onChange={(e) => setTaskInput(e.target.value)}
          onKeyDown={(e) => {
            if (e.key === "Enter") {
              addTask();
            }
          }}
        />

        <button onClick={addTask}>Add</button>

        <button onClick={clearAll}>Clear All</button>
      </div>

      <hr />

      {/* Display Tasks */}
      <ul>
        {filteredTasks.map((task) => (
          <li key={task.id}>

            <span className={task.completed ? "completed" : ""}>
              {task.name}
            </span>

            <button onClick={() => toggleTask(task.id)}>
              {task.completed ? "undo" : "completed"}
            </button>

            <button onClick={() => deleteTask(task.id)}>
              delete
            </button>

          </li>
        ))}
      </ul>

    </div>
  );
}

export default App;
