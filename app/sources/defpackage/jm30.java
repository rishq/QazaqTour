package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public abstract class jm30 implements Runnable {
    public final hey b;

    public jm30() {
        this.b = null;
    }

    public void a(Exception exc) {
        hey heyVar = this.b;
        if (heyVar != null) {
            heyVar.c(exc);
        }
    }

    public abstract void b();

    @Override // java.lang.Runnable
    public final void run() {
        try {
            b();
        } catch (Exception e) {
            a(e);
        }
    }

    public jm30(hey heyVar) {
        this.b = heyVar;
    }
}
