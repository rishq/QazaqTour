package defpackage;

import com.alltrails.guides.ui.GuideScreenKey;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class sd1 implements Function0 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ e1i c;

    public /* synthetic */ sd1(e1i e1iVar, byte b) {
        this.b = b;
        this.c = e1iVar;
    }

    /* JADX WARN: Code duplicated, block: B:123:0x025c  */
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        t0i t0iVarY;
        Iterable iterable;
        byte b = this.b;
        Object obj = null;
        boolean z = false;
        e1i e1iVar = this.c;
        switch (b) {
            case 0:
                t0i t0iVarY2 = si3.y(e1iVar);
                if (t0iVarY2 != null) {
                    return Integer.valueOf(t0iVarY2.a);
                }
                return null;
            case 1:
                if (e1iVar.j.b() || (t0iVarY = si3.y(e1iVar)) == null) {
                    return null;
                }
                return Integer.valueOf(t0iVarY.a);
            case 2:
                return Boolean.valueOf(si3.G(e1iVar, "areaTrailListHeader"));
            case 3:
                return Boolean.valueOf(e1iVar.j.b());
            case 4:
                return Integer.valueOf(e1iVar.e.d());
            case 5:
                return Integer.valueOf(e1iVar.e.d());
            case 6:
                List list = e1iVar.h().k;
                ArrayList arrayList = new ArrayList(jz4.q(10, list));
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(((t0i) it.next()).k);
                }
                ArrayList arrayList2 = new ArrayList();
                for (Object obj2 : arrayList) {
                    if (obj2 instanceof GuideScreenKey) {
                        arrayList2.add(obj2);
                    }
                }
                return arrayList2;
            case 7:
                for (Object obj3 : e1iVar.h().k) {
                    if (((t0i) obj3).k.equals("guides_landing_location_header")) {
                        obj = obj3;
                        return Boolean.valueOf(obj != null);
                    }
                }
                return Boolean.valueOf(obj != null);
            case 8:
                return Boolean.valueOf(e1iVar.e.d() == 0);
            case 9:
                Integer numValueOf = Integer.valueOf(e1iVar.e.d());
                if (e1iVar.j.b()) {
                    return null;
                }
                return numValueOf;
            case 10:
                t0i t0iVar = (t0i) CollectionsKt.f0(e1iVar.h().k);
                if (t0iVar != null && t0iVar.a >= e1iVar.h().n - 3) {
                    z = true;
                }
                return Boolean.valueOf(z);
            case 11:
                List list2 = e1iVar.h().k;
                ArrayList arrayList3 = new ArrayList(jz4.q(10, list2));
                Iterator it2 = list2.iterator();
                while (it2.hasNext()) {
                    arrayList3.add(Integer.valueOf(((t0i) it2.next()).a));
                }
                return arrayList3;
            case 12:
                return Boolean.valueOf(e1iVar.j.b());
            case 13:
                e1iVar.getClass();
                List list3 = e1iVar.h().k;
                if (list3.isEmpty()) {
                    iterable = y9a.b;
                } else {
                    ArrayList arrayList4 = new ArrayList();
                    for (Object obj4 : list3) {
                        t0i t0iVar2 = (t0i) obj4;
                        t0iVar2.getClass();
                        int iMax = Integer.max(0, e1iVar.h().l - t0iVar2.o);
                        int i = t0iVar2.o;
                        int i2 = t0iVar2.p;
                        if (Float.max(0.0f, 100.0f - (((Integer.max(0, (i + i2) - e1iVar.h().m) + iMax) * 100.0f) / i2)) >= 100.0f) {
                            arrayList4.add(obj4);
                        }
                    }
                    iterable = arrayList4;
                }
                Iterable iterable2 = iterable;
                ArrayList arrayList5 = new ArrayList(jz4.q(10, iterable2));
                Iterator it3 = iterable2.iterator();
                while (it3.hasNext()) {
                    arrayList5.add(((t0i) it3.next()).k);
                }
                if (!arrayList5.isEmpty()) {
                    Iterator it4 = arrayList5.iterator();
                    while (it4.hasNext()) {
                        if (Intrinsics.f(it4.next(), "parkHeader")) {
                            z = true;
                        }
                    }
                }
                return Boolean.valueOf(z);
            case 14:
                List list4 = e1iVar.h().k;
                ArrayList arrayList6 = new ArrayList(jz4.q(10, list4));
                Iterator it5 = list4.iterator();
                while (it5.hasNext()) {
                    arrayList6.add(((t0i) it5.next()).l);
                }
                ArrayList arrayList7 = new ArrayList();
                for (Object obj5 : arrayList6) {
                    if (obj5 instanceof ujp) {
                        arrayList7.add(obj5);
                    }
                }
                return arrayList7;
            case 15:
                xs3 xs3Var = e1iVar.e;
                if (xs3Var.d() == 0 && xs3Var.e() == 0) {
                    z = true;
                }
                return Boolean.valueOf(z);
            case 16:
                return Boolean.valueOf(e1iVar.e.e() > 0);
            case 17:
                return Integer.valueOf(e1iVar.e.d());
            case 18:
                return Boolean.valueOf(e1iVar.e.d() > 0);
            case 19:
                return Boolean.valueOf(si3.G(e1iVar, "tripAssistantEntryPoint"));
            case 20:
                if (e1iVar.e.d() == 0 && e1iVar.e.e() == 0) {
                    z = true;
                }
                return Boolean.valueOf(z);
            case 21:
                return Boolean.valueOf(e1iVar.j.b());
            case 22:
                return Boolean.valueOf(e1iVar.d() || e1iVar.c());
            case 23:
                return Float.valueOf(e1iVar.e.d() == 0 ? e1iVar.e.e() * 0.5f : 0.0f);
            case 24:
                return Integer.valueOf((e1iVar.e.d() * 1000) + e1iVar.e.e());
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                return Integer.valueOf(e1iVar.e.e());
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                return Boolean.valueOf(e1iVar.e.d() > 0);
            default:
                return Integer.valueOf(e1iVar.e.d());
        }
    }
}
