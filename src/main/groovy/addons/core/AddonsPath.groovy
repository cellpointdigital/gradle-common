/**
 * Copyright (c) 2023. Cellpoint Digital
 * www.cellpointdigital.com
 *
 */
package addons.core

import org.gradle.api.Project
import org.gradle.api.initialization.IncludedBuild

class AddonsPath {

    static String resolve(Project project) {
        def configured = project.findProperty('addonsPath')
        if (configured != null && !configured.toString().isBlank()) {
            return configured.toString()
        }

        def includedBuilds = project.gradle.includedBuilds

        def addonsBuild = includedBuilds.find { build -> build.projectDir == new File(project.rootDir, 'addons') }
                ?:
                includedBuilds.find { build -> build.projectDir.name == 'addons' }
                ?:
                includedBuilds.find { build ->
                    // Composite build: checkout root is included via includeBuild('..')
                    // and contains the addons scripts in its src directory.
                    project.rootDir.parentFile != null && build.projectDir.canonicalFile == project.rootDir.parentFile.canonicalFile
                };

        def addonsDir = addonsBuild?.projectDir ?: new File(project.rootDir, 'addons')

        return new File(addonsDir, 'src').absolutePath
    }

    static void configure(Project project) {
        if (!project.ext.has('addonsPath')) {
            project.ext.addonsPath = resolve(project)
        }
    }
}
