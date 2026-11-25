package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.a;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class wto {
    public final o0p a;
    public final ArrayList b;
    public final ArrayList c;
    public final LinkedHashMap d;
    public int e;
    public int f;
    public int g;
    public int h;
    public int i;
    public final sm3 j;
    public final sm3 k;
    public final LinkedHashMap l;
    public final vge m;

    public wto(o0p o0pVar) {
        this.a = o0pVar;
        ArrayList arrayList = new ArrayList();
        this.b = arrayList;
        this.c = arrayList;
        this.d = new LinkedHashMap();
        this.j = ut3.I(-1, null, null, 6);
        this.k = ut3.I(-1, null, null, 6);
        this.l = new LinkedHashMap();
        vge vgeVar = new vge((byte) 19);
        vgeVar.H(h1j.REFRESH, a1j.b);
        this.m = vgeVar;
    }

    public final x1p a(yn20 yn20Var) {
        Integer numValueOf;
        int iAbs;
        o0p o0pVar = this.a;
        byte b = o0pVar.a;
        ArrayList arrayList = this.c;
        List listM0 = CollectionsKt.M0(arrayList);
        if (yn20Var != null) {
            int i = yn20Var.b;
            int i2 = yn20Var.e;
            int iD = d();
            int i3 = -this.e;
            int size = (arrayList.size() - 1) - this.e;
            int i4 = i3;
            while (i4 < i2) {
                iD += i4 > size ? b : ((u1p) arrayList.get(this.e + i4)).b.size();
                i4++;
            }
            if (i < 0) {
                iAbs = Math.abs(i) + (((u1p) arrayList.get(this.e + i2)).b.size() - 1);
            } else {
                iAbs = yn20Var.a;
                if (iAbs >= 0) {
                    iAbs = yn20Var.f;
                }
            }
            int i5 = iD + iAbs;
            if (i2 < i3) {
                i5 -= b;
            }
            numValueOf = Integer.valueOf(i5);
        } else {
            numValueOf = null;
        }
        return new x1p(listM0, numValueOf, o0pVar, d());
    }

    public final void b(kso ksoVar) {
        int iC = ksoVar.c();
        int i = ksoVar.d;
        h1j h1jVar = ksoVar.a;
        ArrayList arrayList = this.c;
        if (iC > arrayList.size()) {
            throw new IllegalStateException(("invalid drop count. have " + arrayList.size() + " but wanted to drop " + ksoVar.c()).toString());
        }
        this.l.remove(h1jVar);
        this.m.H(h1jVar, b1j.c);
        int i2 = uto.a[h1jVar.ordinal()];
        LinkedHashMap linkedHashMap = this.d;
        ArrayList arrayList2 = this.b;
        if (i2 == 2) {
            int iC2 = ksoVar.c();
            for (int i3 = 0; i3 < iC2; i3++) {
                linkedHashMap.remove(Integer.valueOf(((u1p) arrayList2.remove(0)).hashCode()));
            }
            this.e -= ksoVar.c();
            if (i == Integer.MIN_VALUE) {
                i = 0;
            }
            this.f = i;
            int i4 = this.h + 1;
            this.h = i4;
            this.j.mo44trySendJP2dKIU(Integer.valueOf(i4));
            return;
        }
        if (i2 != 3) {
            i1f.i(h1jVar, "cannot drop ");
            return;
        }
        int iC3 = ksoVar.c();
        for (int i5 = 0; i5 < iC3; i5++) {
            linkedHashMap.remove(Integer.valueOf(((u1p) arrayList2.remove(arrayList.size() - 1)).hashCode()));
        }
        if (i == Integer.MIN_VALUE) {
            i = 0;
        }
        this.g = i;
        int i6 = this.i + 1;
        this.i = i6;
        this.k.mo44trySendJP2dKIU(Integer.valueOf(i6));
    }

    public final kso c(h1j h1jVar, bo20 bo20Var) {
        h1jVar.getClass();
        bo20Var.getClass();
        o0p o0pVar = this.a;
        int i = o0pVar.e;
        if (i != Integer.MAX_VALUE) {
            ArrayList arrayList = this.c;
            if (arrayList.size() > 2 && e() > i) {
                if (h1jVar == h1j.REFRESH) {
                    bwm.s(h1jVar, "Drop LoadType must be PREPEND or APPEND, but got ");
                    return null;
                }
                int iD = 0;
                int i2 = 0;
                int i3 = 0;
                while (arrayList.size() - i2 > 2 && e() - i3 > i) {
                    int[] iArr = uto.a;
                    int size = iArr[h1jVar.ordinal()] == 2 ? ((u1p) arrayList.get(i2)).b.size() : ((u1p) arrayList.get((arrayList.size() - 1) - i2)).b.size();
                    if (((iArr[h1jVar.ordinal()] == 2 ? bo20Var.a : bo20Var.b) - i3) - size < o0pVar.b) {
                        break;
                    }
                    i3 += size;
                    i2++;
                }
                if (i2 != 0) {
                    int[] iArr2 = uto.a;
                    int size2 = iArr2[h1jVar.ordinal()] == 2 ? -this.e : ((arrayList.size() - 1) - this.e) - (i2 - 1);
                    int size3 = iArr2[h1jVar.ordinal()] == 2 ? (i2 - 1) - this.e : (arrayList.size() - 1) - this.e;
                    if (o0pVar.c) {
                        if (h1jVar == h1j.PREPEND) {
                            iD = d() + i3;
                        } else {
                            iD = (o0pVar.c ? this.g : 0) + i3;
                        }
                    }
                    return new kso(h1jVar, size2, size3, iD);
                }
            }
        }
        return null;
    }

    public final int d() {
        if (this.a.c) {
            return this.f;
        }
        return 0;
    }

    public final int e() {
        Iterator it = this.c.iterator();
        int size = 0;
        while (it.hasNext()) {
            size += ((u1p) it.next()).b.size();
        }
        return size;
    }

    public final boolean f(int i, h1j h1jVar, u1p u1pVar, Object obj) {
        h1jVar.getClass();
        u1pVar.getClass();
        int i2 = u1pVar.e;
        List list = u1pVar.b;
        int i3 = u1pVar.f;
        int i4 = uto.a[h1jVar.ordinal()];
        LinkedHashMap linkedHashMap = this.d;
        ArrayList arrayList = this.b;
        ArrayList arrayList2 = this.c;
        if (i4 == 1) {
            if (!arrayList2.isEmpty()) {
                k530.f("cannot receive multiple init calls");
                return false;
            }
            if (i != 0) {
                k530.f("init loadId must be the initial value, 0");
                return false;
            }
            arrayList.add(u1pVar);
            linkedHashMap.put(Integer.valueOf(u1pVar.hashCode()), obj);
            this.e = 0;
            if (i3 == Integer.MIN_VALUE) {
                i3 = 0;
            }
            this.g = i3;
            if (i2 == Integer.MIN_VALUE) {
                i2 = 0;
            }
            this.f = i2;
            Unit unit = Unit.a;
            return true;
        }
        LinkedHashMap linkedHashMap2 = this.l;
        if (i4 != 2) {
            if (i4 != 3) {
                k530.a();
                return false;
            }
            if (arrayList2.isEmpty()) {
                k530.f("should've received an init before append");
                return false;
            }
            if (i == this.i) {
                arrayList.add(u1pVar);
                linkedHashMap.put(Integer.valueOf(u1pVar.hashCode()), obj);
                if (i3 == Integer.MIN_VALUE) {
                    int size = (this.a.c ? this.g : 0) - list.size();
                    i3 = size < 0 ? 0 : size;
                }
                this.g = i3 != Integer.MIN_VALUE ? i3 : 0;
                linkedHashMap2.remove(h1j.APPEND);
                return true;
            }
        } else {
            if (arrayList2.isEmpty()) {
                k530.f("should've received an init before prepend");
                return false;
            }
            if (i == this.h) {
                arrayList.add(0, u1pVar);
                linkedHashMap.put(Integer.valueOf(u1pVar.hashCode()), obj);
                this.e++;
                if (i2 == Integer.MIN_VALUE) {
                    int iD = d() - list.size();
                    i2 = iD < 0 ? 0 : iD;
                }
                this.f = i2 != Integer.MIN_VALUE ? i2 : 0;
                linkedHashMap2.remove(h1j.PREPEND);
                return true;
            }
        }
        return false;
    }

    public final nso g(u1p u1pVar, h1j h1jVar) {
        int size;
        int i;
        u1pVar.getClass();
        h1jVar.getClass();
        int[] iArr = uto.a;
        int i2 = iArr[h1jVar.ordinal()];
        if (i2 == 1) {
            size = 0;
        } else if (i2 == 2) {
            size = 0 - this.e;
        } else {
            if (i2 != 3) {
                k530.a();
                return null;
            }
            size = (this.c.size() - this.e) - 1;
        }
        List listC = a.c(new oo00(size, u1pVar.b));
        int i3 = iArr[h1jVar.ordinal()];
        o0p o0pVar = this.a;
        vge vgeVar = this.m;
        if (i3 == 1) {
            int iD = d();
            i = o0pVar.c ? this.g : 0;
            e1j e1jVarI = vgeVar.I();
            listC.getClass();
            return new nso(h1j.REFRESH, listC, iD, i, e1jVarI, null);
        }
        if (i3 == 2) {
            int iD2 = d();
            e1j e1jVarI2 = vgeVar.I();
            listC.getClass();
            return new nso(h1j.PREPEND, listC, iD2, -1, e1jVarI2, null);
        }
        if (i3 != 3) {
            k530.a();
            return null;
        }
        i = o0pVar.c ? this.g : 0;
        e1j e1jVarI3 = vgeVar.I();
        listC.getClass();
        return new nso(h1j.APPEND, listC, -1, i, e1jVarI3, null);
    }
}
