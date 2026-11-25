package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class yu5 {
    public final boolean a;
    public final s5w b;
    public final boolean c;
    public final int d;

    public yu5(boolean z, s5w s5wVar, boolean z2, int i) {
        s5wVar.getClass();
        this.a = z;
        this.b = s5wVar;
        this.c = z2;
        this.d = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof yu5)) {
            return false;
        }
        yu5 yu5Var = (yu5) obj;
        return this.a == yu5Var.a && Intrinsics.f(this.b, yu5Var.b) && this.c == yu5Var.c && this.d == yu5Var.d;
    }

    public final int hashCode() {
        return Integer.hashCode(this.d) + jg3.b((this.b.hashCode() + (Boolean.hashCode(this.a) * 31)) * 31, 31, this.c);
    }

    public final String toString() {
        return "BottomInsetInputs(isInMoreMapMode=" + this.a + ", sheetBehaviorState=" + this.b + ", isParkMiniCardVisible=" + this.c + ", miniCardHeight=" + this.d + ")";
    }
}
