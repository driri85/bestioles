package org.sebsy.bestioles.model;

/** Nombre d'animaux pour une espèce (résultat de AnimalRepository.compterParEspece). */
public record ParEspece(String espece, long nombre) {}
