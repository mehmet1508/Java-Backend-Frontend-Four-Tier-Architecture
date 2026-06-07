import { useEffect, useState } from "react";
import axios from 'axios';
import './Driver.css';

const Driver = () => {
    const [drivers, setDrivers] = useState([]);

    useEffect(() => {
        getAllDrivers("http://localhost:8080/driver/all");
    }, []);

    const getAllDrivers = async (url) => {
        try {
            const res = await axios.get(url);
            setDrivers(res.data);
        } catch (err) {
            console.log("Sürücüler alınırken hata:", err);
        }
    };

    return (
        <div className="driver-container">
            <h2>Sürücü Listesi</h2>
            <table className="driver-table">
                <thead>
                <tr>
                    <th>Id</th>
                    <th>Name</th>
                    <th>Address</th>
                    <th>Phone</th>
                </tr>
                </thead>
                <tbody>
                {drivers.map((driver) => (
                    <tr key={driver.id}>
                        <td>{driver.id}</td>
                        <td>{driver.name}</td>
                        <td>{driver.address}</td>
                        <td>{driver.phone}</td>
                    </tr>
                ))}
                </tbody>
            </table>
        </div>
    );
};

export default Driver;
