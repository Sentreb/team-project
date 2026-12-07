package use_case.view_meal_plan;

import entity.MealPlan;
import use_case.common.MealPlanStorageException;

/** What the View Meal Plan use case needs from plan storage. */
public interface ViewMealPlanDataAccessInterface {

  /**
   * Returns the user's current weekly plan.
   *
   * @return the plan; an empty plan if nothing is planned, never null
   * @throws MealPlanStorageException if the plan cannot be read
   */
  MealPlan getMealPlan();
}
