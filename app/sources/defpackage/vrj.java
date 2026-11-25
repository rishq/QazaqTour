package defpackage;

import android.view.View;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class vrj implements View.OnClickListener {
    public final /* synthetic */ byte b;
    public final /* synthetic */ xrj c;

    public /* synthetic */ vrj(xrj xrjVar, byte b) {
        this.b = b;
        this.c = xrjVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.b;
        xrj xrjVar = this.c;
        switch (b) {
            case 0:
                e30 e30Var = xrjVar.j;
                yrj yrjVar = xrjVar.e.a;
                kg6 kg6Var = (kg6) e30Var.c;
                xe6 xe6Var = (xe6) e30Var.d;
                xe6Var.a.j2(((ag6) kg6Var).b.a.a.a);
                break;
            case 1:
                view.performHapticFeedback(1);
                prj prjVar = xrjVar.h;
                ksj ksjVar = xrjVar.e;
                prjVar.b(ksjVar.a.b(), ksjVar.c);
                break;
            default:
                xrjVar.r();
                break;
        }
    }
}
