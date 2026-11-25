package defpackage;

import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public abstract class c2 {
    public final String a() {
        StringBuilder sb = new StringBuilder();
        Iterator it = b().iterator();
        while (it.hasNext()) {
            sb.append(((lxy) it.next()).e());
        }
        return sb.toString();
    }

    public abstract Collection b();

    public final boolean equals(Object obj) {
        return (obj instanceof c2) && a().equals(((c2) obj).a());
    }

    public final int hashCode() {
        return a().hashCode();
    }
}
