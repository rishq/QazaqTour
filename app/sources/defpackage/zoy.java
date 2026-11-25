package defpackage;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class zoy extends cpy {
    public final int a;
    public final int b;
    public final cpy[] c;

    public zoy(int i, int i2, cpy... cpyVarArr) {
        this.a = i;
        this.b = i2;
        this.c = cpyVarArr;
    }

    public final cpy[] d() {
        return this.c;
    }

    public final int e() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!zoy.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        obj.getClass();
        zoy zoyVar = (zoy) obj;
        return this.a == zoyVar.a && this.b == zoyVar.b && Arrays.equals(this.c, zoyVar.c);
    }

    public final int f() {
        return this.a;
    }

    public final int hashCode() {
        return Arrays.hashCode(this.c) + (((this.a * 31) + this.b) * 31);
    }

    public final String toString() {
        String string = Arrays.toString(this.c);
        string.getClass();
        StringBuilder sb = new StringBuilder("PluralFormatted(res=");
        sb.append(this.a);
        sb.append(", count=");
        sb.append(this.b);
        return u.q(sb, ", args=", string, ")");
    }
}
