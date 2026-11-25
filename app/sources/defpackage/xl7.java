package defpackage;

import android.os.Parcelable;
import com.qazaqtour.byot.ui.navigation.GetFlyoverIntentProvider$CustomRouteFlyoverArgs;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class xl7 implements em7 {
    public final GetFlyoverIntentProvider$CustomRouteFlyoverArgs a;

    static {
        Parcelable.Creator<GetFlyoverIntentProvider$CustomRouteFlyoverArgs> creator = GetFlyoverIntentProvider$CustomRouteFlyoverArgs.CREATOR;
    }

    public xl7(GetFlyoverIntentProvider$CustomRouteFlyoverArgs getFlyoverIntentProvider$CustomRouteFlyoverArgs) {
        this.a = getFlyoverIntentProvider$CustomRouteFlyoverArgs;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof xl7) && this.a.equals(((xl7) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "NavigateToFlyOver(customRouteFlyoverArgs=" + this.a + ")";
    }
}
