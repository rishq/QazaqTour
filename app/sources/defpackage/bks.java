package defpackage;

import android.util.SparseArray;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class bks {
    public final SparseArray a = new SparseArray();
    public int b = 0;
    public final Set c = Collections.newSetFromMap(new IdentityHashMap());

    public final aks a(int i) {
        SparseArray sparseArray = this.a;
        aks aksVar = (aks) sparseArray.get(i);
        if (aksVar != null) {
            return aksVar;
        }
        aks aksVar2 = new aks();
        sparseArray.put(i, aksVar2);
        return aksVar2;
    }
}
