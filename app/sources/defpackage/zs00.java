package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class zs00 {
    public final v810 a;
    public final c810 b;

    public zs00(v810 v810Var, c810 c810Var) {
        v810Var.getClass();
        this.a = v810Var;
        this.b = c810Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zs00)) {
            return false;
        }
        zs00 zs00Var = (zs00) obj;
        return Intrinsics.f(this.a, zs00Var.a) && this.b.equals(zs00Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "TriggeredUiAlert(trigger=" + this.a + ", alert=" + this.b + ")";
    }
}
