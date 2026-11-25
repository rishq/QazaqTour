package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class jqv {
    public final iqv a;

    public jqv(int i, ArrayList arrayList, dmv dmvVar, d24 d24Var) {
        this.a = new iqv(i, arrayList, dmvVar, d24Var);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof jqv)) {
            return false;
        }
        return this.a.equals(((jqv) obj).a);
    }

    public final int hashCode() {
        return this.a.a.hashCode();
    }
}
