package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class ceb implements deb {
    public static final aeb b = new aeb((byte) 1);
    public final ft00 a;

    public ceb(ft00 ft00Var) {
        ft00Var.getClass();
        this.a = ft00Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ceb) && Intrinsics.f(this.a, ((ceb) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "TripAssistant(analyticsContext=" + this.a + ")";
    }
}
