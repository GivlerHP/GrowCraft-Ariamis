/*
 * The MIT License (MIT)
 *
 * Copyright (c) 2015 IceDragon200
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
package growthcraft.core.integration.thaumcraft;

import cpw.mods.fml.common.event.FMLInterModComms;
import growthcraft.api.core.item.ItemKey;
import growthcraft.apples.GrowthCraftApples;
import growthcraft.bamboo.GrowthCraftBamboo;
import growthcraft.bees.GrowthCraftBees;
import growthcraft.bees.common.block.BlockBeeBox;
import growthcraft.core.common.definition.BlockTypeDefinition;
import growthcraft.cellar.GrowthCraftCellar;
import growthcraft.cellar.common.item.EnumYeast;
import growthcraft.cellar.integration.ThaumcraftBoozeHelper;
import growthcraft.core.GrowthCraftCore;
import growthcraft.core.integration.thaumcraft.AspectsHelper;
import growthcraft.fishtrap.GrowthCraftFishTrap;
import growthcraft.grapes.GrowthCraftGrapes;
import growthcraft.hops.GrowthCraftHops;
import growthcraft.milk.GrowthCraftMilk;
import growthcraft.rice.GrowthCraftRice;
import net.minecraft.item.ItemStack;
import thaumcraft.api.ThaumcraftApi;
import thaumcraft.api.aspects.Aspect;
import thaumcraft.api.aspects.AspectList;

/** All static Growthcraft aspect assignments, grouped by the existing optional modules. */
public final class ThaumcraftAspects {
    private ThaumcraftAspects() {}

    public static void registerApples() {
        tag(GrowthCraftApples.blocks.appleBlock, new AspectList().add(Aspect.CROP, 1).add(Aspect.PLANT, 1));

		FMLInterModComms.sendMessage("Thaumcraft", "harvestStandardCrop", GrowthCraftApples.blocks.appleBlock.asStack(1, 2));

		ThaumcraftApi.registerObjectTag(GrowthCraftApples.blocks.appleSapling.asStack(1, ItemKey.WILDCARD_VALUE), new AspectList().add(Aspect.PLANT, 1));
		ThaumcraftApi.registerObjectTag(GrowthCraftApples.items.appleSeeds.asStack(), new AspectList().add(Aspect.PLANT, 1));
		ThaumcraftApi.registerObjectTag(GrowthCraftApples.blocks.appleLeaves.asStack(1, ItemKey.WILDCARD_VALUE), new AspectList().add(Aspect.PLANT, 1));

		final AspectList[] common = new AspectList[]
		{
			new AspectList(),
			new AspectList().add(Aspect.HEAL, 1),
			new AspectList().add(Aspect.HEAL, 2),
			new AspectList().add(Aspect.HEAL, 1),
			new AspectList().add(Aspect.EXCHANGE, 1),
			new AspectList().add(Aspect.HEAL, 1).add(Aspect.POISON, 1),
			new AspectList().add(Aspect.POISON, 1)
		};

		for (int i = 0; i < common.length; ++i)
		{
			final AspectList list = common[i];
			ThaumcraftBoozeHelper.instance().registerAspectsForBottleStack(GrowthCraftApples.fluids.appleCider.asStack(1, i), list.copy());
			ThaumcraftBoozeHelper.instance().registerAspectsForBucket(GrowthCraftApples.fluids.appleCiderBuckets[i], AspectsHelper.scaleAspects(list.copy(), 3, Aspect.HEAL, Aspect.EXCHANGE));
			ThaumcraftBoozeHelper.instance().registerAspectsForFluidBlock(GrowthCraftApples.fluids.appleCiderFluids[i], AspectsHelper.scaleAspects(list.copy(), 3, Aspect.HEAL, Aspect.EXCHANGE));
		}
	
    }

