package defpackage;

import coil.memory.MemoryCache$Key;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class e2s extends onj {
    public final /* synthetic */ s39 g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e2s(int i, s39 s39Var) {
        super(i);
        this.g = s39Var;
    }

    @Override // defpackage.onj
    public final void b(Object obj, Object obj2, Object obj3) {
        d2s d2sVar = (d2s) obj2;
        ((uv20) this.g.c).c((MemoryCache$Key) obj, d2sVar.a, d2sVar.b, d2sVar.c);
    }

    @Override // defpackage.onj
    public final int g(Object obj, Object obj2) {
        return ((d2s) obj2).c;
    }
}
