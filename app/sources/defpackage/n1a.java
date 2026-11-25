package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class n1a implements p1a {
    public static final n1a h = new n1a(vok.Imperial, null, isg.H(new mai[0]));
    public final vok a;
    public final n3l b;
    public final tfg c;
    public final tfg d;
    public final zb30 e;
    public final tfg f;
    public final tfg g;

    public n1a(vok vokVar, n3l n3lVar, tfg tfgVar) {
        vokVar.getClass();
        this.a = vokVar;
        this.b = n3lVar;
        this.c = tfgVar;
        ArrayList arrayList = new ArrayList();
        Iterator it = tfgVar.b.iterator();
        while (it.hasNext()) {
            oz4.w(arrayList, ((mai) it.next()).a);
        }
        tfg tfgVarC0 = isg.c0(arrayList);
        this.d = tfgVarC0;
        zb30 zb30VarA0 = gfj.a0(tfgVarC0);
        this.e = zb30VarA0;
        this.f = w0a.e(zb30VarA0, this.a);
        this.g = w0a.d(tfgVarC0, this.a);
    }

    public static n1a e(n1a n1aVar, vok vokVar, n3l n3lVar, tfg tfgVar, int i) {
        if ((i & 1) != 0) {
            vokVar = n1aVar.a;
        }
        if ((i & 2) != 0) {
            n3lVar = n1aVar.b;
        }
        n1aVar.getClass();
        vokVar.getClass();
        return new n1a(vokVar, n3lVar, tfgVar);
    }

    @Override // defpackage.p1a
    public final tfg b() {
        return this.g;
    }

    @Override // defpackage.p1a
    public final n3l c() {
        return this.b;
    }

    @Override // defpackage.p1a
    public final tfg d() {
        return this.d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n1a)) {
            return false;
        }
        n1a n1aVar = (n1a) obj;
        return this.a == n1aVar.a && Intrinsics.f(this.b, n1aVar.b) && this.c.equals(n1aVar.c);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        n3l n3lVar = this.b;
        return this.c.b.hashCode() + ((iHashCode + (n3lVar == null ? 0 : Double.hashCode(n3lVar.a))) * 31);
    }

    public final String toString() {
        return "MultiSegment(measurementSystem=" + this.a + ", progress=" + this.b + ", elevationLines=" + this.c + ")";
    }
}
