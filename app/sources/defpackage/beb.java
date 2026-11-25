package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class beb implements deb {
    public static final aeb b = new aeb((byte) 0);
    public final q4s a;

    public beb(q4s q4sVar) {
        q4sVar.getClass();
        this.a = q4sVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof beb) && Intrinsics.f(this.a, ((beb) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "RecentTrails(viewState=" + this.a + ")";
    }
}
