package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
@lmv
public final class ahh {
    public static final zgh Companion = new zgh();
    public final String a;
    public final bah b;

    public /* synthetic */ ahh(int i, String str, bah bahVar) {
        if (3 != (i & 3)) {
            waj.j0(i, 3, ygh.a.getDescriptor());
            throw null;
        }
        this.a = str;
        this.b = bahVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ahh)) {
            return false;
        }
        ahh ahhVar = (ahh) obj;
        return Intrinsics.f(this.a, ahhVar.a) && Intrinsics.f(this.b, ahhVar.b);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        bah bahVar = this.b;
        return iHashCode + (bahVar == null ? 0 : bahVar.b.hashCode());
    }

    public final String toString() {
        return "KeyAndJsonPayload(key=" + this.a + ", jsonPayload=" + this.b + ")";
    }

    public ahh(bah bahVar, String str) {
        str.getClass();
        this.a = str;
        this.b = bahVar;
    }
}
