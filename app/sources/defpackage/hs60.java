package defpackage;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class hs60 {
    public final long a;
    public final float b;
    public final long c;

    public /* synthetic */ hs60(l2j l2jVar) {
        this.a = l2jVar.a;
        this.b = l2jVar.b;
        this.c = l2jVar.c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof hs60)) {
            return false;
        }
        hs60 hs60Var = (hs60) obj;
        return this.a == hs60Var.a && this.b == hs60Var.b && this.c == hs60Var.c;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Long.valueOf(this.a), Float.valueOf(this.b), Long.valueOf(this.c)});
    }
}
