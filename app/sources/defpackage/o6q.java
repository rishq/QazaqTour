package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
@lmv
public final class o6q {
    public static final n6q Companion = new n6q();
    public final Long a;
    public final String b;
    public final rbq c;

    public /* synthetic */ o6q(int i, Long l, String str, rbq rbqVar) {
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = l;
        }
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = str;
        }
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = rbqVar;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o6q)) {
            return false;
        }
        o6q o6qVar = (o6q) obj;
        return Intrinsics.f(this.a, o6qVar.a) && Intrinsics.f(this.b, o6qVar.b) && Intrinsics.f(this.c, o6qVar.c);
    }

    public final int hashCode() {
        Long l = this.a;
        int iHashCode = (l == null ? 0 : l.hashCode()) * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        rbq rbqVar = this.c;
        return iHashCode2 + (rbqVar != null ? rbqVar.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbG = hza.g("PhotoDto(id=", this.a, ", thumbHash=", this.b, ", user=");
        sbG.append(this.c);
        sbG.append(")");
        return sbG.toString();
    }
}
