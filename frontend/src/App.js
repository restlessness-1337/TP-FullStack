import React from 'react';
import './App.css';
import NavigationBar from './Components/NavigationBar';
import { BrowserRouter as Router, Routes, Route } from 'react-router-dom';
import { Container, Row, Col } from 'react-bootstrap';
import Bienvenue from './Components/Bienvenue';
import Footer from './Components/Footer';
import Voiture from './Components/Voiture';
import VoitureListe from './Components/VoitureListe';

function App() {
    const marginTop = { marginTop: "20px" };

    return (
        <Router>
            <div className="App" style={{
                minHeight: '100vh',
                paddingBottom: '140px',
                background: 'linear-gradient(135deg, #667eea 0%, #764ba2 100%)'
            }}>
                <NavigationBar />
                <Container>
                    <Row>
                        <Col lg={12} style={marginTop}>
                            <Routes>
                                <Route path="/" element={<Bienvenue />} />
                                <Route path="/add" element={<Voiture />} />
                                <Route path="/list" element={<VoitureListe />} />
                            </Routes>
                        </Col>
                    </Row>
                </Container>
                <Footer />
            </div>
        </Router>
    );
}

export default App;