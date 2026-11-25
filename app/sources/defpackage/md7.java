package defpackage;

import com.qazaqtour.byot.ui.CustomRouteEditorActivity;
import io.netty.handler.codec.http.HttpConstants;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class md7 implements Function2 {
    public final /* synthetic */ byte b = 1;
    public final /* synthetic */ CustomRouteEditorActivity c;
    public final /* synthetic */ uxt d;

    public /* synthetic */ md7(uxt uxtVar, CustomRouteEditorActivity customRouteEditorActivity) {
        this.d = uxtVar;
        this.c = customRouteEditorActivity;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        uxt uxtVar = this.d;
        CustomRouteEditorActivity customRouteEditorActivity = this.c;
        switch (b) {
            case 0:
                rk5 rk5Var = (rk5) obj;
                int iIntValue = ((Integer) obj2).intValue();
                int i = CustomRouteEditorActivity.z;
                wce wceVar = (wce) rk5Var;
                if (wceVar.t0(1 & iIntValue, (iIntValue & 3) != 2)) {
                    txt txtVar = (txt) uxtVar;
                    yq7 yq7VarV = customRouteEditorActivity.v();
                    boolean zH = wceVar.h(yq7VarV);
                    Object objO0 = wceVar.o0();
                    pk5 pk5Var = qk5.a;
                    if (zH || objO0 == pk5Var) {
                        h87 h87Var = new h87(0, yq7VarV, yq7.class, "onRouteAssistantGtmModalCtaClick", "onRouteAssistantGtmModalCtaClick()V", 0, HttpConstants.CR);
                        wceVar.R0(h87Var);
                        objO0 = h87Var;
                    }
                    Function0 function0 = (Function0) ((dfh) objO0);
                    yq7 yq7VarV2 = customRouteEditorActivity.v();
                    boolean zH2 = wceVar.h(yq7VarV2);
                    Object objO1 = wceVar.o0();
                    if (zH2 || objO1 == pk5Var) {
                        h87 h87Var2 = new h87(0, yq7VarV2, yq7.class, "onRouteAssistantGtmModalDismiss", "onRouteAssistantGtmModalDismiss()V", 0, (byte) 14);
                        wceVar.R0(h87Var2);
                        objO1 = h87Var2;
                    }
                    e9j.r(txtVar, function0, (Function0) ((dfh) objO1), null, wceVar, 0);
                } else {
                    wceVar.w0();
                }
                break;
            default:
                ((Integer) obj2).getClass();
                int i2 = CustomRouteEditorActivity.z;
                customRouteEditorActivity.t(uxtVar, (rk5) obj, p45.i0(1));
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ md7(CustomRouteEditorActivity customRouteEditorActivity, uxt uxtVar, int i) {
        this.c = customRouteEditorActivity;
        this.d = uxtVar;
    }
}
