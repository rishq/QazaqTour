package defpackage;

import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class gz40 implements di50 {
    public final List a;

    public gz40(cz40 cz40Var) {
        this.a = Collections.singletonList(ha50.e(cz40Var));
    }

    @Override // defpackage.di50
    public final void q() {
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            ha50.l((lpi) it.next(), new w5u((byte) 19), y560.zza);
        }
    }

    public gz40(List list) {
        this.a = list;
    }
}
