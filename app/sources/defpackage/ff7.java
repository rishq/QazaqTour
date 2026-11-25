package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class ff7 implements kf7 {
    public final z1o a;

    public ff7(z1o z1oVar) {
        this.a = z1oVar;
    }

    @Override // defpackage.kf7
    public final tfg b() {
        return isg.H(new id7[0]);
    }

    @Override // defpackage.kf7
    public final z1o c() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ff7) && Intrinsics.f(this.a, ((ff7) obj).a);
    }

    public final int hashCode() {
        z1o z1oVar = this.a;
        if (z1oVar == null) {
            return 0;
        }
        return Long.hashCode(z1oVar.a);
    }

    public final String toString() {
        return "None(screenFixedManualOffset=" + this.a + ")";
    }
}
