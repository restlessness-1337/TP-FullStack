import React, { Component } from 'react';
import { Card, Table, Button, ButtonGroup, Form, Modal, Row, Col } from 'react-bootstrap';
import axios from 'axios';

export default class VoitureListe extends Component {
    constructor(props) {
        super(props);
        this.state = {
            voitures: [],
            selectedVoitures: [],
            showEditModal: false,
            editingVoiture: null
        };
        this.deleteVoiture = this.deleteVoiture.bind(this);
        this.editVoiture = this.editVoiture.bind(this);
        this.handleSelectVoiture = this.handleSelectVoiture.bind(this);
        this.handleSelectAll = this.handleSelectAll.bind(this);
        this.handleBatchEdit = this.handleBatchEdit.bind(this);
        this.handleSaveEdit = this.handleSaveEdit.bind(this);
        this.handleCloseEdit = this.handleCloseEdit.bind(this);
    }

    componentDidMount() {
        this.loadVoitures();
    }

    loadVoitures = () => {
        axios.get("http://localhost:8081/api/voitures", {
            headers: {
                'Authorization': 'Basic ' + btoa('user:password')
            }
        })
            .then(response => {
                const voitures = response.data._embedded.voitures || [];
                // Extraire l'ID depuis les _links
                const voituresWithId = voitures.map(voiture => ({
                    ...voiture,
                    id: voiture._links.self.href.split('/').pop()
                }));
                this.setState({ voitures: voituresWithId });
            })
            .catch(error => {
                console.error('Erreur lors du chargement des voitures:', error);
            });
    };

    editVoiture = (voitureId) => {
        const voiture = this.state.voitures.find(v => v.id === voitureId);
        if (voiture) {
            this.setState({
                editingVoiture: { ...voiture },
                showEditModal: true
            });
        }
    };

    handleSelectVoiture = (voitureId) => {
        const { selectedVoitures } = this.state;
        if (selectedVoitures.includes(voitureId)) {
            this.setState({
                selectedVoitures: selectedVoitures.filter(id => id !== voitureId)
            });
        } else {
            this.setState({
                selectedVoitures: [...selectedVoitures, voitureId]
            });
        }
    };

    handleSelectAll = () => {
        const { voitures, selectedVoitures } = this.state;
        if (selectedVoitures.length === voitures.length) {
            this.setState({ selectedVoitures: [] });
        } else {
            this.setState({ selectedVoitures: voitures.map(v => v.id) });
        }
    };

    handleBatchEdit = () => {
        const { selectedVoitures } = this.state;
        if (selectedVoitures.length === 0) {
            alert('Veuillez sélectionner au moins une voiture à modifier.');
            return;
        }

        // Pour l'édition en lot, on va modifier la première voiture sélectionnée
        const firstSelected = this.state.voitures.find(v => v.id === selectedVoitures[0]);
        if (firstSelected) {
            this.setState({
                editingVoiture: { ...firstSelected },
                showEditModal: true
            });
        }
    };

    handleSaveEdit = () => {
        const { editingVoiture, selectedVoitures } = this.state;
        if (!editingVoiture) return;

        const updatedVoiture = {
            marque: editingVoiture.marque,
            modele: editingVoiture.modele,
            couleur: editingVoiture.couleur,
            immatricule: editingVoiture.immatricule,
            annee: parseInt(editingVoiture.annee),
            prix: parseInt(editingVoiture.prix)
        };

        // Mettre à jour toutes les voitures sélectionnées
        const updatePromises = selectedVoitures.map(voitureId =>
            axios.put(`http://localhost:8081/api/voitures/${voitureId}`, updatedVoiture, {
                headers: {
                    'Authorization': 'Basic ' + btoa('user:password'),
                    'Content-Type': 'application/json'
                }
            })
        );

        Promise.all(updatePromises)
            .then(responses => {
                console.log('Voitures mises à jour:', responses.length);
                this.loadVoitures(); // Recharger la liste
                this.setState({
                    showEditModal: false,
                    editingVoiture: null,
                    selectedVoitures: []
                });
                alert(`${responses.length} voiture(s) mise(s) à jour avec succès !`);
            })
            .catch(error => {
                console.error('Erreur lors de la mise à jour:', error);
                alert('Erreur lors de la mise à jour des voitures');
            });
    };

