package androidx.cardview.widget;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import defpackage.i550;
import defpackage.kwt;
import defpackage.tb20;
import defpackage.tvr;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public class CardView extends FrameLayout {
    public static final int[] g = {R.attr.colorBackground};
    public boolean b;
    public boolean c;
    public final Rect d;
    public final Rect e;
    public final i550 f;

    public CardView(Context context, AttributeSet attributeSet, int i) {
        ColorStateList colorStateListValueOf;
        super(context, attributeSet, i);
        Rect rect = new Rect();
        this.d = rect;
        this.e = new Rect();
        i550 i550Var = new i550(this);
        this.f = i550Var;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, tvr.a, i, com.alltrails.alltrails.R.style.CardView);
        if (typedArrayObtainStyledAttributes.hasValue(2)) {
            colorStateListValueOf = typedArrayObtainStyledAttributes.getColorStateList(2);
        } else {
            TypedArray typedArrayObtainStyledAttributes2 = getContext().obtainStyledAttributes(g);
            int color = typedArrayObtainStyledAttributes2.getColor(0, 0);
            typedArrayObtainStyledAttributes2.recycle();
            float[] fArr = new float[3];
            Color.colorToHSV(color, fArr);
            colorStateListValueOf = ColorStateList.valueOf(fArr[2] > 0.5f ? getResources().getColor(com.alltrails.alltrails.R.color.cardview_light_background) : getResources().getColor(com.alltrails.alltrails.R.color.cardview_dark_background));
        }
        float dimension = typedArrayObtainStyledAttributes.getDimension(3, 0.0f);
        float dimension2 = typedArrayObtainStyledAttributes.getDimension(4, 0.0f);
        float dimension3 = typedArrayObtainStyledAttributes.getDimension(5, 0.0f);
        this.b = typedArrayObtainStyledAttributes.getBoolean(7, false);
        this.c = typedArrayObtainStyledAttributes.getBoolean(6, true);
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(8, 0);
        rect.left = typedArrayObtainStyledAttributes.getDimensionPixelSize(10, dimensionPixelSize);
        rect.top = typedArrayObtainStyledAttributes.getDimensionPixelSize(12, dimensionPixelSize);
        rect.right = typedArrayObtainStyledAttributes.getDimensionPixelSize(11, dimensionPixelSize);
        rect.bottom = typedArrayObtainStyledAttributes.getDimensionPixelSize(9, dimensionPixelSize);
        dimension3 = dimension2 > dimension3 ? dimension2 : dimension3;
        typedArrayObtainStyledAttributes.getDimensionPixelSize(0, 0);
        typedArrayObtainStyledAttributes.getDimensionPixelSize(1, 0);
        typedArrayObtainStyledAttributes.recycle();
        kwt kwtVar = new kwt(colorStateListValueOf, dimension);
        i550Var.c = kwtVar;
        setBackgroundDrawable(kwtVar);
        setClipToOutline(true);
        setElevation(dimension2);
        tb20.M(i550Var, dimension3);
    }

    public ColorStateList getCardBackgroundColor() {
        return ((kwt) this.f.c).h;
    }

    public float getCardElevation() {
        return ((CardView) this.f.d).getElevation();
    }

    public int getContentPaddingBottom() {
        return this.d.bottom;
    }

    public int getContentPaddingLeft() {
        return this.d.left;
    }

    public int getContentPaddingRight() {
        return this.d.right;
    }

    public int getContentPaddingTop() {
        return this.d.top;
    }

    public float getMaxCardElevation() {
        return ((kwt) this.f.c).e;
    }

    public boolean getPreventCornerOverlap() {
        return this.c;
    }

    public float getRadius() {
        return ((kwt) this.f.c).a;
    }

    public boolean getUseCompatPadding() {
        return this.b;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
    }

    public void setCardBackgroundColor(int i) {
        ColorStateList colorStateListValueOf = ColorStateList.valueOf(i);
        kwt kwtVar = (kwt) this.f.c;
        if (colorStateListValueOf == null) {
            kwtVar.getClass();
            colorStateListValueOf = ColorStateList.valueOf(0);
        }
        kwtVar.h = colorStateListValueOf;
        kwtVar.b.setColor(colorStateListValueOf.getColorForState(kwtVar.getState(), kwtVar.h.getDefaultColor()));
        kwtVar.invalidateSelf();
    }

    public void setCardElevation(float f) {
        ((CardView) this.f.d).setElevation(f);
    }

    public void setMaxCardElevation(float f) {
        tb20.M(this.f, f);
    }

    @Override // android.view.View
    public void setMinimumHeight(int i) {
        super.setMinimumHeight(i);
    }

    @Override // android.view.View
    public void setMinimumWidth(int i) {
        super.setMinimumWidth(i);
    }

    public void setPreventCornerOverlap(boolean z) {
        if (z != this.c) {
            this.c = z;
            i550 i550Var = this.f;
            tb20.M(i550Var, ((kwt) i550Var.c).e);
        }
    }

    public void setRadius(float f) {
        kwt kwtVar = (kwt) this.f.c;
        if (f == kwtVar.a) {
            return;
        }
        kwtVar.a = f;
        kwtVar.b(null);
        kwtVar.invalidateSelf();
    }

    public void setUseCompatPadding(boolean z) {
        if (this.b != z) {
            this.b = z;
            i550 i550Var = this.f;
            tb20.M(i550Var, ((kwt) i550Var.c).e);
        }
    }

    public void setCardBackgroundColor(ColorStateList colorStateList) {
        kwt kwtVar = (kwt) this.f.c;
        if (colorStateList == null) {
            kwtVar.getClass();
            colorStateList = ColorStateList.valueOf(0);
        }
        kwtVar.h = colorStateList;
        kwtVar.b.setColor(colorStateList.getColorForState(kwtVar.getState(), kwtVar.h.getDefaultColor()));
        kwtVar.invalidateSelf();
    }

    public CardView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, com.alltrails.alltrails.R.attr.cardViewStyle);
    }

    @Override // android.view.View
    public final void setPadding(int i, int i2, int i3, int i4) {
    }

    @Override // android.view.View
    public final void setPaddingRelative(int i, int i2, int i3, int i4) {
    }

    public CardView(Context context) {
        this(context, null);
    }
}
