package defpackage;

import com.qazaqtour.byot.ui.CustomRouteEditorActivity;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class kd7 implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ CustomRouteEditorActivity c;

    public /* synthetic */ kd7(CustomRouteEditorActivity customRouteEditorActivity, byte b) {
        this.b = b;
        this.c = customRouteEditorActivity;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        byte b = this.b;
        CustomRouteEditorActivity customRouteEditorActivity = this.c;
        switch (b) {
            case 0:
                bmo bmoVar = (bmo) obj;
                int i = CustomRouteEditorActivity.z;
                bmoVar.getClass();
                ln1.f0(vbh.B(customRouteEditorActivity.getLifecycle()), null, null, new l26((Object) customRouteEditorActivity, (Object) bmoVar, (Continuation) null, (byte) 25), 3);
                break;
            case 1:
                qlo qloVar = (qlo) obj;
                int i2 = CustomRouteEditorActivity.z;
                qloVar.getClass();
                customRouteEditorActivity.v().J6(CollectionsKt.o0(qloVar, customRouteEditorActivity.v().i.R3()));
                break;
            case 2:
                qn10 qn10Var = (qn10) obj;
                int i3 = CustomRouteEditorActivity.z;
                qn10Var.getClass();
                if (qn10Var instanceof ln10) {
                    customRouteEditorActivity.finish();
                }
                break;
            default:
                int i4 = CustomRouteEditorActivity.z;
                ((c4o) obj).getClass();
                customRouteEditorActivity.v().p3();
                break;
        }
        return Unit.a;
    }
}
