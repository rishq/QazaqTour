package defpackage;

import ch.qos.logback.core.CoreConstants;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class l730 {
    public final Object a;
    public final boolean b;

    public l730(Object obj, boolean z) {
        this.a = obj;
        this.b = z;
    }

    public static l730 a(l730 l730Var, uen uenVar, boolean z, int i) {
        Object obj = uenVar;
        if ((i & 1) != 0) {
            obj = l730Var.a;
        }
        if ((i & 2) != 0) {
            z = l730Var.b;
        }
        l730Var.getClass();
        return new l730(obj, z);
    }

    public final boolean b() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l730)) {
            return false;
        }
        l730 l730Var = (l730) obj;
        return Intrinsics.f(this.a, l730Var.a) && this.b == l730Var.b;
    }

    public final int hashCode() {
        Object obj = this.a;
        return Boolean.hashCode(this.b) + ((obj == null ? 0 : obj.hashCode()) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("WithMigrationStatus(qualifier=");
        sb.append(this.a);
        sb.append(", isForWarningOnly=");
        return fbu.n(sb, this.b, CoreConstants.RIGHT_PARENTHESIS_CHAR);
    }
}
