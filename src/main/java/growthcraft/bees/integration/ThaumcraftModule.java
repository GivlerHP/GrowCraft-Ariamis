/*
 * The MIT License (MIT)
 *
 * Copyright (c) 2015, 2016 IceDragon200
 *
 * Permission is hereby granted, free of charge, to any person obtaining a copy
 * of this software and associated documentation files (the "Software"), to deal
 * in the Software without restriction, including without limitation the rights
 * to use, copy, modify, merge, publish, distribute, sublicense, and/or sell
 * copies of the Software, and to permit persons to whom the Software is
 * furnished to do so, subject to the following conditions:
 *
 * The above copyright notice and this permission notice shall be included in
 * all copies or substantial portions of the Software.
 *
 * THE SOFTWARE IS PROVIDED "AS IS", WITHOUT WARRANTY OF ANY KIND, EXPRESS OR
 * IMPLIED, INCLUDING BUT NOT LIMITED TO THE WARRANTIES OF MERCHANTABILITY,
 * FITNESS FOR A PARTICULAR PURPOSE AND NONINFRINGEMENT. IN NO EVENT SHALL THE
 * AUTHORS OR COPYRIGHT HOLDERS BE LIABLE FOR ANY CLAIM, DAMAGES OR OTHER
 * LIABILITY, WHETHER IN AN ACTION OF CONTRACT, TORT OR OTHERWISE, ARISING FROM,
 * OUT OF OR IN CONNECTION WITH THE SOFTWARE OR THE USE OR OTHER DEALINGS IN
 * THE SOFTWARE.
 */
package growthcraft.bees.integration;

import growthcraft.bees.common.block.BlockBeeBoxThaumcraft;
import growthcraft.bees.common.block.EnumBeeBoxThaumcraft;
import growthcraft.bees.common.item.ItemBlockBeeBox;
import growthcraft.bees.GrowthCraftBees;
import growthcraft.core.integration.ThaumcraftModuleBase;

import cpw.mods.fml.common.Loader;
import cpw.mods.fml.common.Optional;
import cpw.mods.fml.common.registry.GameRegistry;
import net.minecraft.block.Block;
import net.minecraft.item.ItemStack;

public class ThaumcraftModule extends ThaumcraftModuleBase
{
	public ThaumcraftModule()
	{
		super(GrowthCraftBees.MOD_ID);
	}

	@Override
	protected void doPreInit()
	{
		GrowthCraftBees.blocks.beeBoxThaumcraft = GrowthCraftBees.blocks.newTypedDefinition(new BlockBeeBoxThaumcraft());
		GrowthCraftBees.blocks.beeBoxThaumcraft.getBlock().setFlammability(20).setFireSpreadSpeed(5).setHarvestLevel("axe", 0);
	}

	@Override
	protected void doRegister()
	{
		if (GrowthCraftBees.blocks.beeBoxThaumcraft != null)
		{
			GameRegistry.registerBlock(GrowthCraftBees.blocks.beeBoxThaumcraft.getBlock(), ItemBlockBeeBox.class, "grc.BeeBox.Thaumcraft");
		}
	}

	@Override
	protected void doLateRegister()
	{
		if (GrowthCraftBees.blocks.beeBoxThaumcraft != null)
		{
			final Block blockWoodenDevice = GameRegistry.findBlock(modID, "blockWoodenDevice");

			if (blockWoodenDevice == null)
			{
				logger.warn("Could not find blockWoodenDevice from Thaumcraft, skipping recipes for Thaumcraft Bee Boxes");
				return;
			}

			final boolean hasMF2 = Loader.isModLoaded("minefantasy2");
			final ItemStack baseOakBeeBox = GrowthCraftBees.blocks.beeBox.asStack(1, 0);
			final ItemStack greatwoodPlank = new ItemStack(blockWoodenDevice, 1, 6);
			final ItemStack silverwoodPlank = new ItemStack(blockWoodenDevice, 1, 7);

			if (!hasMF2)
			{
				GameRegistry.addShapedRecipe(
						EnumBeeBoxThaumcraft.GREATWOOD.asStack(),
						" A ",
						"A A",
						"AAA",
						'A', greatwoodPlank
				);
				GameRegistry.addShapedRecipe(
						EnumBeeBoxThaumcraft.SILVERWOOD.asStack(),
						" A ",
						"A A",
						"AAA",
						'A', silverwoodPlank
				);
			}
			else
			{
				GameRegistry.addShapelessRecipe(
						EnumBeeBoxThaumcraft.GREATWOOD.asStack(),
						baseOakBeeBox,
						greatwoodPlank
				);
				GameRegistry.addShapelessRecipe(
						EnumBeeBoxThaumcraft.SILVERWOOD.asStack(),
						baseOakBeeBox,
						silverwoodPlank
				);
			}
		}
	}


	@Override
	@Optional.Method(modid="Thaumcraft")
	protected void integrate()
	{
        growthcraft.core.integration.thaumcraft.ThaumcraftAspects.registerBees();
	}
}

