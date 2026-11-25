package defpackage;

import java.util.Collections;
import java.util.Iterator;
import java.util.Set;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class cey implements i8i {
    public final Set b = Collections.newSetFromMap(new WeakHashMap());

    @Override // defpackage.i8i
    public final void onDestroy() {
        Iterator it = ta20.K(this.b).iterator();
        while (it.hasNext()) {
            ((ydy) it.next()).onDestroy();
        }
    }

    @Override // defpackage.i8i
    public final void onStart() {
        Iterator it = ta20.K(this.b).iterator();
        while (it.hasNext()) {
            ((ydy) it.next()).onStart();
        }
    }

    @Override // defpackage.i8i
    public final void onStop() {
        Iterator it = ta20.K(this.b).iterator();
        while (it.hasNext()) {
            ((ydy) it.next()).onStop();
        }
    }
}
