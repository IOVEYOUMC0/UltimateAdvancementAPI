package com.fren_gor.ultimateAdvancementAPI.advancement.display;

import com.fren_gor.ultimateAdvancementAPI.nms.wrappers.advancement.AdvancementFrameTypeWrapper;
import net.md_5.bungee.api.ChatColor;
import org.jetbrains.annotations.NotNull;

/**
 * Describes which shape of an advancement frame in the advancement GUI.
 * <p>The frame also carries the default title and description colors and the legacy English announcement text.
 */
public enum AdvancementFrameType {

    /**
     * A frame with squared shape. The default color is ChatColor#GREEN.
     */
    TASK(AdvancementFrameTypeWrapper.TASK, ChatColor.GREEN, "has made the advancement"),
    /**
     * A frame with rounded top and bottom. The default color is ChatColor#GREEN.
     */
    GOAL(AdvancementFrameTypeWrapper.GOAL, ChatColor.GREEN, "has reached the goal"),
    /**
     * A frame with thorns at the corners. The default color is ChatColor#DARK_PURPLE.
     */
    CHALLENGE(AdvancementFrameTypeWrapper.CHALLENGE, ChatColor.DARK_PURPLE, "has completed the challenge");

    /**
     * The AdvancementFrameType NMS wrapper.
     */
    private final AdvancementFrameTypeWrapper wrapper;

    /**
     * The default title and description colors.
     */
    private final ChatColor color;

    /**
     * The English text of the legacy announcement this frame used to send.
     * <p>The announcement is now the vanilla {@code chat.type.advancement.<task|goal|challenge>} message, which the
     * client localizes itself; the text is kept for API compatibility only.
     */
    private final String chatText;

    AdvancementFrameType(@NotNull AdvancementFrameTypeWrapper wrapper, @NotNull ChatColor color, @NotNull String chatText) {
        this.wrapper = wrapper;
        this.color = color;
        this.chatText = chatText;
    }

    /**
     * Returns the appropriate AdvancementFrameType for the provided NMS wrapper AdvancementFrameTypeWrapper.
     *
     * @param nms The NMS wrapper for AdvancementFrameType.
     * @return The appropriate AdvancementFrameType.
     * @throws IllegalArgumentException If a non-mapped AdvancementFrameType is passed as input. Should never happen.
     */
    @NotNull
    public static AdvancementFrameType fromNMS(@NotNull AdvancementFrameTypeWrapper nms) {
        for (AdvancementFrameType a : values()) {
            if (a.wrapper.equals(nms)) {
                return a;
            }
        }
        // This should never run
        throw new IllegalArgumentException(nms + " isn't a valid enum constant.");
    }

    /**
     * Gets the AdvancementFrameType NMS wrapper.
     *
     * @return The AdvancementFrameType NMS wrapper.
     */
    @NotNull
    public AdvancementFrameTypeWrapper getNMSWrapper() {
        return wrapper;
    }

    /**
     * Gets the default title and description colors.
     *
     * @return The default title and description colors.
     */
    @NotNull
    public ChatColor getColor() {
        return color;
    }

    /**
     * Gets the English text of the legacy announcement.
     *
     * @return The legacy English announcement text, kept for API compatibility.
     */
    @NotNull
    public String getChatText() {
        return chatText;
    }
}