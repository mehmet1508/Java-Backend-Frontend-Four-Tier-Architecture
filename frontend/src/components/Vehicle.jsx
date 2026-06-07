import { useState, useEffect } from 'react';
import axios from 'axios';
import './Vehicle.css';

const Vehicle = () => {
    const [vehicles, setVehicles] = useState([]);

    useEffect(() => {
        getAllVehicles("http://localhost:8080/vehicle/all");
    }, []);

    const getAllVehicles = async (url) => {
        try {
            const res = await axios.get(url);
            setVehicles(res.data);
        } catch (err) {
            console.error("Araçlar alınırken hata oluştu:", err);
        }
    };

    return (
        <div className="vehicle-container">
            <h2>Araç Listesi</h2>
            <table className="vehicle-table">
                <thead>
                <tr>
                    <th>Id</th>
                    <th>Brand</th>
                    <th>Model</th>
                    <th>Color</th>
                    <th>Type</th>
                </tr>
                </thead>
                <tbody>
                {vehicles.map((vehicle) => (
                    <tr key={vehicle.id}>
                        <td>{vehicle.id}</td>
                        <td>{vehicle.brand}</td>
                        <td>{vehicle.model}</td>
                        <td>{vehicle.color}</td>
                        <td>{vehicle.type}</td>
                    </tr>
                ))}
                </tbody>
            </table>
        </div>
    );
};

export default Vehicle;
