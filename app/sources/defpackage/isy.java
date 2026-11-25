package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class isy {
    private final String visibility;

    public isy(String str) {
        str.getClass();
        this.visibility = str;
    }

    public static /* synthetic */ isy copy$default(isy isyVar, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = isyVar.visibility;
        }
        return isyVar.copy(str);
    }

    public final String component1() {
        return this.visibility;
    }

    public final isy copy(String str) {
        str.getClass();
        return new isy(str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof isy) && Intrinsics.f(this.visibility, ((isy) obj).visibility);
    }

    public final String getVisibility() {
        return this.visibility;
    }

    public int hashCode() {
        return this.visibility.hashCode();
    }

    public String toString() {
        return d6e.B("TieredPolicy(visibility=", this.visibility, ")");
    }
}
