package defpackage;

import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class qar implements ho8 {
    public final WeakReference b;

    public qar(tar tarVar) {
        this.b = new WeakReference(tarVar);
    }

    public final void a(l8i l8iVar, boolean z) {
        tar tarVar = (tar) this.b.get();
        if (tarVar == null) {
            l8iVar.getLifecycle().c(this);
        } else {
            if (tarVar.d == z) {
                return;
            }
            tarVar.d = z;
            m4w m4wVar = tarVar.f;
            tarVar.b.getClass();
            m4wVar.a(new rar(System.currentTimeMillis(), z));
        }
    }

    @Override // defpackage.ho8
    public final void onStart(l8i l8iVar) {
        l8iVar.getClass();
        a(l8iVar, true);
    }

    @Override // defpackage.ho8
    public final void onStop(l8i l8iVar) {
        a(l8iVar, false);
    }
}
