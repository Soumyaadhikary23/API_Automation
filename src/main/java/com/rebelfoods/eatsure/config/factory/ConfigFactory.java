/**
 * @author: karan.sonkar@rebelfoods.com
 * @created: 08/01/2026
 * @project: Eatsure API QA Automation
 */
package com.rebelfoods.eatsure.config.factory;

import com.rebelfoods.eatsure.config.FrameworkConfig;
import org.aeonbits.owner.ConfigCache;

public class ConfigFactory {

    private ConfigFactory() {
    }

    public static FrameworkConfig getConfig() {
        return ConfigCache.getOrCreate(FrameworkConfig.class);
    }
}
