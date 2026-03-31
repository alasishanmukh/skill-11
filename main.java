<!DOCTYPE html>

<html>

<head>

<title>React API Integration</title>




<!-- React CDN -->

<script src="https://unpkg.com/react@18/umd/react.development.js"></script>
 
<script src="https://unpkg.com/react-dom@18/umd/react-dom.development.js"></script>




<!-- Babel -->

<script src="https://unpkg.com/@babel/standalone/babel.min.js"></script>




<!-- Axios -->

<script src="https://cdn.jsdelivr.net/npm/axios/dist/axios.min.js"></script>

</head>




<body>

<div id="root"></div>




<script type="text/babel">




function App() {

const [page, setPage] = React.useState("home");




return (

<div>
 
<h2>Dashboard</h2>




<button onClick={() => setPage("local")}>Local Users</button>

<button onClick={() => setPage("api")}>Users API</button>

<button onClick={() => setPage("fake")}>Fake API Posts</button>




<hr />




{page === "local" && <LocalUsers />}

{page === "api" && <UserAPI />}

{page === "fake" && <FakeAPI />}

</div>

);

}




// PART A – Local JSON (Simulated) function LocalUsers() {
const [users, setUsers] = React.useState([]);
 
React.useEffect(() => { const data = [
{name: "Mounika", email: "mounika@gmail.com", phone: "1234567890"},

{name: "Ravi", email: "ravi@gmail.com", phone: "9876543210"},

{name: "Sita", email: "sita@gmail.com", phone: "1112223333"}

];

setUsers(data);

}, []);




return (

<div>

<h3>Local Users</h3>

{users.map((u, i) => (

<p key={i}>{u.name} - {u.email} - {u.phone}</p>

))}

</div>

);

}
 
// PART B – Fetch API function UserAPI() {
const [users, setUsers] = React.useState([]);




React.useEffect(() => { fetch("https://jsonplaceholder.typicode.com/users")
.then(res => res.json())

.then(data => setUsers(data));

}, []);




return (

<div>

<h3>Users API</h3>

{users.map(u => (

<p key={u.id}>{u.name} - {u.email} - {u.phone}</p>

))}

</div>

);

}
 

// PART C – Axios function FakeAPI() {
const [posts, setPosts] = React.useState([]);




const loadData = () => { axios.get("https://dummyjson.com/posts")
.then(res => setPosts(res.data.posts));

};




React.useEffect(() => { loadData();
}, []);




return (

<div>

<h3>Fake API Posts</h3>

<button onClick={loadData}>Refresh</button>
 
{posts.slice(0,5).map(p => (

<p key={p.id}><b>{p.title}</b><br />{p.body}</p>

))}

</div>

);

}




ReactDOM.createRoot(document.getElementById("root")).render(<App />);




</script>

</body>

</html>
