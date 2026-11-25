package defpackage;

import ch.qos.logback.core.CoreConstants;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class an4 {
    public final dkl a;
    public final flr b;
    public final mb3 c;
    public final ysw d;

    public an4(dkl dklVar, flr flrVar, mb3 mb3Var, ysw yswVar) {
        dklVar.getClass();
        flrVar.getClass();
        mb3Var.getClass();
        yswVar.getClass();
        this.a = dklVar;
        this.b = flrVar;
        this.c = mb3Var;
        this.d = yswVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof an4)) {
            return false;
        }
        an4 an4Var = (an4) obj;
        return Intrinsics.f(this.a, an4Var.a) && Intrinsics.f(this.b, an4Var.b) && Intrinsics.f(this.c, an4Var.c) && Intrinsics.f(this.d, an4Var.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + ((this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "ClassData(nameResolver=" + this.a + ", classProto=" + this.b + ", metadataVersion=" + this.c + ", sourceElement=" + this.d + CoreConstants.RIGHT_PARENTHESIS_CHAR;
    }
}
