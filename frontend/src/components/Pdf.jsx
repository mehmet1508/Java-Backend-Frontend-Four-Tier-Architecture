import { useEffect, useState } from "react";
import axios from "axios";
import { Spinner } from "react-bootstrap";
import './Pdf.css';

const Pdf = () => {
    const [loading, setLoading] = useState(true);
    const [success, setSuccess] = useState(false);

    useEffect(() => {
        getAllDrivers("http://localhost:8080/driver/pdf");
    }, []);

    const getAllDrivers = async (url) => {
        try {
            await axios.get(url);
            setSuccess(true);
        } catch (error) {
            console.error("PDF oluşturulurken hata oluştu:", error);
            setSuccess(false);
        } finally {
            setLoading(false);
        }
    };

    return (
        <div className="pdf-container">
            {loading ? (
                <>
                    <Spinner animation="border" role="status" />
                    <p>PDF oluşturuluyor...</p>
                </>
            ) : success ? (
                <>
                    <h2>🎉 PDF başarıyla oluşturuldu!</h2>
                    <p>PDF dosyanız başarıyla hazırlandı. İndirme işlemi tarayıcınızda otomatik başlamış olabilir.</p>
                </>
            ) : (
                <>
                    <h2>❌ PDF oluşturulamadı!</h2>
                    <p>Lütfen bağlantınızı kontrol edin ya da tekrar deneyin.</p>
                </>
            )}
        </div>
    );
};

export default Pdf;
