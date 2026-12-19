package art.arcane.auram.origin;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.resources.ResourceLocation;
import org.junit.Test;

import java.util.List;

import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

public class OriginSelectionTest {
    @Test
    public void resumesOnlyAnExplicitlyWaitingProfile() {
        var profile = new CompoundTag();
        assertFalse(OriginStart.waitingForSelection(profile));
        profile.putBoolean("Waiting", true);
        assertTrue(OriginStart.waitingForSelection(profile.copy()));
        profile.remove("Waiting");
        profile.putString("Id", "auram:aristocrat");
        assertFalse(OriginStart.waitingForSelection(profile));
    }

    @Test
    public void distinguishesResetFromWorldPreparation() {
        var status = OriginNetwork.Status.PREPARING;
        var reset = new OriginNetwork.State(null, List.of(), status);
        var preparing = new OriginNetwork.State(null, List.of(new OriginNetwork.Card(
                ResourceLocation.parse("auram:dune"), "gui.auram.origin.dune",
                ResourceLocation.parse("minecraft:textures/item/spyglass.png"), 0xdca76b)), status);
        assertTrue(reset.resetting());
        assertFalse(preparing.resetting());
        assertFalse(new OriginNetwork.State(null, List.of(), OriginNetwork.Status.READY).resetting());
    }
}
