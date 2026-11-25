package defpackage;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class pnq implements qnq {
    public final List a;
    public final boolean b;
    public final boolean c;
    public final boolean d;

    public pnq(List list, boolean z, boolean z2) {
        list.getClass();
        this.a = list;
        this.b = z;
        this.c = z2;
        this.d = list.size() > 5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof pnq)) {
            return false;
        }
        pnq pnqVar = (pnq) obj;
        return Intrinsics.f(this.a, pnqVar.a) && this.b == pnqVar.b && this.c == pnqVar.c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.c) + jg3.b(this.a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("TrailsNearby(nearbyTrails=");
        sb.append(this.a);
        sb.append(", showQazaqTour=");
        sb.append(this.b);
        sb.append(", includeTopDivider=");
        return u.m(")", sb, this.c);
    }
}
