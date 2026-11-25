package defpackage;

import java.util.Iterator;
import kotlin.text.c;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class vbv {
    public static wbv a(int i, wbv wbvVar) {
        Integer numValueOf = wbvVar != null ? Integer.valueOf(wbv.getEntries().indexOf(wbvVar) + 1) : null;
        if (numValueOf != null) {
            i = numValueOf.intValue();
        }
        return (wbv) wbv.getEntries().get(i % wbv.getEntries().size());
    }

    public static /* synthetic */ wbv b(vbv vbvVar, int i) {
        vbvVar.getClass();
        return a(i, null);
    }

    public static wbv c(String str) {
        Object next;
        Iterator<E> it = wbv.getEntries().iterator();
        while (it.hasNext()) {
            next = it.next();
            wbv wbvVar = (wbv) next;
            if (c.n(wbvVar.getLineColorHex(), str, true) || c.q(wbvVar.getLineColorHex(), "#", "", false).equalsIgnoreCase(str)) {
                return (wbv) next;
            }
        }
        next = null;
        return (wbv) next;
    }
}