    public static void registerBamboo() {
        tag(GrowthCraftBamboo.blocks.bambooStalk, new AspectList().add(Aspect.TREE, 1).add(Aspect.PLANT, 1));
        tag(GrowthCraftBamboo.blocks.bambooFenceRope, new AspectList().add(Aspect.TREE, 1).add(Aspect.CLOTH, 1));
        tag(GrowthCraftBamboo.blocks.bambooDoubleSlab, new AspectList().add(Aspect.TREE, 2));

		ThaumcraftApi.registerObjectTag(GrowthCraftBamboo.blocks.bambooBlock.asStack(1, ItemKey.WILDCARD_VALUE), new AspectList().add(Aspect.TREE, 4));
		ThaumcraftApi.registerObjectTag(GrowthCraftBamboo.blocks.bambooFence.asStack(1, ItemKey.WILDCARD_VALUE), new AspectList().add(Aspect.TREE, 2));
		ThaumcraftApi.registerObjectTag(GrowthCraftBamboo.blocks.bambooFenceGate.asStack(1, ItemKey.WILDCARD_VALUE), new AspectList().add(Aspect.TREE, 2).add(Aspect.MECHANISM, 1).add(Aspect.MOTION, 1));
		ThaumcraftApi.registerObjectTag(GrowthCraftBamboo.blocks.bambooLeaves.asStack(1, ItemKey.WILDCARD_VALUE), new AspectList().add(Aspect.PLANT, 1));
		ThaumcraftApi.registerObjectTag(GrowthCraftBamboo.blocks.bambooShoot.asStack(1, ItemKey.WILDCARD_VALUE), new AspectList().add(Aspect.TREE, 1).add(Aspect.PLANT, 2).add(Aspect.CROP, 1));
		ThaumcraftApi.registerObjectTag(GrowthCraftBamboo.blocks.bambooSingleSlab.asStack(1, ItemKey.WILDCARD_VALUE), new AspectList().add(Aspect.TREE, 1));
		ThaumcraftApi.registerObjectTag(GrowthCraftBamboo.blocks.bambooStairs.asStack(1, ItemKey.WILDCARD_VALUE), new AspectList().add(Aspect.TREE, 1));
		ThaumcraftApi.registerObjectTag(GrowthCraftBamboo.blocks.bambooWall.asStack(1, ItemKey.WILDCARD_VALUE), new AspectList().add(Aspect.TREE, 1));
		ThaumcraftApi.registerObjectTag(GrowthCraftBamboo.blocks.bambooScaffold.asStack(1, ItemKey.WILDCARD_VALUE), new AspectList().add(Aspect.TREE, 4).add(Aspect.MECHANISM, 1));
		ThaumcraftApi.registerObjectTag(GrowthCraftBamboo.blocks.bambooDoor.asStack(), new AspectList().add(Aspect.TREE, 4).add(Aspect.MECHANISM, 1).add(Aspect.MOTION, 1));

		ThaumcraftApi.registerObjectTag(GrowthCraftBamboo.items.bamboo.asStack(), new AspectList().add(Aspect.TREE, 1));
		ThaumcraftApi.registerObjectTag(GrowthCraftBamboo.items.bambooDoorItem.asStack(), new AspectList().add(Aspect.TREE, 1).add(Aspect.MOTION, 1).add(Aspect.MECHANISM, 1));
		ThaumcraftApi.registerObjectTag(GrowthCraftBamboo.items.bambooRaft.asStack(), new AspectList().add(Aspect.TREE, 3).add(Aspect.WATER, 4).add(Aspect.TRAVEL, 4));
		ThaumcraftApi.registerObjectTag(GrowthCraftBamboo.items.bambooCoal.asStack(), new AspectList().add(Aspect.FIRE, 1).add(Aspect.ENERGY, 1));
		ThaumcraftApi.registerObjectTag(GrowthCraftBamboo.items.bambooShootFood.asStack(), new AspectList().add(Aspect.PLANT, 1));
	
    }

