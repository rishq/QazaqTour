package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.text.c;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public abstract class msy {
    /* JADX WARN: Code duplicated, block: B:26:0x009a  */
    /* JADX WARN: Code duplicated, block: B:30:0x00ba  */
    private static final float computeDownloadPercentage(nsy nsyVar, i9p i9pVar) {
        Map mapL;
        Map mapB;
        Map map = nsyVar.c;
        if (map != null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry entry : map.entrySet()) {
                List list = nsyVar.b;
                s0k s0kVar = null;
                Object obj = null;
                if (list != null) {
                    for (Object obj2 : list) {
                        if (c.n(((s0k) obj2).c, ((i1k) entry.getValue()).b, true)) {
                            obj = obj2;
                            break;
                        }
                    }
                    s0kVar = (s0k) obj;
                }
                if (s0kVar != null && s0kVar.d != 2) {
                    linkedHashMap.put(entry.getKey(), entry.getValue());
                }
            }
            ArrayList arrayList = new ArrayList(linkedHashMap.size());
            for (Map.Entry entry2 : linkedHashMap.entrySet()) {
                arrayList.add(new Pair(((i1k) entry2.getValue()).b, ((i1k) entry2.getValue()).a()));
            }
            mapL = sjk.l(arrayList);
            if (mapL == null) {
                mapL = aaa.b;
                mapL.getClass();
            }
        } else {
            mapL = aaa.b;
            mapL.getClass();
        }
        if (i9pVar != null) {
            mapB = rjk.b(new Pair(y50.QazaqTour.getLayerUid(), Float.valueOf(getDownloadProgress(i9pVar))));
            if (mapB == null) {
                mapB = aaa.b;
                mapB.getClass();
            }
        } else {
            mapB = aaa.b;
            mapB.getClass();
        }
        LinkedHashMap linkedHashMapH = sjk.h(mapL, mapB);
        ArrayList arrayList2 = new ArrayList(linkedHashMapH.size());
        Iterator it = linkedHashMapH.entrySet().iterator();
        while (it.hasNext()) {
            arrayList2.add(Float.valueOf(((Number) ((Map.Entry) it.next()).getValue()).floatValue()));
        }
        return (float) CollectionsKt.L(arrayList2);
    }

    private static final int getCompleteDownloadCount(List<s0k> list) {
        if (list == null) {
            return 0;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            int i = ((s0k) obj).d;
            if (i == 2 || i == 1) {
                arrayList.add(obj);
            }
        }
        return arrayList.size();
    }

    private static final float getDownloadProgress(i9p i9pVar) {
        nn9 nn9Var = i9pVar.b;
        if (nn9Var instanceof in9) {
            return ((in9) nn9Var).a;
        }
        return 0.0f;
    }

    private static final int getErrorDownloadCount(List<s0k> list) {
        if (list == null) {
            return 0;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((s0k) obj).d == 3) {
                arrayList.add(obj);
            }
        }
        return arrayList.size();
    }

    private static final int getInProgressDownloadCount(List<s0k> list) {
        if (list == null) {
            return 0;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((s0k) obj).d == 0) {
                arrayList.add(obj);
            }
        }
        return arrayList.size();
    }

    public static final vn9 toDownloadStateUiModel(nsy nsyVar, i9p i9pVar) {
        nsyVar.getClass();
        int inProgressDownloadCount = getInProgressDownloadCount((List<s0k>) nsyVar.b) + getInProgressDownloadCount(i9pVar);
        List list = nsyVar.b;
        int completeDownloadCount = getCompleteDownloadCount((List<s0k>) list) + getCompleteDownloadCount(i9pVar);
        int errorDownloadCount = getErrorDownloadCount((List<s0k>) list) + getErrorDownloadCount(i9pVar);
        float fComputeDownloadPercentage = computeDownloadPercentage(nsyVar, i9pVar);
        boolean z = nsyVar.e;
        tn9 tn9Var = tn9.a;
        if (z) {
            return tn9Var;
        }
        if (inProgressDownloadCount > 0 && fComputeDownloadPercentage > 0.0f) {
            return new rn9(fComputeDownloadPercentage);
        }
        if (inProgressDownloadCount > 0) {
            return sn9.a;
        }
        if (errorDownloadCount > 0) {
            return qn9.a;
        }
        return completeDownloadCount > 0 ? pn9.a : tn9Var;
    }

    public static /* synthetic */ vn9 toDownloadStateUiModel$default(nsy nsyVar, i9p i9pVar, int i, Object obj) {
        if ((i & 1) != 0) {
            i9pVar = null;
        }
        return toDownloadStateUiModel(nsyVar, i9pVar);
    }

    private static final int getInProgressDownloadCount(i9p i9pVar) {
        nn9 nn9Var = i9pVar != null ? i9pVar.b : null;
        return (nn9Var instanceof in9 ? (in9) nn9Var : null) != null ? 1 : 0;
    }

    private static final int getErrorDownloadCount(i9p i9pVar) {
        return (i9pVar != null ? i9pVar.b : null) instanceof gn9 ? 1 : 0;
    }

    private static final int getCompleteDownloadCount(i9p i9pVar) {
        return (i9pVar != null ? i9pVar.b : null) instanceof fn9 ? 1 : 0;
    }
}
