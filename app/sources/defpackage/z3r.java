package defpackage;

import androidx.compose.foundation.gestures.GestureCancellationException;
import ch.qos.logback.classic.Level;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class z3r implements s3r, j39 {
    public final /* synthetic */ j39 b;
    public boolean c;
    public boolean d;
    public final oil e;

    public z3r(wsq wsqVar) {
        wsqVar.getClass();
        this.b = wsqVar;
        this.e = new oil(false);
    }

    @Override // defpackage.j39
    public final long L0(long j) {
        return this.b.L0(j);
    }

    @Override // defpackage.j39
    public final int N(float f) {
        return this.b.N(f);
    }

    @Override // defpackage.j39
    public final float R(long j) {
        return this.b.R(j);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(yk6 yk6Var) {
        v3r v3rVar;
        if (yk6Var instanceof v3r) {
            v3rVar = (v3r) yk6Var;
            int i = v3rVar.j;
            if ((i & Level.ALL_INT) != 0) {
                v3rVar.j = i - Level.ALL_INT;
            } else {
                v3rVar = new v3r(this, yk6Var);
            }
        } else {
            v3rVar = new v3r(this, yk6Var);
        }
        Object obj = v3rVar.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = v3rVar.j;
        if (i2 == 0) {
            hzg.W(obj);
            v3rVar.j = 1;
            if (this.e.a(v3rVar) == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(obj);
        }
        this.c = false;
        this.d = false;
        return Unit.a;
    }

    @Override // defpackage.j39
    public final float b() {
        return this.b.b();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // defpackage.s3r
    public final Object k(yk6 yk6Var) {
        t3r t3rVar;
        if (yk6Var instanceof t3r) {
            t3rVar = (t3r) yk6Var;
            int i = t3rVar.j;
            if ((i & Level.ALL_INT) != 0) {
                t3rVar.j = i - Level.ALL_INT;
            } else {
                t3rVar = new t3r(this, yk6Var);
            }
        } else {
            t3rVar = new t3r(this, yk6Var);
        }
        Object objU = t3rVar.h;
        Object obj = vo6.COROUTINE_SUSPENDED;
        int i2 = t3rVar.j;
        if (i2 == 0) {
            hzg.W(objU);
            t3rVar.j = 1;
            objU = u(t3rVar);
            if (objU == obj) {
                return obj;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(objU);
        }
        if (((Boolean) objU).booleanValue()) {
            return Unit.a;
        }
        throw new GestureCancellationException("The press gesture was canceled.");
    }

    @Override // defpackage.j39
    public final long o(float f) {
        return this.b.o(f);
    }

    @Override // defpackage.j39
    public final long p(long j) {
        return this.b.p(j);
    }

    @Override // defpackage.j39
    public final float p0(int i) {
        return this.b.p0(i);
    }

    @Override // defpackage.j39
    public final float q0(float f) {
        return this.b.q0(f);
    }

    @Override // defpackage.j39
    public final float t(long j) {
        return this.b.t(j);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // defpackage.s3r
    public final Object u(yk6 yk6Var) {
        x3r x3rVar;
        if (yk6Var instanceof x3r) {
            x3rVar = (x3r) yk6Var;
            int i = x3rVar.j;
            if ((i & Level.ALL_INT) != 0) {
                x3rVar.j = i - Level.ALL_INT;
            } else {
                x3rVar = new x3r(this, yk6Var);
            }
        } else {
            x3rVar = new x3r(this, yk6Var);
        }
        Object obj = x3rVar.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = x3rVar.j;
        oil oilVar = this.e;
        if (i2 == 0) {
            hzg.W(obj);
            if (!this.c && !this.d) {
                x3rVar.j = 1;
                if (oilVar.a(x3rVar) == vo6Var) {
                    return vo6Var;
                }
            }
            return Boolean.valueOf(this.c);
        }
        if (i2 != 1) {
            k530.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        hzg.W(obj);
        oilVar.c(null);
        return Boolean.valueOf(this.c);
    }

    @Override // defpackage.j39
    public final float u0() {
        return this.b.u0();
    }

    @Override // defpackage.j39
    public final float x0(float f) {
        return this.b.x0(f);
    }

    @Override // defpackage.j39
    public final long z(float f) {
        return this.b.z(f);
    }
}
