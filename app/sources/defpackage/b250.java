package defpackage;

import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class b250 implements Runnable {
    public final /* synthetic */ byte b;
    public final WeakReference c;

    public /* synthetic */ b250(c250 c250Var, byte b) {
        this.b = b;
        switch (b) {
            case 1:
                this.c = new WeakReference(c250Var);
                break;
            default:
                this.c = new WeakReference(c250Var);
                break;
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.b;
        byte b2 = 21;
        WeakReference weakReference = this.c;
        switch (b) {
            case 0:
                c250 c250Var = (c250) weakReference.get();
                if (c250Var != null) {
                    c250Var.R1(new w5u(b2));
                }
                break;
            default:
                c250 c250Var2 = (c250) weakReference.get();
                if (c250Var2 != null) {
                    c250Var2.R1(new dbu(b2));
                }
                break;
        }
    }
}
