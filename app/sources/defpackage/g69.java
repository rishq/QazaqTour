package defpackage;

import ch.qos.logback.core.CoreConstants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class g69 {
    public static final nv5 c = new nv5();
    public static int d = 1;
    public static final int e;
    public static final int f;
    public static final int g;
    public static final int h;
    public static final int i;
    public static final int j;
    public static final int k;
    public static final int l;
    public static final g69 m;
    public static final g69 n;
    public static final g69 o;
    public static final g69 p;
    public static final g69 q;
    public static final v2y r;
    public static final v2y s;
    public final List a;
    public final int b;

    static {
        int iD = nv5.D();
        e = iD;
        int iD2 = nv5.D();
        f = iD2;
        int iD3 = nv5.D();
        g = iD3;
        int iD4 = nv5.D();
        h = iD4;
        int iD5 = nv5.D();
        i = iD5;
        int iD6 = nv5.D();
        j = iD6;
        int iD7 = nv5.D() - 1;
        k = iD7;
        int i2 = iD | iD2 | iD3;
        l = i2;
        m = new g69(iD7);
        n = new g69(iD5 | iD6);
        new g69(iD);
        new g69(iD2);
        new g69(iD3);
        o = new g69(i2);
        new g69(iD4);
        p = new g69(iD5);
        q = new g69(iD6);
        new g69(iD2 | iD5 | iD6);
        r = myh.b(bw2.h);
        s = myh.b(bw2.i);
    }

    public g69(int i2, List list) {
        list.getClass();
        this.a = list;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            i2 &= ~((e69) it.next()).a();
        }
        this.b = i2;
    }

    public final boolean a(int i2) {
        return (this.b & i2) != 0;
    }

    public final List b() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!g69.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        obj.getClass();
        g69 g69Var = (g69) obj;
        return Intrinsics.f(this.a, g69Var.a) && this.b == g69Var.b;
    }

    public final int hashCode() {
        return (this.a.hashCode() * 31) + this.b;
    }

    public final String toString() {
        Object next;
        Iterator it = ((List) r.getValue()).iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (((f69) next).a != this.b);
        f69 f69Var = (f69) next;
        String strB0 = f69Var != null ? f69Var.b : null;
        if (strB0 == null) {
            List<f69> list = (List) s.getValue();
            ArrayList arrayList = new ArrayList();
            for (f69 f69Var2 : list) {
                String str = a(f69Var2.a) ? f69Var2.b : null;
                if (str != null) {
                    arrayList.add(str);
                }
            }
            strB0 = CollectionsKt.b0(arrayList, " | ", null, null, null, 62);
        }
        return phd.c(CoreConstants.RIGHT_PARENTHESIS_CHAR, this.a, u.u("DescriptorKindFilter(", strB0, ", "));
    }

    public g69(int i2) {
        this(i2, y9a.b);
    }
}
