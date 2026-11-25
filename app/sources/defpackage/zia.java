package defpackage;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@lmv
public final class zia {
    public static final yia Companion = new yia();
    public static final xvh[] c = {myh.a(f2i.PUBLICATION, new qba(15)), null};
    public final List a;
    public final wia b;

    public /* synthetic */ zia(int i, List list, wia wiaVar) {
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = list;
        }
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = wiaVar;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zia)) {
            return false;
        }
        zia ziaVar = (zia) obj;
        return Intrinsics.f(this.a, ziaVar.a) && Intrinsics.f(this.b, ziaVar.b);
    }

    public final int hashCode() {
        List list = this.a;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        wia wiaVar = this.b;
        return iHashCode + (wiaVar != null ? wiaVar.hashCode() : 0);
    }

    public final String toString() {
        return "RecommendedSuggestionsResponseApiModel(results=" + this.a + ", meta=" + this.b + ")";
    }
}
