package defpackage;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
@lmv
public final class qda {
    public static final pda Companion = new pda();
    public static final xvh[] d = {myh.a(f2i.PUBLICATION, new qba(2)), null, null};
    public final List a;
    public final bah b;
    public final bah c;

    public /* synthetic */ qda(int i, List list, bah bahVar, bah bahVar2) {
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = list;
        }
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = bahVar;
        }
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = bahVar2;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof qda)) {
            return false;
        }
        qda qdaVar = (qda) obj;
        return Intrinsics.f(this.a, qdaVar.a) && Intrinsics.f(this.b, qdaVar.b) && Intrinsics.f(this.c, qdaVar.c);
    }

    public final int hashCode() {
        List list = this.a;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        bah bahVar = this.b;
        int iHashCode2 = (iHashCode + (bahVar == null ? 0 : bahVar.b.hashCode())) * 31;
        bah bahVar2 = this.c;
        return iHashCode2 + (bahVar2 != null ? bahVar2.b.hashCode() : 0);
    }

    public final String toString() {
        return "FallFoliageStyleResponse(layers=" + this.a + ", schema=" + this.b + ", sources=" + this.c + ")";
    }
}
