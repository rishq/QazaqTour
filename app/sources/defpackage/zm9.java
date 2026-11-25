package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class zm9 {
    public final Boolean a;
    public final Boolean b;
    public final boolean c;

    public /* synthetic */ zm9(int i, Boolean bool, Boolean bool2) {
        this((i & 1) != 0 ? null : bool, (i & 2) != 0 ? null : bool2, false);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zm9)) {
            return false;
        }
        zm9 zm9Var = (zm9) obj;
        return Intrinsics.f(this.a, zm9Var.a) && Intrinsics.f(this.b, zm9Var.b) && this.c == zm9Var.c;
    }

    public final int hashCode() {
        Boolean bool = this.a;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        Boolean bool2 = this.b;
        return Boolean.hashCode(this.c) + ((iHashCode + (bool2 != null ? bool2.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("DownloadPrefState(isWifiOnly=");
        sb.append(this.a);
        sb.append(", isAutoDownloadEnabled=");
        sb.append(this.b);
        sb.append(", autoDownloadDisabledDuringSession=");
        return u.m(")", sb, this.c);
    }

    public zm9(Boolean bool, Boolean bool2, boolean z) {
        this.a = bool;
        this.b = bool2;
        this.c = z;
    }
}
