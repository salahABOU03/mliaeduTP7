package com.example.banque_service.web;

import com.example.banque_service.entities.Compte;
import com.example.banque_service.repositories.CompteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import java.util.List;

@Component
@Path("/comptes")
public class CompteRestJaxRSAPI {

    @Autowired
    private CompteRepository compteRepository;

    @GET
    @Produces({MediaType.APPLICATION_JSON})
    public List<Compte> getComptes() {
        return compteRepository.findAll();
    }

    @GET
    @Path("/{id}")
    @Produces({MediaType.APPLICATION_JSON})
    public Compte getCompte(@PathParam("id") Long id) {
        return compteRepository.findById(id).orElse(null);
    }

    @POST
    @Produces({MediaType.APPLICATION_JSON})
    @Consumes({MediaType.APPLICATION_JSON})
    public Compte save(Compte compte) {
        return compteRepository.save(compte);
    }

    @PUT
    @Path("/{id}")
    @Produces({MediaType.APPLICATION_JSON})
    @Consumes({MediaType.APPLICATION_JSON})
    public Compte update(Compte compte, @PathParam("id") Long id) {
        compte.setId(id);
        return compteRepository.save(compte);
    }

    @DELETE
    @Path("/{id}")
    @Produces({MediaType.APPLICATION_JSON})
    public void delete(@PathParam("id") Long id) {
        compteRepository.deleteById(id);
    }
}
