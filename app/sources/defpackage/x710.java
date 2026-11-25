package defpackage;

import java.util.Iterator;
import java.util.Map;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class x710 {
    public final Map a = sjk.e(new Pair(y710.f, new w710()), new Pair(y710.e, new w710()), new Pair(y710.d, new w710()));

    public final void a() {
        Iterator it = this.a.entrySet().iterator();
        while (it.hasNext()) {
            ((w710) ((Map.Entry) it.next()).getValue()).a.g(q710.d);
        }
    }
}
