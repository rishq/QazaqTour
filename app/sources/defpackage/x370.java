package defpackage;

import java.util.ArrayList;
import java.util.BitSet;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class x370 {
    public final String a;
    public final boolean b;
    public final n360 c;
    public final BitSet d;
    public final BitSet e;
    public final j52 f;
    public final j52 g;
    public final /* synthetic */ x170 h;

    public x370(x170 x170Var, String str, n360 n360Var, BitSet bitSet, BitSet bitSet2, j52 j52Var, j52 j52Var2) {
        this.h = x170Var;
        this.a = str;
        this.d = bitSet;
        this.e = bitSet2;
        this.f = j52Var;
        this.g = new j52(0);
        for (Integer num : (e52) j52Var2.keySet()) {
            ArrayList arrayList = new ArrayList();
            arrayList.add((Long) j52Var2.get(num));
            this.g.put(num, arrayList);
        }
        this.b = false;
        this.c = n360Var;
    }

    public final void a(wis wisVar) {
        ln60 ln60Var = (ln60) this.h.c;
        int iE = wisVar.e();
        Boolean bool = (Boolean) wisVar.a;
        if (bool != null) {
            this.e.set(iE, bool.booleanValue());
        }
        Boolean bool2 = (Boolean) wisVar.b;
        if (bool2 != null) {
            this.d.set(iE, bool2.booleanValue());
        }
        if (((Long) wisVar.c) != null) {
            Integer numValueOf = Integer.valueOf(iE);
            j52 j52Var = this.f;
            Long l = (Long) j52Var.get(numValueOf);
            long jLongValue = ((Long) wisVar.c).longValue() / 1000;
            if (l == null || jLongValue > l.longValue()) {
                j52Var.put(Integer.valueOf(iE), Long.valueOf(jLongValue));
            }
        }
        if (((Long) wisVar.d) != null) {
            Integer numValueOf2 = Integer.valueOf(iE);
            j52 j52Var2 = this.g;
            List arrayList = (List) j52Var2.get(numValueOf2);
            if (arrayList == null) {
                arrayList = new ArrayList();
                j52Var2.put(Integer.valueOf(iE), arrayList);
            }
            if (wisVar.j()) {
                arrayList.clear();
            }
            ay60.a();
            wu30 wu30Var = ln60Var.h;
            i460 i460Var = se40.o0;
            String str = this.a;
            if (wu30Var.e2(str, i460Var) && wisVar.i()) {
                arrayList.clear();
            }
            ay60.a();
            boolean zE2 = ln60Var.h.e2(str, i460Var);
            Long l2 = (Long) wisVar.d;
            if (!zE2) {
                arrayList.add(Long.valueOf(l2.longValue() / 1000));
                return;
            }
            long jLongValue2 = l2.longValue() / 1000;
            if (arrayList.contains(Long.valueOf(jLongValue2))) {
                return;
            }
            arrayList.add(Long.valueOf(jLongValue2));
        }
    }

    public x370(x170 x170Var, String str) {
        this.h = x170Var;
        this.a = str;
        this.b = true;
        this.d = new BitSet();
        this.e = new BitSet();
        this.f = new j52(0);
        this.g = new j52(0);
    }
}
