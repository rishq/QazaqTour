package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
@lmv
public final class cww<T> {
    public static final bww Companion = new bww();
    public static final xvh[] c = {myh.a(f2i.PUBLICATION, new qtw((byte) 6)), null};
    public static final qjq d;
    public final List a;
    public final List b;

    static {
        qjq qjqVar = new qjq("androidx.savedstate.serialization.serializers.SparseArraySerializer.SparseArraySurrogate", null, 2);
        qjqVar.k("keys", false);
        qjqVar.k("values", false);
        d = qjqVar;
    }

    public /* synthetic */ cww(List list, List list2, int i) {
        if (3 != (i & 3)) {
            waj.j0(i, 3, d);
            throw null;
        }
        this.a = list;
        this.b = list2;
    }

    public cww(ArrayList arrayList, ArrayList arrayList2) {
        this.a = arrayList;
        this.b = arrayList2;
    }
}
