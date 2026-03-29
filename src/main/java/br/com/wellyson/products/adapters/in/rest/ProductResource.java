package br.com.wellyson.products.adapters.in.rest;

import java.util.List;

import org.eclipse.microprofile.openapi.annotations.Operation;
import org.eclipse.microprofile.openapi.annotations.media.Content;
import org.eclipse.microprofile.openapi.annotations.media.Schema;
import org.eclipse.microprofile.openapi.annotations.responses.APIResponse;
import org.eclipse.microprofile.openapi.annotations.tags.Tag;

import br.com.wellyson.products.adapters.in.rest.dtos.CreateProductRequest;
import br.com.wellyson.products.adapters.in.rest.dtos.ProductResponse;
import br.com.wellyson.products.adapters.in.rest.dtos.UpdateProductRequest;
import br.com.wellyson.products.application.ports.in.CreateProductUseCase;
import br.com.wellyson.products.application.ports.in.DeactivateProductUseCase;
import br.com.wellyson.products.application.ports.in.FindProductByIdUseCase;
import br.com.wellyson.products.application.ports.in.FindProductsUseCase;
import br.com.wellyson.products.application.ports.in.UpdateProductUseCase;
import br.com.wellyson.products.domain.enums.ProductStatus;
import br.com.wellyson.products.domain.models.Product;
import br.com.wellyson.products.mappers.ProductCommandMapper;
import br.com.wellyson.products.mappers.ProductDtoMapper;
import br.com.wellyson.shared.dtos.ErrorResponse;
import br.com.wellyson.shared.dtos.PageRequest;
import br.com.wellyson.shared.dtos.PageResult;
import br.com.wellyson.shared.dtos.PagedResponseDTO;
import jakarta.inject.Inject;
import jakarta.validation.Valid;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.DELETE;
import jakarta.ws.rs.DefaultValue;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.PATCH;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.QueryParam;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

@Path("/")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
@Tag(name = "Products")
public class ProductResource {

    @Inject CreateProductUseCase createProductUseCase;
    @Inject FindProductsUseCase findProductsUseCase;
    @Inject FindProductByIdUseCase findProductByIdUseCase;
    @Inject UpdateProductUseCase updateProductUseCase;
    @Inject DeactivateProductUseCase deactivateProductUseCase;
    @Inject ProductCommandMapper productCommandMapper;
    @Inject ProductDtoMapper productDtoMapper;

    @POST
    @Path("/product")
    @Operation(summary = "Criar produto")
    @APIResponse(responseCode = "201", description = "Produto criado com sucesso",
            content = @Content(schema = @Schema(implementation = ProductResponse.class)))
    @APIResponse(responseCode = "400", description = "Dados inválidos",
            content = @Content(schema = @Schema(implementation = ErrorResponse.class)))
    @APIResponse(responseCode = "422", description = "Violação de constraint",
            content = @Content(schema = @Schema(implementation = ErrorResponse.class)))
    public Response create(@Valid CreateProductRequest request) {
        Product product = createProductUseCase.execute(productCommandMapper.create(request));
        return Response.status(Response.Status.CREATED).entity(productDtoMapper.toDTO(product)).build();
    }

    @GET
    @Path("/products")
    @Operation(summary = "Listar produtos com filtros e paginação opcionais")
    @APIResponse(responseCode = "200", description = "Lista paginada de produtos")
    public Response findProducts(
            @QueryParam("brand") String brand,
            @QueryParam("category") String category,
            @QueryParam("status") ProductStatus status,
            @QueryParam("page") @DefaultValue("0") int page,
            @QueryParam("size") @DefaultValue("10") int size) {
        PageResult<Product> result = findProductsUseCase.execute(brand, category, status, new PageRequest(page, size));
        List<ProductResponse> content = result.content().stream().map(productDtoMapper::toDTO).toList();
        return Response.ok(new PagedResponseDTO<>(content, page, size, result.total())).build();
    }

    @GET
    @Path("/product/{id}")
    @Operation(summary = "Buscar produto por ID")
    @APIResponse(responseCode = "200", description = "Produto encontrado",
            content = @Content(schema = @Schema(implementation = ProductResponse.class)))
    @APIResponse(responseCode = "404", description = "Produto não encontrado",
            content = @Content(schema = @Schema(implementation = ErrorResponse.class)))
    public Response findById(@PathParam("id") Long id) {
        return Response.ok(productDtoMapper.toDTO(findProductByIdUseCase.execute(id))).build();
    }

    @PATCH
    @Path("/product/{id}")
    @Operation(summary = "Atualizar produto")
    @APIResponse(responseCode = "200", description = "Produto atualizado com sucesso",
            content = @Content(schema = @Schema(implementation = ProductResponse.class)))
    @APIResponse(responseCode = "400", description = "Dados inválidos",
            content = @Content(schema = @Schema(implementation = ErrorResponse.class)))
    @APIResponse(responseCode = "404", description = "Produto não encontrado",
            content = @Content(schema = @Schema(implementation = ErrorResponse.class)))
    public Response update(@PathParam("id") Long id, @Valid UpdateProductRequest request) {
        Product product = updateProductUseCase.execute(id, productCommandMapper.update(request));
        return Response.ok(productDtoMapper.toDTO(product)).build();
    }

    @DELETE
    @Path("/product/{id}")
    @Operation(summary = "Desativar produto")
    @APIResponse(responseCode = "204", description = "Produto desativado com sucesso")
    @APIResponse(responseCode = "404", description = "Produto não encontrado",
            content = @Content(schema = @Schema(implementation = ErrorResponse.class)))
    public Response deactivate(@PathParam("id") Long id) {
        deactivateProductUseCase.execute(id);
        return Response.noContent().build();
    }
}
