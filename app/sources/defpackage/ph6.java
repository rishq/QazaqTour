package defpackage;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0081\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Lph6;", "Lw7l;", "Lqh6;", "coil-compose-base_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class ph6 extends w7l {
    public final b2p c;
    public final zy d;
    public final zh6 e;
    public final float f;

    public ph6(b2p b2pVar, zy zyVar, zh6 zh6Var, float f) {
        this.c = b2pVar;
        this.d = zyVar;
        this.e = zh6Var;
        this.f = f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ph6)) {
            return false;
        }
        ph6 ph6Var = (ph6) obj;
        return Intrinsics.f(this.c, ph6Var.c) && Intrinsics.f(this.d, ph6Var.d) && Intrinsics.f(this.e, ph6Var.e) && Float.compare(this.f, ph6Var.f) == 0;
    }

    public final int hashCode() {
        return h18.b((this.e.hashCode() + ((this.d.hashCode() + (this.c.hashCode() * 31)) * 31)) * 31, this.f, 31);
    }

    @Override // defpackage.w7l
    public final n7l k() {
        qh6 qh6Var = new qh6();
        qh6Var.p = this.c;
        qh6Var.q = this.d;
        qh6Var.r = this.e;
        qh6Var.s = this.f;
        return qh6Var;
    }

    @Override // defpackage.w7l
    public final void m(log logVar) {
        logVar.a = "content";
        v52 v52Var = logVar.c;
        v52Var.c(this.c, "painter");
        v52Var.c(this.d, "alignment");
        v52Var.c(this.e, "contentScale");
        v52Var.c(Float.valueOf(this.f), "alpha");
        v52Var.c(null, "colorFilter");
    }

    @Override // defpackage.w7l
    public final void n(n7l n7lVar) {
        qh6 qh6Var = (qh6) n7lVar;
        long jG = qh6Var.p.g();
        b2p b2pVar = this.c;
        boolean zB = bhw.b(jG, b2pVar.g());
        qh6Var.p = b2pVar;
        qh6Var.q = this.d;
        qh6Var.r = this.e;
        qh6Var.s = this.f;
        if (!zB) {
            a930.H(qh6Var);
        }
        hzg.y(qh6Var);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ContentPainterElement(painter=");
        sb.append(this.c);
        sb.append(", alignment=");
        sb.append(this.d);
        sb.append(", contentScale=");
        sb.append(this.e);
        sb.append(", alpha=");
        return cy3.g(this.f, ", colorFilter=null)", sb);
    }
}
