package use_case.view_meal_plan;

/** Output boundary for the View Meal Plan use case. */
public interface ViewMealPlanOutputBoundary {

  /**
   * Shows the weekly plan. The list may be empty.
   *
   * @param outputData every planned meal
   */
  void prepareSuccessView(ViewMealPlanOutputData outputData);

  /**
   * Shows why the plan could not be loaded.
   *
   * @param errorMessage a message for the user
   */
  void prepareFailView(String errorMessage);
}

