package com.fren_gor.ultimateAdvancementAPI.advancement.display;

import com.fren_gor.ultimateAdvancementAPI.advancement.Advancement;
import com.fren_gor.ultimateAdvancementAPI.advancement.RootAdvancement;
import com.fren_gor.ultimateAdvancementAPI.nms.wrappers.advancement.AdvancementDisplayWrapper;
import com.google.common.base.Preconditions;
import net.md_5.bungee.api.ChatColor;
import net.md_5.bungee.api.chat.BaseComponent;
import net.md_5.bungee.api.chat.TextComponent;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Unmodifiable;

import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.StringJoiner;

/**
 * The AdvancementDisplay class contains the graphical information of the advancement.
 * <p>It contains the title, description, icon, etc. etc.
 */
public class AdvancementDisplay {

    /**
     * The icon of the advancement in the advancement GUI.
     */
    protected final ItemStack icon;

    /**
     * The fancy title used by Advancement#getAnnounceMessage(Player).
     */
    protected final BaseComponent[] chatTitle = new BaseComponent[1]; // Make sure only 1 element is used, otherwise the chat bugs

    /**
     * The fancy description used by Advancement#getAnnounceMessage(Player).
     */
    protected final BaseComponent[] chatDescription = new BaseComponent[1]; // Multiple elements break chat rendering.

    /**
     * The title of the advancement.
     */
    protected final String title;

    /**
     * The trimmed title of the advancement.
     */
    protected final String rawTitle;

    /**
     * The description of the advancement.
     */
    @Unmodifiable
    protected final List<String> description;

    /**
     * The description of the advancement compacted as a single String (with '\n' + defaultColorCode between lines).
     */
    protected final String compactDescription;

    /**
     * The shape of the advancement frame in the advancement GUI.
     */
    protected final AdvancementFrameType frame;

    /**
     * Whether the title and description were supplied as chat components instead of text.
     */
    private final boolean componentDisplay;

    /**
     * Whether the toast notification should be sent on advancement grant.
     */
    protected final boolean showToast;

    /**
     * Whether the advancement completion message should be sent on advancement grant.
     */
    protected final boolean announceChat;

    /**
     * The advancement x coordinate.
     */
    protected float x;

    /**
     * The advancement y coordinate.
     */
    protected float y;

    /**
     * Creates a new AdvancementDisplay.
     * <p>The default color of the title and description is frame.getColor().
     * <p>The advancement is positioned by the x and y coordinates in the advancement GUI. The origin is placed in the
     * upper-left corner of the advancement GUI. The x-axis points to the right (as usual), whereas the y-axis points downward.
     * Thus, the x and y coordinates must be positive.
     *
     * @param icon The material of the advancement's icon in the advancement GUI.
     * @param title The title of the advancement.
     * @param frame The shape of the advancement frame in the advancement GUI.
     * @param showToast Whether the toast notification should be sent on advancement grant.
     * @param announceChat Whether the advancement completion message should be sent on advancement grant.
     * @param x The advancement x coordinate. Must be not negative.
     * @param y The advancement y coordinate. Must be not negative.
     * @param description The description of the advancement.
     */
    public AdvancementDisplay(@NotNull Material icon, @NotNull String title, @NotNull AdvancementFrameType frame, boolean showToast, boolean announceChat, float x, float y, @NotNull String... description) {
        this(icon, title, frame, showToast, announceChat, x, y, Arrays.asList(description));
    }

    /**
     * Creates a new AdvancementDisplay.
     * <p>The default color of the title and description is frame.getColor().
     * <p>The advancement is positioned by the x and y coordinates in the advancement GUI. The origin is placed in the
     * upper-left corner of the advancement GUI. The x-axis points to the right (as usual), whereas the y-axis points downward.
     * Thus, the x and y coordinates must be positive.
     *
     * @param icon The material of the advancement's icon in the advancement GUI.
     * @param title The title of the advancement.
     * @param frame The shape of the advancement frame in the advancement GUI.
     * @param showToast Whether the toast notification should be sent on advancement grant.
     * @param announceChat Whether the advancement completion message should be sent on advancement grant.
     * @param x The advancement x coordinate. Must be not negative.
     * @param y The advancement y coordinate. Must be not negative.
     * @param description The description of the advancement.
     */
    public AdvancementDisplay(@NotNull Material icon, @NotNull String title, @NotNull AdvancementFrameType frame, boolean showToast, boolean announceChat, float x, float y, @NotNull List<String> description) {
        this(new ItemStack(Objects.requireNonNull(icon, "Icon is null.")), title, frame, showToast, announceChat, x, y, description);
    }

