package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class cwp extends fwp {
    public final String c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cwp(String str) {
        super(str.concat("Attempts"));
        str.getClass();
        this.c = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof cwp) && Intrinsics.f(this.c, ((cwp) obj).c);
    }

    public final int hashCode() {
        return this.c.hashCode();
    }

    public final String toString() {
        return d6e.B("PermissionAttemptsRequest(permission=", this.c, ")");
    }
}
