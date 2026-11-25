package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public abstract class ug6 {
    public static final ArrayList a(h220 h220Var) {
        long j;
        Object next;
        Object next2;
        boolean z;
        List<r020> list = h220Var.b;
        ArrayList arrayList = new ArrayList();
        for (r020 r020Var : list) {
            Long itemLocalId = r020Var.getItemLocalId();
            long j2 = 0;
            long jLongValue = itemLocalId != null ? itemLocalId.longValue() : 0L;
            Long itemRemoteId = r020Var.getItemRemoteId();
            long jLongValue2 = itemRemoteId != null ? itemRemoteId.longValue() : 0L;
            int i = tg6.a[r020Var.getType().ordinal()];
            rg6 ng6Var = null;
            if (i == 1) {
                Iterator it = h220Var.c.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        j = j2;
                        next = null;
                        break;
                    }
                    next = it.next();
                    y60 y60Var = ((t60) next).f;
                    j = j2;
                    long j3 = y60Var.a;
                    long j4 = y60Var.b;
                    boolean z2 = jLongValue == j3 && jLongValue != j;
                    boolean z3 = jLongValue2 == j4 && jLongValue2 != j;
                    if (z2 || z3) {
                        break;
                    }
                    j2 = j;
                }
                t60 t60Var = (t60) next;
                if (t60Var != null) {
                    Long remoteId = r020Var.getRemoteId();
                    ng6Var = new ng6(new dji(remoteId != null ? remoteId.longValue() : j, r020Var.getId()), r020Var.getCreatedAt(), r020Var.getUpdatedAt(), t60Var);
                }
            } else {
                if (i != 2 && i != 3) {
                    k530.a();
                    return null;
                }
                Iterator it2 = h220Var.d.iterator();
                do {
                    if (!it2.hasNext()) {
                        next2 = null;
                        break;
                    }
                    next2 = it2.next();
                    b40 b40Var = (b40) next2;
                    long localId = b40Var.getLocalId();
                    long remoteId2 = b40Var.getRemoteId();
                    boolean z4 = jLongValue == localId && jLongValue != 0;
                    z = jLongValue2 == remoteId2 && jLongValue2 != 0;
                    if (z4) {
                        break;
                    }
                } while (!z);
                b40 b40Var2 = (b40) next2;
                if (b40Var2 != null) {
                    Long remoteId3 = r020Var.getRemoteId();
                    ng6Var = new mg6(new dji(remoteId3 != null ? remoteId3.longValue() : 0L, r020Var.getId()), r020Var.getCreatedAt(), r020Var.getUpdatedAt(), b40Var2);
                }
            }
            if (ng6Var != null) {
                arrayList.add(ng6Var);
            }
        }
        return arrayList;
    }
}
