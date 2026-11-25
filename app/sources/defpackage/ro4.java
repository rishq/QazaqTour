package defpackage;

import kotlin.coroutines.h;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class ro4 implements ho8 {
    public final yif b;
    public final v1k c;
    public final hz0 d;
    public final q0b e;
    public cj9 f;

    public ro4(yif yifVar, v1k v1kVar, hz0 hz0Var, q0b q0bVar) {
        this.b = yifVar;
        this.c = v1kVar;
        this.d = hz0Var;
        this.e = q0bVar;
        v9a v9aVar = v9a.INSTANCE;
        v9aVar.getClass();
        this.f = v9aVar;
    }

    @Override // defpackage.ho8
    public final void onStart(l8i l8iVar) {
        l8iVar.getClass();
        StringBuilder sb = new StringBuilder("onStart -> ");
        yif yifVar = this.b;
        sb.append(yifVar);
        y.a("ClearMapDownloadsOnProDowngrade", sb.toString());
        this.f.dispose();
        this.f = ln1.D0(cn1.j(j740.v(((zif) yifVar).a(afe.b)), h.b).E(this.e).s(new e42(new po4(this, (byte) 0), (byte) 2), Integer.MAX_VALUE), "ClearMapDownloadsOnProDowngrade", "failed to observe pro or remove maps", null, null, 12);
    }

    @Override // defpackage.ho8
    public final void onStop(l8i l8iVar) {
        y.a("ClearMapDownloadsOnProDowngrade", "onStop");
        this.f.dispose();
    }
}
