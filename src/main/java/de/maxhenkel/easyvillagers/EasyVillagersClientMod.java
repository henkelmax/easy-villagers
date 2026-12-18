package de.maxhenkel.easyvillagers;

import com.mojang.serialization.MapCodec;
import de.maxhenkel.easyvillagers.blocks.tileentity.ModTileEntities;
import de.maxhenkel.easyvillagers.blocks.tileentity.render.*;
import de.maxhenkel.easyvillagers.events.GuiEvents;
import de.maxhenkel.easyvillagers.events.ModSoundEvents;
import de.maxhenkel.easyvillagers.gui.*;
import de.maxhenkel.easyvillagers.items.render.*;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.core.registries.ClientRegistries;
import net.minecraft.client.renderer.special.SpecialModelRenderer;
import net.minecraft.resources.Identifier;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;
import net.neoforged.neoforge.client.event.RegisterKeyMappingsEvent;
import net.neoforged.neoforge.client.registries.DependentDeferredRegister;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.registries.DeferredRegister;
import org.lwjgl.sdl.SDLScancode;

@Mod(value = EasyVillagersMod.MODID, dist = Dist.CLIENT)
@EventBusSubscriber(modid = EasyVillagersMod.MODID, value = Dist.CLIENT)
public class EasyVillagersClientMod {

    public static KeyMapping.Category CATEGORY_EASY_VILLAGERS;
    public static KeyMapping CYCLE_TRADES_KEY;
    public static KeyMapping PICKUP_KEY;

    private static final DependentDeferredRegister.BlockEntityRenderers BLOCK_ENTITY_RENDERERS = DependentDeferredRegister.createBlockEntityRenderers(EasyVillagersMod.MODID);
    private static final DependentDeferredRegister.MenuScreen MENU_SCREENS = DependentDeferredRegister.createMenuScreens(EasyVillagersMod.MODID);
    private static final DeferredRegister<MapCodec<? extends SpecialModelRenderer.Unbaked<?>>> SPECIAL_MODEL_RENDERERS = DeferredRegister.create(ClientRegistries.SPECIAL_MODEL_RENDERER_TYPE, EasyVillagersMod.MODID);

    public EasyVillagersClientMod(IEventBus eventBus) {
        BLOCK_ENTITY_RENDERERS.register(eventBus);
        MENU_SCREENS.register(eventBus);
        SPECIAL_MODEL_RENDERERS.register(eventBus);

        SPECIAL_MODEL_RENDERERS.register("auto_trader", () -> AutoTraderSpecialRenderer.Unbaked.MAP_CODEC);
        SPECIAL_MODEL_RENDERERS.register("breeder", () -> BreederSpecialRenderer.Unbaked.MAP_CODEC);
        SPECIAL_MODEL_RENDERERS.register("converter", () -> ConverterSpecialRenderer.Unbaked.MAP_CODEC);
        SPECIAL_MODEL_RENDERERS.register("farmer", () -> FarmerSpecialRenderer.Unbaked.MAP_CODEC);
        SPECIAL_MODEL_RENDERERS.register("incubator", () -> IncubatorSpecialRenderer.Unbaked.MAP_CODEC);
        SPECIAL_MODEL_RENDERERS.register("inventory_viewer", () -> InventoryViewerSpecialRenderer.Unbaked.MAP_CODEC);
        SPECIAL_MODEL_RENDERERS.register("trader", () -> TraderSpecialRenderer.Unbaked.MAP_CODEC);
        SPECIAL_MODEL_RENDERERS.register("iron_farm", () -> IronFarmSpecialRenderer.Unbaked.MAP_CODEC);
        SPECIAL_MODEL_RENDERERS.register("villager", () -> VillagerSpecialRenderer.Unbaked.MAP_CODEC);

        BLOCK_ENTITY_RENDERERS.registerRenderer(ModTileEntities.TRADER, c -> new TraderRenderer(c.entityModelSet(), c.blockModelResolver()));
        BLOCK_ENTITY_RENDERERS.registerRenderer(ModTileEntities.AUTO_TRADER, c -> new AutoTraderRenderer(c.entityModelSet(), c.blockModelResolver()));
        BLOCK_ENTITY_RENDERERS.registerRenderer(ModTileEntities.FARMER, c -> new FarmerRenderer(c.entityModelSet(), c.blockModelResolver()));
        BLOCK_ENTITY_RENDERERS.registerRenderer(ModTileEntities.BREEDER, c -> new BreederRenderer(c.entityModelSet(), c.blockModelResolver()));
        BLOCK_ENTITY_RENDERERS.registerRenderer(ModTileEntities.CONVERTER, c -> new ConverterRenderer(c.entityModelSet()));
        BLOCK_ENTITY_RENDERERS.registerRenderer(ModTileEntities.IRON_FARM, c -> new IronFarmRenderer(c.entityModelSet()));
        BLOCK_ENTITY_RENDERERS.registerRenderer(ModTileEntities.INCUBATOR, c -> new IncubatorRenderer(c.entityModelSet()));
        BLOCK_ENTITY_RENDERERS.registerRenderer(ModTileEntities.INVENTORY_VIEWER, c -> new InventoryViewerRenderer(c.entityModelSet()));

        MENU_SCREENS.registerScreen(Containers.AUTO_TRADER_CONTAINER, AutoTraderScreen::new);
        MENU_SCREENS.registerScreen(Containers.BREEDER_CONTAINER, BreederScreen::new);
        MENU_SCREENS.registerScreen(Containers.CONVERTER_CONTAINER, ConverterScreen::new);
        MENU_SCREENS.registerScreen(Containers.INCUBATOR_CONTAINER, IncubatorScreen::new);
        MENU_SCREENS.registerScreen(Containers.OUTPUT_CONTAINER, OutputScreen::new);
        MENU_SCREENS.registerScreen(Containers.INVENTORY_VIEWER_CONTAINER, InventoryViewerScreen::new);
    }

    @SubscribeEvent
    static void clientSetup(FMLClientSetupEvent event) {
        NeoForge.EVENT_BUS.register(new ModSoundEvents());
        NeoForge.EVENT_BUS.register(new GuiEvents());
    }

    @SubscribeEvent
    static void onRegisterKeyBinds(RegisterKeyMappingsEvent event) {
        CATEGORY_EASY_VILLAGERS = new KeyMapping.Category(Identifier.fromNamespaceAndPath(EasyVillagersMod.MODID, "easy_villagers"));
        event.registerCategory(CATEGORY_EASY_VILLAGERS);
        PICKUP_KEY = new KeyMapping("key.easy_villagers.pick_up", SDLScancode.SDL_SCANCODE_V, CATEGORY_EASY_VILLAGERS);
        CYCLE_TRADES_KEY = new KeyMapping("key.easy_villagers.cycle_trades", SDLScancode.SDL_SCANCODE_C, CATEGORY_EASY_VILLAGERS);
        event.register(PICKUP_KEY);
        event.register(CYCLE_TRADES_KEY);
    }

}
