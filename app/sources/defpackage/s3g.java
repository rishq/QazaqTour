package defpackage;

import java.io.IOException;
import java.net.SocketTimeoutException;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class s3g extends dey {
    public final /* synthetic */ byte e;
    public final /* synthetic */ long f;
    public final /* synthetic */ Object g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ s3g(String str, Object obj, long j, byte b) {
        super(str, true);
        this.e = b;
        this.g = obj;
        this.f = j;
    }

    @Override // defpackage.dey
    public final long a() {
        v3g v3gVar;
        boolean z;
        e130 e130Var;
        switch (this.e) {
            case 0:
                synchronized (((v3g) this.g)) {
                    v3gVar = (v3g) this.g;
                    long j = v3gVar.n;
                    long j2 = v3gVar.m;
                    if (j < j2) {
                        z = true;
                    } else {
                        v3gVar.m = j2 + 1;
                        z = false;
                    }
                }
                if (z) {
                    eta etaVar = eta.PROTOCOL_ERROR;
                    v3gVar.a(etaVar, etaVar, null);
                    return -1L;
                }
                try {
                    v3gVar.y.g(1, 0, false);
                    break;
                } catch (IOException e) {
                    eta etaVar2 = eta.PROTOCOL_ERROR;
                    v3gVar.a(etaVar2, etaVar2, e);
                }
                return this.f;
            default:
                l2s l2sVar = (l2s) this.g;
                synchronized (l2sVar) {
                    try {
                        if (!l2sVar.u && (e130Var = l2sVar.k) != null) {
                            int i = l2sVar.w ? l2sVar.v : -1;
                            l2sVar.v++;
                            l2sVar.w = true;
                            Unit unit = Unit.a;
                            if (i != -1) {
                                StringBuilder sb = new StringBuilder("sent ping but didn't receive pong within ");
                                sb.append(l2sVar.d);
                                sb.append("ms (after ");
                                l2sVar.d(new SocketTimeoutException(d6e.q(sb, " successful ping/pongs)", i - 1)), null);
                            } else {
                                try {
                                    cs3 cs3Var = cs3.e;
                                    cs3Var.getClass();
                                    e130Var.a(9, cs3Var);
                                } catch (IOException e2) {
                                    l2sVar.d(e2, null);
                                }
                            }
                            break;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return this.f;
        }
    }
}
