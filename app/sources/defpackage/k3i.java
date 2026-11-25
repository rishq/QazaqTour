package defpackage;

import android.graphics.Matrix;
import android.os.Build;
import android.view.View;
import android.view.inputmethod.CursorAnchorInfo;
import android.view.inputmethod.InputMethodManager;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class k3i {
    public final s61 a;
    public final lng b;
    public boolean d;
    public boolean e;
    public boolean f;
    public boolean g;
    public boolean h;
    public boolean i;
    public vly j;
    public eny k;
    public e2o l;
    public zis m;
    public zis n;
    public final Object c = new Object();
    public final CursorAnchorInfo.Builder o = new CursorAnchorInfo.Builder();
    public final float[] p = hmk.a();
    public final Matrix q = new Matrix();

    public k3i(s61 s61Var, lng lngVar) {
        this.a = s61Var;
        this.b = lngVar;
    }

    public final void a() {
        lng lngVar = this.b;
        InputMethodManager inputMethodManagerI = lngVar.i();
        View view = (View) lngVar.c;
        if (!inputMethodManagerI.isActive(view) || this.j == null || this.l == null || this.k == null || this.m == null || this.n == null) {
            return;
        }
        float[] fArr = this.p;
        hmk.d(fArr);
        guh guhVar = (guh) ((nqw) this.a.b.s).getValue();
        if (guhVar != null) {
            if (!guhVar.h()) {
                guhVar = null;
            }
            if (guhVar != null) {
                guhVar.F(fArr);
            }
        }
        Unit unit = Unit.a;
        zis zisVar = this.n;
        zisVar.getClass();
        float f = -zisVar.a;
        zis zisVar2 = this.n;
        zisVar2.getClass();
        hmk.f(f, -zisVar2.b, fArr);
        Matrix matrix = this.q;
        al6.R0(matrix, fArr);
        vly vlyVar = this.j;
        vlyVar.getClass();
        long j = vlyVar.b;
        e2o e2oVar = this.l;
        e2oVar.getClass();
        eny enyVar = this.k;
        enyVar.getClass();
        zis zisVar3 = this.m;
        zisVar3.getClass();
        zis zisVar4 = this.n;
        zisVar4.getClass();
        boolean z = this.f;
        boolean z2 = this.g;
        boolean z3 = this.h;
        boolean z4 = this.i;
        CursorAnchorInfo.Builder builder = this.o;
        builder.reset();
        builder.setMatrix(matrix);
        tny tnyVar = vlyVar.c;
        int iF = tny.f(j);
        builder.setSelectionRange(iF, tny.e(j));
        if (z && iF >= 0) {
            int iE = e2oVar.e(iF);
            zis zisVarC = enyVar.c(iE);
            float fC = ixr.c(zisVarC.a, 0.0f, (int) (enyVar.c >> 32));
            boolean zU = u84.u(zisVar3, fC, zisVarC.b);
            boolean zU2 = u84.u(zisVar3, fC, zisVarC.d);
            boolean z5 = enyVar.a(iE) == fat.Rtl;
            int i = (zU || zU2) ? 1 : 0;
            if (!zU || !zU2) {
                i |= 2;
            }
            if (z5) {
                i |= 4;
            }
            int i2 = i;
            float f2 = zisVarC.b;
            float f3 = zisVarC.d;
            builder.setInsertionMarkerLocation(fC, f2, f3, f3, i2);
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
                    float f4 = fArr2[i4];
                    int i5 = iE2;
                    float f5 = fArr2[i4 + 1];
                    int i6 = iE3;
                    float f6 = fArr2[i4 + 2];
                    float f7 = fArr2[i4 + 3];
                    int i7 = i3;
                    int i8 = (zisVar3.a < f6 ? 1 : 0) & (f4 < zisVar3.c ? 1 : 0) & (zisVar3.b < f7 ? 1 : 0) & (f5 < zisVar3.d ? 1 : 0);
                    if (!u84.u(zisVar3, f4, f5) || !u84.u(zisVar3, f6, f7)) {
                        i8 |= 2;
                    }
                    if (enyVar.a(iE5) == fat.Rtl) {
                        i8 |= 4;
                    }
                    builder.addCharacterBounds(i7, f4, f5, f6, f7, i8);
                    i3 = i7 + 1;
                    iE2 = i5;
                    iE3 = i6;
                }
            }
        }
        int i9 = Build.VERSION.SDK_INT;
        if (i9 >= 33 && z3) {
            w7.x(builder, zisVar4);
        }
        if (i9 >= 34 && z4) {
            n7.a(builder, enyVar, zisVar3);
        }
        lngVar.i().updateCursorAnchorInfo(view, builder.build());
        this.e = false;
    }
}
