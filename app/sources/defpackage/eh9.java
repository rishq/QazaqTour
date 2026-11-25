package defpackage;

import androidx.media3.common.a;
import java.io.EOFException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class eh9 implements jbz {
    public final byte[] a = new byte[4096];

    @Override // defpackage.jbz
    public final void b(lop lopVar, int i, int i2) {
        lopVar.N(i);
    }

    @Override // defpackage.jbz
    public final int e(s88 s88Var, int i, boolean z) throws EOFException {
        byte[] bArr = this.a;
        int i2 = s88Var.read(bArr, 0, Math.min(bArr.length, i));
        if (i2 != -1) {
            return i2;
        }
        if (z) {
            return -1;
        }
        k530.g();
        return 0;
    }

    @Override // defpackage.jbz
    public final void d(a aVar) {
    }

    @Override // defpackage.jbz
    public final void a(long j, int i, int i2, int i3, ibz ibzVar) {
    }
}
