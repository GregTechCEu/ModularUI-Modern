package brachy.modularui.drawable;

import brachy.modularui.api.GuiAxis;

import lombok.Getter;

import java.util.Objects;

public class TabTexture {

    public static TabTexture of(UITexture texture, GuiAxis axis, boolean positive, int width, int height,
                                int textureInset) {
        Objects.requireNonNull(texture);
        UITexture sa, ma, ea, si, mi, ei;
        if (axis.isVertical() && !positive) {
            si = texture.getSubArea(0, 0, 1 / 3f, 0.5f);
            mi = texture.getSubArea(1 / 3f, 0, 2 / 3f, 0.5f);
            ei = texture.getSubArea(2 / 3f, 0, 1f, 0.5f);
            sa = texture.getSubArea(0, 0.5f, 1 / 3f, 1);
            ma = texture.getSubArea(1 / 3f, 0.5f, 2 / 3f, 1);
            ea = texture.getSubArea(2 / 3f, 0.5f, 1f, 1);
        } else if (axis.isVertical()) {
            sa = texture.getSubArea(0, 0, 1 / 3f, 0.5f);
            ma = texture.getSubArea(1 / 3f, 0, 2 / 3f, 0.5f);
            ea = texture.getSubArea(2 / 3f, 0, 1f, 0.5f);
            si = texture.getSubArea(0, 0.5f, 1 / 3f, 1);
            mi = texture.getSubArea(1 / 3f, 0.5f, 2 / 3f, 1);
            ei = texture.getSubArea(2 / 3f, 0.5f, 1f, 1);
        } else if (axis.isHorizontal() && !positive) {
            si = texture.getSubArea(0, 0, 0.5f, 1 / 3f);
            mi = texture.getSubArea(0, 1 / 3f, 0.5f, 2 / 3f);
            ei = texture.getSubArea(0, 2 / 3f, 0.5f, 1f);
            sa = texture.getSubArea(0.5f, 0, 1, 1 / 3f);
            ma = texture.getSubArea(0.5f, 1 / 3f, 1, 2 / 3f);
            ea = texture.getSubArea(0.5f, 2 / 3f, 1, 1f);
        } else if (axis.isHorizontal()) {
            sa = texture.getSubArea(0, 0, 0.5f, 1 / 3f);
            ma = texture.getSubArea(0, 1 / 3f, 0.5f, 2 / 3f);
            ea = texture.getSubArea(0, 2 / 3f, 0.5f, 1f);
            si = texture.getSubArea(0.5f, 0, 1, 1 / 3f);
            mi = texture.getSubArea(0.5f, 1 / 3f, 1, 2 / 3f);
            ei = texture.getSubArea(0.5f, 2 / 3f, 1, 1f);
        } else {
            throw new IllegalArgumentException("Invalid axis \"" + axis + "\" and positive \"" + positive + "\"!");
        }
        return new TabTexture(sa, ma, ea, si, mi, ei, width, height, textureInset, axis, positive);
    }

    /// `-1` - Starting texture, `0` - Middle texture, `1` - Ending texture
    private final UITexture[] active;

    /// `-1` - Starting texture, `0` - Middle texture, `1` - Ending texture
    private final UITexture[] inactive;
    @Getter
    private final int width, height;
    @Getter
    private final int textureInset;
    @Getter
    private final GuiAxis axis;
    @Getter
    private final boolean positive;

    public TabTexture(UITexture startActive, UITexture active, UITexture endActive, UITexture startInactive,
                      UITexture inactive, UITexture endInactive, int width, int height, int textureInset, GuiAxis axis,
                      boolean positive) {
        this.active = new UITexture[] { startActive, active, endActive };
        this.inactive = new UITexture[] { startInactive, inactive, endInactive };
        this.width = width;
        this.height = height;
        this.textureInset = textureInset;
        this.axis = axis;
        this.positive = positive;
    }

    public UITexture getStart(boolean active) {
        return get(-1, active);
    }

    public UITexture getMiddle(boolean active) {
        return get(0, active);
    }

    public UITexture getEnd(boolean active) {
        return get(1, active);
    }

    /// @param location clamped to -1, 0, or 1.
    /// @return The corresponding `UITexture` based on `location`
    public UITexture get(int location, boolean active) {
        int index = Integer.signum(location);
        return active ? this.active[index] : this.inactive[index];
    }
}
