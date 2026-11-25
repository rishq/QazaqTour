package defpackage;

import ch.qos.logback.core.CoreConstants;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class moa implements iat {
    public final boolean b;
    public final boolean c;
    public final iat d;
    public final zna e;
    public final wgh f;
    public int g;
    public boolean h;

    public moa(iat iatVar, boolean z, boolean z2, wgh wghVar, zna znaVar) {
        mcj.I(iatVar, "Argument must not be null");
        this.d = iatVar;
        this.b = z;
        this.c = z2;
        this.f = wghVar;
        mcj.I(znaVar, "Argument must not be null");
        this.e = znaVar;
    }

    public final synchronized void a() {
        if (this.h) {
            throw new IllegalStateException("Cannot acquire a recycled resource");
        }
        this.g++;
    }

    public final void b() {
        boolean z;
        synchronized (this) {
            int i = this.g;
            if (i <= 0) {
                throw new IllegalStateException("Cannot release a recycled or not yet acquired resource");
            }
            z = true;
            int i2 = i - 1;
            this.g = i2;
            if (i2 != 0) {
                z = false;
            }
        }
        if (z) {
            this.e.e(this.f, this);
        }
    }

    @Override // defpackage.iat
    public final synchronized void c() {
        if (this.g > 0) {
            throw new IllegalStateException("Cannot recycle a resource while it is still acquired");
        }
        if (this.h) {
            throw new IllegalStateException("Cannot recycle a resource that has already been recycled");
        }
        this.h = true;
        if (this.c) {
            this.d.c();
        }
    }

    @Override // defpackage.iat
    public final Class d() {
        return this.d.d();
    }

    @Override // defpackage.iat
    public final Object get() {
        return this.d.get();
    }

    @Override // defpackage.iat
    public final int getSize() {
        return this.d.getSize();
    }

    public final synchronized String toString() {
        return "EngineResource{isMemoryCacheable=" + this.b + ", listener=" + this.e + ", key=" + this.f + ", acquired=" + this.g + ", isRecycled=" + this.h + ", resource=" + this.d + CoreConstants.CURLY_RIGHT;
    }
}
