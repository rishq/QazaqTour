package defpackage;

import java.util.HashSet;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class l7t implements d66 {
    public final wgw a;
    public final /* synthetic */ m7t b;

    public l7t(m7t m7tVar, wgw wgwVar) {
        this.b = m7tVar;
        this.a = wgwVar;
    }

    @Override // defpackage.d66
    public final void a(boolean z) {
        if (z) {
            synchronized (this.b) {
                wgw wgwVar = this.a;
                for (o6t o6tVar : ta20.K((Set) wgwVar.d)) {
                    if (!o6tVar.b() && !o6tVar.d()) {
                        o6tVar.clear();
                        if (wgwVar.c) {
                            ((HashSet) wgwVar.e).add(o6tVar);
                        } else {
                            o6tVar.j();
                        }
                    }
                }
            }
        }
    }
}
