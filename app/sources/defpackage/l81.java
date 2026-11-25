package defpackage;

import java.util.ArrayList;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class l81 implements mok {
    public final /* synthetic */ byte a;
    public final Object b;
    public final Object c;

    public /* synthetic */ l81(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // defpackage.mok
    public final nok b(ook ookVar, List list, long j) {
        ArrayList arrayList;
        Pair pair;
        byte b = this.a;
        Object obj = this.b;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                ((bwq) obj).setParentLayoutDirection((huh) obj2);
                return ook.w0(ookVar, 0, 0, qa0.q);
            default:
                ArrayList arrayList2 = new ArrayList(list.size());
                List list2 = list;
                int size = list2.size();
                for (int i = 0; i < size; i++) {
                    Object obj3 = list.get(i);
                    if (!(((znk) obj3).r() instanceof vny)) {
                        arrayList2.add(obj3);
                    }
                }
                List list3 = (List) ((Function0) obj2).invoke();
                if (list3 != null) {
                    ArrayList arrayList3 = new ArrayList(list3.size());
                    int size2 = list3.size();
                    int i2 = 0;
                    while (i2 < size2) {
                        zis zisVar = (zis) list3.get(i2);
                        if (zisVar != null) {
                            float f = zisVar.b;
                            float f2 = zisVar.a;
                            pair = new Pair(((znk) arrayList2.get(i2)).S(e96.b(0, (int) Math.floor(zisVar.c - f2), 0, (int) Math.floor(zisVar.d - f), 5)), new mug((((long) Math.round(f)) & 4294967295L) | (((long) Math.round(f2)) << 32)));
                        } else {
                            pair = null;
                        }
                        if (pair != null) {
                            arrayList3.add(pair);
                        }
                        i2++;
                        list2 = list2;
                    }
                    arrayList = arrayList3;
                } else {
                    arrayList = null;
                }
                List list4 = list2;
                ArrayList arrayList4 = new ArrayList(list.size());
                int size3 = list4.size();
                for (int i3 = 0; i3 < size3; i3++) {
                    Object obj4 = list.get(i3);
                    if (((znk) obj4).r() instanceof vny) {
                        arrayList4.add(obj4);
                    }
                }
                return ook.w0(ookVar, b96.h(j), b96.g(j), new mdw((Object) arrayList, (Object) bb20.j0(arrayList4, (Function0) obj), (byte) 19));
        }
    }
}
