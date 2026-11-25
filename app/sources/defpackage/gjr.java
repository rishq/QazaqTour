package defpackage;

import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class gjr {
    public final kjr a;
    public final j4d b;
    public final ofy c;
    public final s9 d;

    public gjr(kjr kjrVar, j4d j4dVar, ofy ofyVar, s9 s9Var) {
        j4dVar.getClass();
        ofyVar.getClass();
        s9Var.getClass();
        this.a = kjrVar;
        this.b = j4dVar;
        this.c = ofyVar;
        this.d = s9Var;
        v0s v0sVar = kjrVar.c;
        dgh[] dghVarArr = kjr.d;
        if (((Boolean) v0sVar.getValue(kjrVar, dghVarArr[2])).booleanValue()) {
            return;
        }
        tfj.b(ofyVar.a(), "PromotionDeeplinkRepositoryImpl", "Attempting to migrate deprecated promotion", null, 12);
        String str = (String) kjrVar.a.getValue(kjrVar, dghVarArr[0]);
        str = StringsKt.T(str) ? null : str;
        if (str != null && !StringsKt.T(str)) {
            try {
                t8h t8hVar = u8h.d;
                t8hVar.getClass();
                z39 z39Var = (z39) t8hVar.b(z39.Companion.serializer(), str);
                String str2 = z39Var.a;
                Map map = z39Var.b;
                String str3 = z39Var.d;
                if (str2 != null && !StringsKt.T(str2) && !StringsKt.T(str3)) {
                    String str4 = z39Var.a;
                    str4.getClass();
                    l6t l6tVar = new l6t(str4, str3, null, (String) map.get(y39.HEADER), (String) map.get(y39.SUBHEADER), z39Var.c);
                    tfj.b(ofyVar.a(), "PromotionDeeplinkRepositoryImpl", "Migrated legacy promotion: " + l6tVar, null, 12);
                    g(l6tVar);
                }
            } catch (Exception e) {
                tfj.k(ofyVar.a(), "PromotionDeeplinkRepositoryImpl", "Error deserializing cached LegacyPromotion", e, null, null, 24);
            }
        }
        kjr kjrVar2 = this.a;
        v0s v0sVar2 = kjrVar2.c;
        dgh[] dghVarArr2 = kjr.d;
        v0sVar2.setValue(kjrVar2, dghVarArr2[2], Boolean.TRUE);
        kjr kjrVar3 = this.a;
        kjrVar3.a.setValue(kjrVar3, dghVarArr2[0], "");
    }

    public static Pair b(String str) {
        if (!StringsKt.L(str, "~", false)) {
            return null;
        }
        List listSplit$default = StringsKt__StringsKt.split$default(str, new String[]{"~"}, false, 0, 6, null);
        String str2 = (String) listSplit$default.get(0);
        String str3 = (String) listSplit$default.get(1);
        if (listSplit$default.size() != 2 || StringsKt.T(str2) || StringsKt.T(str3)) {
            return null;
        }
        return new Pair(str2, str3);
    }

    public final void a(nnx nnxVar) {
        nnxVar.getClass();
        ofy ofyVar = this.c;
        tfj.b(ofyVar.a(), "PromotionDeeplinkRepositoryImpl", "Cleared promotion cache for " + nnxVar, null, 12);
        LinkedHashMap linkedHashMap = new LinkedHashMap(d());
        linkedHashMap.remove(nnxVar);
        try {
            t8h t8hVar = u8h.d;
            LinkedHashMap linkedHashMap2 = new LinkedHashMap(rjk.a(linkedHashMap.size()));
            for (Object obj : linkedHashMap.entrySet()) {
                linkedHashMap2.put(((nnx) ((Map.Entry) obj).getKey()).getSerializedName(), ((Map.Entry) obj).getValue());
            }
            t8hVar.getClass();
            String strC = t8hVar.c(new ydi(gdx.a, l6t.Companion.serializer()), linkedHashMap2);
            kjr kjrVar = this.a;
            kjrVar.b.setValue(kjrVar, kjr.d[1], strC);
        } catch (Exception e) {
            tfj.k(ofyVar.a(), "PromotionDeeplinkRepositoryImpl", "Error serializing new promotion map", e, null, null, 24);
        }
    }

    public final bk8 c(nnx nnxVar) {
        nnxVar.getClass();
        l6t l6tVar = (l6t) d().get(nnxVar);
        if (l6tVar == null) {
            l6tVar = null;
        } else if (!e(l6tVar.a)) {
            a(nnxVar);
            l6tVar = null;
        }
        ofy ofyVar = this.c;
        if (l6tVar == null) {
            tfj.b(ofyVar.a(), "PromotionDeeplinkRepositoryImpl", "No valid promotion found for " + nnxVar, null, 12);
            return null;
        }
        String str = l6tVar.c;
        String str2 = l6tVar.b;
        if (str == null || StringsKt.T(str)) {
            tfj.b(ofyVar.a(), "PromotionDeeplinkRepositoryImpl", "No offerId found for " + nnxVar + ", checking productId", null, 12);
            str = StringsKt.L(str2, "initial", false) ? "introprice" : null;
        }
        if (str == null) {
            y2r.Companion.getClass();
            bk8 bk8Var = new bk8(o2r.d(str2));
            tfj.b(ofyVar.a(), "PromotionDeeplinkRepositoryImpl", "Could not build discount offer, returning standard offer: " + bk8Var, null, 12);
            return bk8Var;
        }
        o2r o2rVar = y2r.Companion;
        String str3 = l6tVar.a;
        o2rVar.getClass();
        bk8 bk8Var2 = new bk8(o2r.a(str2, str, str3));
        tfj.b(ofyVar.a(), "PromotionDeeplinkRepositoryImpl", "Returning valid cached promotion: " + bk8Var2, null, 12);
        return bk8Var2;
    }

    public final Map d() {
        kjr kjrVar = this.a;
        v0s v0sVar = kjrVar.b;
        String str = (String) v0sVar.getValue(kjrVar, kjr.d[1]);
        if (StringsKt.T(str)) {
            str = null;
        }
        if (str == null || StringsKt.T(str)) {
            aaa aaaVar = aaa.b;
            aaaVar.getClass();
            return aaaVar;
        }
        try {
            t8h t8hVar = u8h.d;
            t8hVar.getClass();
            Map map = (Map) t8hVar.b(new ydi(gdx.a, l6t.Companion.serializer()), str);
            LinkedHashMap linkedHashMap = new LinkedHashMap(rjk.a(map.size()));
            for (Object obj : map.entrySet()) {
                linkedHashMap.put((nnx) inx.b(onx.Companion, (String) ((Map.Entry) obj).getKey()), ((Map.Entry) obj).getValue());
            }
            return linkedHashMap;
        } catch (Exception e) {
            tfj.k(this.c.a(), "PromotionDeeplinkRepositoryImpl", "Error deserializing stored promotion map", e, null, null, 24);
            v0sVar.setValue(kjrVar, kjr.d[1], "");
            aaa aaaVar2 = aaa.b;
            aaaVar2.getClass();
            return aaaVar2;
        }
    }

    public final boolean e(String str) {
        if (!StringsKt.T(str)) {
            List listSplit$default = StringsKt__StringsKt.split$default(this.b.b("promotion_ended_android"), new String[]{","}, false, 0, 6, null);
            if ((listSplit$default instanceof Collection) && listSplit$default.isEmpty()) {
                return true;
            }
            Iterator it = listSplit$default.iterator();
            while (it.hasNext()) {
                if (str.equalsIgnoreCase((String) it.next())) {
                }
            }
            return true;
        }
        return false;
    }

    public final void f(LinkedHashMap linkedHashMap) {
        String str = (String) linkedHashMap.get(qj10.CampaignId.getKey());
        Object obj = null;
        String str2 = str != null ? str : null;
        if (str2 == null || !e(str2)) {
            tfj.k(this.c.a(), "PromotionDeeplinkRepositoryImpl", "Deeplink params are not valid: ".concat(str2 == null ? "null" : u54.a(str2)), null, null, null, 28);
            return;
        }
        String str3 = (String) linkedHashMap.get(qj10.PeakOffer.getKey());
        Pair pairB = str3 != null ? b(str3) : null;
        String str4 = (String) linkedHashMap.get(qj10.PlusOffer.getKey());
        Pair pairB2 = str4 != null ? b(str4) : null;
        ws10 ws10Var = this.d.a.k;
        ws10Var.getClass();
        onx onxVar = ws10Var.i().a;
        onx.Companion.getClass();
        if (inx.e(onxVar)) {
            return;
        }
        if (pairB != null) {
            String str5 = (String) pairB.b;
            String str6 = (String) pairB.c;
            str5.getClass();
            g(new l6t(str2, str5, str6, null, null, null));
        }
        if (onxVar.equals(mnx.INSTANCE)) {
            return;
        }
        if (pairB2 != null) {
            String str7 = (String) pairB2.b;
            String str8 = (String) pairB2.c;
            str7.getClass();
            g(new l6t(str2, str7, str8, null, null, null));
            return;
        }
        Object obj2 = linkedHashMap.get(qj10.SheetProductId.getKey());
        String str9 = (String) obj2;
        if (str9 != null && !StringsKt.T(str9)) {
            obj = obj2;
        }
        String str10 = (String) obj;
        if (str10 != null) {
            g(new l6t(str2, str10, null, (String) linkedHashMap.get(qj10.SheetHeaderText.getKey()), (String) linkedHashMap.get(qj10.SheetSubHeaderText.getKey()), (String) linkedHashMap.get(qj10.SheetButtonText.getKey())));
        }
    }

    public final void g(l6t l6tVar) {
        ofy ofyVar = this.c;
        LinkedHashMap linkedHashMap = new LinkedHashMap(d());
        b20 b20Var = y20.Companion;
        String str = l6tVar.b;
        b20Var.getClass();
        linkedHashMap.put(b20.c(str), l6tVar);
        try {
            t8h t8hVar = u8h.d;
            LinkedHashMap linkedHashMap2 = new LinkedHashMap(rjk.a(linkedHashMap.size()));
            for (Object obj : linkedHashMap.entrySet()) {
                linkedHashMap2.put(((nnx) ((Map.Entry) obj).getKey()).getSerializedName(), ((Map.Entry) obj).getValue());
            }
            t8hVar.getClass();
            String strC = t8hVar.c(new ydi(gdx.a, l6t.Companion.serializer()), linkedHashMap2);
            kjr kjrVar = this.a;
            kjrVar.b.setValue(kjrVar, kjr.d[1], strC);
            tfj.b(ofyVar.a(), "PromotionDeeplinkRepositoryImpl", "Cached new map of promos: ".concat(strC), null, 12);
        } catch (Exception e) {
            tfj.k(ofyVar.a(), "PromotionDeeplinkRepositoryImpl", "Error serializing new promotion map", e, null, null, 24);
        }
    }
}
