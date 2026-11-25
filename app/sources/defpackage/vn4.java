package defpackage;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class vn4 {
    public final HashMap a = new HashMap();
    public final HashMap b;

    public vn4(HashMap map) {
        this.b = map;
        for (Map.Entry entry : map.entrySet()) {
            j7i j7iVar = (j7i) entry.getValue();
            List arrayList = (List) this.a.get(j7iVar);
            if (arrayList == null) {
                arrayList = new ArrayList();
                this.a.put(j7iVar, arrayList);
            }
            arrayList.add((wn4) entry.getKey());
        }
    }

    public static void a(List list, l8i l8iVar, j7i j7iVar, k8i k8iVar) {
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                wn4 wn4Var = (wn4) list.get(size);
                Method method = wn4Var.b;
                try {
                    int i = wn4Var.a;
                    if (i == 0) {
                        method.invoke(k8iVar, null);
                    } else if (i == 1) {
                        method.invoke(k8iVar, l8iVar);
                    } else if (i == 2) {
                        method.invoke(k8iVar, l8iVar, j7iVar);
                    }
                } catch (IllegalAccessException e) {
                    i1f.q(e);
                    return;
                } catch (InvocationTargetException e2) {
                    rbc.i("Failed to call observer method", e2.getCause());
                    return;
                }
            }
        }
    }
}
