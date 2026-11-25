package defpackage;

import android.graphics.Matrix;
import android.os.Build;
import android.view.View;
import android.view.inputmethod.CursorAnchorInfo;
import android.view.inputmethod.InputMethodManager;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class l47 {
    public final a41 a;
    public final rt60 b;
    public boolean d;
    public boolean e;
    public boolean f;
    public boolean g;
    public boolean h;
    public boolean i;
    public vly j;
    public eny k;
    public e2o l;
    public zis n;
    public zis o;
    public final Object c = new Object();
    public Function1 m = ja1.v;
    public final CursorAnchorInfo.Builder p = new CursorAnchorInfo.Builder();
    public final float[] q = hmk.a();
    public final Matrix r = new Matrix();

    public l47(a41 a41Var, rt60 rt60Var) {
        this.a = a41Var;
        this.b = rt60Var;
    }

    public final void a() {
        rt60 rt60Var = this.b;
        xvh xvhVar = (xvh) rt60Var.c;
        InputMethodManager inputMethodManager = (InputMethodManager) xvhVar.getValue();
        View view = (View) rt60Var.b;
        if (inputMethodManager.isActive(view)) {
            Function1 function1 = this.m;
            float[] fArr = this.q;
            function1.invoke(new hmk(fArr));
            this.a.r(fArr);
            Matrix matrix = this.r;
            al6.R0(matrix, fArr);
            vly vlyVar = this.j;
            vlyVar.getClass();
            long j = vlyVar.b;
            e2o e2oVar = this.l;
            e2oVar.getClass();
            eny enyVar = this.k;
            enyVar.getClass();
            zis zisVar = this.n;
            zisVar.getClass();
            zis zisVar2 = this.o;
            zisVar2.getClass();
            boolean z = this.f;
            boolean z2 = this.g;
            boolean z3 = this.h;
            boolean z4 = this.i;
            CursorAnchorInfo.Builder builder = this.p;
            builder.reset();
            builder.setMatrix(matrix);
            tny tnyVar = vlyVar.c;
            int iF = tny.f(j);
            builder.setSelectionRange(iF, tny.e(j));
            if (z && iF >= 0) {
                int iE = e2oVar.e(iF);
                zis zisVarC = enyVar.c(iE);
                float fC = ixr.c(zisVarC.a, 0.0f, (int) (enyVar.c >> 32));
                boolean zW = isg.w(zisVar, fC, zisVarC.b);
                boolean zW2 = isg.w(zisVar, fC, zisVarC.d);
                boolean z5 = enyVar.a(iE) == fat.Rtl;
                int i = (zW || zW2) ? 1 : 0;
                if (!zW || !zW2) {
                    i |= 2;
                }
                if (z5) {
                    i |= 4;
                }
                int i2 = i;
                float f = zisVarC.b;
                float f2 = zisVarC.d;
                builder.setInsertionMarkerLocation(fC, f, f2, f2, i2);
            }
            if (z2) {
                int iF2 = tnyVar != null ? tny.f(tnyVar.a) : -1;
                int iE2 = tnyVar != null ? tny.e(tnyVar.a) : -1;
                if (iF2 >= 0 && iF2 < iE2) {
                    builder.setComposingText(iF2, vlyVar.a.c.subSequence(iF2, iE2));
                    int iE3 = e2oVar.e(iF2);
                    int iE4 = e2oVar.e(iE2);
                    float[] fArr2 = new float[(iE4 - iE3) * 4];
                    enyVar.b.a(uny.a(iE3, iE4), fArr2);
                    int i3 = iF2;
                    while (i3 < iE2) {
                        int iE5 = e2oVar.e(i3);
                        int i4 = (iE5 - iE3) * 4;
                        float f3 = fArr2[i4];
                        int i5 = iE2;
                        float f4 = fArr2[i4 + 1];
                        int i6 = iE3;
                        float f5 = fArr2[i4 + 2];
                        float f6 = fArr2[i4 + 3];
                        int i7 = i3;
                        int i8 = (zisVar.a < f5 ? 1 : 0) & (f3 < zisVar.c ? 1 : 0) & (zisVar.b < f6 ? 1 : 0) & (f4 < zisVar.d ? 1 : 0);
                        if (!isg.w(zisVar, f3, f4) || !isg.w(zisVar, f5, f6)) {
                            i8 |= 2;
                        }
                        if (enyVar.a(iE5) == fat.Rtl) {
                            i8 |= 4;
                        }
                        builder.addCharacterBounds(i7, f3, f4, f5, f6, i8);
                        i3 = i7 + 1;
                        iE2 = i5;
                        iE3 = i6;
                    }
                }
            }
            int i9 = Build.VERSION.SDK_INT;
            if (i9 >= 33 && z3) {
                q6c.u(builder, zisVar2);
            }
            if (i9 >= 34 && z4) {
                x7.a(builder, enyVar, zisVar);
            }
            ((InputMethodManager) xvhVar.getValue()).updateCursorAnchorInfo(view, builder.build());
            this.e = false;
        }
    }
}
