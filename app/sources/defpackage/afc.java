package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
@lmv
public final class afc implements ffc {
    public static final yec Companion = new yec();
    public static final xvh[] d = {myh.a(f2i.PUBLICATION, new jyb(20)), null, null};
    public final nnx a;
    public final String b;
    public final String c;

    public /* synthetic */ afc(int i, nnx nnxVar, String str, String str2) {
        if (7 != (i & 7)) {
            waj.j0(i, 7, xec.a.getDescriptor());
            throw null;
        }
        this.a = nnxVar;
        this.b = str;
        this.c = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof afc)) {
            return false;
        }
        afc afcVar = (afc) obj;
        return Intrinsics.f(this.a, afcVar.a) && Intrinsics.f(this.b, afcVar.b) && Intrinsics.f(this.c, afcVar.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + fbu.a(this.a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("NativeRetentionGeneric(tier=");
        sb.append(this.a);
        sb.append(", billDate=");
        sb.append(this.b);
        sb.append(", productId=");
        return u.p(sb, this.c, ")");
    }

    public afc(nnx nnxVar, String str, String str2) {
        nnxVar.getClass();
        str.getClass();
        str2.getClass();
        this.a = nnxVar;
        this.b = str;
        this.c = str2;
    }
}
