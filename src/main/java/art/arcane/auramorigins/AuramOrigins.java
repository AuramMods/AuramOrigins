package art.arcane.auramorigins;

import art.arcane.auram.origin.AristocratManorLoot;
import art.arcane.auram.origin.CloudCitadelLoot;
import art.arcane.auram.origin.GuidePolicy;
import art.arcane.auram.origin.KitchenSinkCastleLoot;
import art.arcane.auram.origin.OriginIntegration;
import art.arcane.auram.origin.OriginNetwork;
import art.arcane.auram.origin.OriginQuests;
import art.arcane.auram.origin.OriginResetNetwork;
import com.mojang.serialization.Codec;
import net.minecraftforge.common.loot.IGlobalLootModifier;
import net.minecraftforge.fml.ModList;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.registries.DeferredRegister;

@Mod(AuramOrigins.MOD_ID)
public final class AuramOrigins {
    public static final String MOD_ID = "auramorigins";

    public static void registerLoot(DeferredRegister<Codec<? extends IGlobalLootModifier>> modifiers) {
        modifiers.register("aristocrat_manor", AristocratManorLoot.CODEC);
        modifiers.register("kitchen_sink_castle", KitchenSinkCastleLoot.CODEC);
        modifiers.register("cloud_citadel", CloudCitadelLoot.CODEC);
    }

    public static void connect() {
        GuidePolicy.install();
        OriginNetwork.register();
        OriginResetNetwork.register();
        OriginIntegration.bind();
    }

    public static void registerQuests() {
        if (ModList.get().isLoaded("ftbquests")) OriginQuests.register();
    }
}
