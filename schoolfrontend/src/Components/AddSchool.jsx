import React, { useState } from 'react';
import Form from 'react-bootstrap/Form';
import Button from 'react-bootstrap/Button';
import axios from 'axios';


const AddSchool = () => {
  const [name, setName] = useState("");
  const [email, setEmail] = useState("");
  const [address, setAddress] = useState("");
  const [contact, setContact] = useState("");
  const [city, setCity] = useState("");
  const [state, setState] = useState("");
  const [image, setImage] = useState(null);

  function DataSubmit(e) {
    e.preventDefault();

    // You can log or send data here
    const Nidhee = new FormData();
Nidhee.append("Name", name);         
Nidhee.append("Email", email);       
Nidhee.append("Address", address);
Nidhee.append("Phone", contact);     
Nidhee.append("City", city);
Nidhee.append("State", state);
if (image) {
  Nidhee.append("Image", image);     // Capitalized
}
    axios.post("http://localhost:8080/school/Insert", Nidhee).then(
      (res) => {
        console.log(res.data);
        alert("School details added successfully!");
      }).catch((err) => {
        console.error(err);
        alert("Error adding school details.");
      });
  }

  return (
   <div className="animated-background form-wrapper">
      <h1 className="form-heading">
        <i>Add School Details</i>
      </h1>

      <Form className="school-form" onSubmit={DataSubmit}>
        <Form.Group className="mb-3" controlId="formName">
          <Form.Label>Name</Form.Label>
          <Form.Control type="text" placeholder="Enter Name" value={name} onChange={(e)=>setName(e.target.value)} />
        </Form.Group>

        <Form.Group className="mb-3" controlId="formEmail">
          <Form.Label>Email</Form.Label>
          <Form.Control type="email" placeholder="name@example.com" value={email} onChange={(e)=>setEmail(e.target.value)} />
        </Form.Group>

        <Form.Group className="mb-3" controlId="formAddress">
          <Form.Label>Address</Form.Label>
          <Form.Control type="text" placeholder="Enter Address"  value={address} onChange={(e)=>setAddress(e.target.value)}/>
        </Form.Group>

        <Form.Group className="mb-3" controlId="formContact">
          <Form.Label>Contact</Form.Label>
          <Form.Control type="text" placeholder="Enter Phone Number" value={contact} onChange={(e)=>setContact(e.target.value)} />
        </Form.Group>

        <Form.Group className="mb-3" controlId="formCity">
          <Form.Label>City</Form.Label>
          <Form.Control type="text" placeholder="Enter City"  value={city} onChange={(e)=>setCity(e.target.value)}/>
        </Form.Group>

        <Form.Group className="mb-3" controlId="formState">
          <Form.Label>State</Form.Label>
          <Form.Control type="text" placeholder="Enter State" value={state} onChange={(e)=>setState(e.target.value)}/>
        </Form.Group>

        <Form.Group className="mb-3" controlId="formImage">
          <Form.Label>Image</Form.Label>
          <Form.Control type="file"  onChange={(e) => setImage(e.target.files[0])}/>
        </Form.Group>

        <Button variant="primary" type="submit" className="btn-submit">
          Submit
        </Button>
      </Form>
    </div>
  )
}
export default AddSchool;