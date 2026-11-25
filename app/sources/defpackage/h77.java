package defpackage;

import com.qazaqtour.custom.route.details.ui.CustomRouteDetailsActivity;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class h77 extends unh implements Function0 {
    public final /* synthetic */ byte h;
    public final /* synthetic */ CustomRouteDetailsActivity i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ h77(CustomRouteDetailsActivity customRouteDetailsActivity, byte b) {
        super(0);
        this.h = b;
        this.i = customRouteDetailsActivity;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.h;
        CustomRouteDetailsActivity customRouteDetailsActivity = this.i;
        switch (b) {
            case 0:
                return customRouteDetailsActivity.getViewModelStore();
            case 1:
                return customRouteDetailsActivity.getDefaultViewModelCreationExtras();
            case 2:
                return customRouteDetailsActivity.getViewModelStore();
            case 3:
                return customRouteDetailsActivity.getDefaultViewModelCreationExtras();
            case 4:
                return customRouteDetailsActivity.getViewModelStore();
            case 5:
                return customRouteDetailsActivity.getDefaultViewModelCreationExtras();
            case 6:
                return customRouteDetailsActivity.getViewModelStore();
            default:
                return customRouteDetailsActivity.getDefaultViewModelCreationExtras();
        }
    }
}
