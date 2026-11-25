package defpackage;

import java.io.Closeable;
import java.util.zip.Deflater;
import java.util.zip.Inflater;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class l1l implements Closeable {
    public final /* synthetic */ byte b;
    public final boolean c;
    public final fm3 d;
    public final Object e;
    public final Closeable f;

    public l1l(boolean z, byte b) {
        this.b = b;
        switch (b) {
            case 1:
                this.c = z;
                fm3 fm3Var = new fm3();
                this.d = fm3Var;
                Inflater inflater = new Inflater(true);
                this.e = inflater;
                this.f = new ikg(new j1s(fm3Var), inflater);
                break;
            default:
                this.c = z;
                fm3 fm3Var2 = new fm3();
                this.d = fm3Var2;
                Deflater deflater = new Deflater(-1, true);
                this.e = deflater;
                this.f = new nt8(fm3Var2, deflater);
                break;
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        byte b = this.b;
        Closeable closeable = this.f;
        switch (b) {
            case 0:
                ((nt8) closeable).close();
                break;
            default:
                ((ikg) closeable).close();
                break;
        }
    }
}
