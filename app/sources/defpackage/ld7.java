package defpackage;

import com.qazaqtour.byot.ui.CustomRouteEditorActivity;
import io.netty.handler.codec.http.HttpConstants;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class ld7 implements Function2 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ k330 c;
    public final /* synthetic */ uhl d;

    public /* synthetic */ ld7(k330 k330Var, uhl uhlVar, byte b) {
        this.b = b;
        this.c = k330Var;
        this.d = uhlVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        pk5 pk5Var = qk5.a;
        uhl uhlVar = this.d;
        k330 k330Var = this.c;
        rk5 rk5Var = (rk5) obj;
        int iIntValue = ((Integer) obj2).intValue();
        switch (b) {
            case 0:
                int i = CustomRouteEditorActivity.z;
                wce wceVar = (wce) rk5Var;
                if (wceVar.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                    Object objO0 = wceVar.o0();
                    if (objO0 == pk5Var) {
                        objO0 = new k9(uhlVar, (byte) 28);
                        wceVar.R0(objO0);
                    }
                    f6j.y(k330Var, (Function0) objO0, null, wceVar, 48);
                } else {
                    wceVar.w0();
                }
                break;
            default:
                wce wceVar2 = (wce) rk5Var;
                if (wceVar2.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                    Object objO1 = wceVar2.o0();
                    if (objO1 == pk5Var) {
                        objO1 = new ki7(uhlVar, HttpConstants.CR);
                        wceVar2.R0(objO1);
                    }
                    f6j.y(k330Var, (Function0) objO1, null, wceVar2, 48);
                } else {
                    wceVar2.w0();
                }
                break;
        }
        return Unit.a;
    }
}
