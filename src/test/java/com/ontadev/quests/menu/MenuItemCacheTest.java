package com.ontadev.quests.menu;

import com.ontadev.quests.config.QuestsConfig;
import com.ontadev.quests.model.Reward;
import com.ontadev.quests.reward.RewardText;
import com.ontadev.quests.service.LocalizeService;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.inventory.ItemFactory;
import org.bukkit.inventory.ItemStack;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class MenuItemCacheTest {
    @Test
    void legacyRewardWithoutIconRendersDefaultShulkerWithoutChangingPayload() {
        try (var bukkit = mockStatic(Bukkit.class)) {
            var factory = mock(ItemFactory.class);
            bukkit.when(Bukkit::getItemFactory).thenReturn(factory);
            when(factory.getItemMeta(Material.DIAMOND)).thenReturn(mock(org.bukkit.inventory.meta.ItemMeta.class, withSettings().extraInterfaces(org.bukkit.inventory.meta.Damageable.class)));
            var localization = mock(LocalizeService.class);
            var text = mock(RewardText.class);
            var cache = new MenuItemCache(new QuestsConfig(), localization, text);
            var item = new ItemStack(Material.DIAMOND, 3);
            var reward = new Reward(1, null, item);
            reward.setCommands(List.of("say reward"));
            when(text.lines(reward.getItems())).thenReturn(List.of("3 diamonds"));

            for (var state : MenuItemCache.RewardState.values()) {
                assertEquals(Material.SHULKER_BOX, cache.reward(reward, state).getType());
            }
            assertNull(reward.getIcon());
            assertEquals(1, reward.getItems().size());
            assertEquals(Material.DIAMOND, reward.getItems().get(0).getType());
            assertEquals(3, reward.getItems().get(0).getAmount());
            assertEquals(List.of("say reward"), reward.getCommands());
        }
    }
}
