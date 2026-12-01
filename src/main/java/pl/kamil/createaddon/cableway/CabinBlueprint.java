package pl.kamil.createaddon.cableway;

import java.util.EnumMap;
import java.util.Map;

/** Validated cabin blueprint model used by the builder UI and server crafting. */
public final class CabinBlueprint {
    public static final int WIDTH = 12;
    public static final int HEIGHT = 8;
    public enum Material {
        IRON_BLOCK("iron_block", 0xFF9DAAB5),
        COPPER_BLOCK("copper_block", 0xFFC7824D),
        GLASS("glass", 0xFF6DAFC5),
        OAK_PLANKS("oak_planks", 0xFF9A7546),
        SMOOTH_STONE("smooth_stone", 0xFF78838D);

        private final String itemId;
        private final int tint;
        Material(String itemId, int tint) { this.itemId = itemId; this.tint = tint; }
        public String itemId() { return itemId; }
        public int tint() { return tint; }
    }

    private final Material[][] cells = new Material[HEIGHT][WIDTH];

    public boolean place(int x, int y, Material material) {
        if (!inside(x, y) || material == null) return false;
        cells[y][x] = material;
        return true;
    }

    public boolean remove(int x, int y) {
        if (!inside(x, y)) return false;
        cells[y][x] = null;
        return true;
    }

    public Material get(int x, int y) {
        return inside(x, y) ? cells[y][x] : null;
    }

    public void clear() {
        for (int y = 0; y < HEIGHT; y++)
            for (int x = 0; x < WIDTH; x++)
                cells[y][x] = null;
    }

    public int count(Material material) {
        int count = 0;
        for (Material[] row : cells)
            for (Material cell : row)
                if (cell == material) count++;
        return count;
    }

    public Map<Material, Integer> materialCounts() {
        EnumMap<Material, Integer> counts = new EnumMap<>(Material.class);
        for (Material material : Material.values()) {
            int amount = count(material);
            if (amount > 0) counts.put(material, amount);
        }
        return Map.copyOf(counts);
    }

    public int blockCount() {
        int count = 0;
        for (Material[] row : cells)
            for (Material cell : row)
                if (cell != null) count++;
        return count;
    }

    /** Blueprint validity: non-empty and has at least one structural block. */
    public boolean isValid() {
        return blockCount() >= 4
            && count(Material.IRON_BLOCK) + count(Material.COPPER_BLOCK)
                + count(Material.OAK_PLANKS) + count(Material.SMOOTH_STONE) >= 3;
    }

    private static boolean inside(int x, int y) {
        return x >= 0 && x < WIDTH && y >= 0 && y < HEIGHT;
    }
}
