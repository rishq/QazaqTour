package defpackage;

import com.qazaqtour.qazaqtour.R;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class n0m extends g1m {
    public final z1m d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n0m(z1m z1mVar) {
        super(tom.Activity, z1mVar.b, R.string.navigator_bottom_sheet_action_change_activity);
        z1mVar.getClass();
        this.d = z1mVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof n0m) && Intrinsics.f(this.d, ((n0m) obj).d);
    }

    public final int hashCode() {
        return this.d.hashCode();
    }

    public final String toString() {
        return "ChangeActivity(activityType=" + this.d + ")";
    }
}
