package defpackage;

import androidx.compose.foundation.gestures.GestureCancellationException;
import ch.qos.logback.classic.Level;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class a4r implements s3r, j39 {
    public final /* synthetic */ j39 b;
    public boolean c;
    public boolean d;
    public final oil e = new oil(false);

    public a4r(j39 j39Var) {
        this.b = j39Var;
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

    public final void a() {
        this.d = true;
        oil oilVar = this.e;
        if (oilVar.b()) {
            oilVar.c(null);
        }
    }

    @Override // defpackage.j39
    public final float b() {
        return this.b.b();
    }

    public final void c() {
        this.c = true;
        oil oilVar = this.e;
        if (oilVar.b()) {
            oilVar.c(null);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object d(yk6 yk6Var) {
        w3r w3rVar;
        if (yk6Var instanceof w3r) {
            w3rVar = (w3r) yk6Var;
            int i = w3rVar.j;
            if ((i & Level.ALL_INT) != 0) {
                w3rVar.j = i - Level.ALL_INT;
            } else {
                w3rVar = new w3r(this, yk6Var);
            }
        } else {
            w3rVar = new w3r(this, yk6Var);
        }
        Object obj = w3rVar.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = w3rVar.j;
        if (i2 == 0) {
            hzg.W(obj);
            w3rVar.j = 1;
            if (this.e.a(w3rVar) == vo6Var) {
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

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // defpackage.s3r
    public final Object k(yk6 yk6Var) {
        u3r u3rVar;
        if (yk6Var instanceof u3r) {
            u3rVar = (u3r) yk6Var;
            int i = u3rVar.j;
            if ((i & Level.ALL_INT) != 0) {
                u3rVar.j = i - Level.ALL_INT;
            } else {
                u3rVar = new u3r(this, yk6Var);
            }
        } else {
            u3rVar = new u3r(this, yk6Var);
        }
        Object objU = u3rVar.h;
        Object obj = vo6.COROUTINE_SUSPENDED;
        int i2 = u3rVar.j;
        if (i2 == 0) {
            hzg.W(objU);
            u3rVar.j = 1;
            objU = u(u3rVar);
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
        throw new GestureCancellationException();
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
        y3r y3rVar;
        if (yk6Var instanceof y3r) {
            y3rVar = (y3r) yk6Var;
            int i = y3rVar.j;
            if ((i & Level.ALL_INT) != 0) {
                y3rVar.j = i - Level.ALL_INT;
            } else {
                y3rVar = new y3r(this, yk6Var);
            }
        } else {
            y3rVar = new y3r(this, yk6Var);
        }
        Object obj = y3rVar.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = y3rVar.j;
        oil oilVar = this.e;
        if (i2 == 0) {
            hzg.W(obj);
            if (!this.c && !this.d) {
                y3rVar.j = 1;
                if (oilVar.a(y3rVar) == vo6Var) {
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
