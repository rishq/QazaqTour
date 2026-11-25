package defpackage;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@lmv
public final class zfa {
    public static final yfa Companion = new yfa();
    public static final xvh[] c;
    public final smx a;
    public final List b;

    static {
        f2i f2iVar = f2i.PUBLICATION;
        c = new xvh[]{myh.a(f2iVar, new qba((byte) 7)), myh.a(f2iVar, new qba((byte) 8))};
    }

    public /* synthetic */ zfa(int i, smx smxVar, List list) {
        if (2 != (i & 2)) {
            waj.j0(i, 2, xfa.a.getDescriptor());
            throw null;
        }
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = smxVar;
        }
        this.b = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zfa)) {
            return false;
        }
        zfa zfaVar = (zfa) obj;
        return this.a == zfaVar.a && Intrinsics.f(this.b, zfaVar.b);
    }

    public final int hashCode() {
        smx smxVar = this.a;
        return this.b.hashCode() + ((smxVar == null ? 0 : smxVar.hashCode()) * 31);
    }

    public final String toString() {
        return "Response(platform=" + this.a + ", offerGroups=" + this.b + ")";
    }
}