    /**
     * Creates a new AdvancementDisplay.
     * <p>The default color of the title and description is frame.getColor().
     * <p>The advancement is positioned by the x and y coordinates in the advancement GUI. The origin is placed in the
     * upper-left corner of the advancement GUI. The x-axis points to the right (as usual), whereas the y-axis points downward.
     * Thus, the x and y coordinates must be positive.
     *
     * @param icon The advancement's icon in the advancement GUI.
     * @param title The title of the advancement.
     * @param frame The shape of the advancement frame in the advancement GUI.
     * @param showToast Whether the toast notification should be sent on advancement grant.
     * @param announceChat Whether the advancement completion message should be sent on advancement grant.
     * @param x The advancement x coordinate. Must be not negative.
     * @param y The advancement y coordinate. Must be not negative.
     * @param description The description of the advancement.
     */
    public AdvancementDisplay(@NotNull ItemStack icon, @NotNull String title, @NotNull AdvancementFrameType frame, boolean showToast, boolean announceChat, float x, float y, @NotNull String... description) {
        this(icon, title, frame, showToast, announceChat, x, y, Arrays.asList(description));
    }

    /**
     * Creates a new AdvancementDisplay.
     * <p>The default color of the title and description is frame.getColor().
     * <p>The advancement is positioned by the x and y coordinates in the advancement GUI. The origin is placed in the
     * upper-left corner of the advancement GUI. The x-axis points to the right (as usual), whereas the y-axis points downward.
     * Thus, the x and y coordinates must be positive.
     *
     * @param icon The advancement's icon in the advancement GUI.
     * @param title The title of the advancement.
     * @param frame The shape of the advancement frame in the advancement GUI.
     * @param showToast Whether the toast notification should be sent on advancement grant.
     * @param announceChat Whether the advancement completion message should be sent on advancement grant.
     * @param x The advancement x coordinate. Must be not negative.
     * @param y The advancement y coordinate. Must be not negative.
     * @param description The description of the advancement.
     */
    public AdvancementDisplay(@NotNull ItemStack icon, @NotNull String title, @NotNull AdvancementFrameType frame, boolean showToast, boolean announceChat, float x, float y, @NotNull List<String> description) {
        this(icon, title, frame, showToast, announceChat, x, y, Objects.requireNonNull(frame, "AdvancementFrameType is null.").getColor(), description);
    }

    /**
     * Creates a new AdvancementDisplay.
     * <p>The advancement is positioned by the x and y coordinates in the advancement GUI. The origin is placed in the
     * upper-left corner of the advancement GUI. The x-axis points to the right (as usual), whereas the y-axis points downward.
     * Thus, the x and y coordinates must be positive.
     *
     * @param icon The advancement's icon in the advancement GUI.
     * @param title The title of the advancement.
     * @param frame The shape of the advancement frame in the advancement GUI.
     * @param showToast Whether the toast notification should be sent on advancement grant.
     * @param announceChat Whether the advancement completion message should be sent on advancement grant.
     * @param x The advancement x coordinate. Must be not negative.
     * @param y The advancement y coordinate. Must be not negative.
     * @param defaultColor The default color of the title and description.
     * @param description The description of the advancement.
     */
    public AdvancementDisplay(@NotNull ItemStack icon, @NotNull String title, @NotNull AdvancementFrameType frame, boolean showToast, boolean announceChat, float x, float y, @NotNull ChatColor defaultColor, @NotNull String... description) {
        this(icon, title, frame, showToast, announceChat, x, y, defaultColor, Arrays.asList(description));
    }

