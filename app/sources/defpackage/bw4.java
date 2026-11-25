package defpackage;

import ch.qos.logback.classic.Level;
import com.qazaqtour.cmty.collab.lists.ui.ListLeaveArguments;
import com.qazaqtour.cmty.collab.lists.ui.b;
import com.qazaqtour.cmty.collab.lists.ui.dialog.CollaboratorActionModalDialogConfig;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class bw4 extends bl20 implements hxa, bt4 {
    public final e6x A;
    public final g1s B;
    public final e6x C;
    public final g1s D;
    public mv4 E;
    public final a90 F;
    public final e1s G;
    public y1x H;
    public final /* synthetic */ dl20 c;
    public final hy10 d;
    public final hm2 e;
    public final wmi f;
    public final ru4 g;
    public final vge h;
    public final ofy i;
    public final m0h j;
    public final wvh k;
    public final hpk l;
    public final hy10 m;
    public final qx4 n;
    public final mq50 o;
    public final v9 p;
    public final hz0 q;
    public final pr6 r;
    public final b s;
    public final s0o t;
    public final e6x u;
    public final g1s v;
    public final e6x w;
    public final g1s x;
    public final e6x y;
    public final g1s z;

    public bw4(hy10 hy10Var, hm2 hm2Var, wmi wmiVar, ru4 ru4Var, vge vgeVar, ofy ofyVar, m0h m0hVar, wvh wvhVar, hpk hpkVar, hy10 hy10Var2, qx4 qx4Var, mq50 mq50Var, v9 v9Var, hz0 hz0Var, pr6 pr6Var, b bVar, s0o s0oVar) {
        hy10Var.getClass();
        hm2Var.getClass();
        ru4Var.getClass();
        ofyVar.getClass();
        m0hVar.getClass();
        wvhVar.getClass();
        hy10Var2.getClass();
        qx4Var.getClass();
        hz0Var.getClass();
        s0oVar.getClass();
        this.c = new dl20(null, 3);
        this.d = hy10Var;
        this.e = hm2Var;
        this.f = wmiVar;
        this.g = ru4Var;
        this.h = vgeVar;
        this.i = ofyVar;
        this.j = m0hVar;
        this.k = wvhVar;
        this.l = hpkVar;
        this.m = hy10Var2;
        this.n = qx4Var;
        this.o = mq50Var;
        this.p = v9Var;
        this.q = hz0Var;
        this.r = pr6Var;
        this.s = bVar;
        this.t = s0oVar;
        e6x e6xVarO = al6.O(ju4.a);
        this.u = e6xVarO;
        this.v = oo3.s(e6xVarO);
        e6x e6xVarO2 = al6.O(cu4.a);
        this.w = e6xVarO2;
        this.x = oo3.s(e6xVarO2);
        rw4 rw4Var = rw4.a;
        e6x e6xVarO3 = al6.O(rw4Var);
        this.y = e6xVarO3;
        this.z = oo3.s(e6xVarO3);
        e6x e6xVarO4 = al6.O(rw4Var);
        this.A = e6xVarO4;
        this.B = oo3.s(e6xVarO4);
        e6x e6xVarO5 = al6.O(mu4.a);
        this.C = e6xVarO5;
        this.D = oo3.s(e6xVarO5);
        this.E = mv4.None;
        this.F = new a90(hy10Var.e, (byte) 1);
        this.G = hy10Var.d;
        ln1.f0(a930.G(this), null, null, new ea(this, null, (byte) 2), 3);
    }

    public final void B6() {
        ln1.f0(a930.G(this), null, null, new ov4(this, (Continuation) null, this), 3);
    }

    public final void C6(long j) {
        ln1.f0(a930.G(this), null, null, new qv4(this, j, null, (byte) 0), 3);
    }

    public final i4w D6() {
        return this.c.e;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object E6(yk6 yk6Var) {
        rv4 rv4Var;
        if (yk6Var instanceof rv4) {
            rv4Var = (rv4) yk6Var;
            int i = rv4Var.j;
            if ((i & Level.ALL_INT) != 0) {
                rv4Var.j = i - Level.ALL_INT;
            } else {
                rv4Var = new rv4(this, yk6Var);
            }
        } else {
            rv4Var = new rv4(this, yk6Var);
        }
        Object objM = rv4Var.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = rv4Var.j;
        if (i2 == 0) {
            hzg.W(objM);
            e1s e1sVar = this.m.e;
            rv4Var.j = 1;
            objM = cn3.M(e1sVar, rv4Var);
            if (objM == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(objM);
        }
        Object obj = ((gct) objM).b;
        if (obj instanceof fct) {
            obj = null;
        }
        j020 j020Var = (j020) obj;
        if (j020Var != null) {
            return new h0t(j020Var.c());
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x006a  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object F6(du4 du4Var, yk6 yk6Var) {
        sv4 sv4Var;
        boolean z;
        if (yk6Var instanceof sv4) {
            sv4Var = (sv4) yk6Var;
            int i = sv4Var.k;
            if ((i & Level.ALL_INT) != 0) {
                sv4Var.k = i - Level.ALL_INT;
            } else {
                sv4Var = new sv4(this, yk6Var);
            }
        } else {
            sv4Var = new sv4(this, yk6Var);
        }
        Object objO = sv4Var.i;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = sv4Var.k;
        if (i2 == 0) {
            hzg.W(objO);
            sv4Var.h = du4Var;
            sv4Var.k = 1;
            objO = cn3.O(this.F, sv4Var);
            if (objO == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            du4Var = sv4Var.h;
            hzg.W(objO);
        }
        j020 j020Var = (j020) objO;
        h0t h0tVar = j020Var != null ? new h0t(j020Var.c()) : null;
        if (du4Var.a.b.size() == 1) {
            z = h0tVar != null && ((ex4) CollectionsKt.U(du4Var.a)).d == h0tVar.a;
        }
        return Boolean.valueOf(z);
    }

    public final void G6(ListLeaveArguments listLeaveArguments) {
        listLeaveArguments.getClass();
        ln1.f0(a930.G(this), null, null, new x61(this, (Continuation) null, this, listLeaveArguments), 3);
    }

    public final void H6() {
        ln1.f0(a930.G(this), null, null, new pv4(this, null, this, (byte) 2), 3);
    }

    public final void I6() {
        int i = nv4.a[this.E.ordinal()];
        if (i == 1) {
            this.E = mv4.None;
            B6();
        } else if (i != 2) {
            if (i == 3) {
                return;
            }
            k530.a();
        } else {
            this.E = mv4.None;
            ln1.f0(a930.G(this), null, null, new pv4(this, null, this, (byte) 0), 3);
        }
    }

    public final void J6(long j, String str) {
        str.getClass();
        ln1.f0(a930.G(this), null, null, new ji1((Object) this, (Object) str, j, (Continuation) null, (byte) 2), 3);
    }

    @Override // defpackage.hxa
    public final void K2(Function0 function0) {
        this.c.K2(function0);
    }

    public final void K6(CollaboratorActionModalDialogConfig collaboratorActionModalDialogConfig) {
        dl20 dl20Var = this.c;
        dl20Var.getClass();
        ev4 ev4Var = new ev4(collaboratorActionModalDialogConfig);
        qxa qxaVar = dl20Var.c;
        if (qxaVar != null) {
            ((p8b) qxaVar).b(ev4Var);
        }
        ln1.f0(a930.G(dl20Var), null, null, new qs00((Object) dl20Var, (Object) ev4Var, (Continuation) null, (byte) 29), 3);
    }

    public final void L6() {
        dl20 dl20Var = this.c;
        dl20Var.getClass();
        qxa qxaVar = dl20Var.c;
        jv4 jv4Var = jv4.a;
        if (qxaVar != null) {
            ((p8b) qxaVar).b(jv4Var);
        }
        ln1.f0(a930.G(dl20Var), null, null, new qs00((Object) dl20Var, (Object) jv4Var, (Continuation) null, (byte) 29), 3);
    }

    public final void M6(long j) {
        ln1.f0(a930.G(this), null, null, new tv4(this, null, this, j), 3);
    }

    @Override // defpackage.bt4
    public final void r2() {
        ln1.f0(a930.G(this), null, null, new pv4(this, null, this, (byte) 3), 3);
    }
}