    public static void registerBees() {
        tag(GrowthCraftBees.items.beesWax, new AspectList().add(Aspect.SLIME, 1).add(Aspect.FIRE, 1));

		ThaumcraftApi.registerObjectTag(GrowthCraftBees.items.honeyCombEmpty.asStack(), new AspectList().add(Aspect.ORDER, 1).add(Aspect.VOID, 1));
		ThaumcraftApi.registerObjectTag(GrowthCraftBees.items.honeyCombFilled.asStack(), new AspectList().add(Aspect.ORDER, 1).add(Aspect.SLIME, 1).add(Aspect.GREED, 1).add(Aspect.HUNGER, 1));
		ThaumcraftApi.registerObjectTag(GrowthCraftBees.items.honeyJar.asStack(), new AspectList().add(Aspect.SLIME, 1).add(Aspect.EARTH, 1).add(Aspect.FIRE, 1).add(Aspect.VOID, 1).add(Aspect.GREED, 3).add(Aspect.HUNGER, 1));
		ThaumcraftApi.registerObjectTag(GrowthCraftBees.items.bee.asStack(), new AspectList().add(Aspect.BEAST, 1).add(Aspect.AIR, 1).add(Aspect.FLIGHT, 1));
		ThaumcraftApi.registerObjectTag(GrowthCraftBees.blocks.beeHive.asStack(), new AspectList().add(Aspect.SLIME, 1).add(Aspect.BEAST, 1).add(Aspect.ORDER, 1).add(Aspect.VOID, 1));
		ThaumcraftApi.registerObjectTag(GrowthCraftBees.blocks.beeBox.asStack(), new int[]{0,1,2,3,4,5}, new AspectList().add(Aspect.TREE, 4).add(Aspect.VOID, 1));

		{
			final AspectList[] common = new AspectList[]
			{
				new AspectList(),
				new AspectList().add(Aspect.HEAL, 1),
				new AspectList().add(Aspect.HEAL, 2),
				new AspectList().add(Aspect.HEAL, 1),
				new AspectList().add(Aspect.HEAL, 2),
				new AspectList().add(Aspect.HEAL, 1).add(Aspect.POISON, 1),
				new AspectList().add(Aspect.POISON, 1)
			};

			for (int i = 0; i < common.length; ++i)
			{
				final AspectList list = common[i];
				ThaumcraftBoozeHelper.instance().registerAspectsForBottleStack(GrowthCraftBees.fluids.honeyMeadBottle.asStack(1, i), list.copy());
				ThaumcraftBoozeHelper.instance().registerAspectsForBucket(GrowthCraftBees.fluids.honeyMeadBuckets[i], AspectsHelper.scaleAspects(list.copy(), 3, Aspect.HEAL));
				ThaumcraftBoozeHelper.instance().registerAspectsForFluidBlock(GrowthCraftBees.fluids.honeyMeadFluids[i], AspectsHelper.scaleAspects(list.copy(), 3, Aspect.HEAL));
			}
		}

		if (GrowthCraftBees.fluids.honey != null)
		{
			{
				final ItemStack bottleStack = GrowthCraftBees.fluids.honey.asBottleItemStack();
				if (bottleStack != null)
				{
					ThaumcraftApi.registerObjectTag(bottleStack, new AspectList().add(Aspect.ORDER, 1).add(Aspect.SLIME, 2).add(Aspect.GREED, 1).add(Aspect.HUNGER, 1));
				}
			}

			{
				final ItemStack bucketStack = GrowthCraftBees.fluids.honey.asBucketItemStack();
				if (bucketStack != null)
				{
					ThaumcraftApi.registerObjectTag(bucketStack, new AspectList().add(Aspect.ORDER, 1).add(Aspect.SLIME, 6).add(Aspect.GREED, 2).add(Aspect.HUNGER, 2));
				}
			}

			{
				final ItemStack fluidBlock = GrowthCraftBees.fluids.honey.asFluidBlockItemStack();
				if (fluidBlock != null)
				{
					ThaumcraftApi.registerObjectTag(fluidBlock, new AspectList().add(Aspect.ORDER, 1).add(Aspect.SLIME, 2).add(Aspect.GREED, 1).add(Aspect.HUNGER, 1));
				}
			}
		}

		if (GrowthCraftBees.blocks.beeBoxNether != null)
		{
			ThaumcraftApi.registerObjectTag(GrowthCraftBees.blocks.beeBoxNether.asStack(1, ItemKey.WILDCARD_VALUE), new AspectList().add(Aspect.TREE, 4).add(Aspect.ENTROPY, 1).add(Aspect.VOID, 1));
		}
		if (GrowthCraftBees.blocks.beeBoxBamboo != null)
		{
			ThaumcraftApi.registerObjectTag(GrowthCraftBees.blocks.beeBoxBamboo.asStack(1, ItemKey.WILDCARD_VALUE), new AspectList().add(Aspect.TREE, 4).add(Aspect.VOID, 1));
		}
		if (GrowthCraftBees.blocks.beeBoxThaumcraft != null)
		{
			ThaumcraftApi.registerObjectTag(GrowthCraftBees.blocks.beeBoxThaumcraft.asStack(1, ItemKey.WILDCARD_VALUE), new AspectList().add(Aspect.TREE, 4).add(Aspect.VOID, 1).add(Aspect.MAGIC, 1));
		}
		if (GrowthCraftBees.blocks.beeBoxNatura != null)
		{
			ThaumcraftApi.registerObjectTag(GrowthCraftBees.blocks.beeBoxNatura.asStack(1, ItemKey.WILDCARD_VALUE), new AspectList().add(Aspect.TREE, 4).add(Aspect.VOID, 1));
		}
		if (GrowthCraftBees.blocks.beeBoxBiomesOPlenty != null)
		{
			ThaumcraftApi.registerObjectTag(GrowthCraftBees.blocks.beeBoxBiomesOPlenty.asStack(1, ItemKey.WILDCARD_VALUE), new AspectList().add(Aspect.TREE, 4).add(Aspect.VOID, 1));
		}
		if (GrowthCraftBees.blocks.beeBoxBotania != null)
		{
			ThaumcraftApi.registerObjectTag(GrowthCraftBees.blocks.beeBoxBotania.asStack(1, ItemKey.WILDCARD_VALUE), new AspectList().add(Aspect.TREE, 4).add(Aspect.VOID, 1).add(Aspect.MAGIC, 1));
		}
		if (GrowthCraftBees.blocks.beeBoxesForestry != null)
		{
			for (BlockTypeDefinition<? extends BlockBeeBox> bdef : GrowthCraftBees.blocks.beeBoxesForestry)
			{
				if (bdef != null)
				{
					ThaumcraftApi.registerObjectTag(bdef.asStack(1, ItemKey.WILDCARD_VALUE), new AspectList().add(Aspect.TREE, 4).add(Aspect.VOID, 1));
				}
			}
		}
		if (GrowthCraftBees.blocks.beeBoxesForestryFireproof != null)
		{
			for (BlockTypeDefinition<? extends BlockBeeBox> bdef : GrowthCraftBees.blocks.beeBoxesForestryFireproof)
			{
				if (bdef != null)
				{
					ThaumcraftApi.registerObjectTag(bdef.asStack(1, ItemKey.WILDCARD_VALUE), new AspectList().add(Aspect.TREE, 4).add(Aspect.VOID, 1));
				}
			}
		}
	
    }

