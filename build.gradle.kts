plugins {
    alias(libs.plugins.velocityPlugin)
}

repositories {
    mavenCentral()
    maven("https://mvn-repo.arim.space/affero-gpl3/")
    // Where the POM of bans-api gets its dependencies (omnibus) from; Maven followed it by itself.
    maven("https://mvn-repo.arim.space/lesser-gpl3/")
}

velocityPlugin {
    velocity(libs.platform.velocity)
    jarName = "PunishmentNotifier-${project.version}"
}

tests {
    junit(libs.junit.bom)
}

dependencies {
    compileOnly(libs.bans.api)
    testImplementation(libs.bans.api)
}
