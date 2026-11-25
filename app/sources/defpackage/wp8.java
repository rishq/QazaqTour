package defpackage;

import java.util.concurrent.CancellationException;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class wp8 implements nvm {
    public final h0p b;
    public final lbo c;

    public wp8(h0p h0pVar, lbo lboVar) {
        this.b = h0pVar;
        this.c = lboVar;
    }

    @Override // defpackage.nvm
    public final long A(int i, long j) {
        if (!aij.y(i, 1)) {
            return 0L;
        }
        h0p h0pVar = this.b;
        xzo xzoVar = h0pVar.d;
        xzo xzoVar2 = h0pVar.d;
        if (Math.abs(xzoVar.d()) <= 1.0E-6d) {
            return 0L;
        }
        lbo lboVar = lbo.Horizontal;
        lbo lboVar2 = this.c;
        if (Math.abs(Float.intBitsToFloat((int) (lboVar2 == lboVar ? j >> 32 : j & 4294967295L))) <= 0.0f) {
            return 0L;
        }
        vzo vzoVarK = h0pVar.k();
        float fD = xzoVar2.d() * h0pVar.n();
        float f = ((vzoVarK.b + vzoVarK.c) * (-Math.signum(xzoVar2.d()))) + fD;
        if (xzoVar2.d() > 0.0f) {
            fD = f;
            f = fD;
        }
        float fIntBitsToFloat = -h0pVar.k.e(-ixr.c(Float.intBitsToFloat((int) (lboVar2 == lboVar ? j >> 32 : j & 4294967295L)), fD, f));
        float fIntBitsToFloat2 = lboVar2 == lboVar ? fIntBitsToFloat : Float.intBitsToFloat((int) (j >> 32));
        if (lboVar2 != lbo.Vertical) {
            fIntBitsToFloat = Float.intBitsToFloat((int) (j & 4294967295L));
        }
        return z1o.a(fIntBitsToFloat2, fIntBitsToFloat);
    }

    @Override // defpackage.nvm
    public final long h0(long j, int i, long j2) {
        if (!aij.y(i, 2)) {
            return 0L;
        }
        if (Float.intBitsToFloat((int) (this.c == lbo.Horizontal ? j2 >> 32 : 4294967295L & j2)) == 0.0f) {
            return 0L;
        }
        throw new CancellationException("Scroll cancelled");
    }

    @Override // defpackage.nvm
    public final Object n(long j, long j2, Continuation continuation) {
        return ge20.a(this.c == lbo.Vertical ? ge20.b(j2, 2, 0.0f, 0.0f) : ge20.b(j2, 1, 0.0f, 0.0f));
    }
}
