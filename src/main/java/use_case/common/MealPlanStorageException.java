package use_case.common;

/**
 * Thrown when the weekly meal plan cannot be read or stored, for example if the database is
 * unavailable. Every use case that reads the plan can get it, so it lives in {@code
 * use_case.common}.
 *
 * <p>Unchecked on purpose: the grocery list storage reads the plan through a {@code
 * Supplier<MealPlan>}, which cannot throw checked exceptions. Interactors that read or store the
 * plan catch it and tell the user through their presenter.
 */
public class MealPlanStorageException extends RuntimeException {

  /**
   * Creates the exception with a message.
   *
   * @param message what went wrong
   */
  public MealPlanStorageException(String message) {
    super(message);
  }

  /**
   * Creates the exception with a message and the underlying cause.
   *
   * @param message what went wrong
   * @param cause the original exception
   */
  public MealPlanStorageException(String message, Throwable cause) {
    super(message, cause);
  }
}
