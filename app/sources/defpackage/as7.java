package defpackage;

import com.alltrails.shared.custom.route.gallery.ui.CustomRoutePhotoTourActivity;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class as7 extends unh implements Function0 {
    public final /* synthetic */ byte h;
    public final /* synthetic */ CustomRoutePhotoTourActivity i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ as7(CustomRoutePhotoTourActivity customRoutePhotoTourActivity, byte b) {
        super(0);
        this.h = b;
        this.i = customRoutePhotoTourActivity;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.h;
        CustomRoutePhotoTourActivity customRoutePhotoTourActivity = this.i;
        switch (b) {
            case 0:
                return customRoutePhotoTourActivity.getViewModelStore();
            default:
                return customRoutePhotoTourActivity.getDefaultViewModelCreationExtras();
        }
    }
}
