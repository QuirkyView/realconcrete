package gh.qv.realconcrete.util;

import gh.qv.realconcrete.RealConcrete;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.ItemTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;

public class ModTags {
    public static class Blocks {
        private static TagKey<Block> createTag(String name){
            return BlockTags.create(ResourceLocation.fromNamespaceAndPath(RealConcrete.MOD_ID, name));
        }
    }

    public static class Items {
        public static final TagKey<Item> BW_CONCRETE_POWDER = createTag("bw_concrete_powder");

        public static TagKey<Item> createTag(String name){
            return ItemTags.create(ResourceLocation.fromNamespaceAndPath(RealConcrete.MOD_ID, name));
        }
    }
}
