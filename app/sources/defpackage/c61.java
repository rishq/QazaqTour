package defpackage;

import androidx.fragment.app.Fragment;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class c61 implements ho8 {
    public final /* synthetic */ byte b = 1;
    public final Object c;
    public final Object d;

    public c61(td8 td8Var, to6 to6Var) {
        td8Var.getClass();
        to6Var.getClass();
        this.c = td8Var;
        this.d = to6Var;
    }

    @Override // defpackage.ho8
    public final void onStart(l8i l8iVar) {
        byte b = this.b;
        Object obj = this.d;
        switch (b) {
            case 0:
                ((zks) this.c).b = false;
                ((Fragment) obj).getLifecycle().c(this);
                break;
            default:
                l8iVar.getClass();
                ln1.f0((to6) obj, null, null, new q1d(this, null, (byte) 8), 3);
                break;
        }
    }

    public c61(zks zksVar, Fragment fragment) {
        this.c = zksVar;
        this.d = fragment;
    }
}
