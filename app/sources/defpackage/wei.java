package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class wei implements sy0, xa0 {
    public final Long a;
    public final String b;

    public wei(Long l, String str) {
        this.a = l;
        this.b = str;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        Long l = this.a;
        if (l != null) {
            linkedHashMapW.put("index", new jz0(l.longValue()));
        }
        String str = this.b;
        if (str != null) {
            u.C(str, "list id", linkedHashMapW);
        }
        gb0Var.b("list card clicked", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("ListCardClicked : ", sjk.e(new Pair("index", this.a), new Pair("is_collaborative", null), new Pair("is_downloaded", null), new Pair("list_id", this.b), new Pair("list_type", null)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof wei)) {
            return false;
        }
        wei weiVar = (wei) obj;
        return Intrinsics.f(this.a, weiVar.a) && Intrinsics.f(this.b, weiVar.b);
    }

    public final int hashCode() {
        Long l = this.a;
        int iHashCode = (l == null ? 0 : l.hashCode()) * 29791;
        String str = this.b;
        return (iHashCode + (str != null ? str.hashCode() : 0)) * 31;
    }

    public final String toString() {
        return "ListCardClickedEvent(index=" + this.a + ", is_collaborative=null, is_downloaded=null, list_id=" + this.b + ", list_type=null)";
    }
}
