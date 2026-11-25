package defpackage;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.method.PasswordTransformationMethod;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.widget.TextView;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class lm1 {
    public final TextView a;
    public b51 b;
    public b51 c;
    public b51 d;
    public b51 e;
    public b51 f;
    public b51 g;
    public b51 h;
    public final rm1 i;
    public int j = 0;
    public int k = -1;
    public Typeface l;
    public boolean m;

    public lm1(TextView textView) {
        this.a = textView;
        this.i = new rm1(textView);
    }

    public static b51 c(Context context, ll1 ll1Var, int i) {
        ColorStateList colorStateListG;
        synchronized (ll1Var) {
            colorStateListG = ll1Var.a.g(i, context);
        }
        if (colorStateListG == null) {
            return null;
        }
        b51 b51Var = new b51();
        b51Var.b = true;
        b51Var.c = colorStateListG;
        return b51Var;
    }

    public final void a(Drawable drawable, b51 b51Var) {
        if (drawable == null || b51Var == null) {
            return;
        }
        int[] drawableState = this.a.getDrawableState();
        PorterDuff.Mode mode = ll1.b;
        yat.i(drawable, b51Var, drawableState);
    }

    public final void b() {
        b51 b51Var = this.b;
        TextView textView = this.a;
        if (b51Var != null || this.c != null || this.d != null || this.e != null) {
            Drawable[] compoundDrawables = textView.getCompoundDrawables();
            a(compoundDrawables[0], this.b);
            a(compoundDrawables[1], this.c);
            a(compoundDrawables[2], this.d);
            a(compoundDrawables[3], this.e);
        }
        if (this.f == null && this.g == null) {
            return;
        }
        Drawable[] compoundDrawablesRelative = textView.getCompoundDrawablesRelative();
        a(compoundDrawablesRelative[0], this.f);
        a(compoundDrawablesRelative[2], this.g);
    }

    public final ColorStateList d() {
        b51 b51Var = this.h;
        if (b51Var != null) {
            return (ColorStateList) b51Var.c;
        }
        return null;
    }

    public final PorterDuff.Mode e() {
        b51 b51Var = this.h;
        if (b51Var != null) {
            return (PorterDuff.Mode) b51Var.d;
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:252:0x042b  */
    /* JADX WARN: Code duplicated, block: B:254:0x0433  */
    /* JADX WARN: Code duplicated, block: B:256:0x0444  */
    /* JADX WARN: Code duplicated, block: B:257:0x0447  */
    /* JADX WARN: Code duplicated, block: B:260:0x044f  */
    /* JADX WARN: Code duplicated, block: B:263:0x0463 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:264:0x0465  */
    /* JADX WARN: Code duplicated, block: B:266:0x046a  */
    /* JADX WARN: Code duplicated, block: B:268:0x0470  */
    /* JADX WARN: Code duplicated, block: B:270:0x0474  */
    /* JADX WARN: Code duplicated, block: B:274:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    public final void f(AttributeSet attributeSet, int i) {
        boolean z;
        boolean z2;
        String string;
        String string2;
        int i2;
        float dimensionPixelSize;
        int iK;
        Paint.FontMetricsInt fontMetricsInt;
        int i3;
        ColorStateList colorStateList;
        int resourceId;
        int i4;
        int resourceId2;
        TextView textView = this.a;
        Context context = textView.getContext();
        ll1 ll1VarA = ll1.a();
        int[] iArr = kwr.h;
        c9j c9jVarQ = c9j.q(context, attributeSet, iArr, i);
        tj20.n(textView, textView.getContext(), iArr, attributeSet, (TypedArray) c9jVarQ.d, i, 0);
        TypedArray typedArray = (TypedArray) c9jVarQ.d;
        int resourceId3 = typedArray.getResourceId(0, -1);
        if (typedArray.hasValue(3)) {
            this.b = c(context, ll1VarA, typedArray.getResourceId(3, 0));
        }
        if (typedArray.hasValue(1)) {
            this.c = c(context, ll1VarA, typedArray.getResourceId(1, 0));
        }
        if (typedArray.hasValue(4)) {
            this.d = c(context, ll1VarA, typedArray.getResourceId(4, 0));
        }
        if (typedArray.hasValue(2)) {
            this.e = c(context, ll1VarA, typedArray.getResourceId(2, 0));
        }
        if (typedArray.hasValue(5)) {
            this.f = c(context, ll1VarA, typedArray.getResourceId(5, 0));
        }
        if (typedArray.hasValue(6)) {
            this.g = c(context, ll1VarA, typedArray.getResourceId(6, 0));
        }
        c9jVarQ.u();
        boolean z3 = textView.getTransformationMethod() instanceof PasswordTransformationMethod;
        byte b = 17;
        int[] iArr2 = kwr.x;
        if (resourceId3 != -1) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(resourceId3, iArr2);
            c9j c9jVar = new c9j(context, typedArrayObtainStyledAttributes, b);
            if (z3 || !typedArrayObtainStyledAttributes.hasValue(14)) {
                z = false;
                z2 = false;
            } else {
                z2 = typedArrayObtainStyledAttributes.getBoolean(14, false);
                z = true;
            }
            j(context, c9jVar);
            string2 = typedArrayObtainStyledAttributes.hasValue(15) ? typedArrayObtainStyledAttributes.getString(15) : null;
            string = typedArrayObtainStyledAttributes.hasValue(13) ? typedArrayObtainStyledAttributes.getString(13) : null;
            c9jVar.u();
        } else {
            z = false;
            z2 = false;
            string = null;
            string2 = null;
        }
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, iArr2, i, 0);
        c9j c9jVar2 = new c9j(context, typedArrayObtainStyledAttributes2, b);
        if (!z3 && typedArrayObtainStyledAttributes2.hasValue(14)) {
            z2 = typedArrayObtainStyledAttributes2.getBoolean(14, false);
            z = true;
        }
        boolean z4 = z2;
        if (typedArrayObtainStyledAttributes2.hasValue(15)) {
            string2 = typedArrayObtainStyledAttributes2.getString(15);
        }
        if (typedArrayObtainStyledAttributes2.hasValue(13)) {
            string = typedArrayObtainStyledAttributes2.getString(13);
        }
        if (typedArrayObtainStyledAttributes2.hasValue(0) && typedArrayObtainStyledAttributes2.getDimensionPixelSize(0, -1) == 0) {
            textView.setTextSize(0, 0.0f);
        }
        j(context, c9jVar2);
        c9jVar2.u();
        if (!z3 && z) {
            textView.setAllCaps(z4);
        }
        Typeface typeface = this.l;
        if (typeface != null) {
            if (this.k == -1) {
                textView.setTypeface(typeface, this.j);
            } else {
                textView.setTypeface(typeface);
            }
        }
        if (string != null) {
            jm1.d(textView, string);
        }
        if (string2 != null) {
            im1.b(textView, im1.a(string2));
        }
        rm1 rm1Var = this.i;
        Context context2 = rm1Var.h;
        int[] iArr3 = kwr.i;
        TypedArray typedArrayObtainStyledAttributes3 = context2.obtainStyledAttributes(attributeSet, iArr3, i, 0);
        TextView textView2 = rm1Var.g;
        tj20.n(textView2, textView2.getContext(), iArr3, attributeSet, typedArrayObtainStyledAttributes3, i, 0);
        if (typedArrayObtainStyledAttributes3.hasValue(5)) {
            rm1Var.a = typedArrayObtainStyledAttributes3.getInt(5, 0);
        }
        float dimension = typedArrayObtainStyledAttributes3.hasValue(4) ? typedArrayObtainStyledAttributes3.getDimension(4, -1.0f) : -1.0f;
        float dimension2 = typedArrayObtainStyledAttributes3.hasValue(2) ? typedArrayObtainStyledAttributes3.getDimension(2, -1.0f) : -1.0f;
        float dimension3 = typedArrayObtainStyledAttributes3.hasValue(1) ? typedArrayObtainStyledAttributes3.getDimension(1, -1.0f) : -1.0f;
        if (!typedArrayObtainStyledAttributes3.hasValue(3) || (resourceId2 = typedArrayObtainStyledAttributes3.getResourceId(3, 0)) <= 0) {
            i2 = 0;
        } else {
            TypedArray typedArrayObtainTypedArray = typedArrayObtainStyledAttributes3.getResources().obtainTypedArray(resourceId2);
            int length = typedArrayObtainTypedArray.length();
            i2 = 0;
            int[] iArr4 = new int[length];
            if (length > 0) {
                for (int i5 = 0; i5 < length; i5++) {
                    iArr4[i5] = typedArrayObtainTypedArray.getDimensionPixelSize(i5, -1);
                }
                int[] iArrA = rm1.a(iArr4);
                rm1Var.e = iArrA;
                int length2 = iArrA.length;
                boolean z5 = length2 > 0;
                rm1Var.f = z5;
                if (z5) {
                    rm1Var.a = 1;
                    rm1Var.c = iArrA[0];
                    rm1Var.d = iArrA[length2 - 1];
                    rm1Var.b = -1.0f;
                }
            }
            typedArrayObtainTypedArray.recycle();
        }
        typedArrayObtainStyledAttributes3.recycle();
        if (!rm1Var.b()) {
            rm1Var.a = i2;
        } else if (rm1Var.a == 1) {
            if (!rm1Var.f) {
                DisplayMetrics displayMetrics = context2.getResources().getDisplayMetrics();
                if (dimension2 == -1.0f) {
                    i4 = 2;
                    dimension2 = TypedValue.applyDimension(2, 12.0f, displayMetrics);
                } else {
                    i4 = 2;
                }
                if (dimension3 == -1.0f) {
                    dimension3 = TypedValue.applyDimension(i4, 112.0f, displayMetrics);
                }
                float f = dimension3;
                if (dimension == -1.0f) {
                    dimension = 1.0f;
                }
                if (dimension2 <= 0.0f) {
                    k530.l(u.i("Minimum auto-size text size (", dimension2, "px) is less or equal to (0px)"));
                    return;
                }
                if (f <= dimension2) {
                    bwm.n("Maximum auto-size text size (", f, "px) is less or equal to minimum auto-size text size (", dimension2, "px)");
                    return;
                }
                if (dimension <= 0.0f) {
                    k530.l(u.i("The auto-size step granularity (", dimension, "px) is less or equal to (0px)"));
                    return;
                }
                rm1Var.a = 1;
                rm1Var.c = dimension2;
                rm1Var.d = f;
                rm1Var.b = dimension;
                rm1Var.f = i2;
            }
            if (rm1Var.b() && rm1Var.a == 1 && (!rm1Var.f || rm1Var.e.length == 0)) {
                int iFloor = ((int) Math.floor((rm1Var.d - rm1Var.c) / rm1Var.b)) + 1;
                int[] iArr5 = new int[iFloor];
                for (int i6 = 0; i6 < iFloor; i6++) {
                    iArr5[i6] = Math.round((i6 * rm1Var.b) + rm1Var.c);
                }
                rm1Var.e = rm1.a(iArr5);
            }
        }
        if (rm1Var.a != 0) {
            int[] iArr6 = rm1Var.e;
            if (iArr6.length > 0) {
                if (jm1.a(textView) != -1.0f) {
                    jm1.b(textView, Math.round(rm1Var.c), Math.round(rm1Var.d), Math.round(rm1Var.b), 0);
                } else {
                    jm1.c(textView, iArr6, 0);
                }
            }
        }
        TypedArray typedArrayObtainStyledAttributes4 = context.obtainStyledAttributes(attributeSet, iArr3);
        int resourceId4 = typedArrayObtainStyledAttributes4.getResourceId(8, -1);
        Drawable drawableB = resourceId4 != -1 ? ll1VarA.b(context, resourceId4) : null;
        int resourceId5 = typedArrayObtainStyledAttributes4.getResourceId(13, -1);
        Drawable drawableB2 = resourceId5 != -1 ? ll1VarA.b(context, resourceId5) : null;
        int resourceId6 = typedArrayObtainStyledAttributes4.getResourceId(9, -1);
        Drawable drawableB3 = resourceId6 != -1 ? ll1VarA.b(context, resourceId6) : null;
        int resourceId7 = typedArrayObtainStyledAttributes4.getResourceId(6, -1);
        Drawable drawableB4 = resourceId7 != -1 ? ll1VarA.b(context, resourceId7) : null;
        int resourceId8 = typedArrayObtainStyledAttributes4.getResourceId(10, -1);
        Drawable drawableB5 = resourceId8 != -1 ? ll1VarA.b(context, resourceId8) : null;
        int resourceId9 = typedArrayObtainStyledAttributes4.getResourceId(7, -1);
        Drawable drawableB6 = resourceId9 != -1 ? ll1VarA.b(context, resourceId9) : null;
        if (drawableB5 != null || drawableB6 != null) {
            Drawable[] compoundDrawablesRelative = textView.getCompoundDrawablesRelative();
            if (drawableB5 == null) {
                drawableB5 = compoundDrawablesRelative[0];
            }
            if (drawableB2 == null) {
                drawableB2 = compoundDrawablesRelative[1];
            }
            if (drawableB6 == null) {
                drawableB6 = compoundDrawablesRelative[2];
            }
            if (drawableB4 == null) {
                drawableB4 = compoundDrawablesRelative[3];
            }
            textView.setCompoundDrawablesRelativeWithIntrinsicBounds(drawableB5, drawableB2, drawableB6, drawableB4);
        } else if (drawableB != null || drawableB2 != null || drawableB3 != null || drawableB4 != null) {
            Drawable[] compoundDrawablesRelative2 = textView.getCompoundDrawablesRelative();
            Drawable drawable = compoundDrawablesRelative2[0];
            if (drawable == null && compoundDrawablesRelative2[2] == null) {
                Drawable[] compoundDrawables = textView.getCompoundDrawables();
                if (drawableB == null) {
                    drawableB = compoundDrawables[0];
                }
                if (drawableB2 == null) {
                    drawableB2 = compoundDrawables[1];
                }
                if (drawableB3 == null) {
                    drawableB3 = compoundDrawables[2];
                }
                if (drawableB4 == null) {
                    drawableB4 = compoundDrawables[3];
                }
                textView.setCompoundDrawablesWithIntrinsicBounds(drawableB, drawableB2, drawableB3, drawableB4);
            } else {
                if (drawableB2 == null) {
                    drawableB2 = compoundDrawablesRelative2[1];
                }
                if (drawableB4 == null) {
                    drawableB4 = compoundDrawablesRelative2[3];
                }
                textView.setCompoundDrawablesRelativeWithIntrinsicBounds(drawable, drawableB2, compoundDrawablesRelative2[2], drawableB4);
            }
        }
        if (typedArrayObtainStyledAttributes4.hasValue(11)) {
            if (!typedArrayObtainStyledAttributes4.hasValue(11) || (resourceId = typedArrayObtainStyledAttributes4.getResourceId(11, 0)) == 0 || (colorStateList = szr.v(resourceId, context)) == null) {
                colorStateList = typedArrayObtainStyledAttributes4.getColorStateList(11);
            }
            textView.setCompoundDrawableTintList(colorStateList);
        }
        if (typedArrayObtainStyledAttributes4.hasValue(12)) {
            textView.setCompoundDrawableTintMode(ps9.c(typedArrayObtainStyledAttributes4.getInt(12, -1), null));
        }
        int dimensionPixelSize2 = typedArrayObtainStyledAttributes4.getDimensionPixelSize(15, -1);
        int dimensionPixelSize3 = typedArrayObtainStyledAttributes4.getDimensionPixelSize(18, -1);
        if (typedArrayObtainStyledAttributes4.hasValue(19)) {
            TypedValue typedValuePeekValue = typedArrayObtainStyledAttributes4.peekValue(19);
            if (typedValuePeekValue == null || typedValuePeekValue.type != 5) {
                dimensionPixelSize = typedArrayObtainStyledAttributes4.getDimensionPixelSize(19, -1);
            } else {
                iK = d8j.K(typedValuePeekValue.data);
                dimensionPixelSize = TypedValue.complexToFloat(typedValuePeekValue.data);
            }
            typedArrayObtainStyledAttributes4.recycle();
            if (dimensionPixelSize2 != -1) {
                oo3.A(dimensionPixelSize2);
                baj.c0(textView, dimensionPixelSize2);
            }
            if (dimensionPixelSize3 != -1) {
                oo3.A(dimensionPixelSize3);
                fontMetricsInt = textView.getPaint().getFontMetricsInt();
                if (textView.getIncludeFontPadding()) {
                    i3 = fontMetricsInt.bottom;
                } else {
                    i3 = fontMetricsInt.descent;
                }
                if (dimensionPixelSize3 > Math.abs(i3)) {
                    textView.setPadding(textView.getPaddingLeft(), textView.getPaddingTop(), textView.getPaddingRight(), dimensionPixelSize3 - i3);
                }
            }
            if (dimensionPixelSize != -1.0f) {
                if (iK == -1) {
                    lpy.d(textView, (int) dimensionPixelSize);
                } else if (Build.VERSION.SDK_INT >= 34) {
                    n7.v(textView, iK, dimensionPixelSize);
                } else {
                    lpy.d(textView, Math.round(TypedValue.applyDimension(iK, dimensionPixelSize, textView.getResources().getDisplayMetrics())));
                }
            }
        }
        dimensionPixelSize = -1.0f;
        iK = -1;
        typedArrayObtainStyledAttributes4.recycle();
        if (dimensionPixelSize2 != -1) {
            oo3.A(dimensionPixelSize2);
            baj.c0(textView, dimensionPixelSize2);
        }
        if (dimensionPixelSize3 != -1) {
            oo3.A(dimensionPixelSize3);
            fontMetricsInt = textView.getPaint().getFontMetricsInt();
            if (textView.getIncludeFontPadding()) {
                i3 = fontMetricsInt.bottom;
            } else {
                i3 = fontMetricsInt.descent;
            }
            if (dimensionPixelSize3 > Math.abs(i3)) {
                textView.setPadding(textView.getPaddingLeft(), textView.getPaddingTop(), textView.getPaddingRight(), dimensionPixelSize3 - i3);
            }
        }
        if (dimensionPixelSize != -1.0f) {
            if (iK == -1) {
                lpy.d(textView, (int) dimensionPixelSize);
            } else if (Build.VERSION.SDK_INT >= 34) {
                n7.v(textView, iK, dimensionPixelSize);
            } else {
                lpy.d(textView, Math.round(TypedValue.applyDimension(iK, dimensionPixelSize, textView.getResources().getDisplayMetrics())));
            }
        }
    }

    public final void g(int i, Context context) {
        String string;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(i, kwr.x);
        c9j c9jVar = new c9j((Object) context, (Object) typedArrayObtainStyledAttributes, (byte) 17);
        boolean zHasValue = typedArrayObtainStyledAttributes.hasValue(14);
        TextView textView = this.a;
        if (zHasValue) {
            textView.setAllCaps(typedArrayObtainStyledAttributes.getBoolean(14, false));
        }
        if (typedArrayObtainStyledAttributes.hasValue(0) && typedArrayObtainStyledAttributes.getDimensionPixelSize(0, -1) == 0) {
            textView.setTextSize(0, 0.0f);
        }
        j(context, c9jVar);
        if (typedArrayObtainStyledAttributes.hasValue(13) && (string = typedArrayObtainStyledAttributes.getString(13)) != null) {
            jm1.d(textView, string);
        }
        c9jVar.u();
        Typeface typeface = this.l;
        if (typeface != null) {
            textView.setTypeface(typeface, this.j);
        }
    }

    public final void h(ColorStateList colorStateList) {
        b51 b51Var = this.h;
        if (b51Var == null) {
            b51Var = new b51();
            this.h = b51Var;
        }
        b51 b51Var2 = b51Var;
        b51Var.c = colorStateList;
        b51Var.b = colorStateList != null;
        this.b = b51Var2;
        this.c = b51Var2;
        this.d = b51Var2;
        this.e = b51Var2;
        this.f = b51Var2;
        this.g = b51Var2;
    }

    public final void i(PorterDuff.Mode mode) {
        b51 b51Var = this.h;
        if (b51Var == null) {
            b51Var = new b51();
            this.h = b51Var;
        }
        b51 b51Var2 = b51Var;
        b51Var.d = mode;
        b51Var.a = mode != null;
        this.b = b51Var2;
        this.c = b51Var2;
        this.d = b51Var2;
        this.e = b51Var2;
        this.f = b51Var2;
        this.g = b51Var2;
    }

    public final void j(Context context, c9j c9jVar) {
        String string;
        int i = this.j;
        TypedArray typedArray = (TypedArray) c9jVar.d;
        this.j = typedArray.getInt(2, i);
        int i2 = typedArray.getInt(11, -1);
        this.k = i2;
        if (i2 != -1) {
            this.j &= 2;
        }
        if (!typedArray.hasValue(10) && !typedArray.hasValue(12)) {
            if (typedArray.hasValue(1)) {
                this.m = false;
                int i3 = typedArray.getInt(1, 1);
                if (i3 == 1) {
                    this.l = Typeface.SANS_SERIF;
                    return;
                } else if (i3 == 2) {
                    this.l = Typeface.SERIF;
                    return;
                } else {
                    if (i3 != 3) {
                        return;
                    }
                    this.l = Typeface.MONOSPACE;
                    return;
                }
            }
            return;
        }
        this.l = null;
        int i4 = typedArray.hasValue(12) ? 12 : 10;
        int i5 = this.k;
        int i6 = this.j;
        if (!context.isRestricted()) {
            try {
                Typeface typefaceP = c9jVar.p(i4, this.j, new gm1(this, i5, i6, new WeakReference(this.a)));
                if (typefaceP != null) {
                    if (this.k != -1) {
                        this.l = km1.a(Typeface.create(typefaceP, 0), this.k, (this.j & 2) != 0);
                    } else {
                        this.l = typefaceP;
                    }
                }
                this.m = this.l == null;
            } catch (Resources.NotFoundException | UnsupportedOperationException unused) {
            }
        }
        if (this.l != null || (string = typedArray.getString(i4)) == null) {
            return;
        }
        if (this.k != -1) {
            this.l = km1.a(Typeface.create(string, 0), this.k, (this.j & 2) != 0);
        } else {
            this.l = Typeface.create(string, this.j);
        }
    }
}
