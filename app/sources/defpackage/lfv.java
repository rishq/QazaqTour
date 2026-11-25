package defpackage;

import ch.qos.logback.core.CoreConstants;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class lfv {
    public final kfv a;
    public final kfv b;
    public final boolean c;

    public lfv(kfv kfvVar, kfv kfvVar2, boolean z) {
        this.a = kfvVar;
        this.b = kfvVar2;
        this.c = z;
    }

    public static lfv a(lfv lfvVar, kfv kfvVar, kfv kfvVar2, boolean z, int i) {
        if ((i & 1) != 0) {
            kfvVar = lfvVar.a;
        }
        if ((i & 2) != 0) {
            kfvVar2 = lfvVar.b;
        }
        if ((i & 4) != 0) {
            z = lfvVar.c;
        }
        lfvVar.getClass();
        return new lfv(kfvVar, kfvVar2, z);
    }

    public final kfv b() {
        return this.b;
    }

    public final boolean c() {
        return this.c;
    }

    public final kfv d() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof lfv)) {
            return false;
        }
        lfv lfvVar = (lfv) obj;
        return Intrinsics.f(this.a, lfvVar.a) && Intrinsics.f(this.b, lfvVar.b) && this.c == lfvVar.c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.c) + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Selection(start=");
        sb.append(this.a);
        sb.append(", end=");
        sb.append(this.b);
        sb.append(", handlesCrossed=");
        return fbu.n(sb, this.c, CoreConstants.RIGHT_PARENTHESIS_CHAR);
    }
}
