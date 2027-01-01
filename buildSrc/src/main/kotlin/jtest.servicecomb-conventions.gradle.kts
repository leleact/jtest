import org.gradle.accessors.dm.LibrariesForLibs

// ServiceComb 2.9.x manages Spring Framework 6 through its own BOM.
// Keep these modules independent of the shared Spring Boot 4 and Cloud BOMs.
plugins {
    id("jtest.java-base-conventions")
    id("io.spring.dependency-management")
}

val libs = the<LibrariesForLibs>()

fun gav(provider: Provider<MinimalExternalModuleDependency>): String {
    val d = provider.get()
    return "${d.module.group}:${d.module.name}:${d.versionConstraint.requiredVersion}"
}

dependencyManagement {
    imports {
        mavenBom(gav(libs.bom.java.chassis))
        mavenBom(gav(libs.bom.log4j))
    }
}
