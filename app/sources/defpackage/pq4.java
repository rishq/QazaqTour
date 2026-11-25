package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class pq4 {
    public final String a;

    public /* synthetic */ pq4(String str) {
        this.a = str;
    }

    public static String a(String str) {
        return d6e.B("ClimbId(value=", str, ")");
    }

    public final boolean equals(Object obj) {
        if (obj instanceof pq4) {
            return Intrinsics.f(this.a, ((pq4) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return a(this.a);
    }
}
