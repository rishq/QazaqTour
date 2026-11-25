package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
@lmv
public final class vda {
    public static final uda Companion = new uda();
    public final String a;

    public /* synthetic */ vda(int i, String str) {
        if (1 == (i & 1)) {
            this.a = str;
        } else {
            waj.j0(i, 1, tda.a.getDescriptor());
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof vda) && Intrinsics.f(this.a, ((vda) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return d6e.B("Request(sectionId=", this.a, ")");
    }

    public vda(String str) {
        str.getClass();
        this.a = str;
    }
}
