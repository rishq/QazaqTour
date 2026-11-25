package defpackage;

import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class sa0 extends Thread {
    public final /* synthetic */ byte b;
    public final /* synthetic */ WeakReference c;

    public /* synthetic */ sa0(WeakReference weakReference, byte b) {
        this.b = b;
        this.c = weakReference;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        byte b = this.b;
        WeakReference weakReference = this.c;
        switch (b) {
            case 0:
                va0 va0Var = (va0) weakReference.get();
                zuy zuyVar = va0Var != null ? va0Var.g : null;
                zuy zuyVar2 = zuyVar != null ? zuyVar : null;
                if (zuyVar2 != null) {
                    zuyVar2.g.a(null);
                }
                break;
            default:
                iya iyaVar = (iya) weakReference.get();
                if (iyaVar != null) {
                    iyaVar.h.a(null);
                    iyaVar.g.a(null);
                    iyaVar.i = false;
                }
                break;
        }
    }
}
