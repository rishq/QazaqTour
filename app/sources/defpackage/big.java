package defpackage;

import ch.qos.logback.core.CoreConstants;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class big {
    public final Object a;
    public final Object b;
    public final Object c;
    public final b3l d;
    public final String e;

    public big(Object obj, Object obj2, b3l b3lVar, b3l b3lVar2, String str) {
        this.a = obj;
        this.b = obj2;
        this.c = b3lVar;
        this.d = b3lVar2;
        this.e = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof big)) {
            return false;
        }
        big bigVar = (big) obj;
        return this.a.equals(bigVar.a) && Intrinsics.f(this.b, bigVar.b) && Intrinsics.f(this.c, bigVar.c) && this.d.equals(bigVar.d) && this.e.equals(bigVar.e);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        Object obj = this.b;
        int iHashCode2 = (iHashCode + (obj == null ? 0 : obj.hashCode())) * 31;
        Object obj2 = this.c;
        return this.e.hashCode() + ((this.d.hashCode() + ((iHashCode2 + (obj2 != null ? obj2.hashCode() : 0)) * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("IncompatibleVersionErrorData(actualVersion=");
        sb.append(this.a);
        sb.append(", compilerVersion=");
        sb.append(this.b);
        sb.append(", languageVersion=");
        sb.append(this.c);
        sb.append(", expectedVersion=");
        sb.append(this.d);
        sb.append(", filePath=");
        return u.o(sb, this.e, CoreConstants.RIGHT_PARENTHESIS_CHAR);
    }
}
