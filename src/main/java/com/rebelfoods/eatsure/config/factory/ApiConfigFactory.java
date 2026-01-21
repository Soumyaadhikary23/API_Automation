/**
 * @author: karan.sonkar@rebelfoods.com
 * @created: 08/01/2026
 * @project: Eatsure API QA Automation
 */
package com.rebelfoods.eatsure.config.factory;

import com.rebelfoods.eatsure.config.ApiConfig;
import org.aeonbits.owner.ConfigCache;

public class ApiConfigFactory {

    private ApiConfigFactory() {
    }

    public static ApiConfig getConfig() {
        return ConfigCache.getOrCreate(ApiConfig.class);
    }
}
