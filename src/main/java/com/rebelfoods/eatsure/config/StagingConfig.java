/**
 * @author: karan.sonkar@rebelfoods.com
 * @created: 08/01/2026
 * @project: Eatsure API QA Automation
 */
package com.rebelfoods.eatsure.config;

import org.aeonbits.owner.Config;

@Config.LoadPolicy(Config.LoadType.MERGE)
@Config.Sources({
        "system:properties",
        "system:env",
        "file:${user.dir}/src/test/resources/config.properties",
        "file:${user.dir}/src/test/resources/qa-config.properties",
        "file:${user.dir}/src/test/resources/staging-config.properties",
        "file:${user.dir}/src/test/resources/dev-config.properties"
})
public interface StagingConfig extends Config {

    @Key("${environment}.thanos.url")
    String thanosBaseUrl();

}
