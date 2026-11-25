package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class qd30 {
    public final String a;

    public static String a(int i, String str) {
        str.getClass();
        return i + "_" + str;
    }

    public static String b(String str) {
        return d6e.B("Id(value=", str, ")");
    }

    public final boolean equals(Object obj) {
        if (obj instanceof qd30) {
            return Intrinsics.f(this.a, ((qd30) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return b(this.a);
    }
}
