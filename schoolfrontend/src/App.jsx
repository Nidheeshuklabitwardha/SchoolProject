import 'bootstrap/dist/css/bootstrap.min.css';
import './App.css';
import { BrowserRouter, Routes, Route } from 'react-router-dom';
import ShowSchools from'./Components/ShowSchools';
import AddSchool from'./Components/AddSchool';

function App() {
  return (
    <BrowserRouter>
      <Routes>
        <Route path="/" element={<ShowSchools />} />
        <Route path="/add-school" element={<AddSchool />} />
      </Routes>
    </BrowserRouter>
  );
}

export default App;
