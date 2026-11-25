package defpackage;

import com.alltrails.alltrails.ui.map.mapviewcontrols.bottomsheet.mapoptions.MapOptionsArgs;
import com.alltrails.byot.ui.CustomRouteEditorActivity;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class jd7 implements Function0 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ CustomRouteEditorActivity c;

    public /* synthetic */ jd7(CustomRouteEditorActivity customRouteEditorActivity, byte b) {
        this.b = b;
        this.c = customRouteEditorActivity;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.b;
        CustomRouteEditorActivity customRouteEditorActivity = this.c;
        switch (b) {
            case 0:
                int i = CustomRouteEditorActivity.z;
                el20 el20Var = customRouteEditorActivity.d;
                if (el20Var != null) {
                    return el20Var;
                }
                Intrinsics.l("viewModelFactory");
                throw null;
            case 1:
                int i2 = CustomRouteEditorActivity.z;
                customRouteEditorActivity.w(MapOptionsArgs.InitialTab.Conditions);
                return Unit.a;
            case 2:
                int i3 = CustomRouteEditorActivity.z;
                el20 el20Var2 = customRouteEditorActivity.d;
                if (el20Var2 != null) {
                    return el20Var2;
                }
                Intrinsics.l("viewModelFactory");
                throw null;
            case 3:
                int i4 = CustomRouteEditorActivity.z;
                customRouteEditorActivity.v().L1();
                return Unit.a;
            case 4:
                wvh wvhVar = customRouteEditorActivity.h;
                if (wvhVar != null) {
                    return (baw) wvhVar.get();
                }
                Intrinsics.l("showUpsellLazy");
                throw null;
            case 5:
                int i5 = CustomRouteEditorActivity.z;
                el20 el20Var3 = customRouteEditorActivity.d;
                if (el20Var3 != null) {
                    return el20Var3;
                }
                Intrinsics.l("viewModelFactory");
                throw null;
            default:
                int i6 = CustomRouteEditorActivity.z;
                el20 el20Var4 = customRouteEditorActivity.d;
                if (el20Var4 != null) {
                    return el20Var4;
                }
                Intrinsics.l("viewModelFactory");
                throw null;
        }
    }
}
