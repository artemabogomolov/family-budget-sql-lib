import info.solidsoft.gradle.pitest.PitestTask

project.group = "ru.bogomolov.familybudget.libs"

project.version = "1.0.0"

plugins.apply("common-lib-build-plugin")

buildscript {
  dependencies {
    classpath("ru.bogomolov.build-plugins:build-plugins:1.0.0")
  }
  repositories {
    mavenLocal()
    mavenCentral()
    gradlePluginPortal()
  }
}
val myBatisVersion: String by project
val h2Version: String by project
val liquibaseCoreVersion: String by project
val logbackVersion: String by project
val familyBudgetLibsVersion: String by project
dependencies {
  "api"("org.mybatis:mybatis:$myBatisVersion")
  "api"("ru.bogomolov.familybudget.libs:core:$familyBudgetLibsVersion")
  "testImplementation"("org.mybatis:mybatis:$myBatisVersion")
  "testImplementation"("com.h2database:h2:$h2Version")
  "testImplementation"("org.liquibase:liquibase-core:$liquibaseCoreVersion")
  "testImplementation"("ch.qos.logback:logback-classic:$logbackVersion")
}
tasks.withType(Test::class.java) {
  systemProperties["MYBATIS_ENVIRONMENT"] = "autotest"
}
tasks.withType(PitestTask::class.java) {
  systemProperties["MYBATIS_ENVIRONMENT"] = "autotest"
  enabled = false
}
tasks.getByName("spotbugsTest") {
  enabled = false
}