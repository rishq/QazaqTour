package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@lmv
public final class n4q {
    public static final m4q Companion = new m4q();
    public final wtc a;

    public /* synthetic */ n4q(int i, wtc wtcVar) {
        if (1 == (i & 1)) {
            this.a = wtcVar;
        } else {
            waj.j0(i, 1, l4q.a.getDescriptor());
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof n4q) && Intrinsics.f(this.a, ((n4q) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "PetProfileResponse(pet=" + this.a + ")";
    }
}
