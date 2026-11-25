package defpackage;

import ch.qos.logback.core.CoreConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0082\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Lc2p;", "Lw7l;", "Ld2p;", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
final /* data */ class c2p extends w7l {
    public final b2p c;
    public final zy d;
    public final zh6 e;
    public final float f;
    public final wz4 g;

    public c2p(b2p b2pVar, zy zyVar, zh6 zh6Var, float f, wz4 wz4Var) {
        this.c = b2pVar;
        this.d = zyVar;
        this.e = zh6Var;
        this.f = f;
        this.g = wz4Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c2p)) {
            return false;
        }
        c2p c2pVar = (c2p) obj;
        return Intrinsics.f(this.c, c2pVar.c) && Intrinsics.f(this.d, c2pVar.d) && Intrinsics.f(this.e, c2pVar.e) && Float.compare(this.f, c2pVar.f) == 0 && Intrinsics.f(this.g, c2pVar.g);
    }

    public final int hashCode() {
        int iB = h18.b((this.e.hashCode() + ((this.d.hashCode() + jg3.b(this.c.hashCode() * 31, 31, true)) * 31)) * 31, this.f, 31);
        wz4 wz4Var = this.g;
        return iB + (wz4Var == null ? 0 : wz4Var.hashCode());
    }

    @Override // defpackage.w7l
    public final n7l k() {
        d2p d2pVar = new d2p();
        d2pVar.p = this.c;
        d2pVar.q = true;
        d2pVar.r = this.d;
        d2pVar.s = this.e;
        d2pVar.t = this.f;
        d2pVar.u = this.g;
        return d2pVar;
    }

    @Override // defpackage.w7l
    public final void m(log logVar) {
        logVar.c("paint");
        logVar.b().c(this.c, "painter");
        logVar.b().c(Boolean.TRUE, "sizeToIntrinsics");
        logVar.b().c(this.d, "alignment");
        logVar.b().c(this.e, "contentScale");
        logVar.b().c(Float.valueOf(this.f), "alpha");
        logVar.b().c(this.g, "colorFilter");
    }

    @Override // defpackage.w7l
    public final void n(n7l n7lVar) {
        d2p d2pVar = (d2p) n7lVar;
        boolean z = d2pVar.q;
        b2p b2pVar = this.c;
        boolean z2 = (z && bhw.b(d2pVar.p.g(), b2pVar.g())) ? false : true;
        d2pVar.p = b2pVar;
        d2pVar.q = true;
        d2pVar.r = this.d;
        d2pVar.s = this.e;
        d2pVar.t = this.f;
        d2pVar.u = this.g;
        if (z2) {
            a930.H(d2pVar);
        }
        hzg.y(d2pVar);
    }

    public final String toString() {
        return "PainterElement(painter=" + this.c + ", sizeToIntrinsics=true, alignment=" + this.d + ", contentScale=" + this.e + ", alpha=" + this.f + ", colorFilter=" + this.g + CoreConstants.RIGHT_PARENTHESIS_CHAR;
    }
}
