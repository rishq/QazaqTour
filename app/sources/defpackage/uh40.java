package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class uh40 extends o7 {
    public final Object c;
    public final vh40 d;
    public boolean e;

    public uh40(vh40 vh40Var) {
        super((byte) 8);
        this.c = new Object();
        this.d = vh40Var;
    }

    public final void E() {
        zvz.N("release: Trying to acquire lock");
        synchronized (this.c) {
            try {
                zvz.N("release: Lock acquired");
                if (this.e) {
                    zvz.N("release: Lock already released");
                    return;
                }
                this.e = true;
                D(new sju((byte) 14), new usu((byte) 16));
                D(new gfz((Object) this, (byte) 10), new vo30((Object) this, (byte) 6));
                zvz.N("release: Lock released");
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
