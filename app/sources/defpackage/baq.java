package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public abstract class baq {
    public static ArrayList a(List list) {
        ofa.a.b.C0083a c0083a;
        Long id;
        qdp qdpVar;
        ofa.a.b.C0083a.C0084a metadata;
        List<ofa.a.b> list2 = list;
        ArrayList arrayList = new ArrayList(jz4.q(10, list2));
        for (ofa.a.b bVar : list2) {
            String cursor = null;
            if (bVar == null || (c0083a = bVar.getA8k.MAP_MARKER_TYPE java.lang.String()) == null || (id = c0083a.getId()) == null) {
                k530.f("photo id is a required field");
                return null;
            }
            long jLongValue = id.longValue();
            ofa.a.b.C0086b topSight = bVar.getTopSight();
            String str = "";
            if (topSight != null) {
                Long id2 = topSight.getId();
                long jLongValue2 = id2 != null ? id2.longValue() : 0L;
                String name = topSight.getName();
                if (name == null) {
                    name = "";
                }
                qdpVar = new qdp(jLongValue2, name);
            } else {
                qdpVar = qdp.c;
            }
            ofa.a.b.C0083a c0083a2 = bVar.getA8k.MAP_MARKER_TYPE java.lang.String();
            if (c0083a2 != null && (metadata = c0083a2.getMetadata()) != null) {
                cursor = metadata.getCursor();
            }
            if (cursor != null) {
                str = cursor;
            }
            arrayList.add(new rdp(jLongValue, qdpVar, str));
        }
        return arrayList;
    }
}
