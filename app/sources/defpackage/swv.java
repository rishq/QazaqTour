package defpackage;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class swv {
    public static final xws m = new xws(0.5f);
    public ut3 a = new qwt();
    public ut3 b = new qwt();
    public ut3 c = new qwt();
    public ut3 d = new qwt();
    public tn6 e = new v0(0.0f);
    public tn6 f = new v0(0.0f);
    public tn6 g = new v0(0.0f);
    public tn6 h = new v0(0.0f);
    public jy9 i;
    public jy9 j;
    public jy9 k;
    public jy9 l;

    public swv() {
        byte b = 0;
        this.i = new jy9(b);
        this.j = new jy9(b);
        this.k = new jy9(b);
        this.l = new jy9(b);
    }

    public static q6s a(Context context, int i, int i2) {
        return b(context, i, i2, new v0(0.0f));
    }

    public static q6s b(Context context, int i, int i2, tn6 tn6Var) {
        if (i2 != 0) {
            ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(context, i);
            i = i2;
            context = contextThemeWrapper;
        }
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(i, uvr.K);
        try {
            int i3 = typedArrayObtainStyledAttributes.getInt(0, 0);
            int i4 = typedArrayObtainStyledAttributes.getInt(3, i3);
            int i5 = typedArrayObtainStyledAttributes.getInt(4, i3);
            int i6 = typedArrayObtainStyledAttributes.getInt(2, i3);
            int i7 = typedArrayObtainStyledAttributes.getInt(1, i3);
            tn6 tn6VarE = e(typedArrayObtainStyledAttributes, 5, tn6Var);
            tn6 tn6VarE2 = e(typedArrayObtainStyledAttributes, 8, tn6VarE);
            tn6 tn6VarE3 = e(typedArrayObtainStyledAttributes, 9, tn6VarE);
            tn6 tn6VarE4 = e(typedArrayObtainStyledAttributes, 7, tn6VarE);
            tn6 tn6VarE5 = e(typedArrayObtainStyledAttributes, 6, tn6VarE);
            q6s q6sVar = new q6s();
            q6sVar.a = uq50.y(i4);
            q6sVar.e = tn6VarE2;
            q6sVar.b = uq50.y(i5);
            q6sVar.f = tn6VarE3;
            q6sVar.c = uq50.y(i6);
            q6sVar.g = tn6VarE4;
            q6sVar.d = uq50.y(i7);
            q6sVar.h = tn6VarE5;
            return q6sVar;
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public static q6s c(Context context, AttributeSet attributeSet, int i, int i2) {
        return d(context, attributeSet, i, i2, new v0(0.0f));
    }

    public static q6s d(Context context, AttributeSet attributeSet, int i, int i2, tn6 tn6Var) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, uvr.z, i, i2);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(0, 0);
        int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(1, 0);
        typedArrayObtainStyledAttributes.recycle();
        return b(context, resourceId, resourceId2, tn6Var);
    }

    public static tn6 e(TypedArray typedArray, int i, tn6 tn6Var) {
        TypedValue typedValuePeekValue = typedArray.peekValue(i);
        if (typedValuePeekValue != null) {
            int i2 = typedValuePeekValue.type;
            if (i2 == 5) {
                return new v0(TypedValue.complexToDimensionPixelSize(typedValuePeekValue.data, typedArray.getResources().getDisplayMetrics()));
            }
            if (i2 == 6) {
                return new xws(typedValuePeekValue.getFraction(1.0f, 1.0f));
            }
        }
        return tn6Var;
    }

    public final boolean f(RectF rectF) {
        boolean z = this.l.getClass().equals(jy9.class) && this.j.getClass().equals(jy9.class) && this.i.getClass().equals(jy9.class) && this.k.getClass().equals(jy9.class);
        float fA = this.e.a(rectF);
        return z && ((this.f.a(rectF) > fA ? 1 : (this.f.a(rectF) == fA ? 0 : -1)) == 0 && (this.h.a(rectF) > fA ? 1 : (this.h.a(rectF) == fA ? 0 : -1)) == 0 && (this.g.a(rectF) > fA ? 1 : (this.g.a(rectF) == fA ? 0 : -1)) == 0) && ((this.b instanceof qwt) && (this.a instanceof qwt) && (this.c instanceof qwt) && (this.d instanceof qwt));
    }

    public final q6s g() {
        q6s q6sVar = new q6s();
        q6sVar.a = this.a;
        q6sVar.b = this.b;
        q6sVar.c = this.c;
        q6sVar.d = this.d;
        q6sVar.e = this.e;
        q6sVar.f = this.f;
        q6sVar.g = this.g;
        q6sVar.h = this.h;
        q6sVar.i = this.i;
        q6sVar.j = this.j;
        q6sVar.k = this.k;
        q6sVar.l = this.l;
        return q6sVar;
    }
}
