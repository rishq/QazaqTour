package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class o8e extends q8e {
    public final List b;
    public final a8k c;

    public o8e(List list, a8k a8kVar) {
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            pd00 trailPhoto = ((a8k) it.next()).getTrailPhoto();
            if (trailPhoto != null) {
                arrayList.add(trailPhoto);
            }
        }
        super(arrayList);
        this.b = list;
        this.c = a8kVar;
    }
}
