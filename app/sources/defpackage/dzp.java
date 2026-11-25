package defpackage;

import android.content.Context;
import androidx.core.app.NotificationManagerCompat;
import ch.qos.logback.classic.Level;
import java.time.LocalDate;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Ldzp;", "Lbl20;", "f38", "permits-ui"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class dzp extends bl20 {
    public final y1q c;
    public final baw d;
    public final dgn e;
    public final qd4 f;
    public final io6 g;
    public final long h;
    public boolean i;
    public final g1s j;
    public final e1s k;
    public final e6x l;
    public final e6x m;
    public final e6x n;
    public final e6x o;
    public final g1s p;
    public final e6x q;
    public final g1s r;
    public final g1s s;
    public final g1s t;
    public final g1s u;
    public final g1s v;

    public dzp(long j, y1q y1qVar, ox50 ox50Var, baw bawVar, dgn dgnVar, qd4 qd4Var, io6 io6Var) {
        bawVar.getClass();
        io6Var.getClass();
        this.c = y1qVar;
        this.d = bawVar;
        this.e = dgnVar;
        this.f = qd4Var;
        this.g = io6Var;
        this.h = j;
        kf kfVar = new kf(((zif) ((yif) ox50Var.c)).a(gfe.b), (byte) 6);
        mr4 mr4VarG = a930.G(this);
        mxp mxpVar = mxp.a;
        c56 c56Var = i5w.a;
        g1s g1sVarU = oo3.U(kfVar, mr4VarG, c56Var, mxpVar);
        this.j = g1sVarU;
        e1s e1sVarT = oo3.T(new ycn(y1qVar.b.c(j), (byte) 12), a930.G(this), c56Var);
        this.k = e1sVarT;
        e6x e6xVarO = al6.O(ww00.a);
        this.l = e6xVarO;
        Continuation continuation = null;
        e6x e6xVarO2 = al6.O(null);
        this.m = e6xVarO2;
        l0q l0qVar = l0q.a;
        e6x e6xVarO3 = al6.O(l0qVar);
        this.n = e6xVarO3;
        Boolean bool = Boolean.FALSE;
        e6x e6xVarO4 = al6.O(bool);
        this.o = e6xVarO4;
        this.p = oo3.s(e6xVarO4);
        e6x e6xVarO5 = al6.O(null);
        this.q = e6xVarO5;
        int i = 3;
        g1s g1sVarU2 = oo3.U(new nfd(e6xVarO3, e6xVarO5, new e6m(i, continuation, (byte) 14)), a930.G(this), c56Var, l0qVar);
        this.r = g1sVarU2;
        byte b = 2;
        ycd ycdVarV = j740.v(new ced(ut3.f0(e1sVarT, e6xVarO, g1sVarU2, e6xVarO2, new f85(5, continuation, b)), new cb9(b, continuation, (byte) 26)));
        mr4 mr4VarG2 = a930.G(this);
        ezp ezpVar = ezp.a;
        g1s g1sVarU3 = oo3.U(ycdVarV, mr4VarG2, c56Var, ezpVar);
        this.s = g1sVarU3;
        byte b2 = 25;
        this.t = oo3.U(j740.v(new ced(ut3.g0(e1sVarT, e6xVarO, g1sVarU2, new m11(4, continuation, (byte) 6)), new cb9(b, continuation, b2))), a930.G(this), c56Var, ezpVar);
        this.u = oo3.U(new rwj(g1sVarU, (byte) 15), a930.G(this), c56Var, bool);
        this.v = oo3.U(j740.v(new nfd(g1sVarU, g1sVarU3, new e6m(i, continuation, (byte) 15))), a930.G(this), c56Var, bool);
        uq50.O(p45.G(new ced(new aw4(y1qVar.d, j, (byte) 3), new xko(this, continuation, b2), (byte) 2), io6Var), a930.G(this));
    }

    public final void B6() {
        e6x e6xVar;
        Object value;
        xw00 xw00Var;
        int iB;
        Object value2 = this.t.b.getValue();
        gzp gzpVar = value2 instanceof gzp ? (gzp) value2 : null;
        k1q k1qVar = gzpVar != null ? gzpVar.e : null;
        if (k1qVar != null) {
            int size = k1qVar.a.b.size() - 1;
            do {
                e6xVar = this.l;
                value = e6xVar.getValue();
                xw00Var = (xw00) value;
                iB = xw00Var.b() + 1;
                if (iB > size) {
                    iB = size;
                }
            } while (!e6xVar.k(value, xw00.a(xw00Var, null, iB, 1)));
        }
    }

    public final void C6() {
        Boolean bool = Boolean.FALSE;
        e6x e6xVar = this.o;
        e6xVar.getClass();
        e6xVar.m(null, bool);
    }

    public final void D6() {
        e6x e6xVar;
        Object value;
        xw00 xw00Var;
        int iB;
        do {
            e6xVar = this.l;
            value = e6xVar.getValue();
            xw00Var = (xw00) value;
            iB = xw00Var.b() - 1;
            if (iB < 0) {
                iB = 0;
            }
        } while (!e6xVar.k(value, xw00.a(xw00Var, null, iB, 1)));
    }

    public final void E6() {
        m0q m0qVar = (m0q) this.r.b.getValue();
        m0qVar.getClass();
        LocalDate localDateC = m0qVar.c();
        k0q k0qVarH = m0q.h(m0qVar, !Intrinsics.f(localDateC, m0qVar.a()) ? localDateC : null, null, null, null, null, null, 46);
        e6x e6xVar = this.n;
        e6xVar.getClass();
        e6xVar.m(null, k0qVarH);
    }

    public final void F6(LocalDate localDate) {
        Object objFirstOrNull = CollectionsKt.firstOrNull(this.k.b.b());
        Continuation continuation = null;
        jd00 jd00Var = objFirstOrNull instanceof jd00 ? (jd00) objFirstOrNull : null;
        fd00 fd00Var = jd00Var != null ? jd00Var.a : null;
        dgn dgnVar = this.e;
        vzp vzpVar = (vzp) dgnVar.d;
        if (!((Boolean) vzpVar.a.getValue(vzpVar, vzp.b[0])).booleanValue() || !NotificationManagerCompat.from((Context) dgnVar.c).areNotificationsEnabled()) {
            pyz pyzVar = pyz.NotificationsDisabled;
            qd4 qd4Var = this.f;
            qd4Var.getClass();
            pyzVar.getClass();
            qd4Var.a.b(new qyz(pyzVar, this.h));
            Boolean bool = Boolean.TRUE;
            e6x e6xVar = this.o;
            e6xVar.getClass();
            e6xVar.m(null, bool);
            return;
        }
        if (fd00Var != null) {
            g1s g1sVar = this.r;
            if (((m0q) g1sVar.b.getValue()).f(localDate)) {
                return;
            }
            m0q m0qVar = (m0q) g1sVar.b.getValue();
            m0qVar.getClass();
            k0q k0qVarH = m0q.h(m0qVar, null, nuv.g(localDate, m0qVar.e()), null, nuv.e(localDate, m0qVar.b()), null, null, 53);
            e6x e6xVar2 = this.n;
            e6xVar2.getClass();
            e6xVar2.m(null, k0qVarH);
            ln1.f0(a930.G(this), this.g, null, new qcm((Object) this, (Object) fd00Var, (Object) localDate, continuation, (byte) 27), 2);
        }
    }

    public final void G6(LocalDate localDate) {
        e6x e6xVar;
        Object value;
        xw00 xw00Var;
        Object value2 = this.t.b.getValue();
        gzp gzpVar = value2 instanceof gzp ? (gzp) value2 : null;
        k1q k1qVar = gzpVar != null ? gzpVar.e : null;
        if (k1qVar == null) {
            return;
        }
        List list = k1qVar.a.b;
        if (list.isEmpty()) {
            return;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            List<f1q> list2 = ((j1q) it.next()).b.b;
            if (!list2.isEmpty()) {
                for (f1q f1qVar : list2) {
                    if (f1qVar instanceof e1q) {
                        e1q e1qVar = (e1q) f1qVar;
                        if (Intrinsics.f(e1qVar.a, localDate) && e1qVar.b) {
                            do {
                                e6xVar = this.l;
                                value = e6xVar.getValue();
                                xw00Var = (xw00) value;
                            } while (!e6xVar.k(value, xw00.a(xw00Var, !localDate.equals(xw00Var.c()) ? localDate : null, 0, 2)));
                            return;
                        }
                    }
                }
            }
        }
    }

    public final void H6(tyz tyzVar) {
        tyzVar.getClass();
        e6x e6xVar = this.l;
        e6xVar.getClass();
        e6xVar.m(null, ww00.a);
        qd4 qd4Var = this.f;
        qd4Var.getClass();
        qd4Var.a.b(new uyz(tyzVar, this.h));
    }

    public final void I6(LocalDate localDate) {
        m0q m0qVar = (m0q) this.r.b.getValue();
        m0qVar.getClass();
        k0q k0qVarH = m0q.h(m0qVar, localDate, null, null, nuv.e(localDate, m0qVar.b()), null, null, 54);
        e6x e6xVar = this.n;
        e6xVar.getClass();
        e6xVar.m(null, k0qVarH);
        this.f.a.b(new fyz(1L, this.h));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object J6(yk6 yk6Var) {
        azp azpVar;
        Object objD;
        e6x e6xVar;
        if (yk6Var instanceof azp) {
            azpVar = (azp) yk6Var;
            int i = azpVar.k;
            if ((i & Level.ALL_INT) != 0) {
                azpVar.k = i - Level.ALL_INT;
            } else {
                azpVar = new azp(this, yk6Var);
            }
        } else {
            azpVar = new azp(this, yk6Var);
        }
        Object obj = azpVar.i;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = azpVar.k;
        e6x e6xVar2 = this.m;
        if (i2 == 0) {
            hzg.W(obj);
            azpVar.h = e6xVar2;
            azpVar.k = 1;
            objD = this.c.d(this.h, azpVar);
            if (objD == vo6Var) {
                return vo6Var;
            }
            e6xVar = e6xVar2;
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            e6xVar = azpVar.h;
            hzg.W(obj);
            objD = ((gct) obj).b;
        }
        if (gct.b(objD) != null && (objD = (List) e6xVar2.getValue()) == null) {
            objD = y9a.b;
        }
        e6xVar.l(objD);
        return Unit.a;
    }
}
