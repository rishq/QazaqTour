package defpackage;

import com.alltrails.invalid.localmunity.service.privacy.a;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public abstract class gr20 {
    public static final zq20 a(h50 h50Var) {
        u7r level;
        h50Var.getClass();
        String str = h50Var.d;
        String str2 = h50Var.g;
        String str3 = h50Var.e;
        String apiValue = null;
        if (str3 == null) {
            str3 = null;
        }
        if (str3 == null) {
            str3 = "";
        }
        String str4 = str2 == null ? null : str2;
        if (str4 == null) {
            str4 = "";
        }
        String str5 = h50Var.h;
        if (str5 == null) {
            str5 = null;
        }
        if (str5 == null) {
            str5 = "";
        }
        zq20 zq20Var = new zq20(str, str3, str4, str5);
        Long lValueOf = Long.valueOf(h50Var.a);
        if (!(lValueOf.longValue() > 0)) {
            lValueOf = null;
        }
        zq20Var.setLocalId(lValueOf != null ? lValueOf.longValue() : 0L);
        zq20Var.setRemoteId(h50Var.b);
        zq20Var.setMapLocalId(h50Var.c);
        zq20Var.setName(h50Var.d);
        if (str2 == null) {
            str2 = null;
        }
        zq20Var.setDescription(str2 != null ? str2 : "");
        zq20Var.setOrder(h50Var.j);
        zq20Var.setMarkedForSync(h50Var.p);
        zq20Var.setMarkedForDeletion(h50Var.q);
        g50 g50Var = h50Var.l;
        zq20Var.setWaypointCategoryId(g50Var != null ? Long.valueOf(g50Var.m423getCanonicalId8pZCcOg()) : null);
        a aVar = h50Var.m;
        a.c cVar = aVar instanceof a.c ? (a.c) aVar : null;
        if (cVar != null && (level = cVar.getLevel()) != null) {
            apiValue = level.getApiValue();
        }
        zq20Var.setContentPrivacy(apiValue);
        zq20Var.setGlobal(h50Var.n);
        k40 k40Var = h50Var.k;
        k40Var.getClass();
        k8j k8jVar = new k8j();
        j40 j40Var = k40Var.a;
        vie vieVar = k40Var.b;
        if (j40Var != null) {
            k8jVar.setCityId(j40Var.a);
            k8jVar.setCity(j40Var.b);
            k8jVar.setCountryName(j40Var.c);
            k8jVar.setCountry(j40Var.d);
            k8jVar.setRegion(j40Var.e);
            k8jVar.setRegionName(j40Var.f);
            k8jVar.setPostalCode(j40Var.g);
            k8jVar.setAddress1(j40Var.h);
            k8jVar.setAddress2(j40Var.i);
        }
        k8jVar.setLat(vieVar.b);
        k8jVar.setLng(vieVar.c);
        zq20Var.setLocation(k8jVar);
        return zq20Var;
    }

    public static final ArrayList b(List list) {
        list.getClass();
        List list2 = list;
        ArrayList arrayList = new ArrayList(jz4.q(10, list2));
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            arrayList.add(a((h50) it.next()));
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            if (((zq20) obj).getLocation() != null) {
                arrayList2.add(obj);
            }
        }
        return new ArrayList(arrayList2);
    }
}
