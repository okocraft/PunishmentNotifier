plugins {
    alias(libs.plugins.velocityPlugin)
}

repositories {
    mavenCentral()
    maven("https://mvn-repo.arim.space/affero-gpl3/")
}

velocityPlugin {
    velocity(libs.platform.velocity)
    jarName = "PunishmentNotifier-${project.version}"
}

dependencies {
    compileOnly(libs.bans.api)
    testImplementation(libs.bans.api)
}
