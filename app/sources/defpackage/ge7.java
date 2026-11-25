package defpackage;

import com.qazaqtour.byot.ui.CustomRouteEditorActivity;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class ge7 implements Function2 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ CustomRouteEditorActivity c;

    public /* synthetic */ ge7(CustomRouteEditorActivity customRouteEditorActivity, byte b) {
        this.b = b;
        this.c = customRouteEditorActivity;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        CustomRouteEditorActivity customRouteEditorActivity = this.c;
        switch (b) {
            case 0:
                String str = ((iho) obj).a;
                int iIntValue = ((Number) obj2).intValue();
                int i = CustomRouteEditorActivity.z;
                customRouteEditorActivity.u().J4(new pko(str, iIntValue));
                break;
            default:
                String str2 = ((iho) obj).a;
                double d = ((qio) obj2).a;
                int i2 = CustomRouteEditorActivity.z;
                customRouteEditorActivity.u().J4(new rko(str2, d));
                break;
        }
        return Unit.a;
    }
}
