package com.example.randomskins;

import net.minecraft.network.chat.Component;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.List;

/**
 * Registers the 20 bundled skins as player profile "references".
 * Each skin is a 64x64 PNG under assets/randomskins/textures/skins/.
 */
public final class ModSkins {
    public static final Logger LOGGER = LoggerFactory.getLogger(RandomSkinsMod.class);

    public record Skin(String id, String displayName) {
    }

    public static final List<Skin> SKINS = List.of(
            // Professors (2)
            new Skin("professor_math", "Professor Math"),
            new Skin("professor_science", "Professor Science"),
            // Firefighters (3)
            new Skin("firefighter_male", "Firefighter Male"),
            new Skin("firefighter_female", "Firefighter Female"),
            new Skin("firefighter_chief", "Firefighter Chief"),
            // Other professions (5)
            new Skin("doctor", "Doctor"),
            new Skin("nurse", "Nurse"),
            new Skin("police_officer", "Police Officer"),
            new Skin("mail_carrier", "Mail Carrier"),
            new Skin("baker", "Baker"),
            new Skin("farmer", "Farmer"),
            new Skin("construction_worker", "Construction Worker"),
            new Skin("mechanic", "Mechanic"),
            new Skin("chef", "Chef"),
            new Skin("businessman", "Businessman"),
            new Skin("businesswoman", "Businesswoman"),
            new Skin("librarian", "Librarian"),
            new Skin("ranger", "Ranger"),
            new Skin("shop_assistant", "Shop Assistant"),
            // Common adult citizens (2)
            new Skin("citizen_man", "Citizen Man"),
            new Skin("citizen_woman", "Citizen Woman"),
            // Elders (2)
            new Skin("elderly_man", "Elderly Man"),
            new Skin("elderly_woman", "Elderly Woman"),
            // Kids (3, two with school uniform)
            new Skin("schoolboy_uniform", "Schoolboy (Uniform)"),
            new Skin("schoolgirl_uniform", "Schoolgirl (Uniform)"),
            new Skin("boy_casual", "Boy (Casual)"),
            new Skin("girl_casual", "Girl (Casual)"),
            new Skin("student_teen", "Student Teen")
    );

    private ModSkins() {
    }

    public static void init() {
        LOGGER.info("Random Skins: registered {} skins", SKINS.size());
    }

    public static Component list() {
        StringBuilder sb = new StringBuilder("Random Skins (23): ");
        for (int i = 0; i < SKINS.size(); i++) {
            if (i > 0) sb.append(", ");
            sb.append(SKINS.get(i).displayName());
        }
        return Component.literal(sb.toString());
    }
}
