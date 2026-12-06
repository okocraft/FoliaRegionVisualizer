plugins {
    alias(libs.plugins.paperNms)
}

group = "net.okocraft.foliaregionvisualizer"
// The version of the jar and of plugin.yml carries the Minecraft version it is built for.
version = "1.0-mc${libs.versions.folia.get().replaceAfter(".build", "").removeSuffix(".build")}"

repositories {
    mavenCentral()
    maven("https://repo.bluecolored.de/releases")
}

paperPlugin {
    paper(libs.folia.api)
    jarName = "FoliaRegionVisualizer-${project.version}"
}

paperNms {
    folia(libs.versions.folia)
}

tests {
    junit(libs.junit.bom)
    mockito(libs.mockito)
}

dependencies {
    compileOnly(libs.bluemap.api)

    testImplementation(libs.junit.jupiter)
    testImplementation(libs.bluemap.api)
}
