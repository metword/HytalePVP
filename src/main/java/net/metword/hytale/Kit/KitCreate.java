package net.metword.hytale.Kit;

import com.hypixel.hytale.component.Ref;
import com.hypixel.hytale.component.Store;
import com.hypixel.hytale.server.core.Message;
import com.hypixel.hytale.server.core.command.system.CommandContext;
import com.hypixel.hytale.server.core.command.system.basecommands.AbstractPlayerCommand;
import com.hypixel.hytale.server.core.entity.entities.Player;
import com.hypixel.hytale.server.core.universe.PlayerRef;
import com.hypixel.hytale.server.core.universe.world.World;
import com.hypixel.hytale.server.core.universe.world.storage.EntityStore;
import net.metword.hytale.Data.Kit;

import javax.annotation.Nonnull;

/**
 * Create and store kit based on whats in player inventory
 */
public class KitCreate extends AbstractPlayerCommand {

    public static Kit createdKit;

    public KitCreate(@Nonnull String name, @Nonnull String description, boolean requiresRegistry) {
        super(name, description, requiresRegistry);
    }

    @Override
    protected void execute(@Nonnull CommandContext commandContext,
                           @Nonnull Store<EntityStore> store,
                           @Nonnull Ref<EntityStore> ref,
                           @Nonnull PlayerRef playerRef,
                           @Nonnull World world) {

        Player player = store.getComponent(ref, Player.getComponentType());

        if (player == null) {
            commandContext.sendMessage(Message.raw("Unable to create kit."));
        } else {
            createdKit = new Kit(player);
            commandContext.sendMessage(Message.raw("Kit created successfully!"));
        }
    }
}
