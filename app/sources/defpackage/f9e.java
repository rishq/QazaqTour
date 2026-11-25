package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public abstract class f9e {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v1, types: [y9a] */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r3v3, types: [java.util.ArrayList] */
    public static final h9e a(aaq aaqVar, l1p l1pVar) {
        ?? arrayList;
        Object j1pVar;
        x9q.a metadata;
        String cursor;
        String cursor2;
        ha00 ha00Var;
        q6z o6zVar;
        aaq.a pageInfo = aaqVar.getPageInfo();
        if (pageInfo == null) {
            k530.f("pagingInfo is a required field");
            return null;
        }
        String prevCursor = pageInfo.getPrevCursor();
        String nextCursor = pageInfo.getNextCursor();
        Integer itemCount = pageInfo.getItemCount();
        if (itemCount == null) {
            k530.f("itemCount is a required field");
            return null;
        }
        h1p h1pVar = new h1p(prevCursor, nextCursor, itemCount.intValue());
        List<aaq.b> photos = aaqVar.getPhotos();
        if (photos != null) {
            arrayList = new ArrayList();
            for (aaq.b bVar : photos) {
                if (bVar != null) {
                    int i = e9e.a[l1pVar.ordinal()];
                    if (i == 1) {
                        x9q x9qVar = bVar.getA8k.MAP_MARKER_TYPE java.lang.String();
                        if (x9qVar == null || (metadata = x9qVar.getMetadata()) == null || (cursor = metadata.getCursor()) == null) {
                            k530.f("cursor is a required field");
                            return null;
                        }
                        String groupName = bVar.getGroupName();
                        if (groupName == null) {
                            k530.f("groupName is a required field");
                            return null;
                        }
                        j1pVar = new j1p(cursor, groupName, t8q.a(bVar.getA8k.MAP_MARKER_TYPE java.lang.String()));
                    } else {
                        if (i != 2) {
                            k530.a();
                            return null;
                        }
                        x9q x9qVar2 = bVar.getA8k.MAP_MARKER_TYPE java.lang.String();
                        if (x9qVar2 == null) {
                            k530.f("photo is a required field");
                            return null;
                        }
                        s8q s8qVarA = t8q.a(x9qVar2);
                        x9q.a metadata2 = bVar.getA8k.MAP_MARKER_TYPE java.lang.String().getMetadata();
                        if (metadata2 == null || (cursor2 = metadata2.getCursor()) == null) {
                            k530.f("cursor is a required field");
                            return null;
                        }
                        String groupName2 = bVar.getGroupName();
                        if (groupName2 == null) {
                            k530.f("groupName is a required field");
                            return null;
                        }
                        aaq.b.C0001b trail = bVar.getTrail();
                        if (trail != null) {
                            Long id = trail.getId();
                            if (id == null) {
                                k530.f("trail id is a required field");
                                return null;
                            }
                            long jLongValue = id.longValue();
                            String name = trail.getName();
                            if (name == null) {
                                k530.f("trail name is a required field");
                                return null;
                            }
                            String slug = trail.getSlug();
                            if (slug == null) {
                                k530.f("trail slug is a required field");
                                return null;
                            }
                            Float lengthInMeters = trail.getLengthInMeters();
                            if (lengthInMeters == null) {
                                k530.f("trail length is a required field");
                                return null;
                            }
                            ha00Var = new ha00(jLongValue, name, slug, lengthInMeters.floatValue());
                        } else {
                            ha00Var = ha00.e;
                        }
                        aaq.b.a topSight = bVar.getTopSight();
                        if (topSight != null) {
                            Long id2 = topSight.getId();
                            if (id2 == null) {
                                k530.f("top sight id is a required field");
                                return null;
                            }
                            long jLongValue2 = id2.longValue();
                            String name2 = topSight.getName();
                            if (name2 == null) {
                                k530.f("top sight name is a required field");
                                return null;
                            }
                            o6zVar = new o6z(jLongValue2, name2);
                        } else {
                            o6zVar = p6z.a;
                        }
                        j1pVar = new i1p(cursor2, groupName2, s8qVarA, ha00Var, o6zVar);
                    }
                } else {
                    j1pVar = null;
                }
                if (j1pVar != null) {
                    arrayList.add(j1pVar);
                }
            }
        } else {
            arrayList = y9a.b;
        }
        return new h9e(h1pVar, arrayList);
    }
}
