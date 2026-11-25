package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class fj {
    public final long a;
    public final String b;
    public final cpy c;
    public final cpy d;
    public final cpy e;
    public final cpy f;
    public final g4l g;

    public fj(long j, String str, cpy cpyVar, cpy cpyVar2, cpy cpyVar3, cpy cpyVar4, g4l g4lVar) {
        str.getClass();
        g4lVar.getClass();
        this.a = j;
        this.b = str;
        this.c = cpyVar;
        this.d = cpyVar2;
        this.e = cpyVar3;
        this.f = cpyVar4;
        this.g = g4lVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof fj)) {
            return false;
        }
        fj fjVar = (fj) obj;
        return this.a == fjVar.a && Intrinsics.f(this.b, fjVar.b) && this.c.equals(fjVar.c) && this.d.equals(fjVar.d) && this.e.equals(fjVar.e) && this.f.equals(fjVar.f) && Intrinsics.f(this.g, fjVar.g);
    }

    public final int hashCode() {
        return this.g.hashCode() + rr4.b(this.f, rr4.b(this.e, rr4.b(this.d, rr4.b(this.c, fbu.a(Long.hashCode(this.a) * 31, 31, this.b), 31), 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sbS = rr4.s(this.a, "ActivityMiniCardViewState(mapRemoteId=", ", imageUrl=", this.b);
        sbS.append(", title=");
        sbS.append(this.c);
        sbS.append(", date=");
        sbS.append(this.d);
        sbS.append(", lengthText=");
        sbS.append(this.e);
        sbS.append(", elevationGainText=");
        sbS.append(this.f);
        sbS.append(", actionsConfig=");
        sbS.append(this.g);
        sbS.append(")");
        return sbS.toString();
    }
}
