package defpackage;

import ch.qos.logback.core.CoreConstants;
import io.netty.handler.codec.http.HttpConstants;
import java.lang.annotation.Annotation;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class v1v extends f5 {
    public final ceh a;
    public final List b;
    public final xvh c;
    public final Map d;
    public final LinkedHashMap e;

    public v1v(String str, ceh cehVar, ceh[] cehVarArr, egh[] eghVarArr, Annotation[] annotationArr) {
        cehVar.getClass();
        this.a = cehVar;
        this.b = y9a.b;
        this.c = myh.a(f2i.PUBLICATION, new sb1(str, this, HttpConstants.CR));
        if (cehVarArr.length != eghVarArr.length) {
            i1f.j("All subclasses of sealed class ", cehVar.A(), " should be marked @Serializable");
            throw null;
        }
        Map mapL = sjk.l(w52.e0(cehVarArr, eghVarArr));
        this.d = mapL;
        Set<Map.Entry> setEntrySet = mapL.entrySet();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : setEntrySet) {
            String strI = ((egh) entry.getValue()).getDescriptor().i();
            Object obj = linkedHashMap.get(strI);
            if (obj == null) {
                linkedHashMap.containsKey(strI);
            }
            Map.Entry entry2 = (Map.Entry) obj;
            if (entry2 != null) {
                StringBuilder sb = new StringBuilder("Multiple sealed subclasses of '");
                sb.append(this.a);
                sb.append("' have the same serial name '");
                sb.append(strI);
                sb.append("': '");
                sb.append(entry2.getKey());
                Object key = entry.getKey();
                sb.append("', '");
                sb.append(key);
                sb.append(CoreConstants.SINGLE_QUOTE_CHAR);
                throw new IllegalStateException(sb.toString().toString());
            }
            linkedHashMap.put(strI, entry);
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(rjk.a(linkedHashMap.size()));
        for (Map.Entry entry3 : linkedHashMap.entrySet()) {
            linkedHashMap2.put(entry3.getKey(), (egh) ((Map.Entry) entry3.getValue()).getValue());
        }
        this.e = linkedHashMap2;
        List listAsList = Arrays.asList(annotationArr);
        listAsList.getClass();
        this.b = listAsList;
    }

    @Override // defpackage.f5
    public final egh a(zk5 zk5Var, String str) {
        egh eghVar = (egh) this.e.get(str);
        return eghVar != null ? eghVar : super.a(zk5Var, str);
    }

    @Override // defpackage.f5
    public final egh b(taa taaVar, Object obj) {
        obj.getClass();
        egh eghVar = (egh) this.d.get(tos.a.b(obj.getClass()));
        egh eghVarB = eghVar != null ? eghVar : super.b(taaVar, obj);
        if (eghVarB != null) {
            return eghVarB;
        }
        return null;
    }

    @Override // defpackage.f5
    public final ceh c() {
        return this.a;
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return (emv) this.c.getValue();
    }
}
