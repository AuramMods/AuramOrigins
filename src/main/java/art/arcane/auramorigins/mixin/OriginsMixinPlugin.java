package art.arcane.auramorigins.mixin;

import org.objectweb.asm.tree.ClassNode;
import org.spongepowered.asm.mixin.extensibility.IMixinConfigPlugin;
import org.spongepowered.asm.mixin.extensibility.IMixinInfo;
import org.spongepowered.asm.service.MixinService;

import java.io.IOException;
import java.util.List;
import java.util.Set;

public final class OriginsMixinPlugin implements IMixinConfigPlugin {
    @Override
    public boolean shouldApplyMixin(String targetClassName, String mixinClassName) {
        String group = mixinClassName.substring("art.arcane.auramorigins.mixin.".length(), mixinClassName.lastIndexOf('.'));
        String anchor = switch (group) {
            case "drugs" -> "ivorius.psychedelicraft.Psychedelicraft";
            case "imperium" -> targetClassName;
            default -> switch (mixinClassName) {
                case "art.arcane.auramorigins.mixin.ftbessentials.OriginTeleportMixin" -> "dev.ftb.mods.ftbessentials.util.TeleportPos";
                case "art.arcane.auramorigins.mixin.jade.AristocratToolHintMixin" -> "snownee.jade.impl.BlockAccessorClientHandler";
                default -> null;
            };
        };
        if (anchor == null) return true;
        try {
            var provider = MixinService.getService().getBytecodeProvider();
            if (group.equals("drugs")) {
                provider.getClassNode("art.arcane.adapt.api.AdaptApi");
            }
            provider.getClassNode(anchor);
            return true;
        } catch (ClassNotFoundException missing) {
            return false;
        } catch (IOException failure) {
            throw new IllegalStateException("Cannot read " + anchor, failure);
        }
    }

    @Override public void onLoad(String mixinPackage) { }
    @Override public String getRefMapperConfig() { return null; }
    @Override public void acceptTargets(Set<String> myTargets, Set<String> otherTargets) { }
    @Override public List<String> getMixins() { return null; }
    @Override public void preApply(String target, ClassNode node, String name, IMixinInfo info) { }
    @Override public void postApply(String target, ClassNode node, String name, IMixinInfo info) { }
}
