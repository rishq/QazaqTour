package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class ts10 {
    private final String displayName;

    public ts10(String str) {
        str.getClass();
        this.displayName = str;
    }

    public static /* synthetic */ ts10 copy$default(ts10 ts10Var, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = ts10Var.displayName;
        }
        return ts10Var.copy(str);
    }

    public final String component1() {
        return this.displayName;
    }

    public final ts10 copy(String str) {
        str.getClass();
        return new ts10(str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ts10) && Intrinsics.f(this.displayName, ((ts10) obj).displayName);
    }

    public final String getDisplayName() {
        return this.displayName;
    }

    public int hashCode() {
        return this.displayName.hashCode();
    }

    public String toString() {
        return d6e.B("UserData(displayName=", this.displayName, ")");
    }
}
