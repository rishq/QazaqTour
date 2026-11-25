package defpackage;

import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
@lmv
public final class x4i {
    public static final w4i Companion = new w4i();
    public static final xvh[] e = {null, null, myh.a(f2i.PUBLICATION, new alg(25)), null};
    public final String a;
    public final String b;
    public final List c;
    public final Integer d;

    public x4i(String str, String str2, ArrayList arrayList) {
        List listF0 = CollectionsKt.F0(200, arrayList);
        int size = arrayList.size();
        Integer numValueOf = size <= 200 ? null : Integer.valueOf(size);
        listF0.getClass();
        this.a = str;
        this.b = str2;
        this.c = listF0;
        this.d = numValueOf;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!x4i.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        obj.getClass();
        x4i x4iVar = (x4i) obj;
        return Intrinsics.f(this.a, x4iVar.a) && Intrinsics.f(this.b, x4iVar.b) && Intrinsics.f(this.c, x4iVar.c);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        String str = this.b;
        return this.c.hashCode() + ((iHashCode + (str != null ? str.hashCode() : 0)) * 31);
    }

    public /* synthetic */ x4i(int i, Integer num, String str, String str2, List list) {
        if (15 != (i & 15)) {
            waj.j0(i, 15, v4i.a.getDescriptor());
            throw null;
        }
        this.a = str;
        this.b = str2;
        this.c = list;
        this.d = num;
    }
}
