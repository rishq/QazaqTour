package defpackage;

import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.b;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class dq {
    public final b d;
    public final svq a = new svq(30);
    public final ArrayList b = new ArrayList();
    public final ArrayList c = new ArrayList();
    public int f = 0;
    public final c6j e = new c6j((Object) this, (byte) 7);

    public dq(b bVar) {
        this.d = bVar;
    }

    public final boolean a(int i) {
        ArrayList arrayList = this.c;
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            cq cqVar = (cq) arrayList.get(i2);
            byte b = cqVar.a;
            if (b != 8) {
                if (b == 1) {
                    int i3 = cqVar.b;
                    int i4 = cqVar.d + i3;
                    while (i3 < i4) {
                        if (f(i3, i2 + 1) == i) {
                            return true;
                        }
                        i3++;
                    }
                } else {
                    continue;
                }
            } else {
                if (f(cqVar.d, i2 + 1) == i) {
                    return true;
                }
            }
        }
        return false;
    }

    public final void b() {
        ArrayList arrayList = this.c;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            this.d.a((cq) arrayList.get(i));
        }
        k(arrayList);
        this.f = 0;
    }

    public final void c() {
        b();
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            cq cqVar = (cq) arrayList.get(i);
            byte b = cqVar.a;
            b bVar = this.d;
            if (b == 1) {
                bVar.a(cqVar);
                bVar.d(cqVar.b, cqVar.d);
            } else if (b == 2) {
                bVar.a(cqVar);
                int i2 = cqVar.b;
                int i3 = cqVar.d;
                RecyclerView recyclerView = bVar.a;
                recyclerView.W(i2, i3, true);
                recyclerView.I1 = true;
                recyclerView.F1.c += i3;
            } else if (b == 4) {
                bVar.a(cqVar);
                bVar.c(cqVar.b, cqVar.d, cqVar.c);
            } else if (b == 8) {
                bVar.a(cqVar);
                bVar.e(cqVar.b, cqVar.d);
            }
        }
        k(arrayList);
        this.f = 0;
    }

    public final void d(cq cqVar) {
        int i;
        svq svqVar;
        byte b = cqVar.a;
        if (b == 1 || b == 8) {
            k530.l("should not dispatch add or move for pre layout");
            return;
        }
        int iL = l(cqVar.b, b);
        int i2 = cqVar.b;
        byte b2 = cqVar.a;
        if (b2 == 2) {
            i = 0;
        } else {
            if (b2 != 4) {
                i1f.i(cqVar, "op should be remove or update.");
                return;
            }
            i = 1;
        }
        int i3 = 1;
        int i4 = 1;
        while (true) {
            int i5 = cqVar.d;
            svqVar = this.a;
            if (i3 >= i5) {
                break;
            }
            int iL2 = l((i * i3) + cqVar.b, cqVar.a);
            byte b3 = cqVar.a;
            if (b3 == 2 ? iL2 != iL : !(b3 == 4 && iL2 == iL + 1)) {
                cq cqVarH = h(cqVar.c, b3, iL, i4);
                e(cqVarH, i2);
                cqVarH.c = null;
                svqVar.a(cqVarH);
                if (cqVar.a == 4) {
                    i2 += i4;
                }
                i4 = 1;
                iL = iL2;
            } else {
                i4++;
            }
            i3++;
        }
        Object obj = cqVar.c;
        cqVar.c = null;
        svqVar.a(cqVar);
        if (i4 > 0) {
            cq cqVarH2 = h(obj, cqVar.a, iL, i4);
            e(cqVarH2, i2);
            cqVarH2.c = null;
            svqVar.a(cqVarH2);
        }
    }

    public final void e(cq cqVar, int i) {
        b bVar = this.d;
        bVar.a(cqVar);
        byte b = cqVar.a;
        if (b != 2) {
            if (b == 4) {
                bVar.c(i, cqVar.d, cqVar.c);
                return;
            } else {
                k530.l("only remove and update ops can be dispatched in first pass");
                return;
            }
        }
        int i2 = cqVar.d;
        RecyclerView recyclerView = bVar.a;
        recyclerView.W(i, i2, true);
        recyclerView.I1 = true;
        recyclerView.F1.c += i2;
    }

    public final int f(int i, int i2) {
        ArrayList arrayList = this.c;
        int size = arrayList.size();
        while (i2 < size) {
            cq cqVar = (cq) arrayList.get(i2);
            byte b = cqVar.a;
            int i3 = cqVar.b;
            if (b == 8) {
                if (i3 == i) {
                    i = cqVar.d;
                } else {
                    if (i3 < i) {
                        i--;
                    }
                    if (cqVar.d <= i) {
                        i++;
                    }
                }
            } else if (i3 > i) {
                continue;
            } else if (b == 2) {
                int i4 = cqVar.d;
                if (i < i3 + i4) {
                    return -1;
                }
                i -= i4;
            } else if (b == 1) {
                i += cqVar.d;
            }
            i2++;
        }
        return i;
    }

    public final boolean g() {
        return this.b.size() > 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final cq h(Object obj, int i, int i2, int i3) {
        cq cqVar = (cq) this.a.acquire();
        if (cqVar != null) {
            cqVar.a = i;
            cqVar.b = i2;
            cqVar.d = i3;
            cqVar.c = obj;
            return cqVar;
        }
        cq cqVar2 = new cq();
        cqVar2.a = i;
        cqVar2.b = i2;
        cqVar2.d = i3;
        cqVar2.c = obj;
        return cqVar2;
    }

    public final void i(cq cqVar) {
        this.c.add(cqVar);
        byte b = cqVar.a;
        b bVar = this.d;
        if (b == 1) {
            bVar.d(cqVar.b, cqVar.d);
            return;
        }
        if (b == 2) {
            int i = cqVar.b;
            int i2 = cqVar.d;
            RecyclerView recyclerView = bVar.a;
            recyclerView.W(i, i2, false);
            recyclerView.I1 = true;
            return;
        }
        if (b == 4) {
            bVar.c(cqVar.b, cqVar.d, cqVar.c);
        } else if (b == 8) {
            bVar.e(cqVar.b, cqVar.d);
        } else {
            i1f.i(cqVar, "Unknown update op type for ");
        }
    }

    /* JADX WARN: Code duplicated, block: B:102:0x0183  */
    /* JADX WARN: Code duplicated, block: B:103:0x0187  */
    /* JADX WARN: Code duplicated, block: B:184:0x009e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:185:0x011b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:188:0x010e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:189:0x018c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:198:0x0002 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:202:0x0002 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:29:0x006a  */
    /* JADX WARN: Code duplicated, block: B:30:0x006f  */
    /* JADX WARN: Code duplicated, block: B:32:0x0074  */
    /* JADX WARN: Code duplicated, block: B:36:0x008b  */
    /* JADX WARN: Code duplicated, block: B:37:0x008f  */
    /* JADX WARN: Code duplicated, block: B:39:0x0099  */
    /* JADX WARN: Code duplicated, block: B:74:0x011d  */
    /* JADX WARN: Code duplicated, block: B:75:0x011f  */
    /* JADX WARN: Code duplicated, block: B:77:0x0125  */
    /* JADX WARN: Code duplicated, block: B:80:0x0130  */
    /* JADX WARN: Code duplicated, block: B:83:0x013b  */
    /* JADX WARN: Code duplicated, block: B:86:0x0146  */
    /* JADX WARN: Code duplicated, block: B:87:0x014c  */
    /* JADX WARN: Code duplicated, block: B:88:0x014e  */
    /* JADX WARN: Code duplicated, block: B:90:0x0154  */
    /* JADX WARN: Code duplicated, block: B:93:0x015f  */
    /* JADX WARN: Code duplicated, block: B:96:0x016a  */
    /* JADX WARN: Code duplicated, block: B:99:0x0175  */
    public final void j() {
        ArrayList arrayList;
        byte b;
        byte b2;
        byte b3;
        byte b4;
        byte b5;
        cq cqVarH;
        int i;
        int i2;
        int i3;
        cq cqVarH2;
        boolean z;
        boolean z2;
        Object obj;
        cq cqVar;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        while (true) {
            arrayList = this.b;
            b = 1;
            int size = arrayList.size() - 1;
            boolean z3 = false;
            while (true) {
                b2 = 8;
                if (size < 0) {
                    size = -1;
                    break;
                }
                if (((cq) arrayList.get(size)).a != 8) {
                    z3 = true;
                } else if (z3) {
                    break;
                }
                size--;
            }
            if (size == -1) {
                break;
            }
            int i12 = size + 1;
            dq dqVar = (dq) this.e.c;
            svq svqVar = dqVar.a;
            cq cqVar2 = (cq) arrayList.get(size);
            cq cqVar3 = (cq) arrayList.get(i12);
            byte b6 = cqVar3.a;
            if (b6 == 1) {
                int i13 = cqVar2.d;
                int i14 = cqVar3.b;
                int i15 = i13 < i14 ? -1 : 0;
                int i16 = cqVar2.b;
                if (i16 < i14) {
                    i15++;
                }
                if (i14 <= i16) {
                    cqVar2.b = i16 + cqVar3.d;
                }
                int i17 = cqVar3.b;
                if (i17 <= i13) {
                    cqVar2.d = i13 + cqVar3.d;
                }
                cqVar3.b = i17 + i15;
                arrayList.set(size, cqVar3);
                arrayList.set(i12, cqVar2);
            } else if (b6 == 2) {
                int i18 = cqVar2.b;
                int i19 = cqVar2.d;
                int i20 = cqVar3.b;
                if (i18 < i19) {
                    z2 = i20 == i18 && cqVar3.d == i19 - i18;
                    z = false;
                } else if (i20 == i19 + 1 && cqVar3.d == i18 - i19) {
                    z2 = true;
                    z = true;
                } else {
                    z = true;
                    z2 = false;
                }
                if (i19 < i20) {
                    i20--;
                    cqVar3.b = i20;
                } else {
                    int i21 = cqVar3.d;
                    if (i19 < i20 + i21) {
                        cqVar3.d = i21 - 1;
                        cqVar2.a = (byte) 2;
                        cqVar2.d = 1;
                        if (cqVar3.d == 0) {
                            arrayList.remove(i12);
                            cqVar3.c = null;
                            svqVar.a(cqVar3);
                        }
                    }
                }
                int i22 = cqVar2.b;
                if (i22 <= i20) {
                    cqVar3.b = i20 + 1;
                } else {
                    int i23 = i20 + cqVar3.d;
                    if (i22 < i23) {
                        obj = null;
                        cq cqVarH3 = dqVar.h(null, 2, i22 + 1, i23 - i22);
                        cqVar3.d = cqVar2.b - cqVar3.b;
                        cqVar = cqVarH3;
                    }
                    if (z2) {
                        arrayList.set(size, cqVar3);
                        arrayList.remove(i12);
                        cqVar2.c = obj;
                        svqVar.a(cqVar2);
                    } else {
                        if (z) {
                            if (cqVar != null) {
                                i10 = cqVar2.b;
                                if (i10 > cqVar.b) {
                                    cqVar2.b = i10 - cqVar.d;
                                }
                                i11 = cqVar2.d;
                                if (i11 > cqVar.b) {
                                    cqVar2.d = i11 - cqVar.d;
                                }
                            }
                            i8 = cqVar2.b;
                            if (i8 > cqVar3.b) {
                                cqVar2.b = i8 - cqVar3.d;
                            }
                            i9 = cqVar2.d;
                            if (i9 > cqVar3.b) {
                                cqVar2.d = i9 - cqVar3.d;
                            }
                        } else {
                            if (cqVar != null) {
                                i6 = cqVar2.b;
                                if (i6 >= cqVar.b) {
                                    cqVar2.b = i6 - cqVar.d;
                                }
                                i7 = cqVar2.d;
                                if (i7 >= cqVar.b) {
                                    cqVar2.d = i7 - cqVar.d;
                                }
                            }
                            i4 = cqVar2.b;
                            if (i4 >= cqVar3.b) {
                                cqVar2.b = i4 - cqVar3.d;
                            }
                            i5 = cqVar2.d;
                            if (i5 >= cqVar3.b) {
                                cqVar2.d = i5 - cqVar3.d;
                            }
                        }
                        arrayList.set(size, cqVar3);
                        if (cqVar2.b != cqVar2.d) {
                            arrayList.set(i12, cqVar2);
                        } else {
                            arrayList.remove(i12);
                        }
                        if (cqVar != null) {
                            arrayList.add(size, cqVar);
                        }
                    }
                }
                obj = null;
                cqVar = null;
                if (z2) {
                    arrayList.set(size, cqVar3);
                    arrayList.remove(i12);
                    cqVar2.c = obj;
                    svqVar.a(cqVar2);
                } else {
                    if (z) {
                        if (cqVar != null) {
                            i10 = cqVar2.b;
                            if (i10 > cqVar.b) {
                                cqVar2.b = i10 - cqVar.d;
                            }
                            i11 = cqVar2.d;
                            if (i11 > cqVar.b) {
                                cqVar2.d = i11 - cqVar.d;
                            }
                        }
                        i8 = cqVar2.b;
                        if (i8 > cqVar3.b) {
                            cqVar2.b = i8 - cqVar3.d;
                        }
                        i9 = cqVar2.d;
                        if (i9 > cqVar3.b) {
                            cqVar2.d = i9 - cqVar3.d;
                        }
                    } else {
                        if (cqVar != null) {
                            i6 = cqVar2.b;
                            if (i6 >= cqVar.b) {
                                cqVar2.b = i6 - cqVar.d;
                            }
                            i7 = cqVar2.d;
                            if (i7 >= cqVar.b) {
                                cqVar2.d = i7 - cqVar.d;
                            }
                        }
                        i4 = cqVar2.b;
                        if (i4 >= cqVar3.b) {
                            cqVar2.b = i4 - cqVar3.d;
                        }
                        i5 = cqVar2.d;
                        if (i5 >= cqVar3.b) {
                            cqVar2.d = i5 - cqVar3.d;
                        }
                    }
                    arrayList.set(size, cqVar3);
                    if (cqVar2.b != cqVar2.d) {
                        arrayList.set(i12, cqVar2);
                    } else {
                        arrayList.remove(i12);
                    }
                    if (cqVar != null) {
                        arrayList.add(size, cqVar);
                    }
                }
            } else if (b6 == 4) {
                int i24 = cqVar2.d;
                int i25 = cqVar3.b;
                if (i24 < i25) {
                    cqVar3.b = i25 - 1;
                } else {
                    int i26 = cqVar3.d;
                    if (i24 < i25 + i26) {
                        cqVar3.d = i26 - 1;
                        cqVarH = dqVar.h(cqVar3.c, 4, cqVar2.b, 1);
                    }
                    i = cqVar2.b;
                    i2 = cqVar3.b;
                    if (i <= i2) {
                        cqVar3.b = i2 + 1;
                    } else {
                        i3 = i2 + cqVar3.d;
                        if (i < i3) {
                            int i27 = i3 - i;
                            cqVarH2 = dqVar.h(cqVar3.c, 4, i + 1, i27);
                            cqVar3.d -= i27;
                        }
                        arrayList.set(i12, cqVar2);
                        if (cqVar3.d > 0) {
                            arrayList.set(size, cqVar3);
                        } else {
                            arrayList.remove(size);
                            cqVar3.c = null;
                            svqVar.a(cqVar3);
                        }
                        if (cqVarH != null) {
                            arrayList.add(size, cqVarH);
                        }
                        if (cqVarH2 != null) {
                            arrayList.add(size, cqVarH2);
                        }
                    }
                    cqVarH2 = null;
                    arrayList.set(i12, cqVar2);
                    if (cqVar3.d > 0) {
                        arrayList.set(size, cqVar3);
                    } else {
                        arrayList.remove(size);
                        cqVar3.c = null;
                        svqVar.a(cqVar3);
                    }
                    if (cqVarH != null) {
                        arrayList.add(size, cqVarH);
                    }
                    if (cqVarH2 != null) {
                        arrayList.add(size, cqVarH2);
                    }
                }
                cqVarH = null;
                i = cqVar2.b;
                i2 = cqVar3.b;
                if (i <= i2) {
                    cqVar3.b = i2 + 1;
                } else {
                    i3 = i2 + cqVar3.d;
                    if (i < i3) {
                        int i28 = i3 - i;
                        cqVarH2 = dqVar.h(cqVar3.c, 4, i + 1, i28);
                        cqVar3.d -= i28;
                    }
                    arrayList.set(i12, cqVar2);
                    if (cqVar3.d > 0) {
                        arrayList.set(size, cqVar3);
                    } else {
                        arrayList.remove(size);
                        cqVar3.c = null;
                        svqVar.a(cqVar3);
                    }
                    if (cqVarH != null) {
                        arrayList.add(size, cqVarH);
                    }
                    if (cqVarH2 != null) {
                        arrayList.add(size, cqVarH2);
                    }
                }
                cqVarH2 = null;
                arrayList.set(i12, cqVar2);
                if (cqVar3.d > 0) {
                    arrayList.set(size, cqVar3);
                } else {
                    arrayList.remove(size);
                    cqVar3.c = null;
                    svqVar.a(cqVar3);
                }
                if (cqVarH != null) {
                    arrayList.add(size, cqVarH);
                }
                if (cqVarH2 != null) {
                    arrayList.add(size, cqVarH2);
                }
            }
        }
        int size2 = arrayList.size();
        int i29 = 0;
        while (i29 < size2) {
            cq cqVarH4 = (cq) arrayList.get(i29);
            byte b7 = cqVarH4.a;
            if (b7 != b) {
                svq svqVar2 = this.a;
                b bVar = this.d;
                if (b7 != 2) {
                    if (b7 == 4) {
                        int i30 = cqVarH4.b;
                        int i31 = cqVarH4.d + i30;
                        byte b8 = -1;
                        int i32 = i30;
                        int i33 = 0;
                        while (i30 < i31) {
                            if (bVar.b(i30) != null || a(i30)) {
                                if (b8 == 0) {
                                    d(h(cqVarH4.c, 4, i32, i33));
                                    i32 = i30;
                                    i33 = 0;
                                }
                                b8 = b;
                            } else {
                                if (b8 == b) {
                                    i(h(cqVarH4.c, 4, i32, i33));
                                    i32 = i30;
                                    i33 = 0;
                                }
                                b8 = 0;
                            }
                            i33 += b;
                            i30++;
                        }
                        if (i33 != cqVarH4.d) {
                            Object obj2 = cqVarH4.c;
                            cqVarH4.c = null;
                            svqVar2.a(cqVarH4);
                            cqVarH4 = h(obj2, 4, i32, i33);
                        }
                        if (b8 == 0) {
                            d(cqVarH4);
                        } else {
                            i(cqVarH4);
                        }
                    } else if (b7 == b2) {
                        i(cqVarH4);
                    }
                    b3 = b;
                } else {
                    int i34 = cqVarH4.b;
                    int i35 = cqVarH4.d + i34;
                    int i36 = i34;
                    byte b9 = -1;
                    int i37 = 0;
                    while (i36 < i35) {
                        if (bVar.b(i36) != null || a(i36)) {
                            b4 = b;
                            if (b9 == 0) {
                                d(h(null, 2, i34, i37));
                                b5 = b4;
                            } else {
                                b5 = 0;
                            }
                            b9 = b4;
                        } else {
                            b4 = b;
                            if (b9 == b) {
                                i(h(null, 2, i34, i37));
                                b5 = b4;
                            } else {
                                b5 = 0;
                            }
                            b9 = 0;
                        }
                        if (b5 != 0) {
                            i36 -= i37;
                            i35 -= i37;
                            i37 = b4;
                        } else {
                            i37++;
                        }
                        i36++;
                        b = b4;
                    }
                    b3 = b;
                    if (i37 != cqVarH4.d) {
                        cqVarH4.c = null;
                        svqVar2.a(cqVarH4);
                        cqVarH4 = h(null, 2, i34, i37);
                    }
                    if (b9 == 0) {
                        d(cqVarH4);
                    } else {
                        i(cqVarH4);
                    }
                }
            } else {
                b3 = b;
                i(cqVarH4);
            }
            i29++;
            b = b3;
            b2 = 8;
        }
        arrayList.clear();
    }

    public final void k(ArrayList arrayList) {
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            cq cqVar = (cq) arrayList.get(i);
            cqVar.c = null;
            this.a.a(cqVar);
        }
        arrayList.clear();
    }

    public final int l(int i, int i2) {
        int i3;
        int i4;
        ArrayList arrayList = this.c;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            cq cqVar = (cq) arrayList.get(size);
            byte b = cqVar.a;
            int i5 = cqVar.b;
            if (b == 8) {
                int i6 = cqVar.d;
                if (i5 < i6) {
                    i4 = i6;
                    i3 = i5;
                } else {
                    i3 = i6;
                    i4 = i5;
                }
                if (i < i3 || i > i4) {
                    if (i < i5) {
                        if (i2 == 1) {
                            cqVar.b = i5 + 1;
                            cqVar.d = i6 + 1;
                        } else if (i2 == 2) {
                            cqVar.b = i5 - 1;
                            cqVar.d = i6 - 1;
                        }
                    }
                } else if (i3 == i5) {
                    if (i2 == 1) {
                        cqVar.d = i6 + 1;
                    } else if (i2 == 2) {
                        cqVar.d = i6 - 1;
                    }
                    i++;
                } else {
                    if (i2 == 1) {
                        cqVar.b = i5 + 1;
                    } else if (i2 == 2) {
                        cqVar.b = i5 - 1;
                    }
                    i--;
                }
            } else if (i5 <= i) {
                if (b == 1) {
                    i -= cqVar.d;
                } else if (b == 2) {
                    i += cqVar.d;
                }
            } else if (i2 == 1) {
                cqVar.b = i5 + 1;
            } else if (i2 == 2) {
                cqVar.b = i5 - 1;
            }
        }
        for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
            cq cqVar2 = (cq) arrayList.get(size2);
            byte b2 = cqVar2.a;
            int i7 = cqVar2.d;
            svq svqVar = this.a;
            if (b2 == 8) {
                if (i7 == cqVar2.b || i7 < 0) {
                    arrayList.remove(size2);
                    cqVar2.c = null;
                    svqVar.a(cqVar2);
                }
            } else if (i7 <= 0) {
                arrayList.remove(size2);
                cqVar2.c = null;
                svqVar.a(cqVar2);
            }
        }
        return i;
    }
}
