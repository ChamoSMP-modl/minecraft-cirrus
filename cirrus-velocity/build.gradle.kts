plugins {
    id("all")
}

dependencies {
    compileOnly("com.velocitypowered:velocity-api:4.4.1")
    compileOnly(libs.packetevents.velocity)

    api(project(":cirrus-common"))
}