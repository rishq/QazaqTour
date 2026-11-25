package defpackage;

import ch.qos.logback.classic.Level;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class hr9 implements nvm {
    public final c7w b;
    public final uq c;
    public final gr d;
    public final gr e;
    public Boolean f;
    public Boolean g;
    public boolean h;

    public hr9(c7w c7wVar, uq uqVar, gr grVar, gr grVar2) {
        this.b = c7wVar;
        this.c = uqVar;
        this.d = grVar;
        this.e = grVar2;
    }

    @Override // defpackage.nvm
    public final long A(int i, long j) {
        if (i == 1) {
            this.c.invoke(Boolean.TRUE);
            if (this.f == null) {
                this.f = (Boolean) this.d.invoke();
            }
            if (this.g == null) {
                this.g = (Boolean) this.e.invoke();
            }
        }
        return (!Intrinsics.f(this.f, Boolean.TRUE) || Float.intBitsToFloat((int) (4294967295L & j)) >= 0.0f) ? this.b.A(i, j) : j;
    }

    @Override // defpackage.nvm
    public final long h0(long j, int i, long j2) {
        return (!Intrinsics.f(this.g, Boolean.TRUE) || Float.intBitsToFloat((int) (4294967295L & j2)) <= 0.0f) ? this.b.h0(j, i, j2) : j2;
    }

    @Override // defpackage.nvm
    public final Object n(long j, long j2, Continuation continuation) {
        this.c.invoke(Boolean.FALSE);
        boolean z = this.h && ge20.e(j2) > 0.0f;
        this.h = false;
        this.f = null;
        this.g = null;
        return z ? new ge20(j2) : this.b.n(j, j2, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // defpackage.nvm
    public final Object v0(long j, yk6 yk6Var) {
        gr9 gr9Var;
        int i;
        if (yk6Var instanceof gr9) {
            gr9Var = (gr9) yk6Var;
            int i2 = gr9Var.l;
            if ((i2 & Level.ALL_INT) != 0) {
                gr9Var.l = i2 - Level.ALL_INT;
            } else {
                gr9Var = new gr9(this, yk6Var);
            }
        } else {
            gr9Var = new gr9(this, yk6Var);
        }
        Object obj = gr9Var.j;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i3 = gr9Var.l;
        if (i3 == 0) {
            hzg.W(obj);
            this.c.invoke(Boolean.FALSE);
            Boolean bool = this.f;
            Boolean bool2 = Boolean.TRUE;
            int i4 = (!Intrinsics.f(bool, bool2) || ge20.e(j) >= 0.0f) ? 0 : 1;
            this.h = Intrinsics.f(this.g, bool2);
            this.f = null;
            this.g = null;
            gr9Var.h = j;
            gr9Var.i = i4;
            gr9Var.l = 1;
            Object objV0 = this.b.v0(j, gr9Var);
            if (objV0 == vo6Var) {
                return vo6Var;
            }
            int i5 = i4;
            obj = objV0;
            i = i5;
        } else {
            if (i3 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            i = gr9Var.i;
            j = gr9Var.h;
            hzg.W(obj);
        }
        long j2 = ((ge20) obj).a;
        if (i == 0) {
            j = j2;
        }
        return new ge20(j);
    }
}
