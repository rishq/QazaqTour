package defpackage;

import io.netty.handler.codec.http.HttpConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Lrvm;", "Lw7l;", "Lvvm;", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class rvm extends w7l {
    public final nvm c;
    public final qvm d;

    public rvm(nvm nvmVar, qvm qvmVar) {
        this.c = nvmVar;
        this.d = qvmVar;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof rvm)) {
            return false;
        }
        rvm rvmVar = (rvm) obj;
        return Intrinsics.f(rvmVar.c, this.c) && Intrinsics.f(rvmVar.d, this.d);
    }

    public final int hashCode() {
        int iHashCode = this.c.hashCode() * 31;
        qvm qvmVar = this.d;
        return iHashCode + (qvmVar != null ? qvmVar.hashCode() : 0);
    }

    @Override // defpackage.w7l
    public final n7l k() {
        return new vvm(this.c, this.d);
    }

    @Override // defpackage.w7l
    public final void m(log logVar) {
        logVar.c("nestedScroll");
        logVar.b().c(this.c, "connection");
        logVar.b().c(this.d, "dispatcher");
    }

    @Override // defpackage.w7l
    public final void n(n7l n7lVar) {
        vvm vvmVar = (vvm) n7lVar;
        vvmVar.p = this.c;
        qvm qvmVar = vvmVar.q;
        if (qvmVar.a == vvmVar) {
            qvmVar.a = null;
        }
        qvm qvmVar2 = this.d;
        if (qvmVar2 == null) {
            qvmVar = new qvm();
            vvmVar.q = qvmVar;
        } else if (qvmVar2 != qvmVar) {
            vvmVar.q = qvmVar2;
            qvmVar = qvmVar2;
        }
        if (vvmVar.o) {
            qvmVar.a = vvmVar;
            qvmVar.b = null;
            vvmVar.r = null;
            qvmVar.c = new v91(vvmVar, HttpConstants.CR);
            qvmVar.d = vvmVar.Q0();
        }
    }
}
