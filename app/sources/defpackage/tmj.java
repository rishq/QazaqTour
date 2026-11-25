package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class tmj extends vmj {
    public final String d;
    public final jb0 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tmj(String str, jb0 jb0Var) {
        super(str, jb0Var);
        str.getClass();
        this.d = str;
        this.e = jb0Var;
    }

    @Override // defpackage.vmj, defpackage.ptp
    public final fsp a() {
        return this.e;
    }

    @Override // defpackage.vmj
    /* JADX INFO: renamed from: b */
    public final jb0 a() {
        return this.e;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof tmj)) {
            return false;
        }
        tmj tmjVar = (tmj) obj;
        return Intrinsics.f(this.d, tmjVar.d) && this.e.equals(tmjVar.e);
    }

    @Override // defpackage.vmj, defpackage.cd20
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
