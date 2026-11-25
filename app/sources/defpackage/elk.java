package defpackage;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.RippleDrawable;
import com.alltrails.alltrails.R;
import com.google.android.material.button.MaterialButton;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class elk {
    public final MaterialButton a;
    public swv b;
    public int c;
    public int d;
    public int e;
    public int f;
    public int g;
    public int h;
    public PorterDuff.Mode i;
    public ColorStateList j;
    public ColorStateList k;
    public ColorStateList l;
    public bmk m;
    public boolean n = false;
    public boolean o = false;
    public boolean p = false;
    public boolean q;
    public RippleDrawable r;
    public int s;

    public elk(MaterialButton materialButton, swv swvVar) {
        this.a = materialButton;
        this.b = swvVar;
    }

    public final uxv a() {
        RippleDrawable rippleDrawable = this.r;
        if (rippleDrawable == null || rippleDrawable.getNumberOfLayers() <= 1) {
            return null;
        }
        int numberOfLayers = this.r.getNumberOfLayers();
        RippleDrawable rippleDrawable2 = this.r;
        return numberOfLayers > 2 ? (uxv) rippleDrawable2.getDrawable(2) : (uxv) rippleDrawable2.getDrawable(1);
    }

    public final bmk b(boolean z) {
        RippleDrawable rippleDrawable = this.r;
        if (rippleDrawable == null || rippleDrawable.getNumberOfLayers() <= 0) {
            return null;
        }
        return (bmk) ((LayerDrawable) ((InsetDrawable) this.r.getDrawable(0)).getDrawable()).getDrawable(!z ? 1 : 0);
    }

    public final void c(swv swvVar) {
        this.b = swvVar;
        if (b(false) != null) {
            b(false).setShapeAppearanceModel(swvVar);
        }
        if (b(true) != null) {
            b(true).setShapeAppearanceModel(swvVar);
        }
        if (a() != null) {
            a().setShapeAppearanceModel(swvVar);
        }
    }

    public final void d(int i, int i2) {
        WeakHashMap weakHashMap = tj20.a;
        MaterialButton materialButton = this.a;
        int paddingStart = materialButton.getPaddingStart();
        int paddingTop = materialButton.getPaddingTop();
        int paddingEnd = materialButton.getPaddingEnd();
        int paddingBottom = materialButton.getPaddingBottom();
        int i3 = this.e;
        int i4 = this.f;
        this.f = i2;
        this.e = i;
        if (!this.o) {
            e();
        }
        materialButton.setPaddingRelative(paddingStart, (paddingTop + i) - i3, paddingEnd, (paddingBottom + i2) - i4);
    }

    public final void e() {
        bmk bmkVar = new bmk(this.b);
        MaterialButton materialButton = this.a;
        bmkVar.j(materialButton.getContext());
        bmkVar.setTintList(this.j);
        PorterDuff.Mode mode = this.i;
        if (mode != null) {
            bmkVar.setTintMode(mode);
        }
        float f = this.h;
        ColorStateList colorStateList = this.k;
        bmkVar.b.j = f;
        bmkVar.invalidateSelf();
        amk amkVar = bmkVar.b;
        if (amkVar.d != colorStateList) {
            amkVar.d = colorStateList;
            bmkVar.onStateChange(bmkVar.getState());
        }
        bmk bmkVar2 = new bmk(this.b);
        bmkVar2.setTint(0);
        float f2 = this.h;
        int iY0 = this.n ? bb20.y0(materialButton, R.attr.colorSurface) : 0;
        bmkVar2.b.j = f2;
        bmkVar2.invalidateSelf();
        ColorStateList colorStateListValueOf = ColorStateList.valueOf(iY0);
        amk amkVar2 = bmkVar2.b;
        if (amkVar2.d != colorStateListValueOf) {
            amkVar2.d = colorStateListValueOf;
            bmkVar2.onStateChange(bmkVar2.getState());
        }
        bmk bmkVar3 = new bmk(this.b);
        this.m = bmkVar3;
        bmkVar3.setTint(-1);
        RippleDrawable rippleDrawable = new RippleDrawable(j740.T(this.l), new InsetDrawable((Drawable) new LayerDrawable(new Drawable[]{bmkVar2, bmkVar}), this.c, this.e, this.d, this.f), this.m);
        this.r = rippleDrawable;
        materialButton.setInternalBackground(rippleDrawable);
        bmk bmkVarB = b(false);
        if (bmkVarB != null) {
            bmkVarB.l(this.s);
        }
    }

    public final void f() {
        bmk bmkVarB = b(false);
        bmk bmkVarB2 = b(true);
        if (bmkVarB != null) {
            float f = this.h;
            ColorStateList colorStateList = this.k;
            bmkVarB.b.j = f;
            bmkVarB.invalidateSelf();
            amk amkVar = bmkVarB.b;
            if (amkVar.d != colorStateList) {
                amkVar.d = colorStateList;
                bmkVarB.onStateChange(bmkVarB.getState());
            }
            if (bmkVarB2 != null) {
                float f2 = this.h;
                int iY0 = this.n ? bb20.y0(this.a, R.attr.colorSurface) : 0;
                bmkVarB2.b.j = f2;
                bmkVarB2.invalidateSelf();
                ColorStateList colorStateListValueOf = ColorStateList.valueOf(iY0);
                amk amkVar2 = bmkVarB2.b;
                if (amkVar2.d != colorStateListValueOf) {
                    amkVar2.d = colorStateListValueOf;
                    bmkVarB2.onStateChange(bmkVarB2.getState());
                }
            }
        }
    }
}
