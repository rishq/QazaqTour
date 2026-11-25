package defpackage;

import android.os.Bundle;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class kml {
    public final int a;
    public nol b = null;
    public Bundle c = null;

    public kml(int i) {
        this.a = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof kml)) {
            return false;
        }
        kml kmlVar = (kml) obj;
        if (this.a != kmlVar.a || !Intrinsics.f(this.b, kmlVar.b)) {
            return false;
        }
        Bundle bundle = this.c;
        Bundle bundle2 = kmlVar.c;
        if (Intrinsics.f(bundle, bundle2)) {
            return true;
        }
        return (bundle == null || bundle2 == null || !x9j.x(bundle, bundle2)) ? false : true;
    }

    public final int hashCode() {
        int iHashCode = Integer.hashCode(this.a) * 31;
        nol nolVar = this.b;
        int iHashCode2 = iHashCode + (nolVar != null ? nolVar.hashCode() : 0);
        Bundle bundle = this.c;
        if (bundle != null) {
            return x9j.y(bundle) + (iHashCode2 * 31);
        }
        return iHashCode2;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(kml.class.getSimpleName());
        sb.append("(0x");
        sb.append(Integer.toHexString(this.a));
        sb.append(")");
        if (this.b != null) {
            sb.append(" navOptions=");
            sb.append(this.b);
        }
        return sb.toString();
    }
}
