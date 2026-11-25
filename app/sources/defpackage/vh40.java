package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class vh40 extends o7 {
    public final Object c;
    public boolean d;
    public int e;

    public vh40() {
        super((byte) 8);
        this.c = new Object();
        this.d = false;
        this.e = 0;
    }

    public final uh40 E() {
        uh40 uh40Var = new uh40(this);
        zvz.N("createNewReference: Trying to acquire lock");
        synchronized (this.c) {
            zvz.N("createNewReference: Lock acquired");
            D(new ug10(uh40Var, (byte) 7), new yg20(uh40Var, (byte) 8));
            cn1.A(this.e >= 0);
            this.e++;
        }
        zvz.N("createNewReference: Lock released");
        return uh40Var;
    }

    public final void F() {
        zvz.N("markAsDestroyable: Trying to acquire lock");
        synchronized (this.c) {
            zvz.N("markAsDestroyable: Lock acquired");
            cn1.A(this.e >= 0);
            zvz.N("Releasing root reference. JS Engine will be destroyed once other references are released.");
            this.d = true;
            G();
        }
        zvz.N("markAsDestroyable: Lock released");
    }

    public final void G() {
        zvz.N("maybeDestroy: Trying to acquire lock");
        synchronized (this.c) {
            try {
                zvz.N("maybeDestroy: Lock acquired");
                cn1.A(this.e >= 0);
                if (this.d && this.e == 0) {
                    zvz.N("No reference is left (including root). Cleaning up engine.");
                    D(new wku((byte) 14), new usu((byte) 16));
                } else {
                    zvz.N("There are still references to the engine. Not destroying.");
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        zvz.N("maybeDestroy: Lock released");
    }

    public final void H() {
        zvz.N("releaseOneReference: Trying to acquire lock");
        synchronized (this.c) {
            zvz.N("releaseOneReference: Lock acquired");
            cn1.A(this.e > 0);
            zvz.N("Releasing 1 reference for JS Engine");
            this.e--;
            G();
        }
        zvz.N("releaseOneReference: Lock released");
    }
}