    /**
     * Creates a new AdvancementDisplay.
     * <p>The advancement is positioned by the x and y coordinates in the advancement GUI. The origin is placed in the
     * upper-left corner of the advancement GUI. The x-axis points to the right (as usual), whereas the y-axis points downward.
     * Thus, the x and y coordinates must be positive.
     *
     * @param icon The advancement's icon in the advancement GUI.
     * @param title The title of the advancement.
     * @param frame The shape of the advancement frame in the advancement GUI.
     * @param showToast Whether the toast notification should be sent on advancement grant.
     * @param announceChat Whether the advancement completion message should be sent on advancement grant.
     * @param x The advancement x coordinate. Must be not negative.
     * @param y The advancement y coordinate. Must be not negative.
     * @param defaultColor The default color of the title and description.
     * @param description The description of the advancement.
     */
    public AdvancementDisplay(@NotNull ItemStack icon, @NotNull String title, @NotNull AdvancementFrameType frame, boolean showToast, boolean announceChat, float x, float y, @NotNull ChatColor defaultColor, @NotNull List<String> description) {
        Preconditions.checkNotNull(icon, "Icon is null.");
        Preconditions.checkNotNull(title, "Title is null.");
        Preconditions.checkNotNull(frame, "Frame is null.");
        Preconditions.checkNotNull(defaultColor, "Default color is null.");
        Preconditions.checkNotNull(description, "Description is null.");
        for (String line : description)
            Preconditions.checkNotNull(line, "A line of the description is null.");
        Preconditions.checkArgument(Float.isFinite(x), "x is NaN or infinite.");
        Preconditions.checkArgument(Float.isFinite(y), "y is NaN or infinite.");
        Preconditions.checkArgument(x >= 0, "x is not zero or positive.");
        Preconditions.checkArgument(y >= 0, "y is not zero or positive.");

        this.icon = icon.clone();
        this.title = title;
        this.description = List.copyOf(description);

        // Remove trailing spaces and color codes
        String titleTrimmed = title.trim();
        int toSub = titleTrimmed.length();
        while (toSub > 1 && titleTrimmed.charAt(toSub - 2) == '§') {
            toSub -= 2;
        }
        this.rawTitle = titleTrimmed.substring(0, toSub).trim();

        this.chatTitle[0] = new TextComponent(defaultColor + rawTitle);

        if (this.description.isEmpty()) {
            this.compactDescription = "";
        } else {
            StringJoiner joiner = new StringJoiner("\n" + defaultColor, defaultColor.toString(), "");
            for (String s : this.description)
                joiner.add(s);

            this.compactDescription = joiner.toString();
        }
        if (compactDescription.isEmpty()) {
            this.chatDescription[0] = new TextComponent(defaultColor + rawTitle);
        } else {
            this.chatDescription[0] = new TextComponent(defaultColor + rawTitle + '\n' + compactDescription);
        }

        this.frame = frame;
        this.showToast = showToast;
        this.announceChat = announceChat;
        this.componentDisplay = false;
        this.x = x;
        this.y = y;
    }

    /**
     * Creates a new AdvancementDisplay whose title and description are chat components.
     * <p>Both components reach the client, so a {@link net.md_5.bungee.api.chat.TranslatableComponent} title is
     * localized by the client in the advancement screen, in the toast and in the chat announcement alike.
     * <p>A component without a color of its own gets the frame color, the same default the text constructors apply;
     * a component that sets its own color (or a translation whose text carries legacy color codes) keeps it.
     * <p>The advancement is positioned by the x and y coordinates in the advancement GUI. The origin is placed in the
     * upper-left corner of the advancement GUI. The x-axis points to the right (as usual), whereas the y-axis points
     * downward. Thus, the x and y coordinates must be positive.
     *
     * @param icon The advancement's icon in the advancement GUI.
     * @param title The title component of the advancement.
     * @param description The description component of the advancement.
     * @param frame The shape of the advancement frame in the advancement GUI.
     * @param showToast Whether the toast notification should be sent on advancement grant.
     * @param announceChat Whether the advancement completion message should be sent on advancement grant.
     * @param x The advancement x coordinate. Must be not negative.
     * @param y The advancement y coordinate. Must be not negative.
     */
    public AdvancementDisplay(@NotNull ItemStack icon, @NotNull BaseComponent title, @NotNull BaseComponent description,
                              @NotNull AdvancementFrameType frame, boolean showToast, boolean announceChat,
                              float x, float y) {
        Preconditions.checkNotNull(icon, "Icon is null.");
        Preconditions.checkNotNull(title, "Title is null.");
        Preconditions.checkNotNull(description, "Description is null.");
        Preconditions.checkNotNull(frame, "Frame is null.");
        Preconditions.checkArgument(Float.isFinite(x), "x is NaN or infinite.");
        Preconditions.checkArgument(Float.isFinite(y), "y is NaN or infinite.");
        Preconditions.checkArgument(x >= 0, "x is not zero or positive.");
        Preconditions.checkArgument(y >= 0, "y is not zero or positive.");

        this.icon = icon.clone();
        BaseComponent coloredTitle = withFrameColor(title, frame.getColor());
        BaseComponent coloredDescription = withFrameColor(description, frame.getColor());
        // Plain text for the string getters legacy callers read; the client renders the components below.
        this.title = coloredTitle.toPlainText();
        this.rawTitle = this.title;
        this.description = List.of(coloredDescription.toPlainText());
        this.compactDescription = this.description.get(0);
        this.chatTitle[0] = coloredTitle;
        this.chatDescription[0] = coloredDescription;
        this.frame = frame;
        this.showToast = showToast;
        this.announceChat = announceChat;
        this.componentDisplay = true;
        this.x = x;
        this.y = y;
    }

