package defpackage;

import ch.qos.logback.classic.Level;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class z5l implements nvm {
    public final /* synthetic */ d21 b;
    public final /* synthetic */ lbo c;

    public z5l(d21 d21Var, lbo lboVar) {
        this.b = d21Var;
        this.c = lboVar;
    }

    @Override // defpackage.nvm
    public final long A(int i, long j) {
        float fIntBitsToFloat = Float.intBitsToFloat((int) (this.c == lbo.Horizontal ? j >> 32 : j & 4294967295L));
        if (fIntBitsToFloat >= 0.0f || i != 1) {
            return 0L;
        }
        d21 d21Var = this.b;
        float f = d21Var.f(fIntBitsToFloat);
        float fE = Float.isNaN(d21Var.e()) ? 0.0f : d21Var.e();
        d21Var.i.h(f);
        return a(f - fE);
    }

    public final long a(float f) {
        lbo lboVar = lbo.Horizontal;
        lbo lboVar2 = this.c;
        float f2 = lboVar2 == lboVar ? f : 0.0f;
        if (lboVar2 != lbo.Vertical) {
            f = 0.0f;
        }
        return (((long) Float.floatToRawIntBits(f)) & 4294967295L) | (((long) Float.floatToRawIntBits(f2)) << 32);
    }

    @Override // defpackage.nvm
    public final long h0(long j, int i, long j2) {
        if (i != 1) {
            return 0L;
        }
        float fIntBitsToFloat = Float.intBitsToFloat((int) (this.c == lbo.Horizontal ? j2 >> 32 : 4294967295L & j2));
        d21 d21Var = this.b;
        float f = d21Var.f(fIntBitsToFloat);
        float fE = Float.isNaN(d21Var.e()) ? 0.0f : d21Var.e();
        d21Var.i.h(f);
        return a(f - fE);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // defpackage.nvm
    public final Object n(long j, long j2, Continuation continuation) {
        x5l x5lVar;
        if (continuation instanceof x5l) {
            x5lVar = (x5l) continuation;
            int i = x5lVar.k;
            if ((i & Level.ALL_INT) != 0) {
                x5lVar.k = i - Level.ALL_INT;
            } else {
                x5lVar = new x5l(this, (yk6) continuation);
            }
        } else {
            x5lVar = new x5l(this, (yk6) continuation);
        }
        Object obj = x5lVar.i;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = x5lVar.k;
        if (i2 == 0) {
            hzg.W(obj);
            float fD = this.c == lbo.Horizontal ? ge20.d(j2) : ge20.e(j2);
            x5lVar.h = j2;
            x5lVar.k = 1;
            if (this.b.i(fD, x5lVar) == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            j2 = x5lVar.h;
            hzg.W(obj);
        }
        return new ge20(j2);
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0075  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // defpackage.nvm
    public final Object v0(long j, yk6 yk6Var) {
        y5l y5lVar;
        if (yk6Var instanceof y5l) {
            y5lVar = (y5l) yk6Var;
            int i = y5lVar.k;
            if ((i & Level.ALL_INT) != 0) {
                y5lVar.k = i - Level.ALL_INT;
            } else {
                y5lVar = new y5l(this, yk6Var);
            }
        } else {
            y5lVar = new y5l(this, yk6Var);
        }
        Object obj = y5lVar.i;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = y5lVar.k;
        if (i2 == 0) {
            hzg.W(obj);
            float fD = this.c == lbo.Horizontal ? ge20.d(j) : ge20.e(j);
            d21 d21Var = this.b;
            float fG = d21Var.g();
            if (fD >= 0.0f) {
                j = 0;
            } else {
                Float fL0 = CollectionsKt.l0(d21Var.d().a.values());
                if (fG > (fL0 != null ? fL0.floatValue() : Float.NaN)) {
                    y5lVar.h = j;
                    y5lVar.k = 1;
                    if (d21Var.i(fD, y5lVar) == vo6Var) {
                        return vo6Var;
                    }
                } else {
                    j = 0;
                }
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            j = y5lVar.h;
            hzg.W(obj);
        }
        return new ge20(j);
    }
}
