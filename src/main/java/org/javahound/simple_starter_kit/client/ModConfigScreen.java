package org.javahound.simple_starter_kit.client;

import com.mojang.logging.LogUtils;
import net.minecraft.client.gui.components.*;
import net.minecraft.client.gui.layouts.*;
import org.javahound.simple_starter_kit.Config;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.CommonComponents;
import net.minecraft.network.chat.Component;
import net.neoforged.fml.ModContainer;
import org.javahound.simple_starter_kit.client.gui.components.ConfigListWidget;
import org.slf4j.Logger;

import java.util.ArrayList;
import java.util.List;

public class ModConfigScreen extends Screen {
    private final Screen parent;
    private final HeaderAndFooterLayout layout = new HeaderAndFooterLayout(this);

    private final List<String> workingList;
    private ConfigListWidget listWidget;

    private static final Logger LOGGER = LogUtils.getLogger();

    public ModConfigScreen(ModContainer container, Screen parent) {
        super(Component.translatable("simple_starter_kit.configuration.screenHeader"));
        this.parent = parent;
        this.workingList = new ArrayList<>(Config.getStringList());
    }

    @Override
    protected void init() {
        this.layout.addTitleHeader(this.title, this.font);

        this.listWidget = this.layout.addToContents(
                new ConfigListWidget(this.minecraft, this.width, this.layout.getContentHeight(), this.layout.getHeaderHeight(), 26)
        );
        this.listWidget.rebuildEntries(this.workingList);

        LinearLayout footer = this.layout.addToFooter(LinearLayout.horizontal().spacing(8));
        footer.addChild(Button.builder(CommonComponents.GUI_CANCEL, btn -> onClose()).width(120).build());
        footer.addChild(Button.builder(CommonComponents.GUI_DONE, btn -> saveAndClose()).width(120).build());

        this.layout.visitWidgets(this::addRenderableWidget);
        this.repositionElements();
    }

    @Override
    protected void repositionElements() {
        this.layout.arrangeElements();
        if (this.listWidget != null) {
            this.listWidget.updateSize(this.width, this.layout);
        }
    }

    private void saveAndClose() {
        Config.saveNewStringList(new ArrayList<>(this.workingList));
        onClose();
    }

    @Override
    public void onClose() {
        assert this.minecraft != null;
        this.minecraft.setScreen(this.parent);
    }
}
