package defpackage;

import android.graphics.Rect;
import android.media.Image;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public abstract class vud implements icg {
    public final icg c;
    public final Object b = new Object();
    public final HashSet d = new HashSet();

    public vud(icg icgVar) {
        this.c = icgVar;
    }

    @Override // defpackage.icg
    public sbg S0() {
        return this.c.S0();
    }

    public final void a(uud uudVar) {
        synchronized (this.b) {
            this.d.add(uudVar);
        }
    }

    @Override // java.lang.AutoCloseable
    public void close() throws Exception {
        HashSet hashSet;
        this.c.close();
        synchronized (this.b) {
            hashSet = new HashSet(this.d);
        }
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            ((uud) it.next()).a(this);
        }
    }

    @Override // defpackage.icg
    public int d() {
        return this.c.d();
    }

    @Override // defpackage.icg
    public final int getFormat() {
        return this.c.getFormat();
    }

    @Override // defpackage.icg
    public int getWidth() {
        return this.c.getWidth();
    }

    @Override // defpackage.icg
    public final kx50[] k0() {
        return this.c.k0();
    }

    @Override // defpackage.icg
    public final Image u() {
        return this.c.u();
    }

    @Override // defpackage.icg
    public Rect w0() {
        return this.c.w0();
    }
}
