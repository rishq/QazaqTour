package defpackage;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatCheckBox;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class llk extends AppCompatCheckBox {
    public static final int[][] i = {new int[]{R.attr.state_enabled, R.attr.state_checked}, new int[]{R.attr.state_enabled, -16842912}, new int[]{-16842910, R.attr.state_checked}, new int[]{-16842910, -16842912}};
    public ColorStateList f;
    public boolean g;
    public boolean h;

    public llk(Context context, AttributeSet attributeSet) {
        super(j740.f0(context, attributeSet, com.qazaqtour.qazaqtour.R.attr.checkboxStyle, com.qazaqtour.qazaqtour.R.style.Widget_MaterialComponents_CompoundButton_CheckBox), attributeSet, com.qazaqtour.qazaqtour.R.attr.checkboxStyle);
        Context context2 = getContext();
        TypedArray typedArrayO = isg.O(context2, attributeSet, uvr.x, com.qazaqtour.qazaqtour.R.attr.checkboxStyle, com.qazaqtour.qazaqtour.R.style.Widget_MaterialComponents_CompoundButton_CheckBox, new int[0]);
        if (typedArrayO.hasValue(0)) {
            setButtonTintList(j740.A(context2, typedArrayO, 0));
        }
        this.g = typedArrayO.getBoolean(2, false);
        this.h = typedArrayO.getBoolean(1, true);
        typedArrayO.recycle();
    }

    private ColorStateList getMaterialThemeColorsTintList() {
        ColorStateList colorStateList = this.f;
        if (colorStateList != null) {
            return colorStateList;
        }
        int iY0 = bb20.y0(this, com.qazaqtour.qazaqtour.R.attr.colorControlActivated);
        int iY1 = bb20.y0(this, com.qazaqtour.qazaqtour.R.attr.colorSurface);
        int iY2 = bb20.y0(this, com.qazaqtour.qazaqtour.R.attr.colorOnSurface);
        ColorStateList colorStateList2 = new ColorStateList(i, new int[]{a930.L(iY1, 1.0f, iY0), a930.L(iY1, 0.54f, iY2), a930.L(iY1, 0.38f, iY2), a930.L(iY1, 0.38f, iY2)});
        this.f = colorStateList2;
        return colorStateList2;
    }

    @Override // android.widget.TextView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.g && getButtonTintList() == null) {
            setUseMaterialThemeColors(true);
        }
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        Drawable buttonDrawable;
        if (!this.h || !TextUtils.isEmpty(getText()) || (buttonDrawable = getButtonDrawable()) == null) {
            super.onDraw(canvas);
            return;
        }
        int width = ((getWidth() - buttonDrawable.getIntrinsicWidth()) / 2) * (ga20.f(this) ? -1 : 1);
        int iSave = canvas.save();
        canvas.translate(width, 0.0f);
        super.onDraw(canvas);
        canvas.restoreToCount(iSave);
        if (getBackground() != null) {
            Rect bounds = buttonDrawable.getBounds();
            getBackground().setHotspotBounds(bounds.left + width, bounds.top, bounds.right + width, bounds.bottom);
        }
    }

    public void setCenterIfNoTextEnabled(boolean z) {
        this.h = z;
    }

    public void setUseMaterialThemeColors(boolean z) {
        this.g = z;
        if (z) {
            setButtonTintList(getMaterialThemeColorsTintList());
        } else {
            setButtonTintList(null);
        }
    }
}
