package use_case.view_meal_plan;

import entity.MealPlan;
import use_case.common.MealPlanStorageException;
import use_case.common.PlannedMeal;

/**
 * Shows the weekly plan as it is stored, for example when the meal plan screen opens after the app
 * restarts.
 */
public class ViewMealPlanInteractor implements ViewMealPlanInputBoundary {
  private final ViewMealPlanDataAccessInterface planDataAccess;
  private final ViewMealPlanOutputBoundary presenter;

  /**
   * Creates the interactor.
   *
   * @param planDataAccess where the weekly plan is read from
   * @param presenter receives the plan
   */
  public ViewMealPlanInteractor(
      ViewMealPlanDataAccessInterface planDataAccess, ViewMealPlanOutputBoundary presenter) {
    this.planDataAccess = planDataAccess;
    this.presenter = presenter;
  }

  @Override
  public void execute() {
    MealPlan plan;
    try {
      plan = planDataAccess.getMealPlan();
    } catch (MealPlanStorageException exception) {
      presenter.prepareFailView("Could not load your meal plan. Please try again.");
      return;
    }
    presenter.prepareSuccessView(new ViewMealPlanOutputData(PlannedMeal.listFrom(plan)));
  }
}
