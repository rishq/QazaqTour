package defpackage;

import androidx.recyclerview.widget.c;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class ke9 {
    public final ArrayList a;
    public final int[] b;
    public final int[] c;
    public final ie9 d;
    public final int e;
    public final int f;
    public final boolean g;

    public ke9(ie9 ie9Var, ArrayList arrayList, int[] iArr, int[] iArr2, boolean z) {
        int i;
        int i2;
        this.a = arrayList;
        this.b = iArr;
        this.c = iArr2;
        Arrays.fill(iArr, 0);
        Arrays.fill(iArr2, 0);
        this.d = ie9Var;
        int oldListSize = ie9Var.getOldListSize();
        this.e = oldListSize;
        int newListSize = ie9Var.getNewListSize();
        this.f = newListSize;
        this.g = z;
        je9 je9Var = arrayList.isEmpty() ? null : (je9) arrayList.get(0);
        if (je9Var == null || je9Var.a != 0 || je9Var.b != 0) {
            arrayList.add(0, new je9(0, 0, 0));
        }
        arrayList.add(new je9(oldListSize, newListSize, 0));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            je9 je9Var2 = (je9) it.next();
            for (int i3 = 0; i3 < je9Var2.c; i3++) {
                int i4 = je9Var2.a + i3;
                int i5 = je9Var2.b + i3;
                int i6 = ie9Var.areContentsTheSame(i4, i5) ? 1 : 2;
                iArr[i4] = (i5 << 4) | i6;
                iArr2[i5] = (i4 << 4) | i6;
            }
        }
        if (this.g) {
            Iterator it2 = arrayList.iterator();
            int i7 = 0;
            while (it2.hasNext()) {
                je9 je9Var3 = (je9) it2.next();
                while (true) {
                    i = je9Var3.a;
                    if (i7 < i) {
                        if (iArr[i7] == 0) {
                            int size = arrayList.size();
                            int i8 = 0;
                            for (int i9 = 0; i9 < size; i9++) {
                                je9 je9Var4 = (je9) arrayList.get(i9);
                                while (true) {
                                    i2 = je9Var4.b;
                                    if (i8 < i2) {
                                        if (iArr2[i8] == 0 && ie9Var.areItemsTheSame(i7, i8)) {
                                            int i10 = ie9Var.areContentsTheSame(i7, i8) ? 8 : 4;
                                            iArr[i7] = (i8 << 4) | i10;
                                            iArr2[i8] = i10 | (i7 << 4);
                                            break;
                                        }
                                        i8++;
                                    }
                                }
                                i8 = je9Var4.c + i2;
                            }
                        }
                        i7++;
                    }
                }
                i7 = je9Var3.c + i;
            }
        }
    }

    public static le9 d(ArrayDeque arrayDeque, int i, boolean z) {
        le9 le9Var;
        Iterator it = arrayDeque.iterator();
        while (true) {
            if (!it.hasNext()) {
                le9Var = null;
                break;
            }
            le9Var = (le9) it.next();
            if (le9Var.a == i && le9Var.c == z) {
                it.remove();
                break;
            }
        }
        while (it.hasNext()) {
            le9 le9Var2 = (le9) it.next();
            if (z) {
                le9Var2.b--;
            } else {
                le9Var2.b++;
            }
        }
        return le9Var;
    }

    public final int a(int i) {
        int i2 = this.e;
        if (i < 0 || i >= i2) {
            wg3.m(d6e.l("Index out of bounds - passed position = ", i, i2, ", old list size = "));
            return 0;
        }
        int i3 = this.b[i];
        if ((i3 & 15) == 0) {
            return -1;
        }
        return i3 >> 4;
    }

    public final void b(hoi hoiVar) {
        int[] iArr;
        ie9 ie9Var;
        int i;
        int i2;
        ArrayList arrayList;
        ke9 ke9Var = this;
        d93 d93Var = hoiVar instanceof d93 ? (d93) hoiVar : new d93(hoiVar);
        ArrayDeque arrayDeque = new ArrayDeque();
        ArrayList arrayList2 = ke9Var.a;
        boolean z = true;
        int size = arrayList2.size() - 1;
        int i3 = ke9Var.e;
        int i4 = ke9Var.f;
        int i5 = i3;
        while (size >= 0) {
            je9 je9Var = (je9) arrayList2.get(size);
            int i6 = je9Var.a;
            int i7 = je9Var.c;
            int i8 = i6 + i7;
            int i9 = je9Var.b;
            int i10 = i9 + i7;
            while (true) {
                iArr = ke9Var.b;
                ie9Var = ke9Var.d;
                boolean z2 = z;
                i = 0;
                if (i5 <= i8) {
                    break;
                }
                i5--;
                int i11 = iArr[i5];
                if ((i11 & 12) != 0) {
                    arrayList = arrayList2;
                    int i12 = i11 >> 4;
                    le9 le9VarD = d(arrayDeque, i12, false);
                    if (le9VarD != null) {
                        int i13 = (i3 - le9VarD.b) - 1;
                        d93Var.q(i5, i13);
                        if ((i11 & 4) != 0) {
                            d93Var.o(i13, z2 ? 1 : 0, ie9Var.getChangePayload(i5, i12));
                        }
                    } else {
                        arrayDeque.add(new le9(i5, (i3 - i5) - (z2 ? 1 : 0), z2));
                    }
                } else {
                    arrayList = arrayList2;
                    d93Var.m(i5, z2 ? 1 : 0);
                    i3--;
                }
                arrayList2 = arrayList;
                z = true;
            }
            ArrayList arrayList3 = arrayList2;
            while (i4 > i10) {
                i4--;
                int i14 = ke9Var.c[i4];
                if ((i14 & 12) != 0) {
                    int i15 = i14 >> 4;
                    le9 le9VarD2 = d(arrayDeque, i15, true);
                    if (le9VarD2 == null) {
                        arrayDeque.add(new le9(i4, i3 - i5, false));
                        i2 = 0;
                    } else {
                        i2 = 0;
                        d93Var.q((i3 - le9VarD2.b) - 1, i5);
                        if ((i14 & 4) != 0) {
                            d93Var.o(i5, 1, ie9Var.getChangePayload(i15, i4));
                        }
                    }
                } else {
                    i2 = i;
                    d93Var.l(i5, 1);
                    i3++;
                }
                ke9Var = this;
                i = i2;
            }
            int i16 = i9;
            int i17 = i6;
            while (i < i7) {
                if ((iArr[i17] & 15) == 2) {
                    d93Var.o(i17, 1, ie9Var.getChangePayload(i17, i16));
                }
                i17++;
                i16++;
                i++;
            }
            size--;
            ke9Var = this;
            z = true;
            i4 = i9;
            i5 = i6;
            arrayList2 = arrayList3;
        }
        d93Var.a();
    }

    public final void c(c cVar) {
        b(new xi50((Object) cVar, (byte) 3));
    }
}
