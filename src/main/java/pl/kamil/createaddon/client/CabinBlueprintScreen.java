package pl.kamil.createaddon.client;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import java.util.ArrayList;
import java.util.List;

/**
 * Full-screen blueprint editor UI prototype.
 * This screen intentionally keeps blueprint cells client-side until server packet
 * validation/material consumption is implemented; it does not mint a cabin item.
 */
public final class CabinBlueprintScreen extends Screen {
    private static final int GRID_W = 12, GRID_H = 8, CELL = 22;
    private final List<ItemStack> palette = new ArrayList<>();
    private final ItemStack[][] cells = new ItemStack[GRID_H][GRID_W];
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
                minecraft.player.displayClientMessage(Component.literal(
                    "Blueprint preview only: server-side inventory crafting is not connected yet."), false);
            }).bounds(18, height - 42, 138, 24).build());
        addRenderableWidget(net.minecraft.client.gui.components.Button.builder(
            Component.literal("CLEAR"), b -> {
                for (int y=0;y<GRID_H;y++) for (int x=0;x<GRID_W;x++) cells[y][x]=null;
            }).bounds(164, height - 42, 70, 24).build());
        addRenderableWidget(net.minecraft.client.gui.components.Button.builder(
            Component.literal("DONE"), b -> onClose()).bounds(width - 92, height - 42, 74, 24).build());
    }

    @Override public void render(GuiGraphics g, int mouseX, int mouseY, float partialTick) {
        renderBackground(g, mouseX, mouseY, partialTick);
        g.fill(0,0,width,height,0xE8171D25);
        g.fill(8,8,width-8,height-8,0xE92B313B);
        g.fill(10,10,width-10,42,0xFF3B4654);
        g.drawString(font, "CABLEWAY BUILDER  /  CABIN BLUEPRINT", 20, 22, 0xFFE4B66C, false);
        g.drawString(font, "SELECT MATERIAL  •  CLICK CELLS TO PLACE  •  CLICK AGAIN TO REMOVE", 20, 52, 0xFFB7C1CA, false);
        // Blueprint grid.
        for(int y=0;y<GRID_H;y++) for(int x=0;x<GRID_W;x++){
            int px=gridX+x*CELL, py=gridY+y*CELL;
            g.fill(px,py,px+CELL-1,py+CELL-1,0xFF111820);
            g.fill(px+1,py+1,px+CELL-2,py+CELL-2,0xFF293541);
            if(cells[y][x]!=null) {
                int tint = cells[y][x].is(Items.GLASS)?0xFF6DAFC5:
                    cells[y][x].is(Items.COPPER_BLOCK)?0xFFC7824D:
                    cells[y][x].is(Items.OAK_PLANKS)?0xFF9A7546:0xFF9DAAB5;
                g.fill(px+3,py+3,px+CELL-4,py+CELL-4,tint);
                g.fill(px+4,py+4,px+CELL-6,py+CELL-6,0xFF485664);
            }
        }
        // Inventory palette area at right.
        int paletteX=width-156;
        g.fill(paletteX-10,58,width-18,height-58,0xFF1C242C);
        g.drawString(font,"INVENTORY MATERIALS",paletteX,68,0xFFD4DCE4,false);
        for(int i=0;i<palette.size();i++){
            int y=88+i*28;
            int color=i==selectedPalette?0xFF7C5B32:0xFF37424D;
            g.fill(paletteX-4,y-3,paletteX+132,y+22,color);
            g.renderItem(palette.get(i),paletteX,y);
            g.drawString(font,palette.get(i).getHoverName(),paletteX+22,y+6,0xFFE7E9EC,false);
        }
        g.drawString(font,"BLUEPRINT GRID 12 × 8",gridX,gridY-14,0xFFE1B66D,false);
        g.drawString(font,"This is a UI prototype; materials are not consumed.",20,height-60,0xFFFFC56E,false);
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
            cells[gy][gx]=cells[gy][gx]==null?palette.get(selectedPalette).copy():null;
            return true;
        }
        return super.mouseClicked(mouseX,mouseY,button);
    }
}
