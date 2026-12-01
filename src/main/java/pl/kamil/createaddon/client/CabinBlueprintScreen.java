package pl.kamil.createaddon.client;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import java.util.ArrayList;
import java.util.List;
import pl.kamil.createaddon.cableway.CabinBlueprint;

/** Client-side blueprint editor. Server material consumption/output is a follow-up network integration. */
public final class CabinBlueprintScreen extends Screen {
    private static final int GRID_W = CabinBlueprint.WIDTH, GRID_H = CabinBlueprint.HEIGHT, CELL = 22;
    private final CabinBlueprint blueprint = new CabinBlueprint();
    private final List<ItemStack> palette = new ArrayList<>();
    private final CabinBlueprint.Material[] materials = CabinBlueprint.Material.values();
    private int selectedPalette = 0;
    private int gridX, gridY;

    public CabinBlueprintScreen() {
        super(Component.literal("Cableway Builder"));
        palette.add(new ItemStack(Items.IRON_BLOCK));
        palette.add(new ItemStack(Items.COPPER_BLOCK));
        palette.add(new ItemStack(Items.GLASS));
        palette.add(new ItemStack(Items.OAK_PLANKS));
        palette.add(new ItemStack(Items.SMOOTH_STONE));
    }

    @Override protected void init() {
        gridX = (width - GRID_W * CELL) / 2 - 70;
        gridY = (height - GRID_H * CELL) / 2 - 8;
        addRenderableWidget(net.minecraft.client.gui.components.Button.builder(
            Component.literal("CREATE CABIN"), b -> {
                String feedback = blueprint.isValid()
                    ? "Blueprint accepted (" + blueprint.blockCount() + " blocks). Server crafting is not connected yet."
                    : "Blueprint needs at least 4 placed blocks, including 3 structural blocks.";
                minecraft.player.displayClientMessage(Component.literal(feedback), false);
            }).bounds(18, height - 42, 138, 24).build());
        addRenderableWidget(net.minecraft.client.gui.components.Button.builder(
            Component.literal("CLEAR"), b -> blueprint.clear())
            .bounds(164, height - 42, 70, 24).build());
        addRenderableableWidget(net.minecraft.client.gui.components.Button.builder(
            Component.literal("DONE"), b -> onClose()).bounds(width - 92, height - 42, 74, 24).build());
    }

    @Override public void render(GuiGraphics g, int mouseX, int mouseY, float partialTick) {
        renderBackground(g, mouseX, mouseY, partialTick);
        g.fill(0,0,width,height,0xE8171D25);
        g.fill(8,8,width-8,height-8,0xE92B313B);
        g.fill(10,10,width-10,42,0xFF3B4654);
        g.drawString(font, "CABLEWAY BUILDER  /  CABIN BLUEPRINT", 20, 22, 0xFFE4B66C, false);
        g.drawString(font, "SELECT MATERIAL  •  CLICK CELLS TO PLACE  •  CLICK AGAIN TO REMOVE", 20, 52, 0xFFB7C1CA, false);
        for(int y=0;y<GRID_H;y++) for(int x=0;x<GRID_W;x++){
            int px=gridX+x*CELL, py=gridY+y*CELL;
            g.fill(px,py,px+CELL-1,py+CELL-1,0xFF111820);
            g.fill(px+1,py+1,px+CELL-2,py+CELL-2,0xFF293541);
            CabinBlueprint.Material cell=blueprint.get(x,y);
            if(cell!=null) {
                g.fill(px+3,py+3,px+CELL-4,py+CELL-4,cell.tint());
                g.fill(px+4,py+4,px+CELL-6,py+CELL-6,0xFF485664);
            }
        }
        int paletteX=width-156;
        g.fill(paletteX-10,58,width-18,height-58,0xFF1C242C);
        g.drawString(font,"MATERIAL COUNTS",paletteX,68,0xFFD4DCE4,false);
        for(int i=0;i<palette.size();i++){
            int y=88+i*28;
            int color=i==selectedPalette?0xFF7C5B32:0xFF37424D;
            g.fill(paletteX-4,y-3,paletteX+132,y+22,color);
            g.renderItem(palette.get(i),paletteX,y);
            int count=blueprint.count(materials[i]);
            g.drawString(font,palette.get(i).getHoverName()+" x"+count,paletteX+22,y+6,0xFFE7E9EC,false);
        }
        g.drawString(font,"BLUEPRINT 12 × 8",gridX,gridY-14,0xFFE1B66D,false);
        int blocks=blueprint.blockCount();
        g.drawString(font,"Placed blocks: "+blocks+" / 96",20,height-60,0xFFE1B66D,false);
        g.drawString(font,blueprint.isValid()?"Blueprint: VALID":"Blueprint: add 4+ blocks",20,height-48,blueprint.isValid()?0xFF7ED69A:0xFFFFC56E,false);
        super.render(g,mouseX,mouseY,partialTick);
    }

    @Override public boolean mouseClicked(double mouseX,double mouseY,int button){
        if(button!=0) return super.mouseClicked(mouseX,mouseY,button);
        int paletteX=width-156;
        for(int i=0;i<palette.size();i++){
            int y=88+i*28;
            if(mouseX>=paletteX-4&&mouseX<=paletteX+132&&mouseY>=y-3&&mouseY<=y+22){
                selectedPalette=i; return true;
            }
        }
        int gx=(int)((mouseX-gridX)/CELL), gy=(int)((mouseY-gridY)/CELL);
        if(mouseX>=gridX&&mouseY>=gridY&&gx>=0&&gx<GRID_W&&gy>=0&&gy<GRID_H){
            if(blueprint.get(gx,gy)==null) blueprint.place(gx,gy,materials[selectedPalette]);
            else blueprint.remove(gx,gy);
            return true;
        }
        return super.mouseClicked(mouseX,mouseY,button);
    }
}
