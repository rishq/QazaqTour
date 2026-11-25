package defpackage;

import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class b1l extends v3 {
    public final List c;
    public final a1l d;

    public b1l(List list, a1l a1lVar) {
        list.getClass();
        a1lVar.getClass();
        this.c = list;
        this.d = a1lVar;
    }

    public static b1l f(b1l b1lVar, List list) {
        a1l a1lVar = b1lVar.d;
        b1lVar.getClass();
        list.getClass();
        a1lVar.getClass();
        return new b1l(list, a1lVar);
    }

    public static double k(b1l b1lVar, int i) {
        vie vieVar;
        vie vieVar2;
        b1lVar.getClass();
        Iterator it = new IntRange(1, i, 1).iterator();
        double dDoubleValue = 0.0d;
        while (((oug) it).d) {
            int iNextInt = ((hug) it).nextInt();
            y0l y0lVar = (y0l) CollectionsKt.W(iNextInt, b1lVar);
            Double dValueOf = null;
            n3l n3lVar = (y0lVar == null || (vieVar2 = y0lVar.a) == null) ? null : vieVar2.d;
            y0l y0lVar2 = (y0l) CollectionsKt.W(iNextInt - 1, b1lVar);
            n3l n3lVar2 = (y0lVar2 == null || (vieVar = y0lVar2.a) == null) ? null : vieVar.d;
            if (n3lVar != null && n3lVar2 != null) {
                double d = n3lVar2.a;
                double d2 = n3lVar.a;
                if (Double.compare(d2, d) > 0) {
                    dValueOf = Double.valueOf(d2 - d);
                }
            }
            dDoubleValue += dValueOf != null ? dValueOf.doubleValue() : 0.0d;
        }
        return dDoubleValue;
    }

    @Override // defpackage.x1, java.util.Collection
    public final /* bridge */ boolean contains(Object obj) {
        if (obj instanceof y0l) {
            return super.contains((y0l) obj);
        }
        return false;
    }

    @Override // defpackage.x1
    public final int d() {
        Iterator it = this.c.iterator();
        int size = 0;
        while (it.hasNext()) {
            size += ((z0l) it.next()).a.size();
        }
        return size;
    }

    @Override // defpackage.v3, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b1l)) {
            return false;
        }
        b1l b1lVar = (b1l) obj;
        return Intrinsics.f(this.c, b1lVar.c) && this.d == b1lVar.d;
    }

    @Override // defpackage.v3, java.util.Collection, java.util.List
    public final int hashCode() {
        return this.d.hashCode() + (this.c.hashCode() * 31);
    }

    @Override // defpackage.v3, java.util.List
    public final /* bridge */ int indexOf(Object obj) {
        if (obj instanceof y0l) {
            return super.indexOf((y0l) obj);
        }
        return -1;
    }

    @Override // java.util.List
    /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
    public final y0l get(int i) {
        int i2 = i;
        for (z0l z0lVar : this.c) {
            int size = z0lVar.a.size();
            if (i2 < size) {
                return (y0l) z0lVar.a.get(i2);
            }
            i2 -= size;
        }
        wg3.m(String.valueOf(i));
        return null;
    }

    @Override // defpackage.v3, java.util.List
    public final /* bridge */ int lastIndexOf(Object obj) {
        if (obj instanceof y0l) {
            return super.lastIndexOf((y0l) obj);
        }
        return -1;
    }

    public final double n() {
        y0l y0lVar = (y0l) CollectionsKt.f0(this);
        if (y0lVar != null) {
            return y0lVar.b;
        }
        return 0.0d;
    }

    @Override // defpackage.x1
    public final String toString() {
        return "MergedPolyline(segments=" + this.c + ", source=" + this.d + ")";
    }
}
