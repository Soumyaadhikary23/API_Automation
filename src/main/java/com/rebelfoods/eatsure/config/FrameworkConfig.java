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
        "file:${user.dir}/src/test/resources/config.properties"
})
public interface FrameworkConfig extends Config {

    @DefaultValue("qa")
    @Key("environment")
    String environment();

    @DefaultValue("false")
    @Key("enableAPILogs")
    boolean enableAPILogs();

}
