package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class fn10 extends gn10 {
    public final String d;
    public final cc0 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fn10(String str, cc0 cc0Var) {
        super(str, cc0Var);
        str.getClass();
        this.d = str;
        this.e = cc0Var;
    }

    @Override // defpackage.gn10, defpackage.ptp
    public final fsp a() {
        return this.e;
    }

    @Override // defpackage.gn10
    /* JADX INFO: renamed from: b */
    public final cc0 a() {
        return this.e;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof fn10)) {
            return false;
        }
        fn10 fn10Var = (fn10) obj;
        return Intrinsics.f(this.d, fn10Var.d) && this.e.equals(fn10Var.e);
    }

    @Override // defpackage.gn10, defpackage.cd20
    public final String getKey() {
        return this.d;
    }

    public final int hashCode() {
        return this.e.hashCode() + (this.d.hashCode() * 31);
    }

    public final String toString() {
        return "Remote(key=" + this.d + ", payload=" + this.e + ")";
    }
}
