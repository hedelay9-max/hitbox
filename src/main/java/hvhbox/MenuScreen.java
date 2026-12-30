package hvhbox;

import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

public class MenuScreen extends Screen {
    public MenuScreen() { super(Component.literal("HvH Hitbox")); }

    @Override
    protected void init() {
        int x = width / 2 - 100, y = height / 2 - 60;
        add(x, y, 200, Config.enabled ? "Мод: УВІМКНЕНО" : "Мод: ВИМКНЕНО",
            () -> Config.enabled = !Config.enabled);
        add(x, y + 30, 40, "-", () -> Config.expand = Math.max(0.0f, Config.expand - 0.1f));
        add(x + 45, y + 30, 110, String.format("Хітбокс +%.1f", Config.expand), () -> {});
        add(x + 160, y + 30, 40, "+", () -> Config.expand = Math.min(2.0f, Config.expand + 0.1f));
        add(x, y + 55, 40, "-", () -> Config.reach = Math.max(3.0, Config.reach - 0.1));
        add(x + 45, y + 55, 110, String.format("Дальність %.1f", Config.reach), () -> {});
        add(x + 160, y + 55, 40, "+", () -> Config.reach = Math.min(6.0, Config.reach + 0.1));
        add(x, y + 90, 200, "Закрити", this::onClose);
    }

    private void add(int x, int y, int w, String text, Runnable action) {
        addRenderableWidget(Button.builder(Component.literal(text), b -> {
            action.run();
            if (minecraft.screen == this) rebuildWidgets();
        }).bounds(x, y, w, 20).build());
    }

    @Override
    public boolean isPauseScreen() { return false; }
}
