package guru.qa.niffler.api;

import guru.qa.niffler.model.CategoryJson;
import guru.qa.niffler.model.SpendJson;
import retrofit2.Call;
import retrofit2.http.*;

import java.util.List;


public interface SpendApi {

  @POST("internal/spends/add")
  Call<SpendJson> addSpend(@Body SpendJson spend);

  @PATCH("internal/spends/edit")
  Call<SpendJson> editSpend(@Body SpendJson updatedSpend);

  @GET("internal/spends/{id}")
  Call<SpendJson> getSpendsById(@Path("id") String id);

  @GET("internal/spends/all")
  Call<List<SpendJson>> getAllSpends();

  @DELETE("internal/spends/remove")
  Call<SpendJson> removeSpend();

  @POST("internal/categories/add")
  Call<CategoryJson> addCategory(@Body CategoryJson category);

  @PATCH("internal/categories/update")
  Call<CategoryJson> updateCategory(@Body CategoryJson categoryJson);

  @GET("internal/categories/all")
  Call<List<CategoryJson>> getCategories(@Query("username") String username);



}
