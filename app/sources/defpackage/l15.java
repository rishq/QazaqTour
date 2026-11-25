package defpackage;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class l15 extends n15 {
    public l15(jwa... jwaVarArr) {
        super(Arrays.asList(jwaVarArr));
    }

    @Override // defpackage.jwa
    public final boolean a(d0a d0aVar, d0a d0aVar2) {
        for (int i = this.b - 1; i >= 0; i--) {
            if (!((jwa) this.a.get(i)).a(d0aVar, d0aVar2)) {
                return false;
            }
        }
        return true;
    }

    public final String toString() {
        return hdx.f("", this.a);
    }
}
