package defpackage;

import java.util.Random;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract class e5 extends cxr {
    @Override // defpackage.cxr
    public final int a(int i) {
        return gfj.g0(j().nextInt(), i);
    }

    @Override // defpackage.cxr
    public final void b(byte[] bArr) {
        bArr.getClass();
        j().nextBytes(bArr);
    }

    @Override // defpackage.cxr
    public final double d() {
        return j().nextDouble();
    }

    @Override // defpackage.cxr
    public final int e() {
        return j().nextInt();
    }

    @Override // defpackage.cxr
    public final long g() {
        return j().nextLong();
    }

    public abstract Random j();

    public final int k(int i) {
        return j().nextInt(i);
    }
}
