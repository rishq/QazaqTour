package defpackage;

import java.util.Collections;
import java.util.Iterator;
import java.util.Set;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class kl40 implements l7i {
    public final Object b;
    public boolean c;
    public boolean d;

    public kl40() {
        this.b = Collections.newSetFromMap(new WeakHashMap());
    }

    @Override // defpackage.l7i
    public void A(i8i i8iVar) {
        ((Set) this.b).remove(i8iVar);
    }

    public void a() {
        this.d = true;
        Iterator it = ta20.K((Set) this.b).iterator();
        while (it.hasNext()) {
            ((i8i) it.next()).onDestroy();
        }
    }

    @Override // defpackage.l7i
    public void b(i8i i8iVar) {
        ((Set) this.b).add(i8iVar);
        if (this.d) {
            i8iVar.onDestroy();
        } else if (this.c) {
            i8iVar.onStart();
        } else {
            i8iVar.onStop();
        }
    }

    public kl40(boolean z, String str, boolean z2) {
        this.c = z;
        this.b = str;
        this.d = z2;
    }

    public /* synthetic */ kl40(String str, boolean z, boolean z2) {
        this.b = str;
        this.c = z;
        this.d = z2;
    }
}
