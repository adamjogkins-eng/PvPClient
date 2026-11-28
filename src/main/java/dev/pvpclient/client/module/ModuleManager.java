package dev.pvpclient.client.module;

import dev.pvpclient.client.module.impl.HudModules;
import dev.pvpclient.client.module.impl.MiscModules;
import java.util.ArrayList;
import java.util.List;

public final class ModuleManager {
    public final List<Module> all = new ArrayList<>();
    public void registerDefaults() {
        all.add(new HudModules.SwordCooldown());
        all.add(new HudModules.TargetHud());
        all.add(new HudModules.Keystrokes());
        all.add(new HudModules.ArmorTotems());
        all.add(new HudModules.PotionStatus());
        all.add(new MiscModules.ToggleSprint());
        all.add(new MiscModules.ToggleSneak());
        all.add(new MiscModules.LowFire());
        all.add(new MiscModules.NoHurtCam());
        all.add(new MiscModules.Freelook());
    }
    public List<Module> byCategory(Module.Category c) {
        List<Module> out = new ArrayList<>();
        for (Module m : all) if (m.category == c) out.add(m);
        return out;
    }
    public void tick(net.minecraft.client.Minecraft c) {
        for (Module m : all) if (m.enabled) m.tick(c);
    }
}
