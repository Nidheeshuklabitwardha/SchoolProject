import React from 'react'
import Button from 'react-bootstrap/Button';
import { Link } from 'react-router-dom';
import Table from 'react-bootstrap/Table';
import axios from 'axios';
import { useState, useEffect } from 'react';
const ShowSchools = () => {

  const[select,setSelect]=useState([]);
    function fetchdata(){
        axios.get("http://localhost:8080/school/ShowDetails")
        .then(res=>{
            setSelect(res.data);
        })
        .catch(err=>{
            console.log(err);
        })    
    }
     useEffect(()=>{
        fetchdata();
    },[]);

  return (
    <div className="animated-background page-wrapper">

      {/* Flex container for heading and button */}
      <div className="header-bar">
        <h1 className="form-heading">School Lists</h1>
        <Link to="/add-school" style={{ textDecoration: 'none' }}>
          <Button variant="primary" className="btn-submit">
            Add School Details
          </Button>
        </Link>
      </div>

      <Table striped className="school-table">
        <thead>
          <tr>
            <th>Id</th>
            <th> Name</th>
            <th>Email</th>
            <th>Address</th>
            <th>Contact</th>
            <th>City</th>
            <th>State</th>
            <th>Image</th>
          </tr>
        </thead>
        <tbody>
          {select.map((item, i) => {
            return (
              <tr key={i}>
                <td>{item.id}</td>
                <td>{item.name}</td> 
                <td>{item.email}</td> 
                <td>{item.address}</td>
                <td>{item.phone}</td> 
                <td>{item.city}</td> 
                <td>{item.state}</td> 
                <td>
                  {/* Image URL fixed */}
                  <img 
  src={`http://localhost:8080/school/schoolImages/${item.image}`} 
  alt="school" 
  style={{ width: '100px', height: '100px', objectFit: 'cover' }} 
/>

                </td>
              </tr>
            );
          })}
        </tbody>
      </Table>

    </div>
  )
}

export default ShowSchools;
