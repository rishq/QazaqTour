package defpackage;

import java.io.Serializable;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class csx implements zrx, Serializable {
    public final Object b;

    public csx(Object obj) {
        this.b = obj;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof csx) {
            return z7j.C(this.b, ((csx) obj).b);
        }
        return false;
    }

    @Override // defpackage.zrx
    public final Object get() {
        return this.b;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.b});
    }

    public final String toString() {
        return cy3.n(new StringBuilder("Suppliers.ofInstance("), ")", this.b);
    }
}
