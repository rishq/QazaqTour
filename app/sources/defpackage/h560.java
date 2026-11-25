package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class h560 extends b560 {
    public List q;

    public h560(o160 o160Var, boolean z) {
        List arrayList;
        super(o160Var, z, true);
        if (o160Var.isEmpty()) {
            arrayList = Collections.EMPTY_LIST;
        } else {
            int size = o160Var.size();
            v060.a(size, "initialArraySize");
            arrayList = new ArrayList(size);
        }
        for (int i = 0; i < o160Var.size(); i++) {
            arrayList.add(null);
        }
        this.q = arrayList;
        w();
    }

    @Override // defpackage.b560
    public final void u(int i, Object obj) {
        List list = this.q;
        if (list != null) {
            list.set(i, new i560(obj));
        }
    }

    @Override // defpackage.b560
    public final void v() {
        List<i560> list = this.q;
        if (list != null) {
            int size = list.size();
            v060.a(size, "initialArraySize");
            ArrayList arrayList = new ArrayList(size);
            for (i560 i560Var : list) {
                arrayList.add(i560Var != null ? i560Var.a : null);
            }
            d(Collections.unmodifiableList(arrayList));
        }
    }

    @Override // defpackage.b560
    public final void x(int i) {
        this.m = null;
        this.q = null;
    }
}
