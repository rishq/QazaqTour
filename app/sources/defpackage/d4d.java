package defpackage;

import com.google.firebase.perf.config.RemoteConfigManager;
import com.google.firebase.perf.session.SessionManager;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class d4d implements dor {
    public final c4d a;
    public final c4d b;
    public final c4d c;
    public final c4d d;
    public final b4d e;
    public final b4d f;
    public final b4d g;

    public d4d(c4d c4dVar, c4d c4dVar2, c4d c4dVar3, c4d c4dVar4, b4d b4dVar, b4d b4dVar2, b4d b4dVar3) {
        this.a = c4dVar;
        this.b = c4dVar2;
        this.c = c4dVar3;
        this.d = c4dVar4;
        this.e = b4dVar;
        this.f = b4dVar2;
        this.g = b4dVar3;
    }

    @Override // defpackage.eor
    public final Object get() {
        return new z3d((a3d) this.a.get(), (Cfor) this.b.get(), (n3d) this.c.get(), (Cfor) this.d.get(), (RemoteConfigManager) this.e.get(), (ws5) this.f.get(), (SessionManager) this.g.get());
    }
}
