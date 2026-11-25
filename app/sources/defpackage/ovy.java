package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
@lmv
public final class ovy implements Comparable<ovy> {
    public static final kvy Companion = new kvy();
    public final long b;

    public /* synthetic */ ovy(long j) {
        this.b = j;
    }

    public static String a(long j) {
        return d6e.j(j, "Timestamp(millis=", ")");
    }

    @Override // java.lang.Comparable
    public final int compareTo(ovy ovyVar) {
        return Intrinsics.h(this.b, ovyVar.b);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof ovy) {
            return this.b == ((ovy) obj).b;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.b);
    }

    public final String toString() {
        return a(this.b);
    }
}
