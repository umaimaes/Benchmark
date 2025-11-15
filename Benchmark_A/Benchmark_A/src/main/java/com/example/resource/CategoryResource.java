package com.example.resource;

import com.example.model.Category;
import com.example.model.Item;
import com.example.service.CategoryService;
import com.example.service.ItemService;
import jakarta.inject.Inject;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import java.util.List;

@Path("/categories")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class CategoryResource {

    @Inject private CategoryService categoryService;
    @Inject private ItemService itemService;

    @GET
    public List<Category> getAll(
            @QueryParam("page") @DefaultValue("0") int page,
            @QueryParam("size") @DefaultValue("10") int size) {
        return categoryService.findAll(page, size);
    }

    @GET @Path("/{id}")
    public Category getById(@PathParam("id") Long id) {
        return categoryService.findById(id);
    }

    @POST
    public Category create(Category c) {
        return categoryService.create(c);
    }

    @PUT @Path("/{id}")
    public Category update(@PathParam("id") Long id, Category c) {
        return categoryService.update(id, c);
    }

    @DELETE @Path("/{id}")
    public void delete(@PathParam("id") Long id) {
        categoryService.delete(id);
    }

    @GET @Path("/{id}/items")
    public List<Item> getItems(@PathParam("id") Long categoryId,
                               @QueryParam("page") @DefaultValue("0") int page,
                               @QueryParam("size") @DefaultValue("10") int size) {
        return itemService.findByCategory(categoryId, page, size);
    }
}