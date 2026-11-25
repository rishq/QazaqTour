package defpackage;

import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class o3g extends dey {
    public final /* synthetic */ v3g e;
    public final /* synthetic */ int f;
    public final /* synthetic */ int g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o3g(String str, v3g v3gVar, int i, int i2) {
        super(str, true);
        this.e = v3gVar;
        this.f = i;
        this.g = i2;
    }

    @Override // defpackage.dey
    public final long a() {
        v3g v3gVar = this.e;
        try {
            v3gVar.y.g(this.f, this.g, true);
            return -1L;
        } catch (IOException e) {
            eta etaVar = eta.PROTOCOL_ERROR;
            v3gVar.a(etaVar, etaVar, e);
            return -1L;
        }
    }
}
