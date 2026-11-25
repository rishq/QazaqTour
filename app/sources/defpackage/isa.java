package defpackage;

import io.ktor.http.LinkHeader;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
@lmv
public final class isa<T> {
    public static final hsa Companion;
    public static final egh f;
    public static final egh g;
    public static final qjq h;
    public final nsa a;
    public final lsa b;
    public final String c;
    public final String d;
    public final Object e;

    static {
        hsa hsaVar = new hsa();
        Companion = hsaVar;
        f = hsaVar.serializer(vsv.Companion.serializer());
        g = hsaVar.serializer(uej.Companion.serializer());
        qjq qjqVar = new qjq("io.embrace.android.embracesdk.internal.payload.Envelope", null, 5);
        qjqVar.k("resource", true);
        qjqVar.k("metadata", true);
        qjqVar.k("version", true);
        qjqVar.k(LinkHeader.Parameters.Type, true);
        qjqVar.k("data", false);
        h = qjqVar;
    }

    public /* synthetic */ isa(int i, nsa nsaVar, lsa lsaVar, String str, String str2, Object obj) {
        if (16 != (i & 16)) {
            waj.j0(i, 16, h);
            throw null;
        }
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = nsaVar;
        }
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = lsaVar;
        }
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = str;
        }
        if ((i & 8) == 0) {
            this.d = null;
        } else {
            this.d = str2;
        }
        this.e = obj;
    }

    public static isa a(isa isaVar, Object obj) {
        return new isa(isaVar.a, isaVar.b, isaVar.c, isaVar.d, obj);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof isa)) {
            return false;
        }
        isa isaVar = (isa) obj;
        return Intrinsics.f(this.a, isaVar.a) && Intrinsics.f(this.b, isaVar.b) && Intrinsics.f(this.c, isaVar.c) && Intrinsics.f(this.d, isaVar.d) && Intrinsics.f(this.e, isaVar.e);
    }

    public final int hashCode() {
        nsa nsaVar = this.a;
        int iHashCode = (nsaVar == null ? 0 : nsaVar.hashCode()) * 31;
        lsa lsaVar = this.b;
        int iHashCode2 = (iHashCode + (lsaVar == null ? 0 : lsaVar.hashCode())) * 31;
        String str = this.c;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.d;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Object obj = this.e;
        return iHashCode4 + (obj != null ? obj.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Envelope(resource=");
        sb.append(this.a);
        sb.append(", metadata=");
        sb.append(this.b);
        sb.append(", version=");
        rr4.B(sb, this.c, ", type=", this.d, ", data=");
        return cy3.n(sb, ")", this.e);
    }

    public isa(nsa nsaVar, lsa lsaVar, String str, String str2, Object obj) {
        this.a = nsaVar;
        this.b = lsaVar;
        this.c = str;
        this.d = str2;
        this.e = obj;
    }
}
