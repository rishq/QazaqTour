package defpackage;

import com.qazaqtour.qazaqtour.R;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class v9b implements y3e {
    public final /* synthetic */ byte b;
    public final /* synthetic */ uhl c;
    public final /* synthetic */ Function1 d;

    public /* synthetic */ v9b(uhl uhlVar, Function1 function1) {
        this.b = (byte) 1;
        this.c = uhlVar;
        this.d = function1;
    }

    @Override // defpackage.y3e
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        byte b = this.b;
        pk5 pk5Var = qk5.a;
        l7l l7lVar = l7l.b;
        uhl uhlVar = this.c;
        Function1 function1 = this.d;
        switch (b) {
            case 0:
                rk5 rk5Var = (rk5) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                ((od1) obj).getClass();
                wce wceVar = (wce) rk5Var;
                if (wceVar.t0(iIntValue & 1, (iIntValue & 17) != 16)) {
                    Unit unit = Unit.a;
                    boolean zH = wceVar.h(function1);
                    Object objO0 = wceVar.o0();
                    if (zH || objO0 == pk5Var) {
                        objO0 = new hv1((byte) 4, null, function1);
                        wceVar.R0(objO0);
                    }
                    isg.k(wceVar, unit, (Function2) objO0);
                    e3o e3oVar = e3o.u;
                    bpy bpyVar = new bpy(R.string.download_area_educational_move_the_map);
                    bpy bpyVar2 = new bpy(R.string.download_area_got_it);
                    nwy nwyVar = nwy.b;
                    Object objO1 = wceVar.o0();
                    if (objO1 == pk5Var) {
                        objO1 = new ki7(uhlVar, (byte) 9);
                        wceVar.R0(objO1);
                    }
                    Function0 function0 = (Function0) objO1;
                    Object objO2 = wceVar.o0();
                    if (objO2 == pk5Var) {
                        objO2 = new ki7(uhlVar, (byte) 7);
                        wceVar.R0(objO2);
                    }
                    e3oVar.g(bpyVar, function0, null, null, null, null, bpyVar2, null, nwyVar, (Function0) objO2, null, false, wceVar, 905969712, 0, 3260);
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
                    gso gsoVar = (gso) uhlVar.getValue();
                    if (gsoVar == null) {
                        wceVar2.F0(-1824234215);
                        wceVar2.w(false);
                    } else {
                        wceVar2.F0(-1824234214);
                        ghj.h(gsoVar, function1, ut3.G0(ut3.J0(o41.O(l7lVar), 0.0f, 0.0f, 0.0f, y29.E, 7), y29.C, y29.A), wceVar2, 0);
                        wceVar2.w(false);
                    }
                } else {
                    wceVar2.w0();
                }
                break;
            default:
                rk5 rk5Var3 = (rk5) obj2;
                int iIntValue3 = ((Integer) obj3).intValue();
                ((y05) obj).getClass();
                wce wceVar3 = (wce) rk5Var3;
                if (wceVar3.t0(iIntValue3 & 1, (iIntValue3 & 17) != 16)) {
                    for (irr irrVar : irr.getEntries()) {
                        o7l o7lVarE = phw.e(l7lVar, 1.0f);
                        boolean zH2 = wceVar3.h(function1) | wceVar3.f(irrVar.ordinal());
                        Object objO3 = wceVar3.o0();
                        if (zH2 || objO3 == pk5Var) {
                            objO3 = new ijd(function1, irrVar, uhlVar, (byte) 29);
                            wceVar3.R0(objO3);
                        }
                        k71.b((Function0) objO3, o7lVarE, false, null, null, szr.K(1280111882, wceVar3, new pqg((Object) irrVar, (byte) 22)), wceVar3, 196656, 28);
                    }
                } else {
                    wceVar3.w0();
                }
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ v9b(Function1 function1, uhl uhlVar, byte b) {
        this.b = b;
        this.d = function1;
        this.c = uhlVar;
    }
}
