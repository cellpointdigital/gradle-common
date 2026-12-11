/**
 * Copyright (c) 2023. Cellpoint Digital
 * www.cellpointdigital.com
 *
 */
package addons.projectinfo

import addons.core.AddonsPlugin
import org.gradle.api.Project

class ProjectInfoPlugin extends AddonsPlugin {

    private static void printInfo(Project project) {
        println "Project: ${project.name}"
        println "  Version: ${project.version}"
        println "  ProjectDir: ${project.projectDir}"
    }

    @Override
    protected void applyTo(Project project) {
        if (project.state.executed) {
            printInfo(project)
        } else {
            project.afterEvaluate { printInfo(it) }
        }
    }
}
