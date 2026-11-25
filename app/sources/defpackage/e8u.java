package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class e8u {
    public final pau a;
    public final String b;
    public final uz c;

    public e8u(pau pauVar, String str, uz uzVar) {
        pauVar.getClass();
        str.getClass();
        uzVar.getClass();
        this.a = pauVar;
        this.b = str;
        this.c = uzVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e8u)) {
            return false;
        }
        e8u e8uVar = (e8u) obj;
        return this.a == e8uVar.a && Intrinsics.f(this.b, e8uVar.b) && this.c == e8uVar.c;
    }

    public final int hashCode() {
        return this.c.hashCode() + fbu.a(this.a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        return "RoutingType(routingMode=" + this.a + ", name=" + this.b + ", defaultActivityUid=" + this.c + ")";
    }
}
