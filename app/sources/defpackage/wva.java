package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.text.b;
import kotlinx.serialization.json.JsonDecodingException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract class wva {
    public static final /* synthetic */ t9h a = al6.L(u8h.d, ja1.A);

    public static final Object a(k9h k9hVar) {
        k9hVar.getClass();
        Long lValueOf = null;
        if (k9hVar instanceof hah) {
            hah hahVar = (hah) k9hVar;
            if (hahVar.l()) {
                cmg cmgVar = l9h.a;
                if (hahVar instanceof y9h) {
                    return null;
                }
                return hahVar.k();
            }
            Object objD = l9h.d(hahVar);
            if (objD != null || (objD = l9h.e(hahVar)) != null) {
                return objD;
            }
            try {
                lValueOf = Long.valueOf(l9h.i(hahVar));
            } catch (JsonDecodingException unused) {
            }
            return lValueOf == null ? b.f(hahVar.k()) : lValueOf;
        }
        if (k9hVar instanceof w8h) {
            return e((w8h) k9hVar);
        }
        if (!(k9hVar instanceof bah)) {
            k530.a();
            return null;
        }
        Map map = ((bah) k9hVar).b;
        LinkedHashMap linkedHashMap = new LinkedHashMap(rjk.a(map.size()));
        for (Map.Entry entry : map.entrySet()) {
            linkedHashMap.put(entry.getKey(), a((k9h) entry.getValue()));
        }
        return linkedHashMap;
    }

    public static final /* synthetic */ w8h b(Collection collection) {
        Collection collection2 = collection;
        ArrayList arrayList = new ArrayList(jz4.q(10, collection2));
        Iterator it = collection2.iterator();
        while (it.hasNext()) {
            arrayList.add(c(it.next()));
        }
        return new w8h(arrayList);
    }

    public static final k9h c(Object obj) {
        if (obj == null) {
            return y9h.INSTANCE;
        }
        if (obj instanceof Map) {
            return d((Map) obj);
        }
        if (obj instanceof Collection) {
            return b((Collection) obj);
        }
        if (obj instanceof Boolean) {
            cmg cmgVar = l9h.a;
            return new v9h((Boolean) obj, false, null);
        }
        if (obj instanceof Number) {
            return l9h.a((Number) obj);
        }
        return obj instanceof String ? l9h.b((String) obj) : l9h.b(obj.toString());
    }

    public static final bah d(Map map) {
        ArrayList arrayList = new ArrayList();
        for (Map.Entry entry : map.entrySet()) {
            Object key = entry.getKey();
            String str = key instanceof String ? (String) key : null;
            Pair pair = str != null ? new Pair(str, c(entry.getValue())) : null;
            if (pair != null) {
                arrayList.add(pair);
            }
        }
        return new bah(sjk.l(arrayList));
    }

    public static final ArrayList e(w8h w8hVar) {
        w8hVar.getClass();
        ArrayList arrayList = new ArrayList(jz4.q(10, w8hVar));
        Iterator it = w8hVar.b.iterator();
        while (it.hasNext()) {
            arrayList.add(a((k9h) it.next()));
        }
        return arrayList;
    }
}
