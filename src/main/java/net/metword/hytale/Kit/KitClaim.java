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

import javax.annotation.Nonnull;

/**
 * Claim the kit created with KitCreate
 */
public class KitClaim extends AbstractPlayerCommand {

    public KitClaim(@Nonnull String name, @Nonnull String description, boolean requiresConfirmation) {
        super(name, description, requiresConfirmation);
    }

    @Override
    protected void execute(
            @Nonnull CommandContext commandContext,
            @Nonnull Store<EntityStore> store,
            @Nonnull Ref<EntityStore> ref,
            @Nonnull PlayerRef playerRef,
            @Nonnull World world) {

        if (KitCreate.createdKit == null) {
            commandContext.sendMessage(Message.raw("No kit has been created to claim."));
        } else {
            Player playerComponent = store.getComponent(ref, Player.getComponentType());
            if (playerComponent == null) {
                commandContext.sendMessage(Message.raw("Unable to claim kit."));
            } else {
                commandContext.sendMessage(Message.raw("Claimed kit successfully."));
                KitCreate.createdKit.Claim(playerComponent);
            }
        }
    }
}
