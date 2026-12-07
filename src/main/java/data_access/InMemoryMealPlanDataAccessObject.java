package data_access;

import entity.MealPlan;
import entity.MealPlanEntry;
import java.time.DayOfWeek;
import java.time.LocalDate;
import use_case.add_meal_to_plan.AddMealToPlanDataAccessInterface;
import use_case.view_meal_plan.ViewMealPlanDataAccessInterface;

/**
 * Keeps the weekly plan in memory, for tests. Nothing is kept after the app closes. The app itself
 * uses {@link SqliteMealPlanDataAccessObject}.
 */
public class InMemoryMealPlanDataAccessObject
    implements AddMealToPlanDataAccessInterface, ViewMealPlanDataAccessInterface {
  private final MealPlan plan;

  /** Creates an empty plan that starts on the Monday of the current week. */
  public InMemoryMealPlanDataAccessObject() {
    this(LocalDate.now().with(DayOfWeek.MONDAY));
  }

  /**
   * Creates an empty plan that starts on the given date.
   *
   * @param weekStartDate the first day of the planned week
   */
  public InMemoryMealPlanDataAccessObject(LocalDate weekStartDate) {
    this.plan = new MealPlan(weekStartDate);
  }

  /**
   * Returns a copy of the plan, so callers cannot change the stored plan without going through
   * {@link #saveEntry(MealPlanEntry)}.
   */
  @Override
  public MealPlan getMealPlan() {
    MealPlan copy = new MealPlan(plan.getWeekStartDate());
    for (MealPlanEntry entry : plan.getEntries()) {
      copy.addEntry(entry);
    }
    return copy;
  }

  @Override
  public void saveEntry(MealPlanEntry entry) {
    plan.addEntry(entry);
  }
}
