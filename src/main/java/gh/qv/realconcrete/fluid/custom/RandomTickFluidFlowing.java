package gh.qv.realconcrete.fluid.custom;

import net.neoforged.neoforge.fluids.BaseFlowingFluid;

public class RandomTickFluidFlowing extends BaseFlowingFluid.Flowing {
    public RandomTickFluidFlowing(Properties properties) {
        super(properties);
    }

    @Override
    protected boolean isRandomlyTicking() {
        return true;
    }
}
