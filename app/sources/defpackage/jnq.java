package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class jnq implements lnq {
    public final String a;
    public final String b;

    public jnq(String str, String str2) {
        str.getClass();
        this.a = str;
        this.b = str2;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0021  */
    public final boolean equals(Object obj) {
        boolean zEquals;
        if (this == obj) {
            return true;
        }
        if (obj instanceof jnq) {
            jnq jnqVar = (jnq) obj;
            if (Intrinsics.f(this.a, jnqVar.a)) {
                String str = jnqVar.b;
                String str2 = this.b;
                if (str2 == null) {
                    if (str == null) {
                        zEquals = true;
                    } else {
                        zEquals = false;
                    }
                } else if (str == null) {
                    zEquals = false;
                } else {
                    zEquals = str2.equals(str);
                }
                if (zEquals) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        String str = this.b;
        return Boolean.hashCode(false) + ((iHashCode + (str == null ? 0 : str.hashCode())) * 961);
    }

    public final String toString() {
        String strB = d6e.B("PoiName(value=", this.a, ")");
        String str = this.b;
        return u.k("BottomSheet(name=", strB, ", type=", str == null ? "null" : d6e.B("PoiTypeLabel(value=", str, ")"), ", location=null, includeBottomDivider=false)");
    }
}
