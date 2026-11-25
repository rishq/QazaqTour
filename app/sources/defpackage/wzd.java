package defpackage;

import android.view.View;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class wzd implements jp00 {
    public final /* synthetic */ View a;
    public final /* synthetic */ ArrayList b;

    public wzd(View view, ArrayList arrayList) {
        this.a = view;
        this.b = arrayList;
    }

    @Override // defpackage.jp00
    public final void e(lp00 lp00Var) {
        lp00Var.C(this);
        this.a.setVisibility(8);
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((View) arrayList.get(i)).setVisibility(0);
        }
    }

    @Override // defpackage.jp00
    public final void f(lp00 lp00Var) {
        lp00Var.C(this);
        lp00Var.a(this);
    }

    @Override // defpackage.jp00
    public final void a() {
    }

    @Override // defpackage.jp00
    public final void c() {
    }

    @Override // defpackage.jp00
    public final void d(lp00 lp00Var) {
    }
}
