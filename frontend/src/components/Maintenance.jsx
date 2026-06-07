import { useEffect, useState } from "react";
import axios from 'axios';
import './Maintenance.css';

const Maintenance = () => {
    const [maintenances, setMaintenances] = useState([]);

    useEffect(() => {
        getAllMaintenances("http://localhost:8080/maintenance/all");
    }, []);

    const getAllMaintenances = async (url) => {
        try {
            const res = await axios.get(url);
            setMaintenances(res.data);
        } catch (err) {
            console.log("Bakım verileri alınırken hata:", err);
        }
    };

    return (
        <div className="maintenance-container">
            <h2>Bakım Kayıtları</h2>
            <table className="maintenance-table">
                <thead>
                <tr>
                    <th>Id</th>
                    <th>Driver Name</th>
                    <th>Vehicle Brand</th>
                    <th>Purchase Date</th>
                    <th>Delivery Date</th>
                </tr>
                </thead>
                <tbody>
                {maintenances.map((m) => (
                    <tr key={m.id}>
                        <td>{m.id}</td>
                        <td>{m.driverDTO?.name}</td>
                        <td>{m.vehicleDTO?.brand}</td>
                        <td>{m.purchaseDate}</td>
                        <td>{m.deliverDate}</td>
                    </tr>
                ))}
                </tbody>
            </table>
        </div>
    );
};

export default Maintenance;
