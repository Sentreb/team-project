package use_case.view_meal_plan;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import data_access.InMemoryMealPlanDataAccessObject;
import entity.MealPlanEntry;
import entity.MealType;
import entity.Recipe;
import java.time.DayOfWeek;
import java.time.LocalDate;
import java.util.List;
import org.junit.jupiter.api.Test;
import use_case.common.MealPlanStorageException;
import use_case.common.PlannedMeal;

class ViewMealPlanInteractorTest {

  private final RecordingPresenter presenter = new RecordingPresenter();

  @Test
  void presentsEveryPlannedMeal() {
    InMemoryMealPlanDataAccessObject plans =
            new InMemoryMealPlanDataAccessObject(LocalDate.of(2026, 11, 30));
    plans.saveEntry(
            new MealPlanEntry(
                    DayOfWeek.MONDAY,
                    MealType.DINNER,
                    new Recipe("52854", "Pancakes", "", List.of(), "", "")));
    ViewMealPlanInteractor interactor = new ViewMealPlanInteractor(plans, presenter);

    interactor.execute();

    List<PlannedMeal> meals = presenter.received.getPlannedMeals();
    assertEquals(1, meals.size());
    assertEquals(DayOfWeek.MONDAY, meals.get(0).getDay());
    assertEquals("DINNER", meals.get(0).getMealSlot());
    assertEquals("Pancakes", meals.get(0).getRecipeName());
  }

  @Test
  void emptyPlanIsPresentedAsAnEmptyList() {
    ViewMealPlanInteractor interactor =
            new ViewMealPlanInteractor(new InMemoryMealPlanDataAccessObject(), presenter);

    interactor.execute();

    assertTrue(presenter.received.getPlannedMeals().isEmpty());
  }

  @Test
  void readFailureShowsMessage() {
    ViewMealPlanDataAccessInterface unreadablePlans =
            () -> {
              throw new MealPlanStorageException("Database unavailable.");
            };
    ViewMealPlanInteractor interactor = new ViewMealPlanInteractor(unreadablePlans, presenter);

    interactor.execute();

    assertEquals("Could not load your meal plan. Please try again.", presenter.errorMessage);
    assertNull(presenter.received);
  }

  /** Remembers which output method the interactor called, so tests can check it. */
  private static class RecordingPresenter implements ViewMealPlanOutputBoundary {
    private ViewMealPlanOutputData received;
    private String errorMessage;

    @Override
    public void prepareSuccessView(ViewMealPlanOutputData outputData) {
      received = outputData;
    }

    @Override
    public void prepareFailView(String errorMessage) {
      this.errorMessage = errorMessage;
    }
  }
}
