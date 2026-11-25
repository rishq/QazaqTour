package defpackage;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class tra extends bl20 {
    public final LinkedHashMap c = new LinkedHashMap();

    @Override // defpackage.bl20
    public final void A6() {
        Iterator it = this.c.entrySet().iterator();
        while (it.hasNext()) {
            ((ll20) ((Map.Entry) it.next()).getValue()).a();
        }
    }
}
