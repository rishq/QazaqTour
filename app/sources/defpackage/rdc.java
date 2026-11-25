package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class rdc implements udc {
    public final ddc a;

    public rdc(ddc ddcVar) {
        this.a = ddcVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof rdc) && Intrinsics.f(this.a, ((rdc) obj).a);
    }

    public final int hashCode() {
        ddc ddcVar = this.a;
        if (ddcVar == null) {
            return 0;
        }
        return ddcVar.hashCode();
    }

    public final String toString() {
        return "Dismiss(result=" + this.a + ")";
    }
}
