package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class tw4 implements uw4 {
    public final tfg a;
    public final pw4 b;

    public tw4(tfg tfgVar, pw4 pw4Var) {
        tfgVar.getClass();
        pw4Var.getClass();
        this.a = tfgVar;
        this.b = pw4Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof tw4)) {
            return false;
        }
        tw4 tw4Var = (tw4) obj;
        return Intrinsics.f(this.a, tw4Var.a) && this.b == tw4Var.b;
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.b.hashCode() * 31);
    }

    public final String toString() {
        return "Success(collaborators=" + this.a + ", collaboratorDrawerMode=" + this.b + ")";
    }
}
