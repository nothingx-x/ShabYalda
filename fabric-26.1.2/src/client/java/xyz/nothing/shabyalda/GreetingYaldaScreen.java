package xyz.nothing.shabyalda;


import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.components.MultiLineTextWidget;
import net.minecraft.client.gui.components.toasts.SystemToast;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import xyz.nothing.shabyalda.core.constant.Constants;

public class GreetingYaldaScreen extends Screen {
    protected GreetingYaldaScreen(Component title) {
        super(title);
    }

    @Override
    protected void init() {

        MultiLineTextWidget multiLineTextWidget = new MultiLineTextWidget(
                0,
                0,
                Component.literal(Constants.GREETING),
                this.font).setCentered(true);
        multiLineTextWidget.setPosition(
                (this.width - multiLineTextWidget.getWidth()) / 2,
                this.height / 2 - multiLineTextWidget.getHeight() / 2
        );

        Button button = Button.builder(Component.literal("بستن/close"), _ -> {
            this.onClose();

        }).bounds(width / 2 - 60,
                multiLineTextWidget.getY() + multiLineTextWidget.getHeight() + 10,
                120,
                20).build();

        addRenderableWidget(button);
        addRenderableWidget(multiLineTextWidget);
    }

    @Override
    public void onClose() {
        minecraft.getToastManager().addToast(
                SystemToast.multiline(this.minecraft, SystemToast.SystemToastId.NARRATOR_TOGGLE,
                        Component.nullToEmpty("Shab Yalda"), Component.nullToEmpty("Yalda Mobarak.")
                ));
        super.onClose();
    }
}
