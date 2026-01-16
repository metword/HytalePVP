package net.metword.hytale;

import com.hypixel.hytale.server.core.plugin.JavaPlugin;
import com.hypixel.hytale.server.core.plugin.JavaPluginInit;
import net.metword.hytale.Kit.KitClaim;
import net.metword.hytale.Kit.KitCreate;

import javax.annotation.Nonnull;

public class HytalePVP extends JavaPlugin {
    public HytalePVP(@Nonnull JavaPluginInit init) {
        super(init);
    }

    @Override
    protected void setup() {
        super.setup();
        this.getCommandRegistry().registerCommand(new KitClaim("kitclaim", "Claims kit that has been set", false));
        this.getCommandRegistry().registerCommand(new KitCreate("kitcreate", "Creates a kit based on current inventory", false));

    }
}