object Versions {
    object Terra {
        // Upstream latest packs require the 26.3 attribute addons.
        const val overworldPack = "https://github.com/AsagiriBeta/TerraOverworldConfig/releases/download/v2.0.1/Overworld.zip"
        const val overworldPackSha256 = "ca91818aef218a7dfb025d70c5ce915b97b9f30c0018e54f940bc784a85599d6"
        const val packArchive = "https://github.com/AsagiriBeta/Terra/releases/download/bukkit-1/Terra-bukkit-7.0.0-BETA%2B46e77ac77-shaded.jar"
        const val packArchiveSha256 = "f8ca8b168ba72f11489e2f438d7409e2354cfa8b1ac07487fc9266f6d1c2295f"
    }
    
    object Libraries {
        const val tectonic = "4.3.1"
        const val paralithic = "2.0.1"
        const val strata = "1.3.2"
        const val seismic = "2.5.7"
        
        const val cloud = "2.0.0"
        
        const val caffeine = "3.2.2"
        
        const val slf4j = "2.0.17"

        object Internal {
            const val shadow = "8.3.9"
            const val apacheText = "1.14.0"
            const val apacheIO = "2.20.0"
            const val guava = "33.5.0-jre"
            const val asm = "9.9"
            const val snakeYml = "2.5"
            const val jetBrainsAnnotations = "26.0.2-1"
            const val junit = "6.0.0"
            const val nbt = "6.1"
        }
    }
    
    object Bukkit {
        const val minecraft = "26.2"
        const val nms = "$minecraft-R0.1"
        const val paperBuild = "$minecraft.build.129-stable"
        const val paper = paperBuild
        const val paperLib = "1.0.8"
        const val reflectionRemapper = "0.1.3"
        const val paperDevBundle = paperBuild
        const val runPaper = "3.0.2"
        const val paperWeight = "2.0.0-beta.21"
        const val cloud = "2.0.0-beta.17"
        const val multiverse = "5.3.0"
    }
    
    object CLI {
        const val logback = "1.5.19"
        const val picocli = "4.7.7"
    }
}
