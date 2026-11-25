package defpackage;

import android.app.Activity;
import io.netty.handler.codec.http.HttpConstants;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class bwk implements Function2 {
    public final /* synthetic */ byte b = 0;
    public final /* synthetic */ rwk c;
    public final /* synthetic */ p8v d;
    public final /* synthetic */ q5z e;
    public final /* synthetic */ Activity f;
    public final /* synthetic */ xme g;

    public /* synthetic */ bwk(rwk rwkVar, p8v p8vVar, q5z q5zVar, Activity activity, xme xmeVar) {
        this.c = rwkVar;
        this.d = p8vVar;
        this.e = q5zVar;
        this.f = activity;
        this.g = xmeVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.b) {
            case 0:
                rk5 rk5Var = (rk5) obj;
                int iIntValue = ((Integer) obj2).intValue();
                wce wceVar = (wce) rk5Var;
                if (wceVar.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                    float f = y29.C;
                    rwk rwkVar = this.c;
                    p8v p8vVar = this.d;
                    q5z q5zVar = this.e;
                    gh5 gh5VarK = szr.K(1851902281, wceVar, new bwk(rwkVar, p8vVar, q5zVar, this.f, this.g));
                    int i = q5z.q;
                    c4z.b(q5zVar, null, f, 0.0f, null, gh5VarK, wceVar, 196616, 26);
                } else {
                    wceVar.w0();
                }
                break;
            default:
                rk5 rk5Var2 = (rk5) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                wce wceVar2 = (wce) rk5Var2;
                if (wceVar2.t0(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    rwk rwkVar2 = this.c;
                    uhl uhlVarU = hvo.u((g1s) rwkVar2.c.h, wceVar2, 0);
                    uhl uhlVarU2 = hvo.u(rwkVar2.g, wceVar2, 0);
                    boolean zH = wceVar2.h(rwkVar2);
                    Object objO0 = wceVar2.o0();
                    pk5 pk5Var = qk5.a;
                    if (zH || objO0 == pk5Var) {
                        objO0 = new osd(rwkVar2, (byte) 1);
                        wceVar2.R0(objO0);
                    }
                    osd osdVar = (osd) objO0;
                    owk owkVar = (owk) uhlVarU.getValue();
                    ncr ncrVar = (ncr) uhlVarU2.getValue();
                    q5z q5zVar2 = this.e;
                    boolean zJ = wceVar2.j(q5zVar2);
                    Activity activity = this.f;
                    boolean zJ2 = zJ | wceVar2.j(activity);
                    xme xmeVar = this.g;
                    boolean zJ3 = zJ2 | wceVar2.j(xmeVar);
                    Object objO1 = wceVar2.o0();
                    if (zJ3 || objO1 == pk5Var) {
                        objO1 = new ijd(q5zVar2, activity, xmeVar, HttpConstants.CR);
                        wceVar2.R0(objO1);
                    }
                    Function0 function0 = (Function0) objO1;
                    boolean zJ4 = wceVar2.j(rwkVar2);
                    Object objO2 = wceVar2.o0();
                    if (zJ4 || objO2 == pk5Var) {
                        eej eejVar = new eej(0, rwkVar2, rwk.class, "retry", "retry()V", 0, (byte) 18);
                        wceVar2.R0(eejVar);
                        objO2 = eejVar;
                    }
                    Function0 function1 = (Function0) ((dfh) objO2);
                    boolean zJ5 = wceVar2.j(rwkVar2);
                    Object objO3 = wceVar2.o0();
                    if (zJ5 || objO3 == pk5Var) {
                        eej eejVar2 = new eej(0, rwkVar2, rwk.class, "onContentShown", "onContentShown()V", 0, (byte) 19);
                        wceVar2.R0(eejVar2);
                        objO3 = eejVar2;
                    }
                    Function0 function2 = (Function0) ((dfh) objO3);
                    Object objO4 = wceVar2.o0();
                    if (objO4 == pk5Var) {
                        objO4 = new bek((byte) 19);
                        wceVar2.R0(objO4);
                    }
                    zfj.f(owkVar, ncrVar, this.d, osdVar, function0, function1, function2, (Function1) objO4, null, wceVar2, 12582912);
                } else {
                    wceVar2.w0();
                }
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ bwk(q5z q5zVar, rwk rwkVar, p8v p8vVar, Activity activity, xme xmeVar) {
        this.e = q5zVar;
        this.c = rwkVar;
        this.d = p8vVar;
        this.f = activity;
        this.g = xmeVar;
    }
}
