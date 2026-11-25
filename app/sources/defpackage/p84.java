package defpackage;

import android.util.ArrayMap;
import java.util.ArrayList;
import java.util.HashSet;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class p84 {
    public final y74 a;

    public p84() {
        HashSet hashSet = new HashSet();
        zgl zglVarJ = zgl.j();
        ArrayList arrayList = new ArrayList();
        yhl yhlVarA = yhl.a();
        ArrayList arrayList2 = new ArrayList(hashSet);
        ebo eboVarI = ebo.i(zglVarJ);
        ArrayList arrayList3 = new ArrayList(arrayList);
        f6y f6yVar = f6y.b;
        ArrayMap arrayMap = new ArrayMap();
        ArrayMap arrayMap2 = yhlVarA.a;
        for (String str : arrayMap2.keySet()) {
            arrayMap.put(str, arrayMap2.get(str));
        }
        this.a = new y74(arrayList2, eboVarI, -1, false, arrayList3, false, new f6y(arrayMap), null);
    }
}
