package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class o8j extends q8j {
    public final String d;
    public final fb0 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o8j(String str, fb0 fb0Var) {
        super(str, fb0Var);
        str.getClass();
        this.d = str;
        this.e = fb0Var;
    }

    @Override // defpackage.q8j, defpackage.ptp
    public final fsp a() {
        return this.e;
    }

    @Override // defpackage.q8j
    /* JADX INFO: renamed from: b */
    public final fb0 a() {
        return this.e;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o8j)) {
            return false;
        }
        o8j o8jVar = (o8j) obj;
        return Intrinsics.f(this.d, o8jVar.d) && this.e.equals(o8jVar.e);
    }

    @Override // defpackage.q8j, defpackage.cd20
    public final String getKey() {
        return this.d;
    }

    public final int hashCode() {
        return Integer.hashCode(this.e.a) + (this.d.hashCode() * 31);
    }

    public final String toString() {
        return "Remote(key=" + this.d + ", payload=" + this.e + ")";
    }
}
