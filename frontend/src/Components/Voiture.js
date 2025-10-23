import React, { Component } from 'react';
import { Card, Form, Button, Col, Row } from 'react-bootstrap';
import axios from 'axios';

export default class Voiture extends Component {
  constructor(props) {
    super(props);
    this.state = {
      marque: '',
      modele: '',
      couleur: '',
      immatricule: '',
      annee: '',
      prix: '',
      show: false,
      message: ''
    };
    this.voitureChange = this.voitureChange.bind(this);
    this.submitVoiture = this.submitVoiture.bind(this);
    this.resetVoiture = this.resetVoiture.bind(this);
  }

  resetVoiture = () => {
    this.setState({
      marque: '',
      modele: '',
      couleur: '',
      immatricule: '',
      annee: '',
      prix: ''
    });
  };

  voitureChange = (event) => {
    this.setState({
      [event.target.name]: event.target.value
    });
  };

  submitVoiture = (event) => {
    event.preventDefault();
    const voiture = {
      marque: this.state.marque,
      modele: this.state.modele,
      couleur: this.state.couleur,
      immatricule: this.state.immatricule,
      annee: parseInt(this.state.annee),
      prix: parseInt(this.state.prix)
    };

    axios.post("http://localhost:8081/api/voitures", voiture, {
      headers: {
        'Authorization': 'Basic ' + btoa('user:password'),
        'Content-Type': 'application/json'
      }
    })
    .then(response => {
      console.log('Voiture ajoutée:', response.data);
      this.setState({
        marque: '',
        modele: '',
        couleur: '',
        immatricule: '',
        annee: '',
        prix: '',
        show: true,
        message: 'Voiture enregistrée avec succès !'
      });
      setTimeout(() => this.setState({ show: false }), 3000);
    })
    .catch(error => {
      console.error('Erreur lors de l\'ajout de la voiture:', error);
      this.setState({ 
        show: true, 
        message: 'Erreur lors de l\'ajout de la voiture' 
      });
      setTimeout(() => this.setState({ show: false }), 3000);
    });
  };

  render() {
    return (
      <div>
        {this.state.show && (
          <div className="alert alert-success" role="alert" 
               style={{ position: 'fixed', top: '20px', right: '20px', zIndex: '1000' }}>
            {this.state.message}
          </div>
        )}
        <Card className="border border-dark bg-dark text-white">
          <Card.Header>
            ➕ Ajouter une Voiture
          </Card.Header>
          <Card.Body>
            <Form onSubmit={this.submitVoiture}>
              <Row>
                <Col md={6}>
                  <Form.Group controlId="formGridMarque">
                    <Form.Label>Marque</Form.Label>
                    <Form.Control
                      name="marque"
                      type="text"
                      value={this.state.marque}
                      onChange={this.voitureChange}
                      className="bg-dark text-white"
                      placeholder="Entrez Marque Voiture"
                      required
                    />
                  </Form.Group>
                </Col>
                <Col md={6}>
                  <Form.Group controlId="formGridModele">
                    <Form.Label>Modele</Form.Label>
                    <Form.Control
                      name="modele"
                      type="text"
                      value={this.state.modele}
                      onChange={this.voitureChange}
                      className="bg-dark text-white"
                      placeholder="Entrez Modele Voiture"
                      required
                    />
                  </Form.Group>
                </Col>
              </Row>
              <Row>
                <Col md={6}>
                  <Form.Group controlId="formGridCouleur">
                    <Form.Label>Couleur</Form.Label>
                    <Form.Control
                      name="couleur"
                      type="text"
                      value={this.state.couleur}
                      onChange={this.voitureChange}
                      className="bg-dark text-white"
                      placeholder="Entrez Couleur Voiture"
                      required
                    />
                  </Form.Group>
                </Col>
                <Col md={6}>
                  <Form.Group controlId="formGridImmatricule">
                    <Form.Label>Immatricule</Form.Label>
                    <Form.Control
                      name="immatricule"
                      type="text"
                      value={this.state.immatricule}
                      onChange={this.voitureChange}
                      className="bg-dark text-white"
                      placeholder="Entrez Immatricule Voiture"
                      required
                    />
                  </Form.Group>
                </Col>
              </Row>
              <Row>
                <Col md={6}>
                  <Form.Group controlId="formGridAnnee">
                    <Form.Label>Annee</Form.Label>
                    <Form.Control
                      name="annee"
                      type="number"
                      value={this.state.annee}
                      onChange={this.voitureChange}
                      className="bg-dark text-white"
                      placeholder="Entrez Annee Voiture"
                      required
                    />
                  </Form.Group>
                </Col>
                <Col md={6}>
                  <Form.Group controlId="formGridPrix">
                    <Form.Label>Prix</Form.Label>
                    <Form.Control
                      name="prix"
                      type="number"
                      value={this.state.prix}
                      onChange={this.voitureChange}
                      className="bg-dark text-white"
                      placeholder="Entrez Prix Voiture"
                      required
                    />
                  </Form.Group>
                </Col>
              </Row>
              <div style={{ textAlign: "right", marginTop: "20px" }}>
                <Button variant="success" type="submit" style={{ marginRight: "10px" }}>
                  💾 Enregistrer
                </Button>
                <Button variant="info" type="button" onClick={this.resetVoiture}>
                  🔄 Reset
                </Button>
              </div>
            </Form>
          </Card.Body>
        </Card>
      </div>
    );
  }
}