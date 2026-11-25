package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class nkh {
    public int a;
    public zi3 b;
    public final ArrayList c = new ArrayList(0);
    public nkh d;
    public nkh e;
    public hkh f;
    public final ArrayList g;

    public nkh(int i) {
        this.a = i;
        q2l.a.getClass();
        List listA = p2l.a();
        ArrayList arrayList = new ArrayList(jz4.q(10, listA));
        Iterator it = listA.iterator();
        while (it.hasNext()) {
            ((mch) ((q2l) it.next())).getClass();
            arrayList.add(new vdh());
        }
        this.g = arrayList;
    }

    public final zi3 a() {
        zi3 zi3Var = this.b;
        if (zi3Var != null) {
            return zi3Var;
        }
        Intrinsics.l("classifier");
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!nkh.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        obj.getClass();
        nkh nkhVar = (nkh) obj;
        return this.a == nkhVar.a && a().equals(nkhVar.a()) && Intrinsics.f(this.c, nkhVar.c) && Intrinsics.f(this.e, nkhVar.e) && Intrinsics.f(this.d, nkhVar.d) && Intrinsics.f(this.f, nkhVar.f) && Intrinsics.f(this.g, nkhVar.g);
    }

    public final int hashCode() {
        return this.c.hashCode() + ((a().hashCode() + (this.a * 31)) * 31);
    }
}
