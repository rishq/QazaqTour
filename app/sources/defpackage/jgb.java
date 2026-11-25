package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class jgb {
    public static final jgb d;
    public final List a;
    public final List b;
    public final List c;

    static {
        y9a y9aVar = y9a.b;
        d = new jgb(y9aVar, y9aVar, y9aVar);
    }

    public jgb(List list, List list2, List list3) {
        list.getClass();
        list2.getClass();
        list3.getClass();
        this.a = list;
        this.b = list2;
        this.c = list3;
    }

    public final zfb a() {
        x8k gjpVar;
        if (equals(d)) {
            return zfb.f;
        }
        List list = this.a;
        list.getClass();
        List list2 = list;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list2) {
            if (!((kb00) obj).b) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(jz4.q(10, arrayList));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(scj.U((kb00) it.next()));
        }
        tfg tfgVarC0 = isg.c0(arrayList2);
        ArrayList arrayList3 = new ArrayList();
        for (Object obj2 : list2) {
            if (((kb00) obj2).b) {
                arrayList3.add(obj2);
            }
        }
        ArrayList arrayList4 = new ArrayList(jz4.q(10, arrayList3));
        Iterator it2 = arrayList3.iterator();
        while (it2.hasNext()) {
            arrayList4.add(scj.U((kb00) it2.next()));
        }
        tfg tfgVarC1 = isg.c0(arrayList4);
        List list3 = this.b;
        list3.getClass();
        ArrayList<bfp> arrayList5 = new ArrayList();
        for (Object obj3 : list3) {
            bfp bfpVar = (bfp) obj3;
            if (bfpVar.e || bfpVar.g) {
                arrayList5.add(obj3);
            }
        }
        ArrayList arrayList6 = new ArrayList(jz4.q(10, arrayList5));
        for (bfp bfpVar2 : arrayList5) {
            bfpVar2.getClass();
            String str = bfpVar2.b;
            vie vieVar = bfpVar2.c;
            int i = cfp.a[bfpVar2.f.ordinal()];
            if (i == 1) {
                gjpVar = new gjp(bfpVar2.a, str, vieVar, bfpVar2.d, bfpVar2.g);
            } else {
                if (i != 2) {
                    k530.a();
                    return null;
                }
                gjpVar = new hjp(bfpVar2.a, str, vieVar, bfpVar2.d, bfpVar2.g);
            }
            arrayList6.add(gjpVar);
        }
        tfg tfgVarC2 = isg.c0(arrayList6);
        List list4 = this.c;
        list4.getClass();
        List list5 = list4;
        ArrayList arrayList7 = new ArrayList(jz4.q(10, list5));
        Iterator it3 = list5.iterator();
        while (it3.hasNext()) {
            arrayList7.add(aij.R((umq) it3.next()));
        }
        return new zfb(tfgVarC0, tfgVarC1, tfgVarC2, isg.c0(arrayList7));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof jgb)) {
            return false;
        }
        jgb jgbVar = (jgb) obj;
        return Intrinsics.f(this.a, jgbVar.a) && Intrinsics.f(this.b, jgbVar.b) && Intrinsics.f(this.c, jgbVar.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + fbu.b(this.a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        return u.l(")", rr4.x("MarkerModels(trailMarkers=", ", parkMarkers=", ", poiMarkers=", this.a, this.b), this.c);
    }
}
