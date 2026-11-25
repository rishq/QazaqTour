package defpackage;

import java.util.Arrays;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public abstract class ms3 implements Cloneable {
    public final char[] b;
    public long c = -1;
    public long d = Long.MAX_VALUE;
    public ls3 e;

    public ms3(char[] cArr) {
        this.b = cArr;
    }

    @Override // 
    public ms3 d() {
        try {
            return (ms3) super.clone();
        } catch (CloneNotSupportedException unused) {
            throw new AssertionError();
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ms3)) {
            return false;
        }
        ms3 ms3Var = (ms3) obj;
        if (this.c == ms3Var.c && this.d == ms3Var.d && Arrays.equals(this.b, ms3Var.b)) {
            return Objects.equals(this.e, ms3Var.e);
        }
        return false;
    }

    public final String f() {
        String str = new String(this.b);
        if (str.length() < 1) {
            return "";
        }
        long j = this.d;
        if (j != Long.MAX_VALUE) {
            long j2 = this.c;
            if (j >= j2) {
                return str.substring((int) j2, ((int) j) + 1);
            }
        }
        long j3 = this.c;
        return str.substring((int) j3, ((int) j3) + 1);
    }

    public int hashCode() {
        int iHashCode = Arrays.hashCode(this.b) * 31;
        long j = this.c;
        int i = (iHashCode + ((int) (j ^ (j >>> 32)))) * 31;
        long j2 = this.d;
        int i2 = (i + ((int) (j2 ^ (j2 >>> 32)))) * 31;
        ls3 ls3Var = this.e;
        return (i2 + (ls3Var != null ? ls3Var.hashCode() : 0)) * 31;
    }

    public float k() {
        if (this instanceof os3) {
            return ((os3) this).k();
        }
        return Float.NaN;
    }

    public int l() {
        if (this instanceof os3) {
            return ((os3) this).l();
        }
        return 0;
    }

    public final String n() {
        String string = getClass().toString();
        return string.substring(string.lastIndexOf(46) + 1);
    }

    public String toString() {
        long j = this.c;
        long j2 = this.d;
        if (j > j2 || j2 == Long.MAX_VALUE) {
            StringBuilder sb = new StringBuilder();
            sb.append(getClass());
            sb.append(" (INVALID, ");
            sb.append(this.c);
            sb.append("-");
            return d6e.r(sb, ")", this.d);
        }
        String strSubstring = new String(this.b).substring((int) this.c, ((int) this.d) + 1);
        StringBuilder sb2 = new StringBuilder(n());
        sb2.append(" (");
        sb2.append(this.c);
        sb2.append(" : ");
        jg3.j(this.d, ") <<", strSubstring, sb2);
        sb2.append(">>");
        return sb2.toString();
    }
}
