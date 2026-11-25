package defpackage;

import com.alltrails.byot.ui.CustomRouteEditorActivity;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class ie7 extends unh implements Function0 {
    public final /* synthetic */ byte h;
    public final /* synthetic */ CustomRouteEditorActivity i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ie7(CustomRouteEditorActivity customRouteEditorActivity, byte b) {
        super(0);
        this.h = b;
        this.i = customRouteEditorActivity;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.h;
        CustomRouteEditorActivity customRouteEditorActivity = this.i;
        switch (b) {
            case 0:
                return customRouteEditorActivity.getViewModelStore();
            case 1:
                return customRouteEditorActivity.getDefaultViewModelCreationExtras();
            case 2:
                return customRouteEditorActivity.getViewModelStore();
            case 3:
                return customRouteEditorActivity.getDefaultViewModelCreationExtras();
            case 4:
                return customRouteEditorActivity.getViewModelStore();
            case 5:
                return customRouteEditorActivity.getDefaultViewModelCreationExtras();
            case 6:
                return customRouteEditorActivity.getViewModelStore();
            default:
                return customRouteEditorActivity.getDefaultViewModelCreationExtras();
        }
    }
}
