package defpackage;

import android.animation.ValueAnimator;
import android.os.Build;
import android.view.View;
import android.view.WindowInsets;
import android.view.animation.Interpolator;
import com.alltrails.alltrails.R;
import java.util.Objects;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class i430 implements View.OnApplyWindowInsetsListener {
    public final bi4 a;
    public i530 b;

    public i430(View view, bi4 bi4Var) {
        i530 i530VarB;
        this.a = bi4Var;
        WeakHashMap weakHashMap = tj20.a;
        i530 i530VarA = mj20.a(view);
        if (i530VarA != null) {
            int i = Build.VERSION.SDK_INT;
            i530VarB = (i >= 36 ? new v430(i530VarA) : i >= 35 ? new u430(i530VarA) : i >= 34 ? new t430(i530VarA) : i >= 31 ? new s430(i530VarA) : i >= 30 ? new r430(i530VarA) : i >= 29 ? new q430(i530VarA) : new p430(i530VarA)).b();
        } else {
            i530VarB = null;
        }
        this.b = i530VarB;
    }

    @Override // android.view.View.OnApplyWindowInsetsListener
    public final WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
        Interpolator interpolator;
        if (!view.isLaidOut()) {
            this.b = i530.h(windowInsets, view);
            return view.getTag(R.id.tag_on_apply_window_listener) != null ? windowInsets : view.onApplyWindowInsets(windowInsets);
        }
        i530 i530VarH = i530.h(windowInsets, view);
        f530 f530Var = i530VarH.a;
        i530 i530VarA = this.b;
        if (i530VarA == null) {
            WeakHashMap weakHashMap = tj20.a;
            i530VarA = mj20.a(view);
            this.b = i530VarA;
        }
        if (i530VarA == null) {
            this.b = i530VarH;
            if (view.getTag(R.id.tag_on_apply_window_listener) == null) {
                return view.onApplyWindowInsets(windowInsets);
            }
        } else {
            bi4 bi4VarJ = j430.j(view);
            if (bi4VarJ == null || !Objects.equals((i530) bi4VarJ.d, i530VarH)) {
                int[] iArr = new int[1];
                int[] iArr2 = new int[1];
                i530 i530Var = this.b;
                int i = 1;
                while (i <= 512) {
                    zng zngVarI = f530Var.i(i);
                    zng zngVarI2 = i530Var.a.i(i);
                    int i2 = zngVarI.a;
                    int i3 = zngVarI.d;
                    int i4 = zngVarI.c;
                    int i5 = zngVarI.b;
                    int i6 = zngVarI2.a;
                    int i7 = zngVarI2.d;
                    int[] iArr3 = iArr;
                    int i8 = zngVarI2.c;
                    int i9 = zngVarI2.b;
                    boolean z = i2 > i6 || i5 > i9 || i4 > i8 || i3 > i7;
                    if (z != (i2 < i6 || i5 < i9 || i4 < i8 || i3 < i7)) {
                        if (z) {
                            iArr3[0] = iArr3[0] | i;
                        } else {
                            iArr2[0] = iArr2[0] | i;
                        }
                    }
                    i <<= 1;
                    iArr = iArr3;
                    iArr2 = iArr2;
                }
                int i10 = iArr[0];
                int i11 = iArr2[0];
                int i12 = i10 | i11;
                if (i12 == 0) {
                    this.b = i530VarH;
                    if (view.getTag(R.id.tag_on_apply_window_listener) == null) {
                        return view.onApplyWindowInsets(windowInsets);
                    }
                } else {
                    i530 i530Var2 = this.b;
                    if ((i10 & 8) != 0) {
                        interpolator = j430.e;
                    } else if ((i11 & 8) != 0) {
                        interpolator = j430.f;
                    } else if ((i10 & 519) != 0) {
                        interpolator = j430.g;
                    } else {
                        interpolator = (i11 & 519) != 0 ? j430.h : null;
                    }
                    o430 o430Var = new o430(i12, interpolator, (i12 & 8) != 0 ? 160L : 250L);
                    o430Var.a.e(0.0f);
                    ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(o430Var.a.b());
                    zng zngVarI3 = f530Var.i(i12);
                    zng zngVarI4 = i530Var2.a.i(i12);
                    int iMin = Math.min(zngVarI3.a, zngVarI4.a);
                    int i13 = zngVarI3.b;
                    int i14 = zngVarI4.b;
                    int iMin2 = Math.min(i13, i14);
                    int i15 = zngVarI3.c;
                    int i16 = zngVarI4.c;
                    int iMin3 = Math.min(i15, i16);
                    int i17 = zngVarI3.d;
                    int i18 = zngVarI4.d;
                    z930 z930Var = new z930(zng.c(iMin, iMin2, iMin3, Math.min(i17, i18)), zng.c(Math.max(zngVarI3.a, zngVarI4.a), Math.max(i13, i14), Math.max(i15, i16), Math.max(i17, i18)), (byte) 25);
                    j430.g(view, o430Var, i530VarH, false);
                    duration.addUpdateListener(new h430(o430Var, i530VarH, i530Var2, i12, view));
                    duration.addListener(new zo00((byte) 2, view, o430Var));
                    n8o.a(view, new hb4(view, o430Var, z930Var, false, duration, (byte) 1));
                    this.b = i530VarH;
                    if (view.getTag(R.id.tag_on_apply_window_listener) == null) {
                        return view.onApplyWindowInsets(windowInsets);
                    }
                }
            } else if (view.getTag(R.id.tag_on_apply_window_listener) == null) {
                return view.onApplyWindowInsets(windowInsets);
            }
        }
        return windowInsets;
    }
}
