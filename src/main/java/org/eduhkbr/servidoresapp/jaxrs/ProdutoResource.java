package org.eduhkbr.servidoresapp.jaxrs;

import jakarta.inject.Inject;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import org.eduhkbr.servidoresapp.jpa.Produto;
import org.eduhkbr.servidoresapp.jpa.IProdutoService;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@Path("/jaxrs/produtos")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class ProdutoResource {

    private final IProdutoService produtoService;

    @Inject
    public ProdutoResource(IProdutoService produtoService) {
        this.produtoService = produtoService;
    }

    @GET
    public Response listarTodos() {
        System.out.println("[JAX-RS] GET /api/jaxrs/produtos");
        List<Produto> produtos = produtoService.listarTodos();
        return Response.ok(produtos).build();
    }

    @GET
    @Path("/{id}")
    public Response buscarPorId(@PathParam("id") Long id) {
        System.out.println("[JAX-RS] GET /api/jaxrs/produtos/" + id);

        return produtoService.buscarPorId(id)
            .map(produto -> Response.ok(produto).build())
            .orElse(Response.status(Response.Status.NOT_FOUND)
                .entity("Produto nao encontrado")
                .build());
    }

    @GET
    @Path("/buscar")
    public Response buscarPorNome(@QueryParam("nome") String nome) {
        System.out.println("[JAX-RS] GET /api/jaxrs/produtos/buscar?nome=" + nome);

        if (nome == null || nome.isEmpty()) {
            return Response.status(Response.Status.BAD_REQUEST)
                .entity("Parametro 'nome' obrigatorio")
                .build();
        }

        List<Produto> produtos = produtoService.buscarPorNome(nome);
        return Response.ok(produtos).build();
    }

    @POST
    public Response criar(Produto produto) {
        System.out.println("[JAX-RS] POST /api/jaxrs/produtos - " + produto.getNome());

        if (produto.getNome() == null || produto.getNome().isEmpty()) {
            return Response.status(Response.Status.BAD_REQUEST)
                .entity("Nome obrigatorio")
                .build();
        }

        Produto produtoSalvo = produtoService.salvar(produto);

        return Response.status(Response.Status.CREATED)
            .entity(produtoSalvo)
            .header("Location", "/api/jaxrs/produtos/" + produtoSalvo.getId())
            .build();
    }

    @PUT
    @Path("/{id}")
    public Response atualizar(@PathParam("id") Long id, Produto produto) {
        System.out.println("[JAX-RS] PUT /api/jaxrs/produtos/" + id);

        try {
            Produto produtoAtualizado = produtoService.atualizar(id, produto);
            return Response.ok(produtoAtualizado).build();
        } catch (RuntimeException e) {
            return Response.status(Response.Status.NOT_FOUND)
                .entity(e.getMessage())
                .build();
        }
    }

    @DELETE
    @Path("/{id}")
    public Response deletar(@PathParam("id") Long id) {
        System.out.println("[JAX-RS] DELETE /api/jaxrs/produtos/" + id);

        try {
            produtoService.deletar(id);
            return Response.noContent().build();
        } catch (Exception e) {
            return Response.status(Response.Status.NOT_FOUND)
                .entity("Produto nao encontrado")
                .build();
        }
    }

    @GET
    @Path("/hello")
    @Produces(MediaType.TEXT_PLAIN)
    public String hello() {
        return "Hello from JAX-RS! Exemplo de API REST usando Jakarta RESTful Web Services.";
    }
}

