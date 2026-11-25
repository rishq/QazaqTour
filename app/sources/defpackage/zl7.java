package defpackage;

import android.os.Parcelable;
import com.qazaqtour.shared.custom.route.gallery.ui.CustomRoutePhotoTourActivity;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class zl7 implements em7 {
    public final CustomRoutePhotoTourActivity.CustomRoutePhotoTourArgs a;

    static {
        Parcelable.Creator<CustomRoutePhotoTourActivity.CustomRoutePhotoTourArgs> creator = CustomRoutePhotoTourActivity.CustomRoutePhotoTourArgs.CREATOR;
    }

    public zl7(CustomRoutePhotoTourActivity.CustomRoutePhotoTourArgs customRoutePhotoTourArgs) {
        this.a = customRoutePhotoTourArgs;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof zl7) && this.a.equals(((zl7) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "NavigateToPhotoTour(customRoutePhotoTourArgs=" + this.a + ")";
    }
}
