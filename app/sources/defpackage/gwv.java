package defpackage;

import ch.qos.logback.core.CoreConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0081\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Lgwv;", "Lw7l;", "Lje3;", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class gwv extends w7l {
    public final float c;
    public final rwv d;
    public final boolean e;
    public final long f;
    public final long g;

    public gwv(float f, rwv rwvVar, boolean z, long j, long j2) {
        this.c = f;
        this.d = rwvVar;
        this.e = z;
        this.f = j;
        this.g = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof gwv)) {
            return false;
        }
        gwv gwvVar = (gwv) obj;
        if (!fp9.b(this.c, gwvVar.c) || !Intrinsics.f(this.d, gwvVar.d) || this.e != gwvVar.e) {
            return false;
        }
        long j = gwvVar.f;
        int i = vz4.k;
        return l610.a(this.f, j) && l610.a(this.g, gwvVar.g);
    }

    public final int hashCode() {
        int iB = jg3.b((this.d.hashCode() + (Float.hashCode(this.c) * 31)) * 31, 31, this.e);
        int i = vz4.k;
        k610 k610Var = l610.c;
        return Long.hashCode(this.g) + u.b(iB, 31, this.f);
    }

    @Override // defpackage.w7l
    public final n7l k() {
        return new je3(new mng(this, (byte) 19));
    }

    @Override // defpackage.w7l
    public final void m(log logVar) {
        logVar.a = "shadow";
        v52 v52Var = logVar.c;
        v52Var.c(new fp9(this.c), "elevation");
        v52Var.c(this.d, "shape");
        v52Var.c(Boolean.valueOf(this.e), "clip");
        v52Var.c(new vz4(this.f), "ambientColor");
        v52Var.c(new vz4(this.g), "spotColor");
    }

    @Override // defpackage.w7l
    public final void n(n7l n7lVar) {
        w4n w4nVar;
        je3 je3Var = (je3) n7lVar;
        mng mngVar = new mng(this, (byte) 19);
        je3Var.p = mngVar;
        if (je3Var.b.o && (w4nVar = ln1.w0(je3Var, 2).q) != null) {
            w4nVar.H1(mngVar, true);
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ShadowGraphicsLayerElement(elevation=");
        sb.append((Object) fp9.c(this.c));
        sb.append(", shape=");
        sb.append(this.d);
        sb.append(", clip=");
        sb.append(this.e);
        sb.append(", ambientColor=");
        coi.u(sb, ", spotColor=", this.f);
        sb.append((Object) vz4.i(this.g));
        sb.append(CoreConstants.RIGHT_PARENTHESIS_CHAR);
        return sb.toString();
    }
}
