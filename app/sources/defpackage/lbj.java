package defpackage;

import android.location.Location;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class lbj implements lfy {
    public final Location a;
    public final e06 b;
    public final Map c;

    public lbj(Location location, e06 e06Var, Map map) {
        location.getClass();
        map.getClass();
        this.a = location;
        this.b = e06Var;
        this.c = map;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof lbj)) {
            return false;
        }
        lbj lbjVar = (lbj) obj;
        return Intrinsics.f(this.a, lbjVar.a) && this.b.equals(lbjVar.b) && Intrinsics.f(this.c, lbjVar.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "LogLocation(location=" + this.a + ", classification=" + this.b + ", metadata=" + this.c + ")";
    }
}