    public static void registerCellar() {
        tag(GrowthCraftCellar.blocks.fruitPresser, new AspectList().add(Aspect.TREE, 2).add(Aspect.MECHANISM, 1));
        tag(GrowthCraftCellar.items.chievItemDummy, new AspectList());

		ThaumcraftApi.registerObjectTag(GrowthCraftCellar.blocks.brewKettle.asStack(1, ItemKey.WILDCARD_VALUE), new AspectList().add(Aspect.METAL, 12).add(Aspect.CRAFT, 2).add(Aspect.WATER, 2));
		ThaumcraftApi.registerObjectTag(GrowthCraftCellar.blocks.cultureJar.asStack(1, ItemKey.WILDCARD_VALUE), new AspectList().add(Aspect.TREE, 1).add(Aspect.VOID, 2).add(Aspect.WATER, 2));
		ThaumcraftApi.registerObjectTag(GrowthCraftCellar.blocks.fermentBarrel.asStack(1, ItemKey.WILDCARD_VALUE), new AspectList().add(Aspect.TREE, 6).add(Aspect.METAL, 1).add(Aspect.CRAFT, 2).add(Aspect.WATER, 2));
		ThaumcraftApi.registerObjectTag(GrowthCraftCellar.blocks.fruitPress.asStack(1, ItemKey.WILDCARD_VALUE), new AspectList().add(Aspect.METAL, 3).add(Aspect.CRAFT, 2).add(Aspect.MECHANISM, 2));

		ThaumcraftApi.registerObjectTag(GrowthCraftCellar.items.waterBag.asStack(), new AspectList().add(Aspect.BEAST, 1).add(Aspect.VOID, 2).add(Aspect.WATER, 2));

		ThaumcraftApi.registerObjectTag(EnumYeast.BREWERS.asStack(), new AspectList().add(Aspect.EARTH, 1));
		ThaumcraftApi.registerObjectTag(EnumYeast.LAGER.asStack(), new AspectList().add(Aspect.COLD, 1));
		ThaumcraftApi.registerObjectTag(EnumYeast.BAYANUS.asStack(), new AspectList().add(Aspect.ENERGY, 1));
		ThaumcraftApi.registerObjectTag(EnumYeast.ETHEREAL.asStack(), new AspectList().add(Aspect.MAGIC, 1));
		ThaumcraftApi.registerObjectTag(EnumYeast.ORIGIN.asStack(), new AspectList().add(Aspect.DARKNESS, 1));
	
    }

