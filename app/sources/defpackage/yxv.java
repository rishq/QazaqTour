package defpackage;

import com.alltrails.alltrails.ui.sharing.ShareActivity;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class yxv implements Function2 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ ShareActivity c;
    public final /* synthetic */ w5x d;

    public /* synthetic */ yxv(ShareActivity shareActivity, w5x w5xVar, byte b) {
        this.b = b;
        this.c = shareActivity;
        this.d = w5xVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        pk5 pk5Var = qk5.a;
        w5x w5xVar = this.d;
        ShareActivity shareActivity = this.c;
        switch (b) {
            case 0:
                rk5 rk5Var = (rk5) obj;
                int iIntValue = ((Integer) obj2).intValue();
                int i = ShareActivity.I;
                wce wceVar = (wce) rk5Var;
                if (wceVar.t0(1 & iIntValue, (iIntValue & 3) != 2)) {
                    rk00 rk00Var = (rk00) w5xVar.getValue();
                    ok00 ok00Var = (ok00) shareActivity.C.getValue();
                    boolean zJ = wceVar.j(ok00Var);
                    Object objO0 = wceVar.o0();
                    if (zJ || objO0 == pk5Var) {
                        objO0 = new esu(1, ok00Var, ok00.class, "onEvent", "onEvent(Lcom/alltrails/infra/file/sharing/ui/model/ShareScreenEvent;)V", 0, (byte) 11);
                        wceVar.R0(objO0);
                    }
                    bti.E(rk00Var, (Function1) ((dfh) objO0), wceVar, 0);
                } else {
                    wceVar.w0();
                }
                break;
            case 1:
                rk5 rk5Var2 = (rk5) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                int i2 = ShareActivity.I;
                wce wceVar2 = (wce) rk5Var2;
                if (wceVar2.t0(1 & iIntValue2, (iIntValue2 & 3) != 2)) {
                    l3w l3wVar = ((u1x) w5xVar.getValue()).b;
                    t1x t1xVar = (t1x) shareActivity.F.getValue();
                    boolean zJ2 = wceVar2.j(t1xVar);
                    Object objO1 = wceVar2.o0();
                    if (zJ2 || objO1 == pk5Var) {
                        esu esuVar = new esu(1, t1xVar, t1x.class, "onEvent", "onEvent(Lcom/alltrails/infra/file/sharing/ui/model/ShareScreenEvent;)V", 0, (byte) 10);
                        wceVar2.R0(esuVar);
                        objO1 = esuVar;
                    }
                    Function1 function1 = (Function1) ((dfh) objO1);
                    boolean zH = wceVar2.h(w5xVar);
                    Object objO2 = wceVar2.o0();
                    if (zH || objO2 == pk5Var) {
                        objO2 = new u03(w5xVar, (byte) 19);
                        wceVar2.R0(objO2);
                    }
                    vzd.i(l3wVar, function1, (Function1) objO2, szr.K(-849971333, wceVar2, new cqh(w5xVar, (byte) 2)), wceVar2, 24576);
                } else {
                    wceVar2.w0();
                }
                break;
            case 2:
                rk5 rk5Var3 = (rk5) obj;
                int iIntValue3 = ((Integer) obj2).intValue();
                int i3 = ShareActivity.I;
                wce wceVar3 = (wce) rk5Var3;
                if (wceVar3.t0(iIntValue3 & 1, (iIntValue3 & 3) != 2)) {
                    c8j.y(szr.K(-1087515742, wceVar3, new yxv(shareActivity, w5xVar, (byte) 3)), wceVar3, 6);
                } else {
                    wceVar3.w0();
                }
                break;
            default:
                rk5 rk5Var4 = (rk5) obj;
                int iIntValue4 = ((Integer) obj2).intValue();
                int i4 = ShareActivity.I;
                wce wceVar4 = (wce) rk5Var4;
                if (wceVar4.t0(iIntValue4 & 1, (iIntValue4 & 3) != 2)) {
                    l3w l3wVar2 = ((nf4) w5xVar.getValue()).b;
                    mf4 mf4Var = (mf4) shareActivity.G.getValue();
                    boolean zJ3 = wceVar4.j(mf4Var);
                    Object objO3 = wceVar4.o0();
                    if (zJ3 || objO3 == pk5Var) {
                        esu esuVar2 = new esu(1, mf4Var, mf4.class, "onEvent", "onEvent(Lcom/alltrails/infra/file/sharing/ui/model/ShareScreenEvent;)V", 0, (byte) 9);
                        wceVar4.R0(esuVar2);
                        objO3 = esuVar2;
                    }
                    Function1 function2 = (Function1) ((dfh) objO3);
                    boolean zH2 = wceVar4.h(w5xVar);
                    Object objO4 = wceVar4.o0();
                    if (zH2 || objO4 == pk5Var) {
                        objO4 = new u03(w5xVar, (byte) 18);
                        wceVar4.R0(objO4);
                    }
                    vzd.i(l3wVar2, function2, (Function1) objO4, szr.K(1971702423, wceVar4, new cqh(w5xVar, (byte) 1)), wceVar4, 24576);
                } else {
                    wceVar4.w0();
                }
                break;
        }
        return Unit.a;
    }
}
