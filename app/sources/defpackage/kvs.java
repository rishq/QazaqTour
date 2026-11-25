package defpackage;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class kvs implements lvs {
    public final dus a;
    public final List b;

    public kvs(dus dusVar, vei veiVar) {
        dusVar.getClass();
        veiVar.getClass();
        this.a = dusVar;
        this.b = veiVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof kvs)) {
            return false;
        }
        kvs kvsVar = (kvs) obj;
        return Intrinsics.f(this.a, kvsVar.a) && Intrinsics.f(this.b, kvsVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "Ready(membershipState=" + this.a + ", components=" + this.b + ")";
    }
}
