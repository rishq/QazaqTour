package defpackage;

import java.io.InvalidObjectException;
import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class pb30 extends cxr implements Serializable {
    private static final ob30 j = new ob30(null);
    public int d;
    public int e;
    public int f;
    public int g;
    public int h;
    public int i;

    public pb30(int i, int i2) {
        int i3 = ~i;
        int i4 = (i << 10) ^ (i2 >>> 4);
        this.d = i;
        this.e = i2;
        this.f = 0;
        this.g = 0;
        this.h = i3;
        this.i = i4;
        j();
        for (int i5 = 0; i5 < 64; i5++) {
            e();
        }
    }

    private final Object readResolve() throws Throwable {
        try {
            j();
            return this;
        } catch (Throwable th) {
            Throwable thInitCause = new InvalidObjectException(th.getMessage()).initCause(th);
            thInitCause.getClass();
            throw thInitCause;
        }
    }

    @Override // defpackage.cxr
    public final int a(int i) {
        return gfj.g0(e(), i);
    }

    @Override // defpackage.cxr
    public final int e() {
        int i = this.d;
        int i2 = i ^ (i >>> 2);
        this.d = this.e;
        this.e = this.f;
        this.f = this.g;
        int i3 = this.h;
        this.g = i3;
        int i4 = ((i2 ^ (i2 << 1)) ^ i3) ^ (i3 << 4);
        this.h = i4;
        int i5 = this.i + 362437;
        this.i = i5;
        return i4 + i5;
    }

    public final void j() {
        if ((this.h | this.d | this.e | this.f | this.g) != 0) {
            return;
        }
        k530.l("Initial state must have at least one non-zero element.");
    }
}
