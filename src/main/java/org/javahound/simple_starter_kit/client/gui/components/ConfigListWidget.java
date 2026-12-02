package org.javahound.simple_starter_kit.client.gui.components;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.*;
import net.minecraft.client.gui.components.events.GuiEventListener;
import net.minecraft.client.gui.narration.NarratableEntry;
import net.minecraft.network.chat.Component;
import org.jetbrains.annotations.NotNull;

import java.util.List;

public class ConfigListWidget extends ContainerObjectSelectionList<ConfigListWidget.Entry> {
    private List<String> backingList;

    public ConfigListWidget(Minecraft minecraft, int width, int height, int y, int itemHeight) {
        super(minecraft, width, height, y, itemHeight);
    }

    @Override
    public int getRowWidth() {
        return Math.min(310, this.width - 40);
    }

    public void rebuildEntries(List<String> values) {
        this.backingList = values;
        double previousScroll = this.getScrollAmount();

        this.clearEntries();
        for (int i = 0; i < values.size(); i++) {
            this.addEntry(new ListItemEntry(i, values.get(i)));
        }
        this.addEntry(new AddItemEntry());

        this.setScrollAmount(previousScroll);
    }

    public abstract static class Entry extends ContainerObjectSelectionList.Entry<Entry> {}

    private class ListItemEntry extends Entry {
        private final StringWidget indexLabel;
        private final StringWidget hintLabel;
        private final EditBox editBox;
        private final Button removeButton;
        private final List<AbstractWidget> widgets;

        ListItemEntry(int index, String initialValue) {
            Font font = Minecraft.getInstance().font;

            this.indexLabel = new StringWidget(Component.literal("#" + (index + 1)), font).alignLeft();
            this.hintLabel = new StringWidget(Component.literal("Value:"), font).alignLeft();

            this.editBox = new EditBox(font, 0, 0, 150, 20, Component.literal("Entry " + (index + 1)));
            this.editBox.setMaxLength(256);
            this.editBox.setValue(initialValue);
            this.editBox.setResponder(newValue -> backingList.set(index, newValue));

            this.removeButton = Button.builder(Component.literal("✕"), btn -> {
                backingList.remove(index);
                rebuildEntries(backingList);
            }).size(20, 20).build();

            this.widgets = List.of(this.indexLabel, this.hintLabel, this.editBox, this.removeButton);
        }

        @Override
        public void render(@NotNull GuiGraphics graphics, int index, int top, int left, int width, int height,
                           int mouseX, int mouseY, boolean hovering, float partialTick) {
            int gap = 6;
            int yCentered = top + (height - 20) / 2;
            int textY = top + (height - 9) / 2;

            this.indexLabel.setPosition(left, textY);
            this.indexLabel.setWidth(24);

            this.hintLabel.setPosition(left + 24 + gap, textY);
            this.hintLabel.setWidth(38);

            int removeX = left + width - 20;
            this.removeButton.setPosition(removeX, yCentered);

            int editBoxX = left + 24 + gap + 38 + gap;
            int editBoxWidth = Math.max(60, removeX - gap - editBoxX);
            this.editBox.setPosition(editBoxX, yCentered);
            this.editBox.setWidth(editBoxWidth);

            for (AbstractWidget widget : this.widgets) {
                widget.render(graphics, mouseX, mouseY, partialTick);
            }
        }

        @Override
        public @NotNull List<? extends GuiEventListener> children() {
            return List.of(this.editBox, this.removeButton);
        }

        @Override
        public @NotNull List<? extends NarratableEntry> narratables() {
            return List.of(this.editBox, this.removeButton);
        }
    }

    private class AddItemEntry extends Entry {
        private final Button addButton;

        AddItemEntry() {
            this.addButton = Button.builder(Component.literal("+ Add Entry"), btn -> {
                backingList.add("");
                rebuildEntries(backingList);
                setScrollAmount(getMaxScroll());
            }).size(120, 20).build();
        }

        @Override
        public void render(@NotNull GuiGraphics graphics, int index, int top, int left, int width, int height,
                           int mouseX, int mouseY, boolean hovering, float partialTick) {
            this.addButton.setPosition(left + (width - this.addButton.getWidth()) / 2, top + (height - 20) / 2);
            this.addButton.render(graphics, mouseX, mouseY, partialTick);
        }

        @Override
        public @NotNull List<? extends GuiEventListener> children() {
            return List.of(this.addButton);
        }

        @Override
        public @NotNull List<? extends NarratableEntry> narratables() {
            return List.of(this.addButton);
        }
    }
}