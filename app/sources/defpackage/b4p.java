package defpackage;

import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class b4p implements Function2 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ wkg c;
    public final /* synthetic */ Function1 d;

    public /* synthetic */ b4p(wkg wkgVar, Function1 function1, int i) {
        this.b = (byte) 2;
        this.c = wkgVar;
        this.d = function1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        Function1 function1 = this.d;
        wkg wkgVar = this.c;
        byte b2 = 1;
        switch (b) {
            case 0:
                rk5 rk5Var = (rk5) obj;
                int iIntValue = ((Integer) obj2).intValue();
                wce wceVar = (wce) rk5Var;
                if (wceVar.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                    ml6.n(szr.K(-1713218472, wceVar, new b4p(wkgVar, function1, b2)), wceVar, 6);
                } else {
                    wceVar.w0();
                }
                break;
            case 1:
                rk5 rk5Var2 = (rk5) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                wce wceVar2 = (wce) rk5Var2;
                if (wceVar2.t0(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    vlf vlfVar = vlf.u;
                    woy woyVar = new woy(((qkg) wkgVar).b);
                    uiy uiyVar = uiy.Size200;
                    mx8 mx8Var = zfx.a;
                    o29 o29Var = o29.d;
                    boolean zH = wceVar2.h(function1);
                    Object objO0 = wceVar2.o0();
                    if (zH || objO0 == qk5.a) {
                        objO0 = new de(function1, (byte) 28);
                        wceVar2.R0(objO0);
                    }
                    vlfVar.z(woyVar, uiyVar, null, o29Var, null, 0, 0, (Function2) objO0, null, null, wceVar2, 48, 1908);
                } else {
                    wceVar2.w0();
                }
                break;
            case 2:
                ((Integer) obj2).getClass();
                x9j.j(wkgVar, function1, (rk5) obj, p45.i0(1));
                break;
            case 3:
                rk5 rk5Var3 = (rk5) obj;
                int iIntValue3 = ((Integer) obj2).intValue();
                wce wceVar3 = (wce) rk5Var3;
                if (wceVar3.t0(1 & iIntValue3, (iIntValue3 & 3) != 2)) {
                    shj.d(((qkg) wkgVar).b, function1, wceVar3, 0);
                } else {
                    wceVar3.w0();
                }
                break;
            default:
                rk5 rk5Var4 = (rk5) obj;
                int iIntValue4 = ((Integer) obj2).intValue();
                wce wceVar4 = (wce) rk5Var4;
                if (wceVar4.t0(1 & iIntValue4, (iIntValue4 & 3) != 2)) {
                    ukg ukgVar = (ukg) wkgVar;
                    shj.o(ukgVar.b, function1, (fdi) CollectionsKt.firstOrNull(ukgVar.d), wceVar4, 0);
                } else {
                    wceVar4.w0();
                }
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ b4p(wkg wkgVar, Function1 function1, byte b) {
        this.b = b;
        this.c = wkgVar;
        this.d = function1;
    }
}
