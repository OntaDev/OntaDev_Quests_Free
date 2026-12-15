// OntaDev_Quests Plugin
// Авторские права (c) 2026 OntaDev
// Лицензия: MIT

package com.ontadev.quests;

import com.ontadev.libs.ioc.PluginIoC;
import com.ontadev.libs.plugin.OntaDev_Template;
import com.ontadev.quests.service.PlayerService;

public final class OntaDevQuestsPlugin extends OntaDev_Template {

    @Override
    public void onPluginEnable(PluginIoC pluginIoC) {
        var playerService = pluginIoC.get(PlayerService.class);
        getServer().getOnlinePlayers().forEach(playerService::warmOnlineSession);
        getLogger().info("OntaDev_Quests Free enabled");
    }

    @Override
    protected int getBStatsId() {
        return 35437;
    }

}