    /**
     * The component itself, or a copy carrying the frame color when it sets none.
     * <p>The advancement screen draws a title with the color the component carries, and a colorless component renders
     * white; the frame color is what the text constructors use as their default, so the two display kinds match.
     */
    @SuppressWarnings("deprecation")
    private static BaseComponent withFrameColor(BaseComponent component, ChatColor color) {
        if (component.getColor() != null) {
            return component;
        }
        BaseComponent copy = component.duplicate();
        copy.setColor(color);
        return copy;
    }

    /**
     * Sets the advancement position. This is intended for layout engines that run before
     * the advancement is first sent to a client.
     *
     * @param x The non-negative x coordinate.
     * @param y The non-negative y coordinate.
     */
    public void setLocation(float x, float y) {
        Preconditions.checkArgument(Float.isFinite(x), "x is NaN or infinite.");
        Preconditions.checkArgument(Float.isFinite(y), "y is NaN or infinite.");
        Preconditions.checkArgument(x >= 0, "x is not zero or positive.");
        Preconditions.checkArgument(y >= 0, "y is not zero or positive.");
        this.x = x;
        this.y = y;
    }

    /**
     * Returns whether the toast notification should be sent on advancement grant.
     *
     * @return Whether the toast notification should be sent on advancement grant.
     */
    public boolean doesShowToast() {
        return showToast;
    }

    /**
     * Returns whether the advancement completion message should be sent on advancement grant.
     *
     * @return Whether the advancement completion message should be sent on advancement grant.
     */
    public boolean doesAnnounceToChat() {
        return announceChat;
    }

    /**
     * Gets the BaseComponent array that contains the fancy title. Used by Advancement#getAnnounceMessage(Player).
     *
     * @return The BaseComponent array that contains the fancy title.
     */
    @NotNull
    public BaseComponent[] getChatTitle() {
        return chatTitle.clone();
    }

    /**
     * Gets the BaseComponent array that contains the fancy description. Used by Advancement#getAnnounceMessage(Player).
     *
     * @return The BaseComponent array that contains the fancy description.
     */
    @NotNull
    public BaseComponent[] getChatDescription() {
        return chatDescription.clone();
    }

    /**
     * Gets a clone of the icon.
     *
     * @return A clone of the icon.
     */
    @NotNull
    public ItemStack getIcon() {
        return icon.clone();
    }

    /**
     * Whether the title/description should be rendered from the chat-component getters
     * (getChatTitle()/getChatDescription(), which may carry translation keys) instead
     * of the baked strings.
     * <p>True for a display built from title/description components; the text-based constructors keep the original
     * string rendering, and a subclass can override this to opt in to component-based rendering too.
     *
     * @return true to render the GUI/toast/chat from components.
     */
    public boolean usesComponentDisplay() {
        return componentDisplay;
    }

    /**
     * Returns the AdvancementDisplay NMS wrapper, using the provided advancement for construction (when necessary).
     *
     * @param advancement The advancement used, when necessary, to create the NMS wrapper. Must be not null.
     * @return The AdvancementDisplay NMS wrapper.
     */
    @NotNull
    public AdvancementDisplayWrapper getNMSWrapper(@NotNull Advancement advancement) {
        Preconditions.checkNotNull(advancement, "Advancement is null.");
        boolean comp = usesComponentDisplay();
        try {
            if (advancement instanceof RootAdvancement root) {
                return comp
                        ? AdvancementDisplayWrapper.craft(icon, getChatTitle()[0], getChatDescription()[0], frame.getNMSWrapper(), x, y, root.getBackgroundTexture())
                        : AdvancementDisplayWrapper.craft(icon, title, compactDescription, frame.getNMSWrapper(), x, y, root.getBackgroundTexture());
            } else {
                return comp
                        ? AdvancementDisplayWrapper.craft(icon, getChatTitle()[0], getChatDescription()[0], frame.getNMSWrapper(), x, y)
                        : AdvancementDisplayWrapper.craft(icon, title, compactDescription, frame.getNMSWrapper(), x, y);
            }
        } catch (ReflectiveOperationException e) {
            throw new RuntimeException(e);
        }
    }

    /**
     * Returns the title of the advancement.
     *
     * @return The title of the advancement.
     */
    @NotNull
    public String getTitle() {
        return title;
    }

    /**
     * Returns the trimmed title of the advancement.
     *
     * @return The trimmed title of the advancement.
     */
    @NotNull
    public String getRawTitle() {
        return rawTitle;
    }

