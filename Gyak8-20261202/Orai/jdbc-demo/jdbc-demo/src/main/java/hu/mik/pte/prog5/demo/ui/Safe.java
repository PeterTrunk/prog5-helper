package hu.mik.pte.prog5.demo.ui;

import com.vaadin.flow.component.notification.Notification;
import com.vaadin.flow.component.notification.NotificationVariant;

import java.util.function.Supplier;

// Shows repository errors as a notification instead of crashing the UI
final class Safe {

    private Safe() {
    }

    static <T> T get(Supplier<T> action, T fallback) {
        try {
            return action.get();
        } catch (RuntimeException e) {
            showError(e);
            return fallback;
        }
    }

    static boolean run(Runnable action) {
        try {
            action.run();
            return true;
        } catch (RuntimeException e) {
            showError(e);
            return false;
        }
    }

    private static void showError(RuntimeException e) {
        var notification = Notification.show(e.getClass().getSimpleName() + ": " + e.getMessage(),
                6000, Notification.Position.BOTTOM_END);
        notification.addThemeVariants(NotificationVariant.LUMO_ERROR);
    }
}
