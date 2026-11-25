package defpackage;

import android.os.Parcelable;
import com.alltrails.shared.custom.route.gallery.ui.CustomRoutePhotoTourActivity;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class o97 implements x97 {
    public final CustomRoutePhotoTourActivity.CustomRoutePhotoTourArgs a;

    static {
        Parcelable.Creator<CustomRoutePhotoTourActivity.CustomRoutePhotoTourArgs> creator = CustomRoutePhotoTourActivity.CustomRoutePhotoTourArgs.CREATOR;
    }

    public o97(CustomRoutePhotoTourActivity.CustomRoutePhotoTourArgs customRoutePhotoTourArgs) {
        this.a = customRoutePhotoTourArgs;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof o97) && this.a.equals(((o97) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "NavigateToPhotoTour(customRoutePhotoTourArgs=" + this.a + ")";
    }
}
