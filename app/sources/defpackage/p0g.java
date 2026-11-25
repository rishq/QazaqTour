package defpackage;

import android.view.View;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class p0g implements pks {
    public final List a;
    public final n0g b;
    public boolean c;
    public final o0g d;

    public p0g(List list, n0g n0gVar) {
        list.getClass();
        this.a = list;
        this.b = n0gVar;
        this.d = new o0g(this);
    }

    @Override // defpackage.pks
    public final void a(int i) {
        boolean z = this.c;
        o0g o0gVar = this.d;
        if (z) {
            o0gVar.cancel();
            o0gVar.start();
        } else {
            this.c = true;
            Iterator it = this.a.iterator();
            while (it.hasNext()) {
                ((View) it.next()).setVisibility(8);
            }
            o0gVar.start();
        }
        this.b.a(i);
    }
}
