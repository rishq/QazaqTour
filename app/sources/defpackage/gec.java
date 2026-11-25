package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
@lmv
public final class gec implements ffc {
    public static final eec Companion = new eec();
    public static final xvh[] d = {myh.a(f2i.PUBLICATION, new jyb(15)), null, null};
    public final nnx a;
    public final String b;
    public final boolean c;

    public /* synthetic */ gec(int i, nnx nnxVar, String str, boolean z) {
        if (7 != (i & 7)) {
            waj.j0(i, 7, dec.a.getDescriptor());
            throw null;
        }
        this.a = nnxVar;
        this.b = str;
        this.c = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof gec)) {
            return false;
        }
        gec gecVar = (gec) obj;
        return Intrinsics.f(this.a, gecVar.a) && Intrinsics.f(this.b, gecVar.b) && this.c == gecVar.c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.c) + fbu.a(this.a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("CrossPlatRetentionGeneric(tier=");
        sb.append(this.a);
        sb.append(", billDate=");
        sb.append(this.b);
        sb.append(", isWebSubscription=");
        return u.m(")", sb, this.c);
    }

    public gec(nnx nnxVar, String str, boolean z) {
        nnxVar.getClass();
        str.getClass();
        this.a = nnxVar;
        this.b = str;
        this.c = z;
    }
}