    public static void registerCore() {
        for (growthcraft.core.common.definition.BlockDefinition fence : GrowthCraftCore.blocks.etfuturumFenceRopes.values())
            tag(fence, new AspectList().add(Aspect.TREE, 1).add(Aspect.CLOTH, 1));
        for (growthcraft.core.common.definition.BlockDefinition fence : GrowthCraftCore.blocks.woodstuffFenceRopes.values())
            tag(fence, new AspectList().add(Aspect.TREE, 1).add(Aspect.CLOTH, 1));
        tag(GrowthCraftCore.items.saltBucket, new AspectList().add(Aspect.METAL, 3).add(Aspect.CRYSTAL, 3));
        tag(GrowthCraftCore.items.saltBottle, new AspectList().add(Aspect.CRYSTAL, 2));
        tag(GrowthCraftCore.items.crowbar, new AspectList().add(Aspect.METAL, 3).add(Aspect.TOOL, 2));
        tag(GrowthCraftCore.blocks.ropeBlock, new AspectList().add(Aspect.CLOTH, 1).add(Aspect.CRAFT, 1));
        tag(GrowthCraftCore.blocks.saltBlock, new AspectList().add(Aspect.CRYSTAL, 4));
        tag(GrowthCraftCore.blocks.fenceRope, new AspectList().add(Aspect.TREE, 1).add(Aspect.CLOTH, 1));
        tag(GrowthCraftCore.blocks.netherBrickFenceRope, new AspectList().add(Aspect.EARTH, 1).add(Aspect.CLOTH, 1));
        tag(GrowthCraftCore.blocks.naturaFenceRope, new AspectList().add(Aspect.TREE, 1).add(Aspect.CLOTH, 1));

		ThaumcraftApi.registerObjectTag(GrowthCraftCore.items.rope.asStack(), new AspectList().add(Aspect.CRAFT, 1).add(Aspect.CLOTH, 1));
		ThaumcraftApi.registerObjectTag(GrowthCraftCore.items.salt.asStack(), new AspectList().add(Aspect.CRYSTAL, 1));
	
    }

    public static void registerFishtrap() {

		ThaumcraftApi.registerObjectTag(GrowthCraftFishTrap.fishTrap.asStack(), new AspectList().add(Aspect.SLIME, 1).add(Aspect.WATER, 2).add(Aspect.VOID, 1).add(Aspect.TRAP, 2));
	
    }

    public static void registerGrapes() {
        tag(GrowthCraftGrapes.blocks.grapeBlock, new AspectList().add(Aspect.CROP, 1).add(Aspect.HUNGER, 1));
        tag(GrowthCraftGrapes.blocks.grapeVine0, new AspectList().add(Aspect.PLANT, 1));
        tag(GrowthCraftGrapes.blocks.grapeVine1, new AspectList().add(Aspect.PLANT, 1));

		FMLInterModComms.sendMessage("Thaumcraft", "harvestStandardCrop", GrowthCraftGrapes.blocks.grapeBlock.asStack());

		ThaumcraftApi.registerObjectTag(GrowthCraftGrapes.blocks.grapeLeaves.asStack(1, ItemKey.WILDCARD_VALUE), new AspectList().add(Aspect.PLANT, 1));
		ThaumcraftApi.registerObjectTag(GrowthCraftGrapes.items.grapeSeeds.asStack(1, ItemKey.WILDCARD_VALUE), new AspectList().add(Aspect.PLANT, 1));
		ThaumcraftApi.registerObjectTag(GrowthCraftGrapes.items.grapes.asStack(1, ItemKey.WILDCARD_VALUE), new AspectList().add(Aspect.CROP, 1).add(Aspect.HUNGER, 1));

		final AspectList[] common = new AspectList[]
		{
			// 0
			new AspectList(),
			// 1
			new AspectList().add(Aspect.ARMOR, 1),
			// 2
			new AspectList().add(Aspect.ARMOR, 2),
			// 3
			new AspectList().add(Aspect.ARMOR, 1),
			// 4
			new AspectList().add(Aspect.ARMOR, 2).add(Aspect.HEAL, 1),
			// 5
			new AspectList().add(Aspect.ARMOR, 3),
			// 6
			new AspectList().add(Aspect.ARMOR, 1).add(Aspect.POISON, 1),
			// 7
			new AspectList().add(Aspect.POISON, 2),
		};

		for (int i = 0; i < common.length; ++i)
		{
			final AspectList list = common[i];
			ThaumcraftBoozeHelper.instance().registerAspectsForBottleStack(GrowthCraftGrapes.fluids.grapeWine.asStack(1, i), list.copy());
			ThaumcraftBoozeHelper.instance().registerAspectsForBucket(GrowthCraftGrapes.fluids.grapeWineBuckets[i], AspectsHelper.scaleAspects(list.copy(), 3, Aspect.ARMOR, Aspect.HEAL));
			ThaumcraftBoozeHelper.instance().registerAspectsForFluidBlock(GrowthCraftGrapes.fluids.grapeWineFluids[i], AspectsHelper.scaleAspects(list.copy(), 3, Aspect.ARMOR, Aspect.HEAL));
		}
	
    }

