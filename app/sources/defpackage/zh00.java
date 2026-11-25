package defpackage;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class zh00 extends x0 {
    public final List d;
    public final oxe e;
    public final thj f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zh00(List list, oxe oxeVar, thj thjVar) {
        super(1);
        list.getClass();
        oxeVar.getClass();
        this.d = list;
        this.e = oxeVar;
        this.f = thjVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zh00)) {
            return false;
        }
        zh00 zh00Var = (zh00) obj;
        return Intrinsics.f(this.d, zh00Var.d) && this.e == zh00Var.e && Intrinsics.f(this.f, zh00Var.f);
    }

    public final int hashCode() {
        return this.f.hashCode() + ((this.e.hashCode() + (this.d.hashCode() * 31)) * 31);
    }

    @Override // defpackage.x0
    public final String toString() {
        return "ByCanonicalIdBulk(ids=" + this.d + ", trailCaller=" + this.e + ", cacheComparison=" + this.f + ")";
    }

    public /* synthetic */ zh00(List list, oxe oxeVar, int i) {
        this(list, (i & 2) != 0 ? oxe.UnknownCaller : oxeVar, ci00.c);
    }
}
