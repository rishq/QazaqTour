package defpackage;

import java.util.Arrays;
import java.util.HashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class fvm extends shl {
    public final shl o;
    public boolean p;

    public fvm(long j, bqw bqwVar, Function1 function1, Function1 function2, shl shlVar) {
        super(j, bqwVar, function1, function2);
        this.o = shlVar;
        shlVar.k();
    }

    @Override // defpackage.shl, defpackage.wpw
    public final void c() {
        if (this.c) {
            return;
        }
        super.c();
        if (this.p) {
            return;
        }
        this.p = true;
        this.o.l();
    }

    @Override // defpackage.shl
    public final cn3 w() {
        fvm fvmVar;
        shl shlVar = this.o;
        if (shlVar.m || shlVar.c) {
            return new xpw(this);
        }
        ohl ohlVar = this.h;
        long j = this.b;
        HashMap mapM = ohlVar != null ? cqw.m(shlVar.g(), this, this.o.d()) : null;
        Object obj = cqw.c;
        synchronized (obj) {
            try {
                cqw.v(this);
                if (ohlVar == null || ohlVar.d == 0) {
                    fvmVar = this;
                    fvmVar.a();
                    Unit unit = Unit.a;
                } else {
                    fvmVar = this;
                    cn3 cn3VarZ = fvmVar.z(this.o.g(), ohlVar, mapM, this.o.d());
                    if (!cn3VarZ.equals(ypw.q)) {
                        return cn3VarZ;
                    }
                    ohl ohlVarX = fvmVar.o.x();
                    if (ohlVarX != null) {
                        ohlVarX.j(ohlVar);
                    } else {
                        fvmVar.o.B(ohlVar);
                        fvmVar.h = null;
                    }
                }
                if (Intrinsics.h(fvmVar.o.g(), j) < 0) {
                    fvmVar.o.v();
                }
                shl shlVar2 = fvmVar.o;
                shlVar2.r(shlVar2.d().f(j).d(fvmVar.j));
                fvmVar.o.A(j);
                shl shlVar3 = fvmVar.o;
                int i = fvmVar.d;
                fvmVar.d = -1;
                if (i >= 0) {
                    int[] iArr = shlVar3.k;
                    iArr.getClass();
                    int length = iArr.length;
                    int[] iArrCopyOf = Arrays.copyOf(iArr, length + 1);
                    iArrCopyOf[length] = i;
                    shlVar3.k = iArrCopyOf;
                } else {
                    shlVar3.getClass();
                }
                shl shlVar4 = fvmVar.o;
                bqw bqwVar = fvmVar.j;
                shlVar4.getClass();
                synchronized (obj) {
                    shlVar4.j = shlVar4.j.l(bqwVar);
                    Unit unit2 = Unit.a;
                    shl shlVar5 = fvmVar.o;
                    int[] iArrO = fvmVar.k;
                    shlVar5.getClass();
                    if (iArrO.length != 0) {
                        int[] iArr2 = shlVar5.k;
                        if (iArr2.length != 0) {
                            iArrO = t52.o(iArr2, iArrO);
                        }
                        shlVar5.k = iArrO;
                    }
                }
                fvmVar.m = true;
                if (!fvmVar.p) {
                    fvmVar.p = true;
                    fvmVar.o.l();
                }
                return ypw.q;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