    handleCloseEdit = () => {
        this.setState({
            showEditModal: false,
            editingVoiture: null
        });
    };

    deleteVoiture = (voitureId) => {
        console.log('Tentative de suppression de la voiture avec ID:', voitureId);
        if (window.confirm(`Êtes-vous sûr de vouloir supprimer cette voiture (ID: ${voitureId}) ?`)) {
            axios.delete(`http://localhost:8081/api/voitures/${voitureId}`, {
                headers: {
                    'Authorization': 'Basic ' + btoa('user:password')
                }
            })
                .then(response => {
                    console.log('Réponse de suppression:', response.status);
                    // ✅ FIX: Recharger la liste complète depuis le serveur
                    this.loadVoitures();
                    alert('Voiture supprimée avec succès !');
                })
                .catch(error => {
                    console.error('Erreur lors de la suppression:', error);
                    alert('Erreur lors de la suppression de la voiture');
                });
        }
    };

    render() {
        const { voitures, selectedVoitures, showEditModal, editingVoiture } = this.state;

        return (
            <div>
                <Card className={"border border-dark bg-dark text-white"}>
                    <Card.Header>
                        <div className="d-flex justify-content-between align-items-center">
                            <span>📋 Liste des Voitures</span>
                            <div>
                                <Button
                                    variant="outline-warning"
                                    size="sm"
                                    onClick={this.handleBatchEdit}
                                    disabled={selectedVoitures.length === 0}
                                    className="me-2"
                                >
                                    ✏️ Modifier sélection ({selectedVoitures.length})
                                </Button>
                                <Button
                                    variant="outline-info"
                                    size="sm"
                                    onClick={this.handleSelectAll}
                                >
                                    {selectedVoitures.length === voitures.length ? 'Désélectionner tout' : 'Sélectionner tout'}
                                </Button>
                            </div>
                        </div>
                    </Card.Header>
                    <Card.Body>
                        <Table bordered hover striped variant="dark">
                            <thead>
                            <tr>
                                <th>
                                    <Form.Check
                                        type="checkbox"
                                        checked={selectedVoitures.length === voitures.length && voitures.length > 0}
                                        onChange={this.handleSelectAll}
                                    />
                                </th>
                                <th>Marque</th>
                                <th>Modele</th>
                                <th>Couleur</th>
                                <th>Immatricule</th>
                                <th>Annee</th>
                                <th>Prix</th>
                                <th>Actions</th>
                            </tr>
                            </thead>
                            <tbody>
                            {voitures.length === 0 ? (
                                <tr align="center">
                                    <td colSpan="8">Aucune Voiture n'est disponible</td>
                                </tr>
                            ) : (
                                voitures.map(voiture => (
                                    <tr key={voiture.id}>
                                        <td>
                                            <Form.Check
                                                type="checkbox"
                                                checked={selectedVoitures.includes(voiture.id)}
                                                onChange={() => this.handleSelectVoiture(voiture.id)}
                                            />
                                        </td>
                                        <td>{voiture.marque}</td>
                                        <td>{voiture.modele}</td>
                                        <td>{voiture.couleur}</td>
                                        <td>{voiture.immatricule}</td>
                                        <td>{voiture.annee}</td>
                                        <td>{voiture.prix}</td>
                                        <td>
                                            <ButtonGroup>
                                                <Button
                                                    size="sm"
                                                    variant="outline-primary"
                                                    onClick={() => this.editVoiture(voiture.id)}
                                                >
                                                    ✏️
                                                </Button>
                                                <Button
                                                    size="sm"
                                                    variant="outline-danger"
                                                    onClick={() => this.deleteVoiture(voiture.id)}
                                                >
                                                    🗑️
                                                </Button>
                                            </ButtonGroup>
                                        </td>
                                    </tr>
                                ))
                            )}
                            </tbody>
                        </Table>
                    </Card.Body>
                </Card>

                {/* Modal d'édition */}
                <Modal show={showEditModal} onHide={this.handleCloseEdit} size="lg">
                    <Modal.Header closeButton>
                        <Modal.Title>
                            {selectedVoitures.length > 1
                                ? `Modifier ${selectedVoitures.length} voitures`
                                : 'Modifier la voiture'
                            }
                        </Modal.Title>
                    </Modal.Header>
                    <Modal.Body>
                        {editingVoiture && (
                            <Form>
                                <Row>
                                    <Col md={6}>
                                        <Form.Group className="mb-3">
                                            <Form.Label>Marque</Form.Label>
                                            <Form.Control
                                                type="text"
                                                value={editingVoiture.marque}
                                                onChange={(e) => this.setState({
                                                    editingVoiture: { ...editingVoiture, marque: e.target.value }
                                                })}
                                            />
                                        </Form.Group>
                                    </Col>
                                    <Col md={6}>
                                        <Form.Group className="mb-3">
                                            <Form.Label>Modèle</Form.Label>
                                            <Form.Control
                                                type="text"
                                                value={editingVoiture.modele}
                                                onChange={(e) => this.setState({
                                                    editingVoiture: { ...editingVoiture, modele: e.target.value }
                                                })}
                                            />
                                        </Form.Group>
                                    </Col>
                                </Row>
                                <Row>
                                    <Col md={6}>
                                        <Form.Group className="mb-3">
                                            <Form.Label>Couleur</Form.Label>
                                            <Form.Control
                                                type="text"
                                                value={editingVoiture.couleur}
                                                onChange={(e) => this.setState({
                                                    editingVoiture: { ...editingVoiture, couleur: e.target.value }
                                                })}
                                            />
                                        </Form.Group>
                                    </Col>
                                    <Col md={6}>
                                        <Form.Group className="mb-3">
                                            <Form.Label>Immatricule</Form.Label>
                                            <Form.Control
                                                type="text"
                                                value={editingVoiture.immatricule}
                                                onChange={(e) => this.setState({
                                                    editingVoiture: { ...editingVoiture, immatricule: e.target.value }
                                                })}
                                            />
                                        </Form.Group>
                                    </Col>
                                </Row>
                                <Row>
                                    <Col md={6}>
                                        <Form.Group className="mb-3">
                                            <Form.Label>Année</Form.Label>
                                            <Form.Control
                                                type="number"
                                                value={editingVoiture.annee}
                                                onChange={(e) => this.setState({
                                                    editingVoiture: { ...editingVoiture, annee: e.target.value }
                                                })}
                                            />
                                        </Form.Group>
                                    </Col>
                                    <Col md={6}>
                                        <Form.Group className="mb-3">
                                            <Form.Label>Prix</Form.Label>
                                            <Form.Control
                                                type="number"
                                                value={editingVoiture.prix}
                                                onChange={(e) => this.setState({
                                                    editingVoiture: { ...editingVoiture, prix: e.target.value }
                                                })}
                                            />
                                        </Form.Group>
                                    </Col>
                                </Row>
                            </Form>
                        )}
                    </Modal.Body>
                    <Modal.Footer>
                        <Button variant="secondary" onClick={this.handleCloseEdit}>
                            Annuler
                        </Button>
                        <Button variant="primary" onClick={this.handleSaveEdit}>
                            {selectedVoitures.length > 1 ? 'Modifier toutes les voitures' : 'Modifier'}
                        </Button>
                    </Modal.Footer>
                </Modal>
            </div>
        );
    }
}