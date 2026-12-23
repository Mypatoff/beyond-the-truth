package io.github.mypatoff.beyondthetruth;

import com.mojang.logging.LogUtils;
import org.slf4j.Logger;

/**
 * The exercises of step 0.2, for the author to write. See notes/step-0.2.md.
 * The game calls run() once while it loads, so whatever you log shows in the terminal.
 * This file has no part in the game and can be deleted when you are done with it.
 */
final class JavaExercises {
    private static final Logger LOGGER = LogUtils.getLogger();

    private JavaExercises() {
    }

    static void run() {
        records();
        streams();
        optionals();
    }

    private static void records() {
        LOGGER.info("Exercise 1 (records) is not written yet");
    }

    private static void streams() {
        LOGGER.info("Exercise 2 (lambdas and streams) is not written yet");
    }

    private static void optionals() {
        LOGGER.info("Exercise 3 (Optional) is not written yet");
    }
}
