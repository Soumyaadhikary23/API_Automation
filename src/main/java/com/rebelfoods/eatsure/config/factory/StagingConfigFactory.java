/**
 * @author: karan.sonkar@rebelfoods.com
 * @created: 08/01/2026
 * @project: Eatsure API QA Automation
 */
package com.rebelfoods.eatsure.config.factory;

import com.rebelfoods.eatsure.config.StagingConfig;
import org.aeonbits.owner.ConfigCache;

public class StagingConfigFactory {

    private StagingConfigFactory() {
    }

    public static StagingConfig getConfig() {
        return ConfigCache.getOrCreate(StagingConfig.class);
    }
}
