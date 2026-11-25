package defpackage;

import com.alltrails.alltrails.R;
import com.mapbox.maps.MapView;
import com.mapbox.maps.MapboxMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class j37 implements Function2 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Function1 c;
    public final /* synthetic */ uhl d;

    public /* synthetic */ j37(uhl uhlVar, Function1 function1, byte b) {
        this.b = b;
        this.d = uhlVar;
        this.c = function1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        pk5 pk5Var = qk5.a;
        l7l l7lVar = l7l.b;
        Function1 function1 = this.c;
        uhl uhlVar = this.d;
        byte b2 = 2;
        switch (b) {
            case 0:
                rk5 rk5Var = (rk5) obj;
                int iIntValue = ((Integer) obj2).intValue();
                wce wceVar = (wce) rk5Var;
                if (wceVar.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                    mx8 mx8Var = zfx.a;
                    o7l o7lVarF0 = ut3.F0(phw.e(yg8.n(l7lVar, py8.d.d(wceVar), pwt.b(4.0f)), 1.0f), 24.0f);
                    x05 x05VarA = v05.a(new j42(8.0f, true, new b31((byte) 25)), jy9.o, wceVar, 6);
                    int iHashCode = Long.hashCode(wceVar.T);
                    q2q q2qVarP = wceVar.p();
                    o7l o7lVarF = e78.F(wceVar, o7lVarF0);
                    jk5.j0.getClass();
                    vuh vuhVar = ik5.b;
                    wceVar.J0();
                    if (wceVar.S) {
                        wceVar.o(vuhVar);
                    } else {
                        wceVar.U0();
                    }
                    wa1 wa1Var = ik5.g;
                    h7z.f(wceVar, x05VarA, wa1Var);
                    wa1 wa1Var2 = ik5.f;
                    h7z.f(wceVar, q2qVarP, wa1Var2);
                    Integer numValueOf = Integer.valueOf(iHashCode);
                    wa1 wa1Var3 = ik5.j;
                    h7z.b(wceVar, numValueOf, wa1Var3);
                    qa0 qa0Var = ik5.k;
                    h7z.e(wceVar, qa0Var);
                    wa1 wa1Var4 = ik5.d;
                    h7z.f(wceVar, o7lVarF, wa1Var4);
                    vlf vlfVar = vlf.u;
                    vlfVar.y(new bpy(R.string.debug_delete_account), null, null, null, riy.Size300, null, null, 0, 0, null, wceVar, 24576, 0, 1006);
                    vlfVar.I(new bpy(R.string.debug_delete_account_message), null, null, null, null, 0, 0, null, null, null, wceVar, 0, 0, 1022);
                    idu iduVarA = hdu.a(al6.f, jy9.l, wceVar, 6);
                    int iHashCode2 = Long.hashCode(wceVar.T);
                    q2q q2qVarP2 = wceVar.p();
                    o7l o7lVarF2 = e78.F(wceVar, l7lVar);
                    wceVar.J0();
                    if (wceVar.S) {
                        wceVar.o(vuhVar);
                    } else {
                        wceVar.U0();
                    }
                    h7z.f(wceVar, iduVarA, wa1Var);
                    h7z.f(wceVar, q2qVarP2, wa1Var2);
                    u.A(iHashCode2, wceVar, wa1Var3, wceVar, qa0Var);
                    h7z.f(wceVar, o7lVarF2, wa1Var4);
                    jy9 jy9Var = jy9.r;
                    bpy bpyVar = new bpy(R.string.delete);
                    boolean zH = wceVar.h(function1);
                    Object objO0 = wceVar.o0();
                    if (zH || objO0 == pk5Var) {
                        objO0 = new kp5(function1, (byte) 4);
                        wceVar.R0(objO0);
                    }
                    jy9Var.y(bpyVar, null, (Function0) objO0, null, null, false, false, null, null, 0, 0, wceVar, 48, 4088);
                    e78.d(wceVar, phw.r(l7lVar, 8.0f));
                    bpy bpyVar2 = new bpy(R.string.cancel);
                    Object objO1 = wceVar.o0();
                    if (objO1 == pk5Var) {
                        objO1 = new k9(uhlVar, (byte) 24);
                        wceVar.R0(objO1);
                    }
                    jy9Var.y(bpyVar2, null, (Function0) objO1, null, null, false, false, null, null, 0, 0, wceVar, 432, 4088);
                    wceVar.w(true);
                    wceVar.w(true);
                } else {
                    wceVar.w0();
                }
                return Unit.a;
            case 1:
                MapView mapView = (MapView) obj2;
                ((gj9) obj).getClass();
                mapView.getClass();
                zks zksVar = new zks();
                zksVar.b = true;
                els elsVar = new els();
                MapboxMap mapboxMapDeprecated = mapView.getMapboxMapDeprecated();
                Function1 function2 = this.c;
                uhl uhlVar2 = this.d;
                mapboxMapDeprecated.getStyle(new qsj(zksVar, elsVar, function2, uhlVar2, (byte) 0));
                return new as(zksVar, mapView.getMapboxMapDeprecated().subscribeStyleLoaded(new u82(mapView, zksVar, elsVar, function2, uhlVar2, (byte) 5)), function2, (byte) 9);
            case 2:
                rk5 rk5Var2 = (rk5) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                wce wceVar2 = (wce) rk5Var2;
                if (wceVar2.t0(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    y4t y4tVar = (y4t) uhlVar.getValue();
                    if (y4tVar == null) {
                        wceVar2.F0(-1687327795);
                        wceVar2.w(false);
                    } else {
                        wceVar2.F0(-1687327794);
                        m4t.a(y4tVar, function1, cpm.c(l7lVar, wceVar2), wceVar2, 0);
                        wceVar2.w(false);
                    }
                } else {
                    wceVar2.w0();
                }
                return Unit.a;
            default:
                rk5 rk5Var3 = (rk5) obj;
                int iIntValue3 = ((Integer) obj2).intValue();
                wce wceVar3 = (wce) rk5Var3;
                if (wceVar3.t0(iIntValue3 & 1, (iIntValue3 & 3) != 2)) {
                    boolean zBooleanValue = ((Boolean) uhlVar.getValue()).booleanValue();
                    Object objO2 = wceVar3.o0();
                    if (objO2 == pk5Var) {
                        objO2 = new vyp(uhlVar, (byte) 9);
                        wceVar3.R0(objO2);
                    }
                    k71.a(zBooleanValue, (Function0) objO2, phw.i(phw.e(l7lVar, 1.0f), 0.0f, 750.0f, 1), 0L, null, null, szr.K(-1184810223, wceVar3, new v9b(function1, uhlVar, b2)), wceVar3, 1573296, 56);
                } else {
                    wceVar3.w0();
                }
                return Unit.a;
        }
    }

    public /* synthetic */ j37(Function1 function1, uhl uhlVar, byte b) {
        this.b = b;
        this.c = function1;
        this.d = uhlVar;
    }
}
