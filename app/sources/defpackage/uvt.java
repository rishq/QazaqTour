package defpackage;

import android.content.Context;
import android.view.ViewGroup;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.ComposeView;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class uvt implements Function2 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ gh5 c;
    public final /* synthetic */ ViewGroup d;
    public final /* synthetic */ ComposeView e;

    public /* synthetic */ uvt(gh5 gh5Var, ViewGroup viewGroup, ComposeView composeView, byte b) {
        this.b = b;
        this.c = gh5Var;
        this.d = viewGroup;
        this.e = composeView;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        ComposeView composeView = this.e;
        ViewGroup viewGroup = this.d;
        gh5 gh5Var = this.c;
        byte b2 = 1;
        rk5 rk5Var = (rk5) obj;
        int iIntValue = ((Integer) obj2).intValue();
        switch (b) {
            case 0:
                wce wceVar = (wce) rk5Var;
                if (wceVar.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                    b39.a(sao.z((Context) wceVar.n(AndroidCompositionLocals_androidKt.b)), false, null, szr.K(72908444, wceVar, new uvt(gh5Var, viewGroup, composeView, b2)), wceVar, 3072, 6);
                } else {
                    wceVar.w0();
                }
                break;
            default:
                wce wceVar2 = (wce) rk5Var;
                if (wceVar2.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                    boolean zJ = wceVar2.j(viewGroup) | wceVar2.j(composeView);
                    Object objO0 = wceVar2.o0();
                    if (zJ || objO0 == qk5.a) {
                        objO0 = new ngr(viewGroup, composeView, (byte) 16);
                        wceVar2.R0(objO0);
                    }
                    gh5Var.invoke((Function0) objO0, wceVar2, 0);
                } else {
                    wceVar2.w0();
                }
                break;
        }
        return Unit.a;
    }
}
