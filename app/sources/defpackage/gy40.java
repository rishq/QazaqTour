package defpackage;

import android.view.View;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class gy40 implements sl60 {
    public final /* synthetic */ byte a;
    public final gi40 b;

    public /* synthetic */ gy40(gi40 gi40Var, byte b) {
        this.a = b;
        this.b = gi40Var;
    }

    public gt40 a() {
        return (gt40) this.b.f;
    }

    @Override // defpackage.wl60
    public final Object g() {
        byte b = this.a;
        gi40 gi40Var = this.b;
        switch (b) {
            case 0:
                View view = (View) gi40Var.d;
                av50.b(view);
                return view;
            case 1:
                gp50 gp50Var = (gp50) gi40Var.e;
                av50.b(gp50Var);
                return gp50Var;
            case 2:
                return (bz40) gi40Var.c;
            default:
                return (gt40) gi40Var.f;
        }
    }
}
