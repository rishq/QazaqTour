package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.collections.a;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class lwo {
    public static final lwo e;
    public final ArrayList a;
    public int b;
    public int c;
    public int d;

    static {
        List listC = a.c(new oo00(0, y9a.b));
        b1j b1jVar = b1j.c;
        b1j b1jVar2 = b1j.b;
        e1j e1jVar = new e1j(b1jVar, b1jVar2, b1jVar2);
        listC.getClass();
        e = new lwo(new nso(h1j.REFRESH, listC, 0, 0, e1jVar, null));
    }

    public lwo(int i, int i2, List list) {
        list.getClass();
        this.a = new ArrayList(list);
        Iterator it = list.iterator();
        int size = 0;
        while (it.hasNext()) {
            size += ((oo00) it.next()).b.size();
        }
        this.b = size;
        this.c = i;
        this.d = i2;
    }

    public final yn20 a(int i) {
        ArrayList arrayList;
        int iIntValue = i - this.c;
        int i2 = 0;
        while (true) {
            arrayList = this.a;
            if (iIntValue < ((oo00) arrayList.get(i2)).b.size() || i2 >= iz4.i(arrayList)) {
                break;
            }
            iIntValue -= ((oo00) arrayList.get(i2)).b.size();
            i2++;
        }
        oo00 oo00Var = (oo00) arrayList.get(i2);
        int i3 = i - this.c;
        int iF = ((f() - i) - this.d) - 1;
        int iD = d();
        int iE = e();
        int i4 = oo00Var.c;
        List list = oo00Var.d;
        if (list != null && iz4.h(list).n(iIntValue)) {
            iIntValue = ((Number) list.get(iIntValue)).intValue();
        }
        return new yn20(i4, iIntValue, i3, iF, iD, iE);
    }

    public final Object b(int i) {
        if (i < 0 || i >= f()) {
            bwm.j(f(), fbu.o(i, "Index: ", ", Size: "));
            return null;
        }
        int i2 = i - this.c;
        if (i2 < 0 || i2 >= this.b) {
            return null;
        }
        return c(i2);
    }

    public final Object c(int i) {
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            int size2 = ((oo00) arrayList.get(i2)).b.size();
            if (size2 > i) {
                break;
            }
            i -= size2;
            i2++;
        }
        return ((oo00) arrayList.get(i2)).b.get(i);
    }

    public final int d() {
        Integer numValueOf;
        int[] iArr = ((oo00) CollectionsKt.U(this.a)).a;
        iArr.getClass();
        if (iArr.length == 0) {
            numValueOf = null;
        } else {
            int i = iArr[0];
            int i2 = 1;
            int length = iArr.length - 1;
            if (1 <= length) {
                while (true) {
                    int i3 = iArr[i2];
                    if (i > i3) {
                        i = i3;
                    }
                    if (i2 == length) {
                        break;
                    }
                    i2++;
                }
            }
            numValueOf = Integer.valueOf(i);
        }
        numValueOf.getClass();
        return numValueOf.intValue();
    }

    public final int e() {
        Integer numValueOf;
        int[] iArr = ((oo00) CollectionsKt.d0(this.a)).a;
        iArr.getClass();
        if (iArr.length == 0) {
            numValueOf = null;
        } else {
            int i = iArr[0];
            int i2 = 1;
            int length = iArr.length - 1;
            if (1 <= length) {
                while (true) {
                    int i3 = iArr[i2];
                    if (i < i3) {
                        i = i3;
                    }
                    if (i2 == length) {
                        break;
                    }
                    i2++;
                }
            }
            numValueOf = Integer.valueOf(i);
        }
        numValueOf.getClass();
        return numValueOf.intValue();
    }

    public final boolean equals(Object obj) {
        if (obj == null || !(obj instanceof lwo)) {
            return false;
        }
        lwo lwoVar = (lwo) obj;
        return d() == lwoVar.d() && e() == lwoVar.e() && this.c == lwoVar.c && this.d == lwoVar.d && Intrinsics.f(this.a, lwoVar.a);
    }

    public final int f() {
        return this.c + this.b + this.d;
    }

    public final tsi g(sso ssoVar) {
        ssoVar.getClass();
        boolean z = ssoVar instanceof nso;
        ArrayList arrayList = this.a;
        if (!z) {
            if (!(ssoVar instanceof kso)) {
                k530.f("Paging received an event to process StaticList or LoadStateUpdate while\nprocessing Inserts and Drops. If you see this exception, it is most\nlikely a bug in the library. Please file a bug so we can fix it at:\nhttps://issuetracker.google.com/issues/new?component=413106");
                return null;
            }
            kso ksoVar = (kso) ssoVar;
            int i = ksoVar.b;
            int i2 = ksoVar.d;
            IntRange intRange = new IntRange(i, ksoVar.c, 1);
            Iterator it = arrayList.iterator();
            int size = 0;
            while (it.hasNext()) {
                oo00 oo00Var = (oo00) it.next();
                for (int i3 : oo00Var.a) {
                    if (intRange.n(i3)) {
                        size += oo00Var.b.size();
                        it.remove();
                        break;
                    }
                }
            }
            int i4 = this.b - size;
            this.b = i4;
            if (ksoVar.a == h1j.PREPEND) {
                int i5 = this.c;
                this.c = i2;
                return new s0p(size, i2, i5);
            }
            int i6 = this.d;
            this.d = i2;
            return new r0p(this.c + i4, size, i2, i6);
        }
        nso nsoVar = (nso) ssoVar;
        List list = nsoVar.b;
        List list2 = list;
        Iterator it2 = list2.iterator();
        int size2 = 0;
        while (it2.hasNext()) {
            size2 += ((oo00) it2.next()).b.size();
        }
        int i7 = kwo.a[nsoVar.a.ordinal()];
        if (i7 == 1) {
            k530.f("Paging received a refresh event in the middle of an actively loading generation\nof PagingData. If you see this exception, it is most likely a bug in the library.\nPlease file a bug so we can fix it at:\nhttps://issuetracker.google.com/issues/new?component=413106");
            return null;
        }
        if (i7 == 2) {
            int i8 = this.c;
            arrayList.addAll(0, list);
            this.b += size2;
            this.c = nsoVar.c;
            ArrayList arrayList2 = new ArrayList();
            Iterator it3 = list2.iterator();
            while (it3.hasNext()) {
                oz4.w(arrayList2, ((oo00) it3.next()).b);
            }
            return new t0p(arrayList2, this.c, i8);
        }
        if (i7 != 3) {
            k530.a();
            return null;
        }
        int i9 = this.d;
        int i10 = this.b;
        arrayList.addAll(arrayList.size(), list);
        this.b += size2;
        this.d = nsoVar.d;
        int i11 = this.c + i10;
        ArrayList arrayList3 = new ArrayList();
        Iterator it4 = list2.iterator();
        while (it4.hasNext()) {
            oz4.w(arrayList3, ((oo00) it4.next()).b);
        }
        return new q0p(i11, this.d, i9, arrayList3);
    }

    public final int hashCode() {
        return (this.a.hashCode() * 31) + (this.d * 31) + (this.c * 31) + (e() * 31) + (d() * 31);
    }

    public final String toString() {
        int i = this.b;
        ArrayList arrayList = new ArrayList(i);
        for (int i2 = 0; i2 < i; i2++) {
            arrayList.add(c(i2));
        }
        String strB0 = CollectionsKt.b0(arrayList, null, null, null, null, 63);
        StringBuilder sb = new StringBuilder("[(");
        jwo.n(this.c, " placeholders), ", strB0, ", (", sb);
        return d6e.q(sb, " placeholders)]", this.d);
    }

    public lwo(nso nsoVar) {
        this(nsoVar.c, nsoVar.d, nsoVar.b);
    }
}
