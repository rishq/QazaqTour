package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class gk7 implements mok {
    public final /* synthetic */ byte a;
    public final Object b;

    public /* synthetic */ gk7(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // defpackage.mok
    public final nok b(ook ookVar, List list, long j) {
        Integer num;
        switch (this.a) {
            case 0:
                w5x w5xVar = (w5x) this.b;
                list.getClass();
                List list2 = list;
                ArrayList arrayList = new ArrayList(jz4.q(10, list2));
                Iterator it = list2.iterator();
                while (it.hasNext()) {
                    arrayList.add(((znk) it.next()).S(j));
                }
                Iterator it2 = arrayList.iterator();
                if (it2.hasNext()) {
                    Integer numValueOf = Integer.valueOf(((jdq) it2.next()).c);
                    while (it2.hasNext()) {
                        Integer numValueOf2 = Integer.valueOf(((jdq) it2.next()).c);
                        if (numValueOf.compareTo(numValueOf2) < 0) {
                            numValueOf = numValueOf2;
                        }
                    }
                    num = numValueOf;
                } else {
                    num = null;
                }
                return ook.w0(ookVar, b96.h(j), (int) (((Number) w5xVar.getValue()).floatValue() * (num != null ? num.intValue() : 0)), new nb4((Object) arrayList, (Object) w5xVar, (byte) 24));
            default:
                return ook.w0(ookVar, b96.h(j), b96.g(j), new nwh((Object) list, (Object) this, (byte) 4));
        }
    }
}
