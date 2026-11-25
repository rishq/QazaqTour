package defpackage;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class x99 {
    public ArrayList a;
    public ArrayList b;
    public ArrayList c;

    public ArrayList a() {
        ArrayList arrayList = new ArrayList();
        Iterator it = this.b.iterator();
        while (it.hasNext()) {
            String str = (String) qb40.d.c.a((qa40) it.next());
            if (!TextUtils.isEmpty(str)) {
                arrayList.add(str);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        chj.e0(arrayList2, new nb40(4, "gad:dynamite_module:experiment_id", ""));
        chj.e0(arrayList2, oy2.j);
        chj.e0(arrayList2, oy2.k);
        chj.e0(arrayList2, oy2.l);
        chj.e0(arrayList2, oy2.m);
        chj.e0(arrayList2, oy2.n);
        chj.e0(arrayList2, oy2.D);
        chj.e0(arrayList2, oy2.o);
        chj.e0(arrayList2, oy2.v);
        chj.e0(arrayList2, oy2.w);
        chj.e0(arrayList2, oy2.x);
        chj.e0(arrayList2, oy2.y);
        chj.e0(arrayList2, oy2.z);
        chj.e0(arrayList2, oy2.A);
        chj.e0(arrayList2, oy2.B);
        chj.e0(arrayList2, oy2.C);
        chj.e0(arrayList2, oy2.p);
        chj.e0(arrayList2, oy2.q);
        chj.e0(arrayList2, oy2.r);
        chj.e0(arrayList2, oy2.s);
        chj.e0(arrayList2, oy2.t);
        chj.e0(arrayList2, oy2.u);
        arrayList.addAll(arrayList2);
        return arrayList;
    }

    public ArrayList b() {
        ArrayList arrayListA = a();
        Iterator it = this.c.iterator();
        while (it.hasNext()) {
            String str = (String) qb40.d.c.a((qa40) it.next());
            if (!TextUtils.isEmpty(str)) {
                arrayListA.add(str);
            }
        }
        ArrayList arrayList = new ArrayList();
        chj.e0(arrayList, zi3.j);
        arrayListA.addAll(arrayList);
        return arrayListA;
    }
}
