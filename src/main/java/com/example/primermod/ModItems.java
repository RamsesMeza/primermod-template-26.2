package com.example.primermod;

import net.minecraft.world.item.Item;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModItems {
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(PrimerMod.MODID);

    public static final DeferredItem<Item> RUBY = ITEMS.registerSimpleItem("ruby", properties -> properties);
}