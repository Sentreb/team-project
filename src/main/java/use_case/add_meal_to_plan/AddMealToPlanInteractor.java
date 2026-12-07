package use_case.add_meal_to_plan;

import entity.MealPlan;
import entity.MealPlanEntry;
import entity.MealType;
import entity.Recipe;
import use_case.common.MealPlanStorageException;
import use_case.common.PlannedMeal;

/** Puts a saved recipe in a day and meal slot of the weekly plan. */
public class AddMealToPlanInteractor implements AddMealToPlanInputBoundary {
  private final SavedRecipeLookup recipeLookup;
  private final AddMealToPlanDataAccessInterface planDataAccess;
  private final AddMealToPlanOutputBoundary presenter;

  /**
   * Creates the interactor.
   *
   * @param recipeLookup where saved recipes are found
   * @param planDataAccess where the weekly plan is read and stored
   * @param presenter receives the result
   */
  public AddMealToPlanInteractor(
      SavedRecipeLookup recipeLookup,
      AddMealToPlanDataAccessInterface planDataAccess,
      AddMealToPlanOutputBoundary presenter) {
    this.recipeLookup = recipeLookup;
    this.planDataAccess = planDataAccess;
    this.presenter = presenter;
  }

  @Override
  public void execute(AddMealToPlanInputData inputData) {
    Recipe recipe = recipeLookup.getSavedRecipe(inputData.getRecipeApiId());
    if (recipe == null) {
      presenter.prepareFailView("That recipe is not in your saved recipes.");
      return;
    }

    MealType mealType = MealType.valueOf(inputData.getMealSlot());
    MealPlan updatedPlan;
    try {
      MealPlanEntry current = planDataAccess.getMealPlan().getEntry(inputData.getDay(), mealType);
      if (current != null && !inputData.isReplaceExisting()) {
        presenter.prepareConfirmReplaceView(current.getRecipe().getName());
        return;
      }

      planDataAccess.saveEntry(new MealPlanEntry(inputData.getDay(), mealType, recipe));
      updatedPlan = planDataAccess.getMealPlan();
    } catch (MealPlanStorageException exception) {
      presenter.prepareFailView("The meal was not added. Please try again.");
      return;
    }

    presenter.prepareSuccessView(
            new AddMealToPlanOutputData(recipe.getName(), PlannedMeal.listFrom(updatedPlan)));
  }
}
