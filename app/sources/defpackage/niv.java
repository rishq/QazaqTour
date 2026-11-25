package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.List;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public abstract class niv {
    public static final Comparator[] a;
    public static final giv b;

    static {
        Comparator[] comparatorArr = new Comparator[2];
        int i = 0;
        while (i < 2) {
            comparatorArr[i] = new ne6((Object) new ne6(i == 0 ? gp6.g : gp6.e), (byte) 24);
            i++;
        }
        a = comparatorArr;
        b = giv.k;
    }

    public static final void a(civ civVar, ArrayList arrayList, gp gpVar, gp gpVar2, jgl jglVar) {
        whv whvVar = civVar.d;
        Object objG = whvVar.b.g(hiv.n);
        if (objG == null) {
            objG = Boolean.FALSE;
        }
        boolean zBooleanValue = ((Boolean) objG).booleanValue();
        if ((zBooleanValue || ((Boolean) gpVar2.invoke(civVar)).booleanValue()) && ((Boolean) gpVar.invoke(civVar)).booleanValue()) {
            arrayList.add(civVar);
        }
        if (zBooleanValue) {
            jglVar.i(civVar.f, b(civVar, gpVar, gpVar2, civ.j(7, civVar)));
            return;
        }
        List listJ = civ.j(7, civVar);
        int size = listJ.size();
        for (int i = 0; i < size; i++) {
            a((civ) listJ.get(i), arrayList, gpVar, gpVar2, jglVar);
        }
    }

    /* JADX WARN: Code duplicated, block: B:32:0x00d8  */
    public static final ArrayList b(civ civVar, gp gpVar, gp gpVar2, List list) {
        int i;
        jgl jglVar = lug.a;
        jgl jglVar2 = new jgl();
        ArrayList arrayList = new ArrayList();
        int size = list.size();
        for (int i2 = 0; i2 < size; i2++) {
            a((civ) list.get(i2), arrayList, gpVar, gpVar2, jglVar2);
        }
        int i3 = 1;
        char c = civVar.c.A == huh.Rtl ? (char) 1 : (char) 0;
        ArrayList arrayList2 = new ArrayList(arrayList.size() / 2);
        int size2 = arrayList.size() - 1;
        if (size2 >= 0) {
            int i4 = 0;
            while (true) {
                civ civVar2 = (civ) arrayList.get(i4);
                if (i4 == 0) {
                    i = i3;
                    arrayList2.add(new Pair(civVar2.h(), iz4.l(civVar2)));
                    break;
                }
                float f = civVar2.h().b;
                float f2 = civVar2.h().d;
                int i5 = f >= f2 ? i3 : 0;
                int size3 = arrayList2.size() - i3;
                if (size3 >= 0) {
                    int i6 = 0;
                    while (true) {
                        zis zisVar = (zis) ((Pair) arrayList2.get(i6)).b;
                        float f3 = zisVar.b;
                        i = i3;
                        float f4 = zisVar.d;
                        int i7 = f3 >= f4 ? i : 0;
                        if (i5 == 0 && i7 == 0 && Math.max(f, f3) < Math.min(f2, f4)) {
                            arrayList2.set(i6, new Pair(new zis(Math.max(zisVar.a, 0.0f), Math.max(zisVar.b, f), Math.min(zisVar.c, Float.POSITIVE_INFINITY), Math.min(f4, f2)), ((Pair) arrayList2.get(i6)).c));
                            ((List) ((Pair) arrayList2.get(i6)).c).add(civVar2);
                            break;
                        }
                        if (i6 != size3) {
                            i6++;
                            i3 = i;
                        }
                    }
                } else {
                    i = i3;
                }
                arrayList2.add(new Pair(civVar2.h(), iz4.l(civVar2)));
                break;
                if (i4 == size2) {
                    break;
                }
                i4++;
                i3 = i;
            }
        }
        nz4.u(gp6.h, arrayList2);
        ArrayList arrayList3 = new ArrayList();
        Comparator comparator = a[c ^ 1];
        int size4 = arrayList2.size();
        for (int i8 = 0; i8 < size4; i8++) {
            Pair pair = (Pair) arrayList2.get(i8);
            nz4.u(comparator, (List) pair.c);
            arrayList3.addAll((Collection) pair.c);
        }
        nz4.u(new tz4(b, (byte) 3), arrayList3);
        int size5 = 0;
        while (size5 <= arrayList3.size() - 1) {
            List list2 = (List) jglVar2.b(((civ) arrayList3.get(size5)).f);
            if (list2 != null) {
                if (((Boolean) gpVar2.invoke(arrayList3.get(size5))).booleanValue()) {
                    size5++;
                } else {
                    arrayList3.remove(size5);
                }
                arrayList3.addAll(size5, list2);
                size5 += list2.size();
            } else {
                size5++;
            }
        }
        return arrayList3;
    }
}
