package defpackage;

import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class rdu implements ho8 {
    public final Function0 b;
    public final gc2 c = new gc2();

    public rdu(Function0 function0) {
        this.b = function0;
    }

    @Override // defpackage.ho8
    public final void onDestroy(l8i l8iVar) {
        this.c.a = false;
    }

    @Override // defpackage.ho8
    public final void onResume(l8i l8iVar) {
        l8iVar.getClass();
        gc2 gc2Var = this.c;
        if (gc2Var.a) {
            return;
        }
        this.b.invoke();
        gc2Var.a = true;
    }
}
