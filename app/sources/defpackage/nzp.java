package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
@lmv
public final class nzp {
    public static final mzp Companion = new mzp();
    public final String a;

    public /* synthetic */ nzp(int i, String str) {
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = str;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof nzp) && Intrinsics.f(this.a, ((nzp) obj).a);
    }

    public final int hashCode() {
        String str = this.a;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public final String toString() {
        return d6e.B("PermitNeedToKnowApiModel(content=", this.a, ")");
    }

    public nzp() {
        this.a = "Bring water and check weather conditions before you hike.";
    }
}
