import React from 'react';
import { Container } from 'react-bootstrap';

function Footer() {
    return (
        <footer style={{
            position: 'fixed',
            bottom: 0,
            left: 0,
            right: 0,
            width: '100%',
            backgroundColor: '#2c3e50',
            borderTop: '3px solid #3498db',
            padding: '20px 0',
            boxShadow: '0 -2px 10px rgba(0,0,0,0.2)',
            zIndex: 1000
        }}>
            <Container>
                <div style={{ textAlign: 'center' }}>
                    <p style={{
                        margin: '5px 0',
                        fontWeight: 'bold',
                        color: '#3498db',
                        fontSize: '18px',
                        letterSpacing: '0.5px'
                    }}>
                         Developed by: Ilyass Chraa
                    </p>
                    <p style={{
                        margin: '5px 0',
                        color: '#ecf0f1',
                        fontSize: '14px'
                    }}>
                        Full Stack Application - Spring Boot • React • MariaDB • Docker
                    </p>
                    <p style={{
                        margin: '5px 0',
                        color: '#95a5a6',
                        fontSize: '12px'
                    }}>
                        © {new Date().getFullYear()} - Academic Project
                    </p>
                </div>
            </Container>
        </footer>
    );
}

export default Footer;