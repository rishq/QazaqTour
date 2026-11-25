package defpackage;

import com.alltrails.alltrails.ui.parks.ParkActivityNavigationBehavior;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class llp implements wlp {
    public final long a;
    public final ParkActivityNavigationBehavior b;

    public llp(long j, ParkActivityNavigationBehavior parkActivityNavigationBehavior) {
        parkActivityNavigationBehavior.getClass();
        this.a = j;
        this.b = parkActivityNavigationBehavior;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof llp)) {
            return false;
        }
        llp llpVar = (llp) obj;
        return this.a == llpVar.a && Intrinsics.f(this.b, llpVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (Long.hashCode(this.a) * 31);
    }

    public final String toString() {
        return "MapButtonClicked(parkId=" + this.a + ", parkActivityNavigationBehavior=" + this.b + ")";
    }
}