    /**
     * Returns the description of the advancement.
     *
     * @return The description of the advancement.
     */
    @Unmodifiable
    public List<String> getDescription() {
        return description;
    }

    /**
     * Returns the compacted description.
     *
     * @return The compacted description.
     * @see #compactDescription
     */
    @NotNull
    public String getCompactDescription() {
        return compactDescription;
    }

    /**
     * Returns the shape of the advancement frame in the advancement GUI.
     *
     * @return The shape of the advancement frame in the advancement GUI.
     */
    @NotNull
    public AdvancementFrameType getFrame() {
        return frame;
    }

    /**
     * Returns the advancement position relative to the x-axis.
     *
     * @return The x coordinate.
     */
    public float getX() {
        return x;
    }

    /**
     * Returns the advancement position relative to the y-axis.
     *
     * @return The y coordinate.
     */
    public float getY() {
        return y;
    }

    /**
     * A builder for AdvancementDisplay.
     *
     * @since 2.1.0
     */
    public static class Builder extends AdvancementDisplayBuilder<Builder, AdvancementDisplay> {

        /**
         * The default color of the title and description.
         */
        protected ChatColor defaultColor = frame.getColor();
        private boolean manuallySetDefaultColor = false; // Set to true when defaultColor(ChatColor) is called

        /**
         * Creates a new AdvancementDisplay.Builder.
         * <p>By default, the advancement display returned by build() won't show both the toast message and
         * the announcement message in the chat upon advancement completion.
         * <p>The default frame is AdvancementFrameType#TASK.
         * <p>The default defaultColor is AdvancementFrameType.TASK.getColor().
         *
         * @param icon The material of the advancement's icon in the advancement GUI.
         * @param title The title of the advancement.
         */
        public Builder(@NotNull Material icon, @NotNull String title) {
            super(icon, title);
        }

        /**
         * Creates a new AdvancementDisplay.Builder.
         * <p>By default, the advancement display returned by build() won't show both the toast message and
         * the announcement message in the chat upon advancement completion.
         * <p>The default frame is AdvancementFrameType#TASK.
         * <p>The default defaultColor is AdvancementFrameType.TASK.getColor().
         *
         * @param icon The advancement's icon in the advancement GUI.
         * @param title The title of the advancement.
         */
        public Builder(@NotNull ItemStack icon, @NotNull String title) {
            super(icon, title);
        }

        /**
         * inheritDoc
         * <p>If builder.defaultColor(...) hasn't been called yet (or if it will never be called),
         * also sets the defaultColor default color to frame.getColor().
         */
        @Override
        @NotNull
        public Builder frame(@NotNull AdvancementFrameType frame) {
            super.frame(frame); // Also checks frame is not null
            if (!manuallySetDefaultColor) {
                this.defaultColor = frame.getColor();
            }
            return this;
        }

        /**
         * inheritDoc
         * <p>If builder.defaultColor(...) hasn't been called yet (or if it will never be called),
         * also sets the defaultColor default color to AdvancementFrameType.TASK.getColor().
         */
        @Override
        @NotNull
        public Builder taskFrame() {
            return super.taskFrame();
        }

        /**
         * inheritDoc
         * <p>If builder.defaultColor(...) hasn't been called yet (or if it will never be called),
         * also sets the defaultColor default color to AdvancementFrameType.GOAL.getColor().
         */
        @Override
        @NotNull
        public Builder goalFrame() {
            return super.goalFrame();
        }

        /**
         * inheritDoc
         * <p>If builder.defaultColor(...) hasn't been called yet (or if it will never be called),
         * also sets the defaultColor default color to AdvancementFrameType.CHALLENGE.getColor().
         */
        @Override
        @NotNull
        public Builder challengeFrame() {
            return super.challengeFrame();
        }

        /**
         * Sets the default color of the title and description.
         *
         * @param defaultColor The default color of the title and description.
         * @return This builder.
         */
        @NotNull
        public Builder defaultColor(@NotNull ChatColor defaultColor) {
            this.defaultColor = Objects.requireNonNull(defaultColor, "Default color is null.");
            manuallySetDefaultColor = true;
            return this;
        }

        /**
         * inheritDoc
         */
        @Override
        @NotNull
        public AdvancementDisplay build() {
            return new AdvancementDisplay(icon, title, frame, showToast, announceChat, x, y, defaultColor, description);
        }

        /**
         * Gets the default color of the title and description.
         *
         * @return The default color of the title and description.
         */
        @NotNull
        public ChatColor getDefaultColor() {
            return defaultColor;
        }
    }
}
