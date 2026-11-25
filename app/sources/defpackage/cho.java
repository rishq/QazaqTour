package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public abstract class cho {
    public static final ArrayList a;

    static {
        wra entries = qlo.getEntries();
        ArrayList arrayList = new ArrayList();
        for (Object obj : entries) {
            if (((qlo) obj) != qlo.LegacyHeatmapOverlay) {
                arrayList.add(obj);
            }
        }
        a = arrayList;
    }
}
