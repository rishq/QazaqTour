package defpackage;

import java.util.LinkedHashMap;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract class ekj extends ckj implements znk {
    public final w4n p;
    public LinkedHashMap r;
    public nok t;
    public final ugl u;
    public long q = 0;
    public final fkj s = new fkj(this);

    public ekj(w4n w4nVar) {
        this.p = w4nVar;
        ugl uglVar = ign.a;
        this.u = new ugl();
    }

    @Override // defpackage.ckj
    public final ckj F0() {
        w4n w4nVar = this.p.q;
        if (w4nVar != null) {
            return w4nVar.g1();
        }
        return null;
    }

    @Override // defpackage.ckj, defpackage.azg
    public final boolean H() {
        return true;
    }

    @Override // defpackage.ckj
    public final guh K0() {
        return this.s;
    }

    @Override // defpackage.ckj
    public final boolean M0() {
        return this.t != null;
    }

    @Override // defpackage.ckj
    public final bvh N0() {
        return this.p.p;
    }

    @Override // defpackage.ckj
    public final nok Q0() {
        nok nokVar = this.t;
        if (nokVar != null) {
            return nokVar;
        }
        throw u.y("LookaheadDelegate has not been measured yet when measureResult is requested.");
    }

    @Override // defpackage.ckj
    public final ckj R0() {
        w4n w4nVar = this.p.r;
        if (w4nVar != null) {
            return w4nVar.g1();
        }
        return null;
    }

    @Override // defpackage.ckj
    public final long S0() {
        return this.q;
    }

    @Override // defpackage.ckj
    public final void W0() {
        i0(this.q, 0.0f, null);
    }

    public void X0() {
        Q0().b();
    }

    public final void Y0(long j) {
        if (!mug.b(this.q, j)) {
            this.q = j;
            w4n w4nVar = this.p;
            jkj jkjVar = w4nVar.p.H.q;
            if (jkjVar != null) {
                jkjVar.S0();
            }
            ckj.U0(w4nVar);
        }
        if (this.l) {
            return;
        }
        A0(Q0());
    }

    public final long Z0(ekj ekjVar, boolean z) {
        long jD = 0;
        while (!this.equals(ekjVar)) {
            if (!this.j || !z) {
                jD = mug.d(jD, this.q);
            }
            w4n w4nVar = this.p.r;
            w4nVar.getClass();
            this = w4nVar.g1();
            this.getClass();
        }
        return jD;
    }

    public final void a1(nok nokVar) {
        LinkedHashMap linkedHashMap;
        if (nokVar != null) {
            m0((((long) nokVar.d()) & 4294967295L) | (((long) nokVar.getWidth()) << 32));
        } else {
            m0(0L);
        }
        if (!Intrinsics.f(this.t, nokVar) && nokVar != null && ((((linkedHashMap = this.r) != null && !linkedHashMap.isEmpty()) || !nokVar.a().isEmpty()) && !Intrinsics.f(nokVar.a(), this.r))) {
            jkj jkjVar = this.p.p.H.q;
            jkjVar.getClass();
            jkjVar.a().g();
            LinkedHashMap linkedHashMap2 = this.r;
            if (linkedHashMap2 == null) {
                linkedHashMap2 = new LinkedHashMap();
                this.r = linkedHashMap2;
            }
            linkedHashMap2.clear();
            linkedHashMap2.putAll(nokVar.a());
        }
        this.t = nokVar;
    }

    @Override // defpackage.j39
    public final float b() {
        return this.p.b();
    }

    @Override // defpackage.azg
    public final huh getLayoutDirection() {
        return this.p.p.A;
    }

    @Override // defpackage.jdq
    public final void i0(long j, float f, Function1 function1) {
        Y0(j);
        if (this.k) {
            return;
        }
        X0();
    }

    @Override // defpackage.jdq, defpackage.znk
    public final Object r() {
        return this.p.r();
    }

    @Override // defpackage.j39
    public final float u0() {
        return this.p.u0();
    }
}
