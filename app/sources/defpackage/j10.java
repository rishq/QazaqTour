package defpackage;

import ch.qos.logback.classic.Level;
import com.alltrails.alltrails.R;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class j10 extends bl20 implements bn9, hxa {
    public final /* synthetic */ xs4 c;
    public final /* synthetic */ dl20 d;
    public final pcz e;
    public final r7s f;
    public final fa g;
    public final io6 h;
    public final hz0 i;
    public final op j;
    public final skd k;
    public final s9 l;
    public final s0o m;
    public final slw n;
    public final vu o;
    public final tfj p;
    public final w0y q;
    public final g1s r;
    public final g1s s;
    public final c6x t;
    public final g1s u;
    public final e6x v;
    public final g1s w;

    public j10(pcz pczVar, r7s r7sVar, fa faVar, io6 io6Var, hz0 hz0Var, op opVar, skd skdVar, tab tabVar, s9 s9Var, s0o s0oVar, xs4 xs4Var, kx50 kx50Var, slw slwVar, vu vuVar, tfj tfjVar, w0y w0yVar) {
        pczVar.getClass();
        r7sVar.getClass();
        faVar.getClass();
        io6Var.getClass();
        hz0Var.getClass();
        s9Var.getClass();
        s0oVar.getClass();
        slwVar.getClass();
        tfjVar.getClass();
        this.c = xs4Var;
        this.d = new dl20(null, 3);
        this.e = pczVar;
        this.f = r7sVar;
        this.g = faVar;
        this.h = io6Var;
        this.i = hz0Var;
        this.j = opVar;
        this.k = skdVar;
        this.l = s9Var;
        this.m = s0oVar;
        this.n = slwVar;
        this.o = vuVar;
        this.p = tfjVar;
        this.q = w0yVar;
        this.r = oo3.U(kx50Var.l(), a930.G(this), new t4x(0L, Long.MAX_VALUE), null);
        this.s = oo3.U(j740.v(new ucb(((tq1) tabVar.b).a.a(ggc.UpdatePaymentWebview), tabVar, (byte) 20)), a930.G(this), new t4x(0L, Long.MAX_VALUE), Boolean.FALSE);
        this.t = bn9.J(this, a930.G(this));
        this.u = oo3.U(j740.v(new nrv(w0yVar.a.f, w0yVar, (byte) 10)), a930.G(this), new t4x(5000L, Long.MAX_VALUE), b1y.a);
        e6x e6xVarO = al6.O(null);
        this.v = e6xVarO;
        this.w = oo3.s(e6xVarO);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object B6(yk6 yk6Var) {
        i10 i10Var;
        if (yk6Var instanceof i10) {
            i10Var = (i10) yk6Var;
            int i = i10Var.j;
            if ((i & Level.ALL_INT) != 0) {
                i10Var.j = i - Level.ALL_INT;
            } else {
                i10Var = new i10(this, yk6Var);
            }
        } else {
            i10Var = new i10(this, yk6Var);
        }
        Object objD = i10Var.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = i10Var.j;
        if (i2 == 0) {
            hzg.W(objD);
            i10Var.j = 1;
            objD = vu.d(this.o, 7000L, i10Var);
            if (objD == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(objD);
        }
        bb9 bb9Var = (bb9) objD;
        if (bb9Var.c) {
            return new b10(new Integer(R.string.preference_title_garmin_connect), R.string.preference_title_connected_devices);
        }
        if (bb9Var.d) {
            return new b10(new Integer(R.string.preference_title_coros_connect), R.string.preference_title_connected_devices);
        }
        return bb9Var.e ? new b10(null, R.string.preference_title_connected_devices) : new b10(null, R.string.preference_title_connect_device);
    }

    public final void C6() {
        boolean zIsConnected = this.m.isConnected();
        byte b = 29;
        Continuation continuation = null;
        dl20 dl20Var = this.d;
        if (zIsConnected) {
            dl20Var.getClass();
            qxa qxaVar = dl20Var.c;
            g10 g10Var = g10.a;
            if (qxaVar != null) {
                ((p8b) qxaVar).b(g10Var);
            }
            ln1.f0(a930.G(dl20Var), null, null, new qs00(dl20Var, g10Var, continuation, b), 3);
            return;
        }
        dl20Var.getClass();
        qxa qxaVar2 = dl20Var.c;
        e10 e10Var = e10.a;
        if (qxaVar2 != null) {
            ((p8b) qxaVar2).b(e10Var);
        }
        ln1.f0(a930.G(dl20Var), null, null, new qs00(dl20Var, e10Var, continuation, b), 3);
    }

    public final void D6() {
        Continuation continuation = null;
        if (this.m.isConnected()) {
            ln1.f0(a930.G(this), null, null, new l0(this, continuation, (byte) 7), 3);
            return;
        }
        dl20 dl20Var = this.d;
        dl20Var.getClass();
        qxa qxaVar = dl20Var.c;
        e10 e10Var = e10.a;
        if (qxaVar != null) {
            ((p8b) qxaVar).b(e10Var);
        }
        ln1.f0(a930.G(dl20Var), null, null, new qs00((Object) dl20Var, (Object) e10Var, continuation, (byte) 29), 3);
    }

    @Override // defpackage.hxa
    public final void K2(Function0 function0) {
        this.d.K2(function0);
    }

    @Override // defpackage.bn9
    public final g1s M2(mr4 mr4Var, t4x t4xVar) {
        return this.c.M2(mr4Var, t4xVar);
    }
}
