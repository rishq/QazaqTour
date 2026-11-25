package defpackage;

import ch.qos.logback.core.CoreConstants;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class gdi extends idi {
    public final String a;
    public final jny b;
    public final ze9 c;

    public gdi(String str, jny jnyVar, ze9 ze9Var) {
        this.a = str;
        this.b = jnyVar;
        this.c = ze9Var;
    }

    @Override // defpackage.idi
    public final ze9 a() {
        return this.c;
    }

    @Override // defpackage.idi
    public final jny b() {
        return this.b;
    }

    public final String c() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof gdi)) {
            return false;
        }
        gdi gdiVar = (gdi) obj;
        return this.a.equals(gdiVar.a) && Intrinsics.f(this.b, gdiVar.b) && Intrinsics.f(this.c, gdiVar.c);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        jny jnyVar = this.b;
        int iHashCode2 = (iHashCode + (jnyVar != null ? jnyVar.hashCode() : 0)) * 31;
        ze9 ze9Var = this.c;
        return iHashCode2 + (ze9Var != null ? ze9Var.hashCode() : 0);
    }

    public final String toString() {
        return u.o(new StringBuilder("LinkAnnotation.Clickable(tag="), this.a, CoreConstants.RIGHT_PARENTHESIS_CHAR);
    }
}
