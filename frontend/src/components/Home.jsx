import React from "react";
import { Container, Card } from "react-bootstrap";
import './Home.css'; // Özel stil dosyamız

const Home = () => {
    return (
        <div className="home-background">
            <Container className="d-flex justify-content-center align-items-center min-vh-100">
                <Card className="text-center p-4 shadow-lg home-card">
                    <Card.Body>
                        <Card.Title className="display-4">Vehicle Maintenance</Card.Title>
                        <Card.Text className="lead">
                            Welcome! Easily manage vehicle maintenance information.
                        </Card.Text>

                    </Card.Body>
                </Card>
            </Container>
        </div>
    );
};

export default Home;
