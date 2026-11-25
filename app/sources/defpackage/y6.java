package defpackage;

import java.io.ObjectStreamException;
import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class y6 implements Serializable {
    public final String b;
    public final String c;

    public y6(String str, String str2) {
        this.b = str2;
        this.c = bb20.c0(str) ? null : str;
    }

    private final Object writeReplace() throws ObjectStreamException {
        return new x6(this.c, this.b);
    }

    public final boolean equals(Object obj) {
        boolean zEquals;
        if (obj instanceof y6) {
            y6 y6Var = (y6) obj;
            String str = y6Var.c;
            String str2 = this.c;
            if (str == null) {
                zEquals = str2 == null;
            } else {
                zEquals = str.equals(str2);
            }
            if (zEquals && y6Var.b.equals(this.b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        String str = this.c;
        return this.b.hashCode() ^ (str == null ? 0 : str.hashCode());
    }
}
