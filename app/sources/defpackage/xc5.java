package defpackage;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract class xc5 {
    public static final HashSet a(h220 h220Var) {
        h220Var.getClass();
        List<r020> list = h220Var.b;
        ArrayList arrayList = new ArrayList(jz4.q(10, list));
        for (r020 r020Var : list) {
            r020.b type = r020Var.getType();
            Long itemRemoteId = r020Var.getItemRemoteId();
            long jLongValue = 0;
            Long lValueOf = Long.valueOf(itemRemoteId != null ? itemRemoteId.longValue() : 0L);
            Long itemLocalId = r020Var.getItemLocalId();
            if (itemLocalId != null) {
                jLongValue = itemLocalId.longValue();
            }
            arrayList.add(new eji(type, lValueOf, Long.valueOf(jLongValue)));
        }
        ArrayList arrayList2 = new ArrayList(jz4.q(10, arrayList));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(d((eji) it.next()));
        }
        return CollectionsKt.K0(arrayList2);
    }

    public static final nhn b(vf3 vf3Var) {
        byte b = 0;
        return new nhn(new qin(vf3Var, new e42(new ij((byte) 16), (byte) 3), b), b);
    }

    public static final d4y c(wc5 wc5Var) {
        if (wc5Var instanceof vc5) {
            return c4y.a;
        }
        if (!(wc5Var instanceof uc5)) {
            k530.a();
            return null;
        }
        uc5 uc5Var = (uc5) wc5Var;
        List list = uc5Var.a;
        list.getClass();
        List<eji> list2 = list;
        ArrayList arrayList = new ArrayList(jz4.q(10, list2));
        for (eji ejiVar : list2) {
            r020.b type = ejiVar.getType();
            Long itemRemoteId = ejiVar.getItemRemoteId();
            long jLongValue = 0;
            Long lValueOf = Long.valueOf(itemRemoteId != null ? itemRemoteId.longValue() : 0L);
            Long itemLocalId = ejiVar.getItemLocalId();
            if (itemLocalId != null) {
                jLongValue = itemLocalId.longValue();
            }
            arrayList.add(new eji(type, lValueOf, Long.valueOf(jLongValue)));
        }
        ArrayList arrayList2 = new ArrayList(jz4.q(10, arrayList));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(d((eji) it.next()));
        }
        return new b4y(sjk.m(q8f.a(new lb1(arrayList2))), a(uc5Var.c), a(uc5Var.d));
    }

    public static final b510 d(eji ejiVar) {
        ejiVar.getClass();
        Long itemRemoteId = ejiVar.getItemRemoteId();
        if (itemRemoteId != null && itemRemoteId.longValue() == 0) {
            r020.b type = ejiVar.getType();
            Long itemLocalId = ejiVar.getItemLocalId();
            return new z410(type, itemLocalId != null ? itemLocalId.longValue() : 0L);
        }
        r020.b type2 = ejiVar.getType();
        Long itemRemoteId2 = ejiVar.getItemRemoteId();
        return new a510(type2, itemRemoteId2 != null ? itemRemoteId2.longValue() : 0L);
    }
}
