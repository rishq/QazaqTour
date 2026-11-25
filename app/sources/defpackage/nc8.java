package defpackage;

import android.location.Location;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.a;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.text.c;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class nc8 implements uc8 {
    public final Location a;
    public final e06 b;
    public final Map c;
    public final long d;

    public nc8(Location location, e06 e06Var, Map map, long j) {
        location.getClass();
        this.a = location;
        this.b = e06Var;
        this.c = map;
        this.d = j;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.uc8
    public final void a(ed8 ed8Var) {
        Location location = this.a;
        location.getClass();
        long j = this.d;
        cqa cqaVarG = ed8Var.g(j);
        id8 id8Var = ed8Var.b;
        xp30 xp30Var = ed8Var.g;
        long j2 = cqaVarG.a;
        e06 e06Var = this.b;
        String str = (String) e06Var.a;
        String str2 = (String) e06Var.b;
        Integer num = (Integer) e06Var.c;
        int dbValue = zc8.INFO.getDbValue();
        ko40 ko40Var = xc8.a;
        List listC = a.c(str);
        pe8 pe8Var = wc8.a;
        listC.getClass();
        pe8Var.getClass();
        String str3 = StringsKt.T("location") ? "unknown" : "location";
        ArrayList arrayList = new ArrayList();
        Iterator it = listC.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            String str4 = (String) it.next();
            if (StringsKt.T(str4)) {
                str4 = null;
            }
            Object objQ = str4 != null ? c.q(str4, ".", "_", false) : null;
            if (objQ != null) {
                arrayList.add(objQ);
            }
        }
        xp30Var.getClass();
        long time = location.getTime();
        double latitude = location.getLatitude();
        double longitude = location.getLongitude();
        double altitude = location.getAltitude();
        Float fValueOf = Float.valueOf(location.getAccuracy());
        if (!location.hasAccuracy()) {
            fValueOf = null;
        }
        Double dValueOf = fValueOf != null ? Double.valueOf(fValueOf.floatValue()) : null;
        Float fValueOf2 = Float.valueOf(location.getVerticalAccuracyMeters());
        if (!location.hasVerticalAccuracy()) {
            fValueOf2 = null;
        }
        Double dValueOf2 = fValueOf2 != null ? Double.valueOf(fValueOf2.floatValue()) : null;
        Float fValueOf3 = Float.valueOf(location.getSpeed());
        if (!location.hasSpeed()) {
            fValueOf3 = null;
        }
        Double dValueOf3 = fValueOf3 != null ? Double.valueOf(fValueOf3.floatValue()) : null;
        Float fValueOf4 = Float.valueOf(location.getSpeedAccuracyMetersPerSecond());
        if (!location.hasSpeedAccuracy()) {
            fValueOf4 = null;
        }
        Double dValueOf4 = fValueOf4 != null ? Double.valueOf(fValueOf4.floatValue()) : null;
        Float fValueOf5 = Float.valueOf(location.getBearing());
        if (!location.hasBearing()) {
            fValueOf5 = null;
        }
        Double dValueOf5 = fValueOf5 != null ? Double.valueOf(fValueOf5.floatValue()) : null;
        Float fValueOf6 = Float.valueOf(location.getBearingAccuracyDegrees());
        if (!location.hasBearingAccuracy()) {
            fValueOf6 = null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof nc8)) {
            return false;
        }
        nc8 nc8Var = (nc8) obj;
        return Intrinsics.f(this.a, nc8Var.a) && this.b.equals(nc8Var.b) && Intrinsics.f(this.c, nc8Var.c) && this.d == nc8Var.d;
    }

    public final int hashCode() {
        int iHashCode = (this.b.hashCode() + (this.a.hashCode() * 31)) * 31;
        Map map = this.c;
        return Long.hashCode(this.d) + ((iHashCode + (map == null ? 0 : map.hashCode())) * 31);
    }

    public final String toString() {
        return "LogLocation(location=" + this.a + ", classification=" + this.b + ", metadata=" + this.c + ", timestamp=" + this.d + ")";
    }
}
