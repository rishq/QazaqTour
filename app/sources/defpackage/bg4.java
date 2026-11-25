package defpackage;

import android.view.ViewGroup;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class bg4 extends up00 {
    public boolean a = false;
    public final ViewGroup b;

    public bg4(ViewGroup viewGroup) {
        this.b = viewGroup;
    }

    @Override // defpackage.up00, defpackage.jp00
    public final void a() {
        e9j.N(this.b, false);
    }

    @Override // defpackage.up00, defpackage.jp00
    public final void c() {
        e9j.N(this.b, true);
    }

    @Override // defpackage.up00, defpackage.jp00
    public final void d(lp00 lp00Var) {
        e9j.N(this.b, false);
        this.a = true;
    }

    @Override // defpackage.up00, defpackage.jp00
    public final void e(lp00 lp00Var) {
        if (!this.a) {
            e9j.N(this.b, false);
        }
        lp00Var.C(this);
    }
}
