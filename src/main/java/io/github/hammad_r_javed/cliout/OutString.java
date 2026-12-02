package io.github.hammad_r_javed.cliout;

import java.util.List;
import java.util.Optional;
import java.util.ArrayList;

public final class OutString implements Renderable {
    private String text; // TODO - store lexer token List, instead of the final String.

    public OutString(String text) { this.text = text; }

    // TODO - gross. rewrite then split into lexer + renderer.
    @Override
    public String render() {
        if (text.length() <= 1) return text;

        List<String> tokens = new ArrayList<>();
        int startPointer = 0;
        int endPointer = 0;
        boolean inTextModifier = false;
        String tmpToken = "";

        while (endPointer < text.length()) {
            endPointer += 1;
            tmpToken = text.substring(startPointer, endPointer);
            if (inTextModifier) {
                if (text.charAt(endPointer-1) == '>') {
                    Optional<String> modifier = textModifierLookup(text.substring(startPointer, endPointer));
                    if (modifier.isPresent()) {
                        tokens.add(modifier.get());
                        startPointer = endPointer;
                        inTextModifier = false;
                        continue;
                    }
                    tokens.add(text.substring(startPointer, endPointer));
                    startPointer = endPointer;
                    continue;
                }
            }
            if (text.charAt(endPointer-1) == '<') {
                tokens.add(text.substring(startPointer, endPointer-1));
                startPointer = endPointer-1;
                inTextModifier = true;
                continue;
            }
        }
        tokens.add(text.substring(startPointer, endPointer));
        tokens.add("\u001B[0m"); // clear everything
        return String.join("", tokens);
    }

    private static Optional<String> textModifierLookup(String modifier) {
        return switch (modifier) {
            case "<FBlack>"   -> Optional.of("\u001B[30m");
            case "<FRed>"     -> Optional.of("\u001B[31m");
            case "<FGreen>"   -> Optional.of("\u001B[32m");
            case "<FYellow>"  -> Optional.of("\u001B[33m");
            case "<FBlue>"    -> Optional.of("\u001B[34m");
            case "<FMagenta>" -> Optional.of("\u001B[35m");
            case "<FCyan>"    -> Optional.of("\u001B[36m");
            case "<FWhite>"   -> Optional.of("\u001B[37m");
            case "</FC>"      -> Optional.of("\u001B[39m");
            default           -> Optional.empty();
        };
    }
}
