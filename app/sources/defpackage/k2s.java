package defpackage;

import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class k2s extends dey {
    public final /* synthetic */ byte e;
    public final /* synthetic */ Object f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k2s(l2s l2sVar) {
        super(u.p(new StringBuilder(), l2sVar.m, " writer"), true);
        this.e = (byte) 0;
        this.f = l2sVar;
    }

    @Override // defpackage.dey
    public final long a() {
        byte b = this.e;
        Object obj = this.f;
        switch (b) {
            case 0:
                l2s l2sVar = (l2s) obj;
                try {
                    return l2sVar.i() ? 0L : -1L;
                } catch (IOException e) {
                    l2sVar.d(e, null);
                    return -1L;
                }
            case 1:
                n1s n1sVar = ((l2s) obj).h;
                n1sVar.getClass();
                n1sVar.cancel();
                return -1L;
            default:
                v3g v3gVar = (v3g) obj;
                v3gVar.getClass();
                try {
                    v3gVar.y.g(2, 0, false);
                    break;
                } catch (IOException e2) {
                    eta etaVar = eta.PROTOCOL_ERROR;
                    v3gVar.a(etaVar, etaVar, e2);
                }
                return -1L;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ k2s(byte b, Object obj, String str) {
        super(str, true);
        this.e = b;
        this.f = obj;
    }
}
