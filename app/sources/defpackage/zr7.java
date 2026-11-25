package defpackage;

import com.qazaqtour.shared.custom.route.gallery.ui.CustomRoutePhotoTourActivity;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class zr7 implements Function0 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ CustomRoutePhotoTourActivity c;

    public /* synthetic */ zr7(CustomRoutePhotoTourActivity customRoutePhotoTourActivity, byte b) {
        this.b = b;
        this.c = customRoutePhotoTourActivity;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.b;
        CustomRoutePhotoTourActivity customRoutePhotoTourActivity = this.c;
        switch (b) {
            case 0:
                int i = CustomRoutePhotoTourActivity.g;
                el20 el20Var = customRoutePhotoTourActivity.c;
                if (el20Var != null) {
                    return el20Var;
                }
                Intrinsics.l("viewModelFactory");
                throw null;
            default:
                int i2 = CustomRoutePhotoTourActivity.g;
                customRoutePhotoTourActivity.finish();
                return Unit.a;
        }
    }
}
