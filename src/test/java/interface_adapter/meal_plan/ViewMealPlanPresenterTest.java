package interface_adapter.meal_plan;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.time.DayOfWeek;
import java.util.List;
import org.junit.jupiter.api.Test;
import use_case.common.PlannedMeal;
import use_case.view_meal_plan.ViewMealPlanOutputData;

class ViewMealPlanPresenterTest {

  private int notifications;

  @Test
  void storedPlanReplacesWhatTheGridShowed() {
    MealPlanViewModel viewModel = new MealPlanViewModel();
    viewModel.getState().setRecipeName("FRIDAY", "LUNCH", "Old meal");
    viewModel.addListener(() -> notifications++);
    ViewMealPlanPresenter presenter = new ViewMealPlanPresenter(viewModel);

    presenter.prepareSuccessView(
        new ViewMealPlanOutputData(
            List.of(new PlannedMeal(DayOfWeek.MONDAY, "DINNER", "Pancakes"))));

    assertEquals("Pancakes", viewModel.getState().getRecipeName("MONDAY", "DINNER"));
    assertEquals("", viewModel.getState().getRecipeName("FRIDAY", "LUNCH"));
    assertEquals(1, notifications);
  }

  @Test
  void failShowsErrorAndKeepsTheGrid() {
    MealPlanViewModel viewModel = new MealPlanViewModel();
    viewModel.getState().setRecipeName("FRIDAY", "LUNCH", "Old meal");
    viewModel.addListener(() -> notifications++);
    ViewMealPlanPresenter presenter = new ViewMealPlanPresenter(viewModel);

    presenter.prepareFailView("Could not load your meal plan. Please try again.");

    assertEquals(
            "Could not load your meal plan. Please try again.",
            viewModel.getState().getErrorMessage());
    assertEquals("Old meal", viewModel.getState().getRecipeName("FRIDAY", "LUNCH"));
    assertEquals(1, notifications);
  }
}
