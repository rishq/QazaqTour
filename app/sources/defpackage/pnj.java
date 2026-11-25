package defpackage;

import android.util.Log;
import java.util.LinkedHashMap;
import java.util.TreeMap;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class pnj {
    public final LinkedHashMap a;

    public pnj(byte b) {
        switch (b) {
            case 1:
                this.a = new LinkedHashMap();
                break;
            case 2:
                this.a = new LinkedHashMap();
                break;
            default:
                this.a = new LinkedHashMap(0, 0.75f, true);
                break;
        }
    }

    public void a(r3l r3lVar) {
        r3lVar.getClass();
        int i = r3lVar.a;
        byte b = r3lVar.b;
        Integer numValueOf = Integer.valueOf(i);
        LinkedHashMap linkedHashMap = this.a;
        Object treeMap = linkedHashMap.get(numValueOf);
        if (treeMap == null) {
            treeMap = new TreeMap();
            linkedHashMap.put(numValueOf, treeMap);
        }
        TreeMap treeMap2 = (TreeMap) treeMap;
        if (treeMap2.containsKey(Integer.valueOf(b))) {
            Log.w("ROOM", "Overriding migration " + treeMap2.get(Integer.valueOf(b)) + " with " + r3lVar);
        }
        treeMap2.put(Integer.valueOf(b), r3lVar);
    }

    public pnj(l3p l3pVar) {
        this.a = sjk.n(l3pVar.b);
    }
}
