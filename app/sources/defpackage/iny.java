package defpackage;

import androidx.compose.runtime.b;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import ch.qos.logback.classic.Level;
import ch.qos.logback.core.net.SyslogConstants;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class iny {
    public final uhl a = b.d(null, vlf.t);
    public vf1 b;
    public final SnapshotStateList c;

    public iny(vf1 vf1Var) {
        fmy fmyVar = new fmy((byte) 2);
        vf1Var.getClass();
        tf1 tf1Var = new tf1(vf1Var);
        ArrayList arrayList = tf1Var.d;
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            List list = (List) fmyVar.invoke(((sf1) arrayList.get(i)).a(Level.ALL_INT));
            ArrayList arrayList3 = new ArrayList(list.size());
            int size2 = list.size();
            for (int i2 = 0; i2 < size2; i2++) {
                uf1 uf1Var = (uf1) list.get(i2);
                arrayList3.add(new sf1(uf1Var.b, uf1Var.c, uf1Var.a, uf1Var.d));
            }
            oz4.w(arrayList2, arrayList3);
        }
        arrayList.clear();
        arrayList.addAll(arrayList2);
        this.b = tf1Var.i();
        this.c = new SnapshotStateList();
    }

    public static uf1 c(uf1 uf1Var, eny enyVar) {
        tel telVar = enyVar.b;
        int iC = telVar.c(telVar.f - 1, false);
        if (uf1Var.b < iC) {
            return uf1.a(uf1Var, null, Math.min(uf1Var.c, iC), 11);
        }
        return null;
    }

    public final void a(rk5 rk5Var, int i) {
        boolean z;
        boolean z2;
        Object obj;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1154651354);
        char c = 2;
        int i2 = (wceVar.j(this) ? 4 : 2) | i;
        boolean z3 = false;
        if (wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            ea1 ea1Var = (ea1) wceVar.n(lm5.s);
            vf1 vf1Var = this.b;
            List listA = vf1Var.a(vf1Var.c.length());
            int size = listA.size();
            int i3 = 0;
            while (i3 < size) {
                uf1 uf1Var = (uf1) listA.get(i3);
                int i4 = uf1Var.b;
                Object obj2 = uf1Var.a;
                if (i4 != uf1Var.c) {
                    wceVar.F0(725478935);
                    Object objO0 = wceVar.o0();
                    pk5 pk5Var = qk5.a;
                    Object objD = objO0;
                    if (objO0 == pk5Var) {
                        objD = u.d(wceVar);
                    }
                    lgl lglVar = (lgl) objD;
                    o7l o7lVarZ = ln1.Z(l7l.b, new mdw((Object) this, (Object) uf1Var, (byte) 18));
                    Object objO1 = wceVar.o0();
                    if (objO1 == pk5Var) {
                        z2 = true;
                        fmy fmyVar = new fmy((byte) 3);
                        wceVar.R0(fmyVar);
                        obj = fmyVar;
                    } else {
                        z2 = true;
                        obj = objO1;
                    }
                    o7l o7lVarZ2 = cn3.Z(yhv.c(o7lVarZ, z3, (Function1) obj).d(new vny(new qoi(this, uf1Var, (byte) 28))), lglVar);
                    qsq.a.getClass();
                    o7l o7lVarP = j740.P(o7lVarZ2, hzg.f);
                    boolean zJ = wceVar.j(this) | wceVar.h(uf1Var) | wceVar.j(ea1Var);
                    Object objO2 = wceVar.o0();
                    Object obj3 = objO2;
                    if (zJ || objO2 == pk5Var) {
                        hny hnyVar = new hny(this, uf1Var, ea1Var);
                        wceVar.R0(hnyVar);
                        obj3 = hnyVar;
                    }
                    rj3.a(androidx.compose.foundation.b.d(o7lVarP, lglVar, (Function0) obj3), wceVar, 0);
                    idi idiVar = (idi) obj2;
                    jny jnyVarB = idiVar.b();
                    if (jnyVarB == null || (jnyVarB.a == null && jnyVarB.b == null && jnyVarB.c == null && jnyVarB.d == null)) {
                        z = false;
                        wceVar.F0(728331710);
                        wceVar.w(false);
                    } else {
                        wceVar.F0(726303039);
                        Object objO3 = wceVar.o0();
                        Object obj4 = objO3;
                        if (objO3 == pk5Var) {
                            udi udiVar = new udi(lglVar);
                            wceVar.R0(udiVar);
                            obj4 = udiVar;
                        }
                        udi udiVar2 = (udi) obj4;
                        Unit unit = Unit.a;
                        Object objO4 = wceVar.o0();
                        boolean z4 = false;
                        Object obj5 = objO4;
                        if (objO4 == pk5Var) {
                            egt egtVar = new egt(udiVar2, z4 ? 1 : 0, (byte) 29);
                            wceVar.R0(egtVar);
                            obj5 = egtVar;
                        }
                        isg.k(wceVar, unit, (Function2) obj5);
                        hqw hqwVar = udiVar2.b;
                        hqw hqwVar2 = udiVar2.b;
                        Boolean boolValueOf = Boolean.valueOf((hqwVar.g() & 2) != 0 ? z2 : false);
                        Boolean boolValueOf2 = Boolean.valueOf((hqwVar2.g() & 1) != 0 ? z2 : false);
                        Boolean boolValueOf3 = Boolean.valueOf((hqwVar2.g() & 4) != 0 ? z2 : false);
                        jny jnyVarB2 = idiVar.b();
                        nvw nvwVar = jnyVarB2 != null ? jnyVarB2.a : null;
                        jny jnyVarB3 = idiVar.b();
                        nvw nvwVar2 = jnyVarB3 != null ? jnyVarB3.b : null;
                        jny jnyVarB4 = idiVar.b();
                        nvw nvwVar3 = jnyVarB4 != null ? jnyVarB4.c : null;
                        jny jnyVarB5 = idiVar.b();
                        Object[] objArr = {boolValueOf, boolValueOf2, boolValueOf3, nvwVar, nvwVar2, nvwVar3, jnyVarB5 != null ? jnyVarB5.d : null};
                        boolean zJ2 = wceVar.j(this) | wceVar.h(uf1Var);
                        Object objO5 = wceVar.o0();
                        Object obj6 = objO5;
                        if (zJ2 || objO5 == pk5Var) {
                            mdw mdwVar = new mdw(this, uf1Var, udiVar2);
                            wceVar.R0(mdwVar);
                            obj6 = mdwVar;
                        }
                        b(objArr, (Function1) obj6, wceVar, (i2 << 6) & 896);
                        z = false;
                        wceVar.w(false);
                    }
                    wceVar.w(z);
                } else {
                    z = z3;
                    wceVar.F0(728345598);
                    wceVar.w(z);
                }
                i3++;
                z3 = z;
                c = c;
            }
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new r1x(this, i, (byte) 19);
        }
    }

    public final void b(Object[] objArr, Function1 function1, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-2083052099);
        int i2 = (i & 48) == 0 ? (wceVar.j(function1) ? 32 : 16) | i : i;
        if ((i & 384) == 0) {
            i2 |= wceVar.j(this) ? 256 : 128;
        }
        wceVar.A0(-358306546, Integer.valueOf(objArr.length));
        int i3 = i2 | (wceVar.f(objArr.length) ? 4 : 0);
        for (Object obj : objArr) {
            i3 |= wceVar.j(obj) ? 4 : 0;
        }
        wceVar.w(false);
        if ((i3 & 14) == 0) {
            i3 |= 2;
        }
        byte b = 1;
        if (wceVar.t0(i3 & 1, (i3 & 147) != 146)) {
            lb1 lb1Var = new lb1(2);
            lb1Var.c(function1);
            lb1Var.g(objArr);
            ArrayList arrayList = lb1Var.b;
            Object[] array = arrayList.toArray(new Object[arrayList.size()]);
            boolean zJ = wceVar.j(this) | ((i3 & SyslogConstants.LOG_ALERT) == 32);
            Object objO0 = wceVar.o0();
            if (zJ || objO0 == qk5.a) {
                objO0 = new t83(this, function1, b);
                wceVar.R0(objO0);
            }
            isg.g(array, (Function1) objO0, wceVar);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new let((Object) this, (Object) objArr, (Object) function1, i, (byte) 24);
        }
    }
}
