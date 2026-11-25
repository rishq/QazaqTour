package defpackage;

import com.alltrails.byot.ui.CustomRouteEditorActivity;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class he7 implements Function0 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ CustomRouteEditorActivity c;
    public final /* synthetic */ CustomRouteEditorActivity d;

    public /* synthetic */ he7(CustomRouteEditorActivity customRouteEditorActivity, CustomRouteEditorActivity customRouteEditorActivity2, byte b) {
        this.b = b;
        this.c = customRouteEditorActivity;
        this.d = customRouteEditorActivity2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.b;
        CustomRouteEditorActivity customRouteEditorActivity = this.d;
        CustomRouteEditorActivity customRouteEditorActivity2 = this.c;
        switch (b) {
            case 0:
                ll20 viewModelStore = customRouteEditorActivity2.getViewModelStore();
                viewModelStore.getClass();
                aqu aquVar = customRouteEditorActivity.c;
                if (aquVar == null) {
                    Intrinsics.l("savedStateFactory");
                    throw null;
                }
                zpu zpuVar = new zpu(customRouteEditorActivity, customRouteEditorActivity.getIntent().getExtras(), aquVar);
                fw6 fw6Var = fw6.b;
                return euw.m(cy3.e(fw6Var, viewModelStore, zpuVar, fw6Var), tos.a.b(uad.class));
            default:
                ll20 viewModelStore2 = customRouteEditorActivity2.getViewModelStore();
                viewModelStore2.getClass();
                aqu aquVar2 = customRouteEditorActivity.c;
                if (aquVar2 == null) {
                    Intrinsics.l("savedStateFactory");
                    throw null;
                }
                zpu zpuVar2 = new zpu(customRouteEditorActivity, customRouteEditorActivity.getIntent().getExtras(), aquVar2);
                fw6 fw6Var2 = fw6.b;
                return euw.m(cy3.e(fw6Var2, viewModelStore2, zpuVar2, fw6Var2), tos.a.b(yq7.class));
        }
    }
}
