package defpackage;

import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class n3g extends dey {
    public final /* synthetic */ byte e;
    public final /* synthetic */ v3g f;
    public final /* synthetic */ Object g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ n3g(String str, v3g v3gVar, Object obj, byte b) {
        super(str, true);
        this.e = b;
        this.f = v3gVar;
        this.g = obj;
    }

    @Override // defpackage.dey
    public final long a() {
        switch (this.e) {
            case 0:
                v3g v3gVar = this.f;
                v3gVar.b.a(v3gVar, (suv) ((els) this.g).b);
                break;
            default:
                try {
                    this.f.b.b((c4g) this.g);
                } catch (IOException e) {
                    yeq yeqVar = yeq.a;
                    yeq yeqVar2 = yeq.a;
                    String str = "Http2Connection.Listener failure for " + this.f.d;
                    yeqVar2.getClass();
                    yeq.i(4, str, e);
                    try {
                        ((c4g) this.g).c(eta.PROTOCOL_ERROR, e);
                    } catch (IOException unused) {
                    }
                }
                break;
        }
        return -1L;
    }
}
