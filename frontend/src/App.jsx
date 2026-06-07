import React from "react";
import { BrowserRouter as Router, Route, Routes, Link } from "react-router-dom";
import { Navbar, Nav, Container } from "react-bootstrap";
import Home from "./components/Home";
import Vehicle from "./components/Vehicle";
import Driver from "./components/Driver";
import Maintenance from "./components/Maintenance";
import Pdf from "./components/Pdf";
import About from "./components/About";

function App() {
    return (
        <Router>
            <Navbar bg="dark" variant="dark" expand="lg">
                <Container>
                    <Navbar.Brand as={Link} to="/">Vehicle Maintenance</Navbar.Brand>
                    <Navbar.Toggle aria-controls="navbar-nav" />
                    <Navbar.Collapse id="navbar-nav">
                        <Nav className="ms-auto">
                            <Nav.Link as={Link} to="/">Home</Nav.Link>
                            <Nav.Link as={Link} to="/vehicles">Vehicles</Nav.Link>
                            <Nav.Link as={Link} to="/drivers">Drivers</Nav.Link>
                            <Nav.Link as={Link} to="/maintenance">Maintenance</Nav.Link>
                            <Nav.Link as={Link} to="/pdf">Pdf</Nav.Link>
                            <Nav.Link as={Link} to="/about">About</Nav.Link>
                        </Nav>
                    </Navbar.Collapse>
                </Container>
            </Navbar>

            <Routes>
                <Route path="/" element={<Home />} />
                <Route path="/vehicles" element={<Vehicle />} />
                <Route path="/drivers" element={<Driver />} />
                <Route path="/maintenance" element={<Maintenance />} />
                <Route path="/pdf" element={<Pdf />} />
                <Route path="/about" element={<About />} />
            </Routes>
        </Router>
    );
}

export default App;
