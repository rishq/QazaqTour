package defpackage;

import ch.qos.logback.core.CoreConstants;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class pww {
    public final String a;
    public final ckl b;
    public final String c;
    public final String d;
    public final String e;

    public pww(String str, ckl cklVar, String str2, String str3) {
        cklVar.getClass();
        str2.getClass();
        str3.getClass();
        this.a = str;
        this.b = cklVar;
        this.c = str2;
        this.d = str3;
        this.e = d6e.e(CoreConstants.DOT, str, cklVar + CoreConstants.LEFT_PARENTHESIS_CHAR + str2 + CoreConstants.RIGHT_PARENTHESIS_CHAR + str3);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof pww)) {
            return false;
        }
        pww pwwVar = (pww) obj;
        return this.a.equals(pwwVar.a) && Intrinsics.f(this.b, pwwVar.b) && Intrinsics.f(this.c, pwwVar.c) && Intrinsics.f(this.d, pwwVar.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + fbu.a((this.b.hashCode() + (this.a.hashCode() * 31)) * 31, 31, this.c);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("NameAndSignature(classInternalName=");
        sb.append(this.a);
        sb.append(", name=");
        sb.append(this.b);
        sb.append(", parameters=");
        sb.append(this.c);
        sb.append(", returnType=");
        return u.o(sb, this.d, CoreConstants.RIGHT_PARENTHESIS_CHAR);
    }
}
