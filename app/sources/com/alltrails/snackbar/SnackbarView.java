package com.alltrails.snackbar;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import androidx.appcompat.widget.AppCompatTextView;
import com.alltrails.alltrails.R;
import defpackage.apw;
import defpackage.gbt;
import defpackage.lju;
import defpackage.mvr;
import defpackage.myh;
import defpackage.p05;
import defpackage.v2y;
import defpackage.w52;
import defpackage.yow;
import defpackage.zow;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class SnackbarView extends AppCompatTextView {
    public static final /* synthetic */ int g = 0;
    public Drawable b;
    public Drawable c;
    public apw d;
    public final boolean e;
    public final v2y f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SnackbarView(Context context, AttributeSet attributeSet) {
        apw apwVar;
        super(context, attributeSet, R.attr.customSnackbarStyle);
        context.getClass();
        apw apwVar2 = apw.Warning;
        this.d = apwVar2;
        this.e = true;
        this.f = myh.b(new lju(this, (byte) 27));
        if (attributeSet == null) {
            setCompoundDrawablePadding(getDefaultDrawablePadding());
            return;
        }
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, mvr.a);
        typedArrayObtainStyledAttributes.getClass();
        int i = 0;
        typedArrayObtainStyledAttributes.getBoolean(0, false);
        int i2 = typedArrayObtainStyledAttributes.getInt(3, apwVar2.getLevel());
        apw[] apwVarArrValues = apw.values();
        int length = apwVarArrValues.length;
        while (true) {
            if (i >= length) {
                apwVar = null;
                break;
            }
            apwVar = apwVarArrValues[i];
            if (apwVar.getLevel() == i2) {
                break;
            } else {
                i++;
            }
        }
        setSeverity(apwVar == null ? apw.Warning : apwVar);
        this.e = typedArrayObtainStyledAttributes.getBoolean(2, true);
        setCompoundDrawablePadding(typedArrayObtainStyledAttributes.getDimensionPixelOffset(1, getDefaultDrawablePadding()));
        typedArrayObtainStyledAttributes.recycle();
    }

    private final int getDefaultDrawablePadding() {
        return ((Number) this.f.getValue()).intValue();
    }

    public final void g() {
        if (this.e) {
            Resources resources = getResources();
            Resources.Theme theme = getContext().getTheme();
            ThreadLocal threadLocal = gbt.a;
            setBackground(resources.getDrawable(R.drawable.rounded_rectangle_transparent, theme));
            Drawable background = getBackground();
            p05 bannerColor = this.d.getBannerColor();
            Context context = getContext();
            context.getClass();
            background.setTint(bannerColor.a(context));
        } else {
            p05 bannerColor2 = this.d.getBannerColor();
            Context context2 = getContext();
            context2.getClass();
            setBackgroundColor(bannerColor2.a(context2));
        }
        p05 textColor = this.d.getTextColor();
        Context context3 = getContext();
        context3.getClass();
        setTextColor(textColor.a(context3));
        setDrawableStart(this.c);
        setDrawableEnd(this.b);
    }

    public final yow getDrawableClickListener() {
        return null;
    }

    public final apw getSeverity() {
        return this.d;
    }

    public final void i(Drawable drawable) {
        p05 textColor = this.d.getTextColor();
        Context context = getContext();
        context.getClass();
        drawable.setTint(textColor.a(context));
    }

    @Override // android.widget.TextView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        g();
    }

    @Override // android.widget.TextView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        motionEvent.getClass();
        if (motionEvent.getAction() == 0) {
            Drawable[] compoundDrawables = getCompoundDrawables();
            compoundDrawables.getClass();
            Drawable drawable = (Drawable) w52.C(zow.END.getIndex(), compoundDrawables);
            Drawable[] compoundDrawables2 = getCompoundDrawables();
            compoundDrawables2.getClass();
            Drawable drawable2 = (Drawable) w52.C(zow.START.getIndex(), compoundDrawables2);
            int[] iArr = new int[2];
            getLocationOnScreen(iArr);
            int i = iArr[0];
            if (drawable != null && motionEvent.getRawX() >= getRight() - drawable.getBounds().width()) {
                return true;
            }
            if (drawable2 != null && motionEvent.getX() <= drawable2.getBounds().width() + i) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x000b  */
    public final void setDrawableEnd(Integer num) {
        Drawable drawable;
        setTextAlignment(num == null ? 4 : 2);
        if (num == null) {
            drawable = null;
        } else {
            drawable = getContext().getDrawable(num.intValue());
            if (drawable != null) {
                i(drawable);
            } else {
                drawable = null;
            }
        }
        this.b = drawable;
        setCompoundDrawablesWithIntrinsicBounds(this.c, (Drawable) null, drawable, (Drawable) null);
    }

    /* JADX WARN: Code duplicated, block: B:4:0x0003  */
    public final void setDrawableStart(Integer num) {
        Drawable drawable;
        if (num == null) {
            drawable = null;
        } else {
            drawable = getContext().getDrawable(num.intValue());
            if (drawable != null) {
                i(drawable);
            } else {
                drawable = null;
            }
        }
        this.c = drawable;
        setCompoundDrawablesWithIntrinsicBounds(drawable, (Drawable) null, this.b, (Drawable) null);
    }

    public final void setSeverity(apw apwVar) {
        apwVar.getClass();
        this.d = apwVar;
        g();
    }

    public final void setDrawableStart(Drawable drawable) {
        if (drawable != null) {
            i(drawable);
        } else {
            drawable = null;
        }
        this.c = drawable;
        setCompoundDrawablesWithIntrinsicBounds(drawable, (Drawable) null, this.b, (Drawable) null);
    }

    public final void setDrawableClickListener(yow yowVar) {
    }

    public final void setDrawableEnd(Drawable drawable) {
        setTextAlignment(drawable == null ? 4 : 2);
        if (drawable != null) {
            i(drawable);
        } else {
            drawable = null;
        }
        this.b = drawable;
        setCompoundDrawablesWithIntrinsicBounds(this.c, (Drawable) null, drawable, (Drawable) null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SnackbarView(Context context) {
        super(context);
        context.getClass();
        this.d = apw.Warning;
        this.e = true;
        this.f = myh.b(new lju(this, (byte) 27));
    }
}
