package gh.qv.realconcrete.datagen;

import gh.qv.realconcrete.RealConcrete;
import gh.qv.realconcrete.item.ModItems;
import net.minecraft.data.PackOutput;
import net.minecraft.world.item.DyeColor;
import net.neoforged.neoforge.common.data.LanguageProvider;

public class ModLanguageProvider extends LanguageProvider {
    public ModLanguageProvider(PackOutput output, String locale) {
        super(output, RealConcrete.MOD_ID, locale);
    }

    @Override
    protected void addTranslations() {
        for (DyeColor color : DyeColor.values()) {
            String name = "";
            for (String word : color.getName().split("_")) {
                name += word.toUpperCase().charAt(0) + word.substring(1) + " ";
            }

            add(ModItems.BUCKET_OF_LIQUID_CONCRETE.get(color).get(),
                    "Bucket of " + name + "Liquid Concrete");
            add("fluid_type.realconcrete." + color.getName() + "_liquid_concrete_fluid", name + "Liquid Concrete");
        }

        add("realconcrete.configuration.title","Real Concrete Configs");
        add("realconcrete.configuration.section.realconcrete.common.toml","Real Concrete Configs");
        add("realconcrete.configuration.section.realconcrete.common.toml.title","Real Concrete Configs");
        add("realconcrete.configuration.items","Item List");
        add("realconcrete.configuration.logDirtBlock","Log Dirt Block");
        add("realconcrete.configuration.magicNumberIntroduction","Magic Number Text");
        add("realconcrete.configuration.magicNumber","Magic Number");
    }
}
