package defpackage;

import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class o5y {
    public final String a;
    public final String b;
    public final boolean c;
    public final int d;
    public final String e;
    public final byte f;
    public final int g;

    /* JADX WARN: Multi-variable type inference failed */
    public o5y(int i, int i2, String str, String str2, String str3, boolean z) {
        str.getClass();
        str2.getClass();
        this.a = str;
        this.b = str2;
        this.c = z;
        this.d = i;
        this.e = str3;
        this.f = i2;
        String upperCase = str2.toUpperCase(Locale.ROOT);
        upperCase.getClass();
        this.g = StringsKt.L(upperCase, "INT", false) ? 3 : (StringsKt.L(upperCase, "CHAR", false) || StringsKt.L(upperCase, "CLOB", false) || StringsKt.L(upperCase, "TEXT", false)) ? 2 : StringsKt.L(upperCase, "BLOB", false) ? 5 : (StringsKt.L(upperCase, "REAL", false) || StringsKt.L(upperCase, "FLOA", false) || StringsKt.L(upperCase, "DOUB", false)) ? 4 : 1;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof o5y) {
                boolean z = this.d > 0;
                o5y o5yVar = (o5y) obj;
                byte b = o5yVar.f;
                if (z == (o5yVar.d > 0) && Intrinsics.f(this.a, o5yVar.a) && this.c == o5yVar.c) {
                    String str = o5yVar.e;
                    byte b2 = this.f;
                    String str2 = this.e;
                    if ((b2 != 1 || b != 2 || str2 == null || qej.M(str2, str)) && ((b2 != 2 || b != 1 || str == null || qej.M(str, str2)) && ((b2 == 0 || b2 != b || (str2 == null ? str == null : qej.M(str2, str))) && this.g == o5yVar.g))) {
                    }
                }
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return (((((this.a.hashCode() * 31) + this.g) * 31) + (this.c ? 1231 : 1237)) * 31) + this.d;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("\n            |Column {\n            |   name = '");
        sb.append(this.a);
        sb.append("',\n            |   type = '");
        sb.append(this.b);
        sb.append("',\n            |   affinity = '");
        sb.append(this.g);
        sb.append("',\n            |   notNull = '");
        sb.append(this.c);
        sb.append("',\n            |   primaryKeyPosition = '");
        sb.append(this.d);
        sb.append("',\n            |   defaultValue = '");
        String str = this.e;
        if (str == null) {
            str = "undefined";
        }
        sb.append(str);
        sb.append("'\n            |}\n        ");
        return ndx.b(ndx.d(sb.toString()));
    }
}
