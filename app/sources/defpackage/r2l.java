package defpackage;

import android.media.ImageReader;
import android.util.LongSparseArray;
import android.view.Surface;
import io.netty.handler.codec.http.HttpConstants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class r2l implements lcg, uud {
    public final Object b;
    public final g84 c;
    public int d;
    public final lgk e;
    public boolean f;
    public final wgw g;
    public kcg h;
    public Executor i;
    public final LongSparseArray j;
    public final LongSparseArray k;
    public int l;
    public final ArrayList m;
    public final ArrayList n;

    public r2l(int i, int i2, int i3, int i4) {
        wgw wgwVar = new wgw(ImageReader.newInstance(i, i2, i3, i4));
        this.b = new Object();
        this.c = new g84(this, (byte) 1);
        this.d = 0;
        this.e = new lgk(this, (byte) 3);
        this.f = false;
        this.j = new LongSparseArray();
        this.k = new LongSparseArray();
        this.n = new ArrayList();
        this.g = wgwVar;
        this.l = 0;
        this.m = new ArrayList(j());
    }

    @Override // defpackage.uud
    public final void a(vud vudVar) {
        synchronized (this.b) {
            b(vudVar);
        }
    }

    public final void b(vud vudVar) {
        synchronized (this.b) {
            try {
                int iIndexOf = this.m.indexOf(vudVar);
                if (iIndexOf >= 0) {
                    this.m.remove(iIndexOf);
                    int i = this.l;
                    if (iIndexOf <= i) {
                        this.l = i - 1;
                    }
                }
                this.n.remove(vudVar);
                if (this.d > 0) {
                    f(this.g);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void c(quv quvVar) {
        kcg kcgVar;
        Executor executor;
        synchronized (this.b) {
            try {
                if (this.m.size() < j()) {
                    quvVar.a(this);
                    this.m.add(quvVar);
                    kcgVar = this.h;
                    executor = this.i;
                } else {
                    chj.D("TAG", "Maximum image number reached.");
                    quvVar.close();
                    kcgVar = null;
                    executor = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (kcgVar != null) {
            if (executor != null) {
                executor.execute(new c9i(this, kcgVar, HttpConstants.CR));
            } else {
                kcgVar.i(this);
            }
        }
    }

    @Override // defpackage.lcg
    public final void close() {
        synchronized (this.b) {
            try {
                if (this.f) {
                    return;
                }
                Iterator it = new ArrayList(this.m).iterator();
                while (it.hasNext()) {
                    ((icg) it.next()).close();
                }
                this.m.clear();
                this.g.close();
                this.f = true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.lcg
    public final int d() {
        int iD;
        synchronized (this.b) {
            iD = this.g.d();
        }
        return iD;
    }

    @Override // defpackage.lcg
    public final icg e() {
        synchronized (this.b) {
            try {
                if (this.m.isEmpty()) {
                    return null;
                }
                if (this.l >= this.m.size()) {
                    throw new IllegalStateException("Maximum image number reached.");
                }
                ArrayList arrayList = new ArrayList();
                for (int i = 0; i < this.m.size() - 1; i++) {
                    if (!this.n.contains(this.m.get(i))) {
                        arrayList.add((icg) this.m.get(i));
                    }
                }
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    ((icg) it.next()).close();
                }
                int size = this.m.size();
                ArrayList arrayList2 = this.m;
                this.l = size;
                icg icgVar = (icg) arrayList2.get(size - 1);
                this.n.add(icgVar);
                return icgVar;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void f(lcg lcgVar) {
        icg icgVarQ;
        synchronized (this.b) {
            try {
                if (this.f) {
                    return;
                }
                int size = this.k.size() + this.m.size();
                if (size >= lcgVar.j()) {
                    chj.D("MetadataImageReader", "Skip to acquire the next image because the acquired image count has reached the max images count.");
                    return;
                }
                do {
                    try {
                        icgVarQ = lcgVar.q();
                        if (icgVarQ != null) {
                            this.d--;
                            size++;
                            this.k.put(icgVarQ.S0().b(), icgVarQ);
                            i();
                        }
                    } catch (IllegalStateException e) {
                        chj.E("MetadataImageReader", "Failed to acquire next image.", e);
                        icgVarQ = null;
                    }
                    if (icgVarQ == null || this.d <= 0) {
                        break;
                    }
                } while (size < lcgVar.j());
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.lcg
    public final int g() {
        int iG;
        synchronized (this.b) {
            iG = this.g.g();
        }
        return iG;
    }

    @Override // defpackage.lcg
    public final Surface getSurface() {
        Surface surface;
        synchronized (this.b) {
            surface = this.g.getSurface();
        }
        return surface;
    }

    @Override // defpackage.lcg
    public final int getWidth() {
        int width;
        synchronized (this.b) {
            width = this.g.getWidth();
        }
        return width;
    }

    @Override // defpackage.lcg
    public final void h() {
        synchronized (this.b) {
            this.g.h();
            this.h = null;
            this.i = null;
            this.d = 0;
        }
    }

    public final void i() {
        synchronized (this.b) {
            try {
                for (int size = this.j.size() - 1; size >= 0; size--) {
                    sbg sbgVar = (sbg) this.j.valueAt(size);
                    long jB = sbgVar.b();
                    icg icgVar = (icg) this.k.get(jB);
                    if (icgVar != null) {
                        this.k.remove(jB);
                        this.j.removeAt(size);
                        c(new quv(icgVar, null, sbgVar));
                    }
                }
                k();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.lcg
    public final int j() {
        int iJ;
        synchronized (this.b) {
            iJ = this.g.j();
        }
        return iJ;
    }

    public final void k() {
        synchronized (this.b) {
            try {
                if (this.k.size() != 0 && this.j.size() != 0) {
                    long jKeyAt = this.k.keyAt(0);
                    Long lValueOf = Long.valueOf(jKeyAt);
                    long jKeyAt2 = this.j.keyAt(0);
                    oo3.x(!Long.valueOf(jKeyAt2).equals(lValueOf));
                    if (jKeyAt2 > jKeyAt) {
                        for (int size = this.k.size() - 1; size >= 0; size--) {
                            if (this.k.keyAt(size) < jKeyAt2) {
                                ((icg) this.k.valueAt(size)).close();
                                this.k.removeAt(size);
                            }
                        }
                    } else {
                        for (int size2 = this.j.size() - 1; size2 >= 0; size2--) {
                            if (this.j.keyAt(size2) < jKeyAt) {
                                this.j.removeAt(size2);
                            }
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.lcg
    public final void o(kcg kcgVar, Executor executor) {
        synchronized (this.b) {
            kcgVar.getClass();
            this.h = kcgVar;
            executor.getClass();
            this.i = executor;
            this.g.o(this.e, executor);
        }
    }

    @Override // defpackage.lcg
    public final icg q() {
        synchronized (this.b) {
            try {
                if (this.m.isEmpty()) {
                    return null;
                }
                if (this.l >= this.m.size()) {
                    throw new IllegalStateException("Maximum image number reached.");
                }
                ArrayList arrayList = this.m;
                int i = this.l;
                this.l = i + 1;
                icg icgVar = (icg) arrayList.get(i);
                this.n.add(icgVar);
                return icgVar;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
