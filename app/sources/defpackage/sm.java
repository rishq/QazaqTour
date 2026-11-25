package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.ranges.IntRange;
import kotlin.ranges.a;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class sm implements um {
    public static final sm a = new sm();
    public static final ArrayList b;

    static {
        a aVarK = ixr.k(2, new IntRange(1, 12, 1));
        ArrayList arrayList = new ArrayList();
        Iterator it = aVarK.iterator();
        while (it.hasNext()) {
            int iNextInt = ((hug) it).nextInt();
            oz4.w(arrayList, iz4.j(new h6y(fbu.f(iNextInt, "loadingStub"), "------------------", false), new h6y(fbu.f(iNextInt + 1, "loadingStub"), "------------", false)));
        }
        b = arrayList;
    }

    @Override // defpackage.um
    public final List a() {
        return b;
    }

    public final boolean equals(Object obj) {
        return this == obj || (obj instanceof sm);
    }

    public final int hashCode() {
        return -1198374401;
    }

    public final String toString() {
        return "Loading";
    }
}
