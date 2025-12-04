package guru.qa.niffler.api;

import guru.qa.niffler.model.CategoryJson;
import guru.qa.niffler.model.CurrencyValues;
import guru.qa.niffler.model.SpendJson;
import retrofit2.Call;
import retrofit2.http.*;

import javax.annotation.Nullable;
import java.util.List;


public interface SpendApi {

  @POST("internal/spends/add")
  Call<SpendJson> addSpend(@Body SpendJson spend);

  @PATCH("internal/spends/edit")
  Call<SpendJson> editSpend(@Body SpendJson updatedSpend);

  @GET("internal/spends/{id}")
  Call<SpendJson> getSpendsById(@Path("id") String id,
                                @Query("username") String username);

  @GET("internal/spends/all")
  Call<List<SpendJson>> getAllSpends(@Query("username") String username,
                                     @Nullable @Query("filterCurrency") CurrencyValues currencyValues,
                                     @Nullable @Query("from") String from,
                                     @Nullable @Query("to") String to
                                     );

  @DELETE("internal/spends/remove")
  Call<SpendJson> removeSpend(@Query("username") String username,
                              @Query("ids") List<String> ids);

  @POST("internal/categories/add")
  Call<CategoryJson> addCategory(@Body CategoryJson category);

  @PATCH("internal/categories/update")
  Call<CategoryJson> updateCategory(@Body CategoryJson categoryJson);

  @GET("internal/categories/all")
  Call<List<CategoryJson>> getCategories(@Query("username") String username,
                                         @Query("excludeArchived") boolean excludeArchived);



}
