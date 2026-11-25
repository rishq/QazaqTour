package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class zyc {
    public final hzc a;
    public final jdq b;

    public zyc(hzc hzcVar, jdq jdqVar) {
        jdqVar.getClass();
        this.a = hzcVar;
        this.b = jdqVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zyc)) {
            return false;
        }
        zyc zycVar = (zyc) obj;
        return this.a.equals(zycVar.a) && Intrinsics.f(this.b, zycVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "FilterChipPlaceable(filterChip=" + this.a + ", placeable=" + this.b + ")";
    }
}
