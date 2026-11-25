package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
@lmv
public final class ysh {
    public static final xsh Companion = new xsh();
    public final String a;
    public final String b;
    public final a2p c;

    public /* synthetic */ ysh(int i, String str, String str2, a2p a2pVar) {
        if (3 != (i & 3)) {
            waj.j0(i, 3, wsh.a.getDescriptor());
            throw null;
        }
        this.a = str;
        this.b = str2;
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = a2pVar;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ysh)) {
            return false;
        }
        ysh yshVar = (ysh) obj;
        return Intrinsics.f(this.a, yshVar.a) && Intrinsics.f(this.b, yshVar.b) && Intrinsics.f(this.c, yshVar.c);
    }

    public final int hashCode() {
        int iA = fbu.a(this.a.hashCode() * 31, 31, this.b);
        a2p a2pVar = this.c;
        return iA + (a2pVar == null ? 0 : a2pVar.hashCode());
    }

    public final String toString() {
        StringBuilder sbW = rr4.w("LayerJson(type=", this.a, ", sourceLayer=", this.b, ", paint=");
        sbW.append(this.c);
        sbW.append(")");
        return sbW.toString();
    }
}
