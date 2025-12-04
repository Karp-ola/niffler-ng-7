package guru.qa.niffler.api;

import guru.qa.niffler.config.Config;
import guru.qa.niffler.model.CategoryJson;
import guru.qa.niffler.model.SpendJson;
import retrofit2.Response;
import retrofit2.Retrofit;
import retrofit2.converter.jackson.JacksonConverterFactory;

import java.io.IOException;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class SpendApiClient {

  private final Retrofit retrofit = new Retrofit.Builder()
      .baseUrl(Config.getInstance().spendUrl())
      .addConverterFactory(JacksonConverterFactory.create())
      .build();

  private final SpendApi spendApi = retrofit.create(SpendApi.class);

  public SpendJson createSpend(SpendJson spend) {
    final Response<SpendJson> response;
      try {
         response =  spendApi.addSpend(spend)
              .execute();
      } catch (IOException e) {
          throw new RuntimeException(e);
      }
      assertEquals(201, response.code());
      return response.body();
  }

  public SpendJson editSpend(SpendJson updatedSpend) {
    final Response<SpendJson> response;
      try {
          response =  spendApi.editSpend(updatedSpend)
                  .execute();
      } catch (IOException e) {
          throw new RuntimeException(e);
      }
      assertEquals(200, response.code());
      return response.body();
  }

  public SpendJson getSpendById(String id, String username) {
    final Response<SpendJson> response;
      try {
          response = spendApi.getSpendsById(id, username)
                  .execute();
      } catch (IOException e) {
          throw new RuntimeException(e);
      }
      assertEquals(200, response.code());
      return response.body();
  }

  public CategoryJson addCategory(CategoryJson category) {
    final Response<CategoryJson> response;
      try {
          response = spendApi.addCategory(category).execute();
      } catch (IOException e) {
          throw new RuntimeException(e);
      }
      assertEquals(200, response.code());
      return response.body();
  }

  public CategoryJson updateCategory(CategoryJson category) {
    final Response<CategoryJson> response;
    try {
      response = spendApi.updateCategory(category).execute();
    } catch (IOException e) {
      throw new RuntimeException(e);
    }
    assertEquals(200, response.code());
    return response.body();
  }


  public List<CategoryJson> getCategories(String username, boolean excludeArchived) {
    final Response<List<CategoryJson>> response;
    try {
      response = spendApi.getCategories(username, excludeArchived).execute();
    } catch (IOException e) {
      throw new RuntimeException(e);
    }
    ;
    assertEquals(200, response.code());
    return response.body();
  }

}
