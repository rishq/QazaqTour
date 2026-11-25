package defpackage;

import android.hardware.camera2.params.DynamicRangeProfiles;
import ch.qos.logback.core.util.FileSize;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public abstract class ex9 {
    public static final HashMap a;
    public static final HashMap b;

    static {
        cx9 cx9Var;
        HashMap map = new HashMap();
        a = map;
        HashMap map2 = new HashMap();
        b = map2;
        cx9 cx9Var2 = cx9.d;
        map.put(1L, cx9Var2);
        map2.put(cx9Var2, Collections.singletonList(1L));
        map.put(2L, cx9.e);
        map2.put((cx9) map.get(2L), Collections.singletonList(2L));
        cx9 cx9Var3 = cx9.f;
        map.put(4L, cx9Var3);
        map2.put(cx9Var3, Collections.singletonList(4L));
        cx9 cx9Var4 = cx9.g;
        map.put(8L, cx9Var4);
        map2.put(cx9Var4, Collections.singletonList(8L));
        List listAsList = Arrays.asList(64L, 128L, 16L, 32L);
        Iterator it = listAsList.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            cx9Var = cx9.h;
            if (!zHasNext) {
                break;
            }
            a.put((Long) it.next(), cx9Var);
        }
        b.put(cx9Var, listAsList);
        List listAsList2 = Arrays.asList(Long.valueOf(FileSize.KB_COEFFICIENT), 2048L, 256L, 512L);
        Iterator it2 = listAsList2.iterator();
        while (true) {
            boolean zHasNext2 = it2.hasNext();
            cx9 cx9Var5 = cx9.i;
            if (!zHasNext2) {
                b.put(cx9Var5, listAsList2);
                return;
            } else {
                a.put((Long) it2.next(), cx9Var5);
            }
        }
    }

    public static Long a(cx9 cx9Var, DynamicRangeProfiles dynamicRangeProfiles) {
        List<Long> list = (List) b.get(cx9Var);
        if (list == null) {
            return null;
        }
        Set<Long> supportedProfiles = dynamicRangeProfiles.getSupportedProfiles();
        for (Long l : list) {
            if (supportedProfiles.contains(l)) {
                return l;
            }
        }
        return null;
    }
}
