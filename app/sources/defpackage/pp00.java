package defpackage;

import androidx.compose.runtime.b;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import ch.qos.logback.core.net.SyslogConstants;
import kotlin.coroutines.h;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class pp00 {
    public final df1 a;
    public final pp00 b;
    public final String c;
    public final uhl d;
    public final uhl e;
    public final jqw f;
    public final jqw g;
    public final uhl h;
    public final SnapshotStateList i;
    public final SnapshotStateList j;
    public final uhl k;
    public final k49 l;

    public pp00(df1 df1Var, pp00 pp00Var, String str) {
        this.a = df1Var;
        this.b = pp00Var;
        this.c = str;
        Object objJ0 = df1Var.j0();
        vlf vlfVar = vlf.t;
        this.d = b.d(objJ0, vlfVar);
        this.e = b.d(new hp00(df1Var.j0(), df1Var.j0()), vlfVar);
        this.f = b.c(0L);
        this.g = b.c(Long.MIN_VALUE);
        Boolean bool = Boolean.FALSE;
        this.h = b.d(bool, vlfVar);
        this.i = new SnapshotStateList();
        this.j = new SnapshotStateList();
        this.k = b.d(bool, vlfVar);
        this.l = pqw.b(new knl(this, (byte) 2));
        df1Var.m0(this);
    }

    public final void a(Object obj, rk5 rk5Var, int i) {
        int i2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1493585151);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? wceVar.h(obj) : wceVar.j(obj) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= wceVar.h(this) ? 32 : 16;
        }
        byte b = 1;
        if (!wceVar.t0(i2 & 1, (i2 & 19) != 18)) {
            wceVar.w0();
        } else if (i()) {
            wceVar.F0(467722849);
            wceVar.C();
        } else {
            wceVar.F0(466062241);
            r(obj);
            int i3 = i2 & SyslogConstants.LOG_ALERT;
            boolean z = i3 == 32;
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (z || objO0 == pk5Var) {
                objO0 = pqw.b(new knl(this, b));
                wceVar.R0(objO0);
            }
            if (((Boolean) ((w5x) objO0).getValue()).booleanValue()) {
                wceVar.F0(466470356);
                Object objO1 = wceVar.o0();
                if (objO1 == pk5Var) {
                    objO1 = isg.y(h.b, wceVar);
                    wceVar.R0(objO1);
                }
                to6 to6Var = (to6) objO1;
                boolean zJ = wceVar.j(to6Var) | (i3 == 32);
                Object objO2 = wceVar.o0();
                if (zJ || objO2 == pk5Var) {
                    objO2 = new zd00(to6Var, this, (byte) 9);
                    wceVar.R0(objO2);
                }
                isg.e(to6Var, this, (Function1) objO2, wceVar);
                wceVar.C();
            } else {
                wceVar.F0(467712929);
                wceVar.C();
            }
            wceVar.C();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new lux(this, obj, i, (byte) 12);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final long b() {
        SnapshotStateList snapshotStateList = this.i;
        int size = snapshotStateList.size();
        long jMax = 0;
        for (int i = 0; i < size; i++) {
            jMax = Math.max(jMax, ((ip00) snapshotStateList.get(i)).m.g());
        }
        SnapshotStateList snapshotStateList2 = this.j;
        int size2 = snapshotStateList2.size();
        for (int i2 = 0; i2 < size2; i2++) {
            jMax = Math.max(jMax, ((pp00) snapshotStateList2.get(i2)).b());
        }
        return jMax;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void c() {
        SnapshotStateList snapshotStateList = this.i;
        int size = snapshotStateList.size();
        for (int i = 0; i < size; i++) {
            ip00 ip00Var = (ip00) snapshotStateList.get(i);
            ip00Var.g = null;
            ip00Var.f = null;
            ip00Var.j = false;
        }
        SnapshotStateList snapshotStateList2 = this.j;
        int size2 = snapshotStateList2.size();
        for (int i2 = 0; i2 < size2; i2++) {
            ((pp00) snapshotStateList2.get(i2)).c();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean d() {
        SnapshotStateList snapshotStateList = this.i;
        int size = snapshotStateList.size();
        for (int i = 0; i < size; i++) {
            if (((ip00) snapshotStateList.get(i)).f != null) {
                return true;
            }
        }
        SnapshotStateList snapshotStateList2 = this.j;
        int size2 = snapshotStateList2.size();
        for (int i2 = 0; i2 < size2; i2++) {
            if (((pp00) snapshotStateList2.get(i2)).d()) {
                return true;
            }
        }
        return false;
    }

    public final long e() {
        pp00 pp00Var = this.b;
        return pp00Var != null ? pp00Var.e() : this.f.g();
    }

    public final gp00 f() {
        return (gp00) ((nqw) this.e).getValue();
    }

    public final long g() {
        return ((Number) this.l.getValue()).longValue();
    }

    public final boolean h() {
        return this.g.g() != Long.MIN_VALUE;
    }

    public final boolean i() {
        return ((Boolean) ((nqw) this.k).getValue()).booleanValue();
    }

    public final void j(long j, boolean z) {
        jqw jqwVar = this.g;
        long jG = jqwVar.g();
        df1 df1Var = this.a;
        if (jG == Long.MIN_VALUE) {
            jqwVar.h(j);
            ((nqw) ((uhl) df1Var.c)).setValue(Boolean.TRUE);
        } else if (!((Boolean) ((nqw) ((uhl) df1Var.c)).getValue()).booleanValue()) {
            ((nqw) ((uhl) df1Var.c)).setValue(Boolean.TRUE);
        }
        ((nqw) this.h).setValue(Boolean.FALSE);
        SnapshotStateList snapshotStateList = this.i;
        int size = snapshotStateList.size();
        boolean z2 = true;
        for (int i = 0; i < size; i++) {
            ip00 ip00Var = (ip00) snapshotStateList.get(i);
            uhl uhlVar = ip00Var.h;
            uhl uhlVar2 = ip00Var.h;
            if (!((Boolean) ((nqw) uhlVar).getValue()).booleanValue()) {
                long jE = z ? ip00Var.c().e() : j;
                ip00Var.f(ip00Var.c().g(jE));
                ip00Var.l = ip00Var.c().c(jE);
                if (ip00Var.c().d(jE)) {
                    ((nqw) uhlVar2).setValue(Boolean.TRUE);
                }
            }
            if (!((Boolean) ((nqw) uhlVar2).getValue()).booleanValue()) {
                z2 = false;
            }
        }
        SnapshotStateList snapshotStateList2 = this.j;
        int size2 = snapshotStateList2.size();
        for (int i2 = 0; i2 < size2; i2++) {
            pp00 pp00Var = (pp00) snapshotStateList2.get(i2);
            uhl uhlVar3 = pp00Var.d;
            df1 df1Var2 = pp00Var.a;
            if (!Intrinsics.f(((nqw) uhlVar3).getValue(), df1Var2.j0())) {
                pp00Var.j(j, z);
            }
            if (!Intrinsics.f(((nqw) pp00Var.d).getValue(), df1Var2.j0())) {
                z2 = false;
            }
        }
        if (z2) {
            k();
        }
    }

    public final void k() {
        this.g.h(Long.MIN_VALUE);
        df1 df1Var = this.a;
        if (df1Var instanceof zhl) {
            ((zhl) df1Var).l0(((nqw) this.d).getValue());
        }
        p(0L);
        ((nqw) ((uhl) df1Var.c)).setValue(Boolean.FALSE);
        SnapshotStateList snapshotStateList = this.j;
        int size = snapshotStateList.size();
        for (int i = 0; i < size; i++) {
            ((pp00) snapshotStateList.get(i)).k();
        }
    }

    public final void l(float f) {
        SnapshotStateList snapshotStateList = this.i;
        int size = snapshotStateList.size();
        for (int i = 0; i < size; i++) {
            ip00 ip00Var = (ip00) snapshotStateList.get(i);
            ip00Var.getClass();
            if (f == -4.0f || f == -5.0f) {
                aey aeyVar = ip00Var.g;
                if (aeyVar != null) {
                    ip00Var.c().a(aeyVar.c);
                    ip00Var.f = null;
                    ip00Var.g = null;
                }
                Object obj = f == -4.0f ? ip00Var.c().d : ip00Var.c().c;
                ip00Var.c().a(obj);
                ip00Var.c().i(obj);
                ip00Var.f(obj);
                ip00Var.m.h(ip00Var.c().e());
            } else {
                ip00Var.i.h(f);
            }
        }
        SnapshotStateList snapshotStateList2 = this.j;
        int size2 = snapshotStateList2.size();
        for (int i2 = 0; i2 < size2; i2++) {
            ((pp00) snapshotStateList2.get(i2)).l(f);
        }
    }

    public final void m(Object obj, Object obj2) {
        this.g.h(Long.MIN_VALUE);
        df1 df1Var = this.a;
        ((nqw) ((uhl) df1Var.c)).setValue(Boolean.FALSE);
        boolean zI = i();
        uhl uhlVar = this.d;
        if (!zI || !Intrinsics.f(df1Var.j0(), obj) || !Intrinsics.f(((nqw) uhlVar).getValue(), obj2)) {
            if (!Intrinsics.f(df1Var.j0(), obj) && (df1Var instanceof zhl)) {
                ((zhl) df1Var).l0(obj);
            }
            ((nqw) uhlVar).setValue(obj2);
            ((nqw) this.k).setValue(Boolean.TRUE);
            ((nqw) this.e).setValue(new hp00(obj, obj2));
        }
        SnapshotStateList snapshotStateList = this.j;
        int size = snapshotStateList.size();
        for (int i = 0; i < size; i++) {
            pp00 pp00Var = (pp00) snapshotStateList.get(i);
            pp00Var.getClass();
            if (pp00Var.i()) {
                pp00Var.m(pp00Var.a.j0(), ((nqw) pp00Var.d).getValue());
            }
        }
        SnapshotStateList snapshotStateList2 = this.i;
        int size2 = snapshotStateList2.size();
        for (int i2 = 0; i2 < size2; i2++) {
            ((ip00) snapshotStateList2.get(i2)).e(0L);
        }
    }

    public final void n(long j) {
        jqw jqwVar = this.g;
        if (jqwVar.g() == Long.MIN_VALUE) {
            jqwVar.h(j);
        }
        p(j);
        ((nqw) this.h).setValue(Boolean.FALSE);
        SnapshotStateList snapshotStateList = this.i;
        int size = snapshotStateList.size();
        for (int i = 0; i < size; i++) {
            ((ip00) snapshotStateList.get(i)).e(j);
        }
        SnapshotStateList snapshotStateList2 = this.j;
        int size2 = snapshotStateList2.size();
        for (int i2 = 0; i2 < size2; i2++) {
            pp00 pp00Var = (pp00) snapshotStateList2.get(i2);
            if (!Intrinsics.f(((nqw) pp00Var.d).getValue(), pp00Var.a.j0())) {
                pp00Var.n(j);
            }
        }
    }

    public final void o(zav zavVar) {
        SnapshotStateList snapshotStateList = this.i;
        int size = snapshotStateList.size();
        for (int i = 0; i < size; i++) {
            ip00 ip00Var = (ip00) snapshotStateList.get(i);
            uhl uhlVar = ip00Var.k;
            if (!Intrinsics.f(ip00Var.c().c, ip00Var.c().d)) {
                ip00Var.g = ip00Var.c();
                ip00Var.f = zavVar;
            }
            nqw nqwVar = (nqw) uhlVar;
            ((nqw) ip00Var.e).setValue(new aey(ip00Var.o, ip00Var.b, nqwVar.getValue(), nqwVar.getValue(), ip00Var.l.c()));
            ip00Var.m.h(ip00Var.c().e());
            ip00Var.j = true;
        }
        SnapshotStateList snapshotStateList2 = this.j;
        int size2 = snapshotStateList2.size();
        for (int i2 = 0; i2 < size2; i2++) {
            ((pp00) snapshotStateList2.get(i2)).o(zavVar);
        }
    }

    public final void p(long j) {
        if (this.b == null) {
            this.f.h(j);
        }
    }

    public final void q() {
        aey aeyVar;
        SnapshotStateList snapshotStateList = this.i;
        int size = snapshotStateList.size();
        for (int i = 0; i < size; i++) {
            ip00 ip00Var = (ip00) snapshotStateList.get(i);
            zav zavVar = ip00Var.f;
            if (zavVar != null && (aeyVar = ip00Var.g) != null) {
                long jC = gmk.c(zavVar.a() * ((double) zavVar.b()));
                Object objG = aeyVar.g(jC);
                if (ip00Var.j) {
                    ip00Var.c().i(objG);
                }
                ip00Var.c().a(objG);
                ip00Var.m.h(ip00Var.c().e());
                if (ip00Var.d() == -2.0f || ip00Var.j) {
                    ip00Var.f(objG);
                } else {
                    ip00Var.e(ip00Var.p.e());
                }
                if (jC >= zavVar.a()) {
                    ip00Var.f = null;
                    ip00Var.g = null;
                } else {
                    zavVar.c();
                }
            }
        }
        SnapshotStateList snapshotStateList2 = this.j;
        int size2 = snapshotStateList2.size();
        for (int i2 = 0; i2 < size2; i2++) {
            ((pp00) snapshotStateList2.get(i2)).q();
        }
    }

    public final void r(Object obj) {
        uhl uhlVar = this.d;
        nqw nqwVar = (nqw) uhlVar;
        if (Intrinsics.f(nqwVar.getValue(), obj)) {
            return;
        }
        ((nqw) this.e).setValue(new hp00(nqwVar.getValue(), obj));
        df1 df1Var = this.a;
        if (!Intrinsics.f(df1Var.j0(), nqwVar.getValue())) {
            df1Var.l0(nqwVar.getValue());
        }
        ((nqw) uhlVar).setValue(obj);
        if (!h()) {
            ((nqw) this.h).setValue(Boolean.TRUE);
        }
        SnapshotStateList snapshotStateList = this.i;
        int size = snapshotStateList.size();
        for (int i = 0; i < size; i++) {
            ((ip00) snapshotStateList.get(i)).i.h(-2.0f);
        }
    }

    public final String toString() {
        SnapshotStateList snapshotStateList = this.i;
        int size = snapshotStateList.size();
        String str = "Transition animation values: ";
        for (int i = 0; i < size; i++) {
            str = str + ((ip00) snapshotStateList.get(i)) + ", ";
        }
        return str;
    }
}
