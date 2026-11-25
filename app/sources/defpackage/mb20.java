package defpackage;

import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import kotlin.text.c;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class mb20 implements Comparable, Serializable {
    public static final mb20 d = new mb20(0, 0);
    public final long b;
    public final long c;

    public mb20(long j, long j2) {
        this.b = j;
        this.c = j2;
    }

    private final void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Deserialization is supported via proxy only");
    }

    private final Object writeReplace() {
        nb20 nb20Var = new nb20();
        nb20Var.b = this.b;
        nb20Var.c = this.c;
        return nb20Var;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        mb20 mb20Var = (mb20) obj;
        mb20Var.getClass();
        long j = mb20Var.b;
        long j2 = this.b;
        if (j2 != j) {
            k610 k610Var = l610.c;
            return Long.compareUnsigned(j2, j);
        }
        k610 k610Var2 = l610.c;
        return Long.compareUnsigned(this.c, mb20Var.c);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof mb20)) {
            return false;
        }
        mb20 mb20Var = (mb20) obj;
        return this.b == mb20Var.b && this.c == mb20Var.c;
    }

    public final int hashCode() {
        return Long.hashCode(this.b ^ this.c);
    }

    public final String toString() {
        byte[] bArr = new byte[36];
        swi.v(0, this.b, 0, 4, bArr);
        bArr[8] = 45;
        swi.v(9, this.b, 4, 6, bArr);
        bArr[13] = 45;
        swi.v(14, this.b, 6, 8, bArr);
        bArr[18] = 45;
        swi.v(19, this.c, 0, 2, bArr);
        bArr[23] = 45;
        swi.v(24, this.c, 2, 8, bArr);
        return c.j(bArr);
    }
}
