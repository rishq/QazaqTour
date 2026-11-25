package defpackage;

import com.alltrails.alltrails.community.service.privacy.a;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public abstract class i220 {
    public static final Map a(LinkedHashMap linkedHashMap) {
        ArrayList arrayList = new ArrayList(linkedHashMap.size());
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            arrayList.add(new Pair(entry.getKey(), Integer.valueOf(((List) entry.getValue()).size())));
        }
        return sjk.l(arrayList);
    }

    public static final Map b(h220 h220Var) {
        List list = h220Var.b;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj : list) {
            r020.b type = ((r020) obj).getType();
            Object arrayList = linkedHashMap.get(type);
            if (arrayList == null) {
                arrayList = new ArrayList();
                linkedHashMap.put(type, arrayList);
            }
            ((List) arrayList).add(obj);
        }
        return a(linkedHashMap);
    }

    public static final g020 c(fy10 fy10Var) {
        fy10Var.getClass();
        long remoteId = fy10Var.getRemoteId();
        long localId = fy10Var.getLocalId();
        long userId = fy10Var.getUserId();
        String name = fy10Var.getName();
        String description = fy10Var.getDescription();
        if (description == null) {
            description = "";
        }
        fy10.b type = fy10Var.getType();
        if (type == null) {
            type = fy10.b.USER_CUSTOM;
        }
        s320 s320VarA = l020.a(type);
        Integer order = fy10Var.getOrder();
        int iIntValue = order != null ? order.intValue() : -1;
        a privacyLevel = fy10Var.getPrivacyLevel();
        if (privacyLevel == null) {
            k530.f("expected privacy preference level!");
            return null;
        }
        boolean isCollaborative = fy10Var.getIsCollaborative();
        String updatedAt = null;
        long ownerId = fy10Var.getOwnerId();
        i2l metadata = fy10Var.getMetadata();
        if (metadata != null) {
            updatedAt = metadata.getUpdatedAt();
        }
        return new g020(remoteId, localId, userId, name, description, s320VarA, iIntValue, privacyLevel, isCollaborative, ownerId, uhj.z(updatedAt));
    }

    public static final h020 d(h220 h220Var, long j) {
        h220Var.getClass();
        long remoteId = h220Var.a.getRemoteId();
        long localId = h220Var.a.getLocalId();
        long userId = h220Var.a.getUserId();
        String name = h220Var.a.getName();
        String description = h220Var.a.getDescription();
        if (description == null) {
            description = "";
        }
        String str = description;
        List list = h220Var.b;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj : list) {
            x120 domain = ((r020) obj).getType().toDomain();
            Object arrayList = linkedHashMap.get(domain);
            if (arrayList == null) {
                arrayList = new ArrayList();
                linkedHashMap.put(domain, arrayList);
            }
            ((List) arrayList).add(obj);
        }
        Map mapA = a(linkedHashMap);
        List list2 = h220Var.b;
        boolean z = false;
        if (!(list2 instanceof Collection) || !list2.isEmpty()) {
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                Long itemRemoteId = ((r020) it.next()).getItemRemoteId();
                if (itemRemoteId != null && itemRemoteId.longValue() == j) {
                    z = true;
                    break;
                }
            }
        }
        boolean z2 = z;
        fy10.b type = h220Var.a.getType();
        if (type == null) {
            type = fy10.b.USER_CUSTOM;
        }
        s320 s320VarA = l020.a(type);
        Integer order = h220Var.a.getOrder();
        int iIntValue = order != null ? order.intValue() : -1;
        a privacyLevel = h220Var.a.getPrivacyLevel();
        if (privacyLevel == null) {
            k530.f("expected privacy preference level!");
            return null;
        }
        boolean isCollaborative = h220Var.a.getIsCollaborative();
        i2l metadata = h220Var.a.getMetadata();
        return new h020(remoteId, localId, userId, name, str, s320VarA, iIntValue, privacyLevel, isCollaborative, mapA, z2, uhj.z(metadata != null ? metadata.getUpdatedAt() : null), h220Var.a.getOwnerId());
    }
}