    public static void registerHops() {

		FMLInterModComms.sendMessage("Thaumcraft", "harvestClickableCrop", GrowthCraftHops.blocks.hopVine.asStack(1, 3));

		ThaumcraftApi.registerObjectTag(GrowthCraftHops.items.hopSeeds.asStack(), new AspectList().add(Aspect.PLANT, 1));
		ThaumcraftApi.registerObjectTag(GrowthCraftHops.items.hops.asStack(), new AspectList().add(Aspect.CROP, 1));

		// hopAle
		AspectList[] common = new AspectList[]
		{
			new AspectList().add(Aspect.PLANT, 1),
			new AspectList().add(Aspect.PLANT, 1).add(Aspect.MOTION, 1),
			new AspectList().add(Aspect.PLANT, 1).add(Aspect.MOTION, 2),
			new AspectList().add(Aspect.PLANT, 1).add(Aspect.MOTION, 1),
			new AspectList(),
			new AspectList().add(Aspect.PLANT, 1).add(Aspect.MOTION, 2),
			new AspectList().add(Aspect.PLANT, 1).add(Aspect.MOTION, 3),
			new AspectList().add(Aspect.PLANT, 1).add(Aspect.MOTION, 1).add(Aspect.POISON, 1),
			new AspectList().add(Aspect.POISON, 2)
		};

		for (int i = 0; i < common.length; ++i)
		{
			final AspectList list = common[i];
			ThaumcraftBoozeHelper.instance().registerAspectsForBottleStack(GrowthCraftHops.fluids.hopAle.asStack(1, i), list.copy());
			ThaumcraftBoozeHelper.instance().registerAspectsForBucket(GrowthCraftHops.fluids.hopAleBuckets[i], AspectsHelper.scaleAspects(list.copy(), 3, Aspect.PLANT, Aspect.MOTION));
			ThaumcraftBoozeHelper.instance().registerAspectsForFluidBlock(GrowthCraftHops.fluids.hopAleFluids[i], AspectsHelper.scaleAspects(list.copy(), 3, Aspect.PLANT, Aspect.MOTION));
		}

		// Lager
		common = new AspectList[]
		{
			new AspectList().add(Aspect.COLD, 1),
			new AspectList().add(Aspect.COLD, 1).add(Aspect.FLIGHT, 1).add(Aspect.MOTION, 1),
			new AspectList().add(Aspect.COLD, 1).add(Aspect.FLIGHT, 2).add(Aspect.MOTION, 2),
			new AspectList().add(Aspect.COLD, 1).add(Aspect.FLIGHT, 1).add(Aspect.MOTION, 1),
			new AspectList().add(Aspect.COLD, 1).add(Aspect.FLIGHT, 2).add(Aspect.MOTION, 2),
			new AspectList().add(Aspect.COLD, 1).add(Aspect.FLIGHT, 3).add(Aspect.MOTION, 3).add(Aspect.POISON, 1),
			new AspectList().add(Aspect.COLD, 1).add(Aspect.POISON, 2)
		};

		for (int i = 0; i < common.length; ++i)
		{
			final AspectList list = common[i];
			ThaumcraftBoozeHelper.instance().registerAspectsForBottleStack(GrowthCraftHops.fluids.lager.asStack(1, i), list.copy());
			ThaumcraftBoozeHelper.instance().registerAspectsForBucket(GrowthCraftHops.fluids.lagerBuckets[i], AspectsHelper.scaleAspects(list.copy(), 3, Aspect.COLD, Aspect.FLIGHT, Aspect.MOTION));
			ThaumcraftBoozeHelper.instance().registerAspectsForFluidBlock(GrowthCraftHops.fluids.lagerFluids[i], AspectsHelper.scaleAspects(list.copy(), 3, Aspect.COLD, Aspect.FLIGHT, Aspect.MOTION));
		}
	
    }

