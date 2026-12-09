package me.jddev0.epfd;

import me.jddev0.epfd.config.ModConfigs;
import me.jddev0.epfd.screen.EPFDMenuTypes;
import me.jddev0.epfd.screen.ElectricStoveScreen;
import me.jddev0.epfd.screen.InductionStoveScreen;
import net.fabricmc.api.ClientModInitializer;
import net.minecraft.client.core.registries.BuiltInClientRegistries;
import net.minecraft.client.gui.screens.MenuScreens;
import net.minecraft.core.WritableRegistry;

public class EnergizedPowerFDModClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        ModConfigs.registerConfigs(false);

        MenuScreens.register((WritableRegistry<MenuScreens.ScreenConstructor<?,?>>)BuiltInClientRegistries.MENU_SCREEN, EPFDMenuTypes.ELECTRIC_STOVE_MENU, ElectricStoveScreen::new);
        MenuScreens.register((WritableRegistry<MenuScreens.ScreenConstructor<?, ?>>)BuiltInClientRegistries.MENU_SCREEN, EPFDMenuTypes.INDUCTION_STOVE_MENU, InductionStoveScreen::new);
    }
}
