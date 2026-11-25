package defpackage;

import androidx.compose.foundation.b;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.RandomAccess;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ay2 implements y3e {
    public final /* synthetic */ byte b;
    public final /* synthetic */ uhl c;

    public /* synthetic */ ay2(uhl uhlVar, byte b) {
        this.b = b;
        this.c = uhlVar;
    }

    @Override // defpackage.y3e
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        k7i k7iVar;
        byte b = this.b;
        pk5 pk5Var = qk5.a;
        uhl uhlVar = this.c;
        switch (b) {
            case 0:
                nnl nnlVar = (nnl) obj;
                rk5 rk5Var = (rk5) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                if ((iIntValue & 6) == 0) {
                    iIntValue |= ((wce) rk5Var).h(nnlVar) ? 4 : 2;
                }
                wce wceVar = (wce) rk5Var;
                if (wceVar.t0(iIntValue & 1, (iIntValue & 19) != 18)) {
                    List list = (List) uhlVar.getValue();
                    boolean z = (iIntValue & 14) == 4;
                    Object objO0 = wceVar.o0();
                    if (z || objO0 == pk5Var) {
                        objO0 = new w1(nnlVar, (byte) 15);
                        wceVar.R0(objO0);
                    }
                    Function1 function1 = (Function1) objO0;
                    if (list instanceof RandomAccess) {
                        int size = list.size();
                        int i = 0;
                        while (true) {
                            if (i >= size) {
                                k7iVar = k7i.CREATED;
                            } else if (((Boolean) function1.invoke(list.get(i))).booleanValue()) {
                                k7iVar = k7i.RESUMED;
                            } else {
                                i++;
                            }
                        }
                    } else {
                        List list2 = list;
                        if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                            Iterator it = list2.iterator();
                            while (true) {
                                if (it.hasNext()) {
                                    if (((Boolean) function1.invoke(it.next())).booleanValue()) {
                                        k7iVar = k7i.RESUMED;
                                    }
                                }
                            }
                        }
                        k7iVar = k7i.CREATED;
                    }
                    isg.b(s5j.a.a(shj.U(k7iVar, wceVar)), szr.K(-1713684244, wceVar, new by2(nnlVar, (byte) 0)), wceVar, 56);
                } else {
                    wceVar.w0();
                }
                break;
            case 1:
                rk5 rk5Var2 = (rk5) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                ((od1) obj).getClass();
                wce wceVar2 = (wce) rk5Var2;
                if (wceVar2.t0(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                    o7l o7lVarD = phw.d(l7l.b, 1.0f);
                    Object objO1 = wceVar2.o0();
                    if (objO1 == pk5Var) {
                        objO1 = u.d(wceVar2);
                    }
                    lgl lglVar = (lgl) objO1;
                    Object objO2 = wceVar2.o0();
                    if (objO2 == pk5Var) {
                        objO2 = new dmf(uhlVar, (byte) 8);
                        wceVar2.R0(objO2);
                    }
                    o7l o7lVarB = b.b(o7lVarD, lglVar, null, false, null, null, (Function0) objO2, 28);
                    mx8 mx8Var = zfx.a;
                    o7l o7lVarN = yg8.n(o7lVarB, x19.d.d(wceVar2), bb20.k);
                    mok mokVarC = rj3.c(jy9.c, false);
                    int iHashCode = Long.hashCode(wceVar2.T);
                    q2q q2qVarP = wceVar2.p();
                    o7l o7lVarF = e78.F(wceVar2, o7lVarN);
                    jk5.j0.getClass();
                    vuh vuhVar = ik5.b;
                    wceVar2.J0();
                    if (wceVar2.S) {
                        wceVar2.o(vuhVar);
                    } else {
                        wceVar2.U0();
                    }
                    h7z.f(wceVar2, mokVarC, ik5.g);
                    h7z.f(wceVar2, q2qVarP, ik5.f);
                    h7z.b(wceVar2, Integer.valueOf(iHashCode), ik5.j);
                    h7z.e(wceVar2, ik5.k);
                    h7z.f(wceVar2, o7lVarF, ik5.d);
                    wceVar2.w(true);
                } else {
                    wceVar2.w0();
                }
                break;
            case 2:
                rk5 rk5Var3 = (rk5) obj2;
                int iIntValue3 = ((Integer) obj3).intValue();
                ((s6w) obj).getClass();
                wce wceVar3 = (wce) rk5Var3;
                if (wceVar3.t0(iIntValue3 & 1, (iIntValue3 & 17) != 16)) {
                    Object objO3 = wceVar3.o0();
                    if (objO3 == pk5Var) {
                        objO3 = new dmf(uhlVar, (byte) 15);
                        wceVar3.R0(objO3);
                    }
                    e9j.c(48, 1, wceVar3, null, (Function0) objO3);
                } else {
                    wceVar3.w0();
                }
                break;
            default:
                rk5 rk5Var4 = (rk5) obj2;
                int iIntValue4 = ((Integer) obj3).intValue();
                ((how) obj).getClass();
                wce wceVar4 = (wce) rk5Var4;
                if (wceVar4.t0(iIntValue4 & 1, (iIntValue4 & 17) != 16)) {
                    b200 b200Var = (b200) uhlVar.getValue();
                    if (b200Var == null) {
                        wceVar4.F0(1895935709);
                        wceVar4.w(false);
                    } else {
                        wceVar4.F0(1895935710);
                        e3o e3oVar = e3o.u;
                        o7l o7lVarJ0 = ut3.J0(l7l.b, 0.0f, 0.0f, 0.0f, b200Var.e, 7);
                        cpy cpyVar = b200Var.a;
                        x8g x8gVar = b200Var.b;
                        e9g e9gVar = b200Var.c;
                        c39 c39Var = c39.LONG;
                        Object objO4 = wceVar4.o0();
                        if (objO4 == pk5Var) {
                            objO4 = new b000(uhlVar, (byte) 2);
                            wceVar4.R0(objO4);
                        }
                        e3oVar.g(cpyVar, (Function0) objO4, o7lVarJ0, c39Var, x8gVar, e9gVar, null, null, null, null, null, false, wceVar4, 3120, 0, 4032);
                        wceVar4.w(false);
                    }
                } else {
                    wceVar4.w0();
                }
                break;
        }
        return Unit.a;
    }
}
