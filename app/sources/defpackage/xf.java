package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class xf implements Function2 {
    public final /* synthetic */ byte b = 0;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ o7l e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object i;
    public final /* synthetic */ Object j;
    public final /* synthetic */ Object k;
    public final /* synthetic */ Object l;

    public /* synthetic */ xf(ah ahVar, pm9 pm9Var, boolean z, boolean z2, Function1 function1, ef efVar, ef efVar2, ef efVar3, ef efVar4, o7l o7lVar, int i) {
        this.f = ahVar;
        this.g = pm9Var;
        this.c = z;
        this.d = z2;
        this.h = function1;
        this.i = efVar;
        this.j = efVar2;
        this.k = efVar3;
        this.l = efVar4;
        this.e = o7lVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        Object obj3 = this.l;
        Object obj4 = this.k;
        Object obj5 = this.j;
        Object obj6 = this.i;
        Object obj7 = this.h;
        Object obj8 = this.g;
        Object obj9 = this.f;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                zvz.a((ah) obj9, (pm9) obj8, this.c, this.d, (Function1) obj7, (ef) obj6, (ef) obj5, (ef) obj4, (ef) obj3, this.e, (rk5) obj, p45.i0(1));
                break;
            case 1:
                ((Integer) obj2).getClass();
                nat.h((o77) obj9, (o89) obj8, (h99) obj7, (nr7) obj6, (i6r) obj5, this.c, (bb9) obj4, this.d, (t77) obj3, this.e, (rk5) obj, p45.i0(134250497));
                break;
            default:
                Function0 function0 = (Function0) obj9;
                izp izpVar = (izp) obj8;
                Function1 function1 = (Function1) obj7;
                Function0 function2 = (Function0) obj6;
                Function1 function3 = (Function1) obj5;
                Function2 function4 = (Function2) obj4;
                Function0 function5 = (Function0) obj3;
                rk5 rk5Var = (rk5) obj;
                int iIntValue = ((Integer) obj2).intValue();
                wce wceVar = (wce) rk5Var;
                if (wceVar.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                    o7l o7lVarD = o41.O(phw.e(l7l.b, 1.0f)).d(this.e);
                    x05 x05VarA = v05.a(al6.d, jy9.o, wceVar, 0);
                    int iHashCode = Long.hashCode(wceVar.T);
                    q2q q2qVarP = wceVar.p();
                    o7l o7lVarF = e78.F(wceVar, o7lVarD);
                    jk5.j0.getClass();
                    vuh vuhVar = ik5.b;
                    wceVar.J0();
                    if (wceVar.S) {
                        wceVar.o(vuhVar);
                    } else {
                        wceVar.U0();
                    }
                    h7z.f(wceVar, x05VarA, ik5.g);
                    h7z.f(wceVar, q2qVarP, ik5.f);
                    h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
                    h7z.e(wceVar, ik5.k);
                    h7z.f(wceVar, o7lVarF, ik5.d);
                    boolean z = this.c;
                    if (z) {
                        wceVar.F0(2054327092);
                        e9j.o(0, wceVar, null, function0);
                    } else {
                        wceVar.F0(-740336912);
                    }
                    wceVar.w(false);
                    if (!z || this.d) {
                        wceVar.F0(-740273238);
                        d8j.m(izpVar, function1, function2, function3, function4, function5, null, wceVar, 0);
                        wceVar.w(false);
                    } else {
                        wceVar.F0(-739867696);
                        wceVar.w(false);
                    }
                    wceVar.w(true);
                } else {
                    wceVar.w0();
                }
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ xf(o77 o77Var, o89 o89Var, h99 h99Var, nr7 nr7Var, i6r i6rVar, boolean z, bb9 bb9Var, boolean z2, t77 t77Var, o7l o7lVar, int i) {
        this.f = o77Var;
        this.g = o89Var;
        this.h = h99Var;
        this.i = nr7Var;
        this.j = i6rVar;
        this.c = z;
        this.k = bb9Var;
        this.d = z2;
        this.l = t77Var;
        this.e = o7lVar;
    }

    public /* synthetic */ xf(o7l o7lVar, izp izpVar, Function0 function0, Function0 function1, Function0 function2, Function1 function3, Function1 function4, Function2 function5, boolean z, boolean z2) {
        this.e = o7lVar;
        this.c = z;
        this.f = function0;
        this.d = z2;
        this.g = izpVar;
        this.h = function3;
        this.i = function1;
        this.j = function4;
        this.k = function5;
        this.l = function2;
    }
}
