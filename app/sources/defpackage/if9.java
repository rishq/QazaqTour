package defpackage;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
@lmv
public final class if9 {
    public static final hf9 Companion = new hf9();
    public static final xvh[] e;
    public final List a;
    public final List b;
    public final List c;
    public final List d;

    static {
        f2i f2iVar = f2i.PUBLICATION;
        e = new xvh[]{myh.a(f2iVar, new ga9((byte) 7)), myh.a(f2iVar, new ga9((byte) 8)), myh.a(f2iVar, new ga9((byte) 9)), myh.a(f2iVar, new ga9((byte) 10))};
    }

    public /* synthetic */ if9(int i, List list, List list2, List list3, List list4) {
        if (15 != (i & 15)) {
            waj.j0(i, 15, gf9.a.getDescriptor());
            throw null;
        }
        this.a = list;
        this.b = list2;
        this.c = list3;
        this.d = list4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof if9)) {
            return false;
        }
        if9 if9Var = (if9) obj;
        return Intrinsics.f(this.a, if9Var.a) && Intrinsics.f(this.b, if9Var.b) && Intrinsics.f(this.c, if9Var.c) && Intrinsics.f(this.d, if9Var.d);
    }

    public final int hashCode() {
        List list = this.a;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        List list2 = this.b;
        int iHashCode2 = (iHashCode + (list2 == null ? 0 : list2.hashCode())) * 31;
        List list3 = this.c;
        int iHashCode3 = (iHashCode2 + (list3 == null ? 0 : list3.hashCode())) * 31;
        List list4 = this.d;
        return iHashCode3 + (list4 != null ? list4.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbX = rr4.x("DifficultyChips(easy=", ", moderate=", ", hard=", this.a, this.b);
        sbX.append(this.c);
        sbX.append(", strenuous=");
        sbX.append(this.d);
        sbX.append(")");
        return sbX.toString();
    }

    public if9(ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, ArrayList arrayList4) {
        this.a = arrayList;
        this.b = arrayList2;
        this.c = arrayList3;
        this.d = arrayList4;
    }
}
