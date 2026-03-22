package fr.sacbruine.nojoinnoleave.mixin;

import fr.sacbruine.nojoinnoleave.Config;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.ComponentContents;
import net.minecraft.network.chat.contents.TranslatableContents;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.server.players.PlayerList;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import java.util.function.Function;

@Mixin(PlayerList.class)
public class NoJoinNoLeaveMixin {
    @Inject(
            method = "broadcastSystemMessage(Lnet/minecraft/network/chat/Component;Ljava/util/function/Function;Z)V",
            at = @At("HEAD"),
            cancellable = true
    )
    private void onBroadcastSystemMessage(Component serverMessage, Function<ServerPlayer, Component> playerMessageFactory, boolean bypassHiddenChat, CallbackInfo ci) {
        ComponentContents contents=serverMessage.getContents();
        if(contents instanceof TranslatableContents translatableContents){
            String key=translatableContents.getKey();
            if(key.equals("multiplayer.player.joined") && Config.disableShowJoinMessage.get()){
                ci.cancel();
                return;
            }
            if(key.equals("multiplayer.player.left") && Config.disableShowLeaveMessage.get()){
               ci.cancel();
               return;
            }
        }
    }
}