    public static void registerMilk() {
        tag(GrowthCraftMilk.items.seedThistle, new AspectList().add(Aspect.PLANT, 1));

		/**
		 * Blocks
		 */
		ThaumcraftApi.registerObjectTag(GrowthCraftMilk.blocks.butterChurn.asStack(1, ItemKey.WILDCARD_VALUE), new AspectList().add(Aspect.TREE, 4).add(Aspect.TOOL, 1));
		ThaumcraftApi.registerObjectTag(GrowthCraftMilk.blocks.cheeseBlock.asStack(1, ItemKey.WILDCARD_VALUE), new AspectList().add(Aspect.SLIME, 2));
		ThaumcraftApi.registerObjectTag(GrowthCraftMilk.blocks.cheesePress.asStack(1, ItemKey.WILDCARD_VALUE), new AspectList().add(Aspect.TREE, 4).add(Aspect.METAL, 5).add(Aspect.TOOL, 1));
		ThaumcraftApi.registerObjectTag(GrowthCraftMilk.blocks.cheeseVat.asStack(1, ItemKey.WILDCARD_VALUE), new AspectList().add(Aspect.METAL, 7).add(Aspect.TOOL, 1));
		ThaumcraftApi.registerObjectTag(GrowthCraftMilk.blocks.hangingCurds.asStack(1, ItemKey.WILDCARD_VALUE), new AspectList().add(Aspect.SLIME, 2));
		ThaumcraftApi.registerObjectTag(GrowthCraftMilk.blocks.pancheon.asStack(1, ItemKey.WILDCARD_VALUE), new AspectList().add(Aspect.EARTH, 2).add(Aspect.TOOL, 1).add(Aspect.WATER, 1));
		if (GrowthCraftMilk.blocks.thistle != null)
		{
			ThaumcraftApi.registerObjectTag(GrowthCraftMilk.blocks.thistle.asStack(1, ItemKey.WILDCARD_VALUE), new AspectList().add(Aspect.PLANT, 1));
		}

		/**
		 * Items
		 */
		ThaumcraftApi.registerObjectTag(GrowthCraftMilk.items.butter.asStack(1, ItemKey.WILDCARD_VALUE), new AspectList().add(Aspect.SLIME, 1));
		ThaumcraftApi.registerObjectTag(GrowthCraftMilk.items.cheese.asStack(1, ItemKey.WILDCARD_VALUE), new AspectList().add(Aspect.SLIME, 1));
		ThaumcraftApi.registerObjectTag(GrowthCraftMilk.items.cheeseCloth.asStack(1, ItemKey.WILDCARD_VALUE), new AspectList().add(Aspect.SLIME, 1));
		ThaumcraftApi.registerObjectTag(GrowthCraftMilk.items.iceCream.asStack(1, ItemKey.WILDCARD_VALUE), new AspectList().add(Aspect.COLD, 1));
		ThaumcraftApi.registerObjectTag(GrowthCraftMilk.items.starterCulture.asStack(1, ItemKey.WILDCARD_VALUE), new AspectList().add(Aspect.ENERGY, 1));
		ThaumcraftApi.registerObjectTag(GrowthCraftMilk.items.stomach.asStack(1, ItemKey.WILDCARD_VALUE), new AspectList().add(Aspect.FLESH, 1));
		ThaumcraftApi.registerObjectTag(GrowthCraftMilk.items.yogurt.asStack(1, ItemKey.WILDCARD_VALUE), new AspectList().add(Aspect.SLIME, 1));

		/**
		 * Booze - Kumis
		 */
		final AspectList[] common = new AspectList[]
		{
			new AspectList().add(Aspect.HEAL, 1),
			new AspectList().add(Aspect.HEAL, 2),
			new AspectList().add(Aspect.HEAL, 1),
			new AspectList().add(Aspect.HEAL, 2),
			new AspectList().add(Aspect.HEAL, 2).add(Aspect.POISON, 1),
			new AspectList().add(Aspect.POISON, 3)
		};

		for (int i = 0; i < common.length; ++i)
		{
			final AspectList list = common[i];
			ThaumcraftBoozeHelper.instance().registerAspectsForBottleStack(GrowthCraftMilk.fluids.kumisBottle.asStack(1, i), list.copy());
			ThaumcraftBoozeHelper.instance().registerAspectsForBucket(GrowthCraftMilk.fluids.kumisFluidBuckets[i], AspectsHelper.scaleAspects(list.copy(), 3, Aspect.HEAL));
			ThaumcraftBoozeHelper.instance().registerAspectsForFluidBlock(GrowthCraftMilk.fluids.kumisFluidBlocks[i], AspectsHelper.scaleAspects(list.copy(), 3, Aspect.HEAL));
		}

		/**
		 * Other Fluids
		 */
		ThaumcraftBoozeHelper.instance().registerAspectsForFluidDetails(GrowthCraftMilk.fluids.butterMilk, new AspectList());
		ThaumcraftBoozeHelper.instance().registerAspectsForFluidDetails(GrowthCraftMilk.fluids.cream, new AspectList());
		ThaumcraftBoozeHelper.instance().registerAspectsForFluidDetails(GrowthCraftMilk.fluids.milk, new AspectList());
		ThaumcraftBoozeHelper.instance().registerAspectsForFluidDetails(GrowthCraftMilk.fluids.curds, new AspectList());
		ThaumcraftBoozeHelper.instance().registerAspectsForFluidDetails(GrowthCraftMilk.fluids.rennet, new AspectList());
		ThaumcraftBoozeHelper.instance().registerAspectsForFluidDetails(GrowthCraftMilk.fluids.skimMilk, new AspectList());
		ThaumcraftBoozeHelper.instance().registerAspectsForFluidDetails(GrowthCraftMilk.fluids.whey, new AspectList());
		ThaumcraftBoozeHelper.instance().registerAspectsForFluidDetails(GrowthCraftMilk.fluids.pasteurizedMilk, new AspectList());
	
    }

