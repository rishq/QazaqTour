package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class wjb implements y3e {
    public final /* synthetic */ byte b = 0;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ Object h;

    public /* synthetic */ wjb(List list, gdb gdbVar, boolean z, Function0 function0, Function0 function1, ekb ekbVar) {
        this.d = list;
        this.e = gdbVar;
        this.c = z;
        this.f = function0;
        this.g = function1;
        this.h = ekbVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.y3e
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        byte b = this.b;
        l7l l7lVar = l7l.b;
        pk5 pk5Var = qk5.a;
        Object obj4 = this.h;
        Object obj5 = this.g;
        Object obj6 = this.f;
        Object obj7 = this.e;
        Object obj8 = this.d;
        Object[] objArr = 0;
        switch (b) {
            case 0:
                List list = (List) obj8;
                gdb gdbVar = (gdb) obj7;
                Function0 function0 = (Function0) obj6;
                Function0 function1 = (Function0) obj5;
                ekb ekbVar = (ekb) obj4;
                rk5 rk5Var = (rk5) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                ((exh) obj).getClass();
                wce wceVar = (wce) rk5Var;
                if (wceVar.t0(iIntValue & 1, (iIntValue & 17) != 16)) {
                    o7l o7lVarJ0 = ut3.J0(phw.e(phw.v(l7lVar, 3), 1.0f), 0.0f, 0.0f, 0.0f, y29.H, 7);
                    List list2 = list;
                    ArrayList arrayList = new ArrayList(jz4.q(10, list2));
                    Iterator it = list2.iterator();
                    while (it.hasNext()) {
                        arrayList.add(((v0o) it.next()).a);
                    }
                    boolean zJ = wceVar.j(ekbVar);
                    Object objO0 = wceVar.o0();
                    if (zJ || objO0 == pk5Var) {
                        objO0 = new kjb(ekbVar, (byte) 1);
                        wceVar.R0(objO0);
                    }
                    szi.o(arrayList, gdbVar, this.c, function0, function1, (Function1) objO0, o7lVarJ0, wceVar, 0);
                } else {
                    wceVar.w0();
                }
                break;
            case 1:
                Function1 function2 = (Function1) obj8;
                e0n e0nVar = (e0n) obj7;
                f0n f0nVar = (f0n) obj6;
                c0n c0nVar = (c0n) obj5;
                d0n d0nVar = (d0n) obj4;
                rk5 rk5Var2 = (rk5) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                ((y05) obj).getClass();
                wce wceVar2 = (wce) rk5Var2;
                if (wceVar2.t0(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                    apy apyVar = new apy("Show Bandwidth Overlay");
                    boolean zH = wceVar2.h(function2);
                    Object objO1 = wceVar2.o0();
                    if (zH || objO1 == pk5Var) {
                        objO1 = new g5m(function2, (byte) 18);
                        wceVar2.R0(objO1);
                    }
                    syi.p(apyVar, this.c, (Function1) objO1, null, wceVar2, 0, 8);
                    fzm.d(e0nVar, function2, wceVar2, 0);
                    syi.l(new apy("Network Tier Override"), null, false, false, szr.K(-930873990, wceVar2, new czm(f0nVar, function2)), wceVar2, 24960, 10);
                    syi.l(new apy("Satellite Tools"), null, false, false, si3.d, wceVar2, 24960, 10);
                    syi.l(new apy("Bandwidth Tools"), null, false, false, szr.K(1015157570, wceVar2, new w5l(c0nVar, (byte) 12)), wceVar2, 24960, 10);
                    syi.l(new apy("Api Switcher"), null, true, false, szr.K(-1482359263, wceVar2, new dzm(d0nVar, function2, (byte) (objArr == true ? 1 : 0))), wceVar2, 24960, 10);
                } else {
                    wceVar2.w0();
                }
                break;
            default:
                Set set = (Set) obj8;
                iit iitVar = (iit) obj7;
                iit iitVar2 = (iit) obj6;
                wrr wrrVar = (wrr) obj5;
                s80 s80Var = (s80) obj4;
                exh exhVar = (exh) obj;
                rk5 rk5Var3 = (rk5) obj2;
                int iIntValue3 = ((Integer) obj3).intValue();
                exhVar.getClass();
                if ((iIntValue3 & 6) == 0) {
                    iIntValue3 |= ((wce) rk5Var3).h(exhVar) ? 4 : 2;
                }
                wce wceVar3 = (wce) rk5Var3;
                if (wceVar3.t0(iIntValue3 & 1, (iIntValue3 & 19) != 18)) {
                    o7l o7lVarA = exh.a(exhVar, l7lVar, null, 7);
                    zfx.b.getClass();
                    zti.s(set, iitVar, iitVar2, wrrVar, p510.V(o7lVarA, y29.G), wceVar3, 0, 0);
                    if (this.c) {
                        wceVar3.F0(-667785426);
                        e78.d(wceVar3, phw.n(l7lVar, y29.E));
                        boolean zH2 = wceVar3.h(s80Var);
                        Object objO2 = wceVar3.o0();
                        if (zH2 || objO2 == pk5Var) {
                            objO2 = new qyn(s80Var, (byte) 17);
                            wceVar3.R0(objO2);
                        }
                        eg4.a(0, wceVar3, exh.a(exhVar, l7lVar, null, 7), (Function0) objO2);
                        wceVar3.w(false);
                    } else {
                        wceVar3.F0(-667484633);
                        wceVar3.w(false);
                    }
                } else {
                    wceVar3.w0();
                }
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ wjb(Set set, iit iitVar, iit iitVar2, wrr wrrVar, boolean z, s80 s80Var) {
        this.d = set;
        this.e = iitVar;
        this.f = iitVar2;
        this.g = wrrVar;
        this.c = z;
        this.h = s80Var;
    }

    public /* synthetic */ wjb(boolean z, Function1 function1, e0n e0nVar, f0n f0nVar, c0n c0nVar, d0n d0nVar) {
        this.c = z;
        this.d = function1;
        this.e = e0nVar;
        this.f = f0nVar;
        this.g = c0nVar;
        this.h = d0nVar;
    }
}
