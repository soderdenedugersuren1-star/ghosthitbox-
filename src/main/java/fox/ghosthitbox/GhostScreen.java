package fox.ghosthitbox;

import net.minecraft.block.Block;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.text.Text;
import net.minecraft.util.Formatting;

import java.util.Map;

public class GhostScreen extends Screen {
    private static final int BW = 112, BH = 20, GAP = 3;

    private ButtonWidget master;
    private final java.util.List<Map.Entry<Block, ButtonWidget>> blockButtons = new java.util.ArrayList<>();

    public GhostScreen() {
        super(Text.literal("Ghost Hitbox"));
    }

    private static Text masterLabel() {
        return Text.literal("Module: ")
                .append(Text.literal(GhostConfig.enabled ? "ON" : "OFF")
                        .formatted(GhostConfig.enabled ? Formatting.GREEN : Formatting.RED));
    }

    private static Text blockLabel(Block b) {
        boolean on = GhostConfig.BLOCKS.get(b);
        return Text.literal("").append(b.getName().formatted(on ? Formatting.GREEN : Formatting.GRAY));
    }

    private void refreshAll() {
        master.setMessage(masterLabel());
        for (var e : blockButtons) e.getValue().setMessage(blockLabel(e.getKey()));
    }

    @Override
    protected void init() {
        blockButtons.clear();

        int cx = width / 2;
        int topY = 20;

        addDrawableChild(ButtonWidget.builder(Text.literal("All ON").formatted(Formatting.GREEN), b -> {
            GhostConfig.BLOCKS.replaceAll((k, v) -> true);
            refreshAll();
        }).dimensions(cx - BW - BW / 2 - GAP * 2, topY, BW, BH).build());

        master = addDrawableChild(ButtonWidget.builder(masterLabel(), b -> {
            GhostConfig.enabled = !GhostConfig.enabled;
            refreshAll();
        }).dimensions(cx - BW / 2, topY, BW, BH).build());

        addDrawableChild(ButtonWidget.builder(Text.literal("All OFF").formatted(Formatting.RED), b -> {
            GhostConfig.BLOCKS.replaceAll((k, v) -> false);
            refreshAll();
        }).dimensions(cx + BW / 2 + GAP * 2, topY, BW, BH).build());

        int cols = Math.max(1, Math.min(4, (width - 16) / (BW + GAP)));
        int gridW = cols * BW + (cols - 1) * GAP;
        int x0 = cx - gridW / 2;
        int y0 = topY + BH + 12;

        int i = 0;
        for (Block block : GhostConfig.BLOCKS.keySet()) {
            int x = x0 + (i % cols) * (BW + GAP);
            int y = y0 + (i / cols) * (BH + GAP);
            ButtonWidget btn = ButtonWidget.builder(blockLabel(block), b -> {
                GhostConfig.BLOCKS.put(block, !GhostConfig.BLOCKS.get(block));
                b.setMessage(blockLabel(block));
            }).dimensions(x, y, BW, BH).build();
            addDrawableChild(btn);
            blockButtons.add(Map.entry(block, btn));
            i++;
        }
    }

    @Override
    public void render(DrawContext context, int mouseX, int mouseY, float delta) {
        super.render(context, mouseX, mouseY, delta);
        context.drawCenteredTextWithShadow(textRenderer, title, width / 2, 6, 0xFFFFFFFF);
    }

    @Override
    public boolean shouldPause() {
        return false;
    }

    @Override
    public void removed() {
        ConfigStore.save();
    }
}