    public static void registerRice() {
        tag(GrowthCraftRice.blocks.riceBlock, new AspectList().add(Aspect.CROP, 1).add(Aspect.PLANT, 1));
        tag(GrowthCraftRice.blocks.paddyField, new AspectList().add(Aspect.EARTH, 1).add(Aspect.WATER, 1).add(Aspect.CROP, 1));

		FMLInterModComms.sendMessage("Thaumcraft", "harvestStandardCrop", GrowthCraftRice.blocks.riceBlock.asStack(1, 7));

		ThaumcraftApi.registerObjectTag(GrowthCraftRice.items.rice.asStack(), new AspectList().add(Aspect.CROP, 1));
		ThaumcraftApi.registerObjectTag(GrowthCraftRice.items.riceBall.asStack(), new AspectList().add(Aspect.ENTROPY, 1).add(Aspect.PLANT, 1).add(Aspect.CRAFT, 1).add(Aspect.HUNGER, 1));

		final AspectList[] common = new AspectList[]
		{
			new AspectList(),
			new AspectList().add(Aspect.FLIGHT, 1),
			new AspectList().add(Aspect.FLIGHT, 2),
			new AspectList().add(Aspect.FLIGHT, 1),
			new AspectList().add(Aspect.MOTION, 2).add(Aspect.FLIGHT, 2),
			new AspectList().add(Aspect.FLIGHT, 3).add(Aspect.POISON, 1),
			new AspectList().add(Aspect.POISON, 2),
		};

		for (int i = 0; i < common.length; ++i)
		{
			final AspectList list = common[i];
			ThaumcraftBoozeHelper.instance().registerAspectsForBottleStack(GrowthCraftRice.fluids.riceSake.asStack(1, i), list.copy());
			ThaumcraftBoozeHelper.instance().registerAspectsForBucket(GrowthCraftRice.fluids.riceSakeBuckets[i], AspectsHelper.scaleAspects(list.copy(), 3, Aspect.FLIGHT, Aspect.MOTION));
			ThaumcraftBoozeHelper.instance().registerAspectsForFluidBlock(GrowthCraftRice.fluids.riceSakeFluids[i], AspectsHelper.scaleAspects(list.copy(), 3, Aspect.FLIGHT, Aspect.MOTION));
		}
	
    }
    private static void tag(growthcraft.api.core.definition.ISubItemStackFactory factory, AspectList aspects) {
        if (factory == null) return;
        ItemStack stack = factory.asStack(1, ItemKey.WILDCARD_VALUE);
        if (stack != null && stack.getItem() != null) ThaumcraftApi.registerObjectTag(stack, aspects);
    }
}
