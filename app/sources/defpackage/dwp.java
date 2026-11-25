package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class dwp extends fwp {
    public final String c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dwp(String str) {
        super(str.concat("PreviouslyOptedOut"));
        str.getClass();
        this.c = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof dwp) && Intrinsics.f(this.c, ((dwp) obj).c);
    }

    public final int hashCode() {
        return this.c.hashCode();
    }

    public final String toString() {
        return d6e.B("PermissionPromptPreviouslyOptedOut(permission=", this.c, ")");
    }
}
