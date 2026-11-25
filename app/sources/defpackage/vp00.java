package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class vp00 extends up00 {
    public final /* synthetic */ j52 a;
    public final /* synthetic */ wp00 b;

    public vp00(wp00 wp00Var, j52 j52Var) {
        this.b = wp00Var;
        this.a = j52Var;
    }

    @Override // defpackage.up00, defpackage.jp00
    public final void e(lp00 lp00Var) {
        ((ArrayList) this.a.get(this.b.c)).remove(lp00Var);
        lp00Var.C(this);
    }
}
