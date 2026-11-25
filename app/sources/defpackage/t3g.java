package defpackage;

import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class t3g extends dey {
    public final /* synthetic */ v3g e;
    public final /* synthetic */ int f;
    public final /* synthetic */ eta g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t3g(String str, v3g v3gVar, int i, eta etaVar) {
        super(str, true);
        this.e = v3gVar;
        this.f = i;
        this.g = etaVar;
    }

    @Override // defpackage.dey
    public final long a() {
        v3g v3gVar = this.e;
        try {
            int i = this.f;
            eta etaVar = this.g;
            etaVar.getClass();
            v3gVar.y.h(i, etaVar);
            return -1L;
        } catch (IOException e) {
            eta etaVar2 = eta.PROTOCOL_ERROR;
            v3gVar.a(etaVar2, etaVar2, e);
            return -1L;
        }
    }
}
