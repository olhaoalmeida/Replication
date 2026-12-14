/*
 * This file is part of Titanium
 * Copyright (C) 2026, Horizon Studio <contact@hrznstudio.com>.
 *
 * This code is licensed under GNU Lesser General Public License v3.0, the full license text can be found in LICENSE.txt
 */

package com.hrznstudio.titanium.datagenerator.loot;

import com.hrznstudio.titanium.datagenerator.loot.block.BasicBlockLootTables;
import net.minecraft.data.loot.LootTableProvider;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.storage.loot.parameters.LootContextParamSets;

import java.util.HashSet;
import java.util.List;
import java.util.function.Supplier;

/** TODO 26.3: o LootTableProvider virou um bootstrap de registro; datagen a revisar. */
public class TitaniumLootTableProvider extends LootTableProvider {

    public TitaniumLootTableProvider(Supplier<List<Block>> blocks) {
        super(new HashSet<>(), List.of(new SubProviderEntry(prov -> new BasicBlockLootTables(blocks, prov), LootContextParamSets.BLOCK)));
    }
}
