package defpackage;

import com.google.android.gms.internal.ads.zzcf;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class nz60 extends wu40 {
    public int[] i;
    public int[] j;

    @Override // defpackage.ku40
    public final void a(ByteBuffer byteBuffer) {
        int[] iArr = this.j;
        iArr.getClass();
        int iPosition = byteBuffer.position();
        int iLimit = byteBuffer.limit();
        ByteBuffer byteBufferE = e(((iLimit - iPosition) / this.b.d) * this.c.d);
        while (iPosition < iLimit) {
            for (int i : iArr) {
                byteBufferE.putShort(byteBuffer.getShort(i + i + iPosition));
            }
            iPosition += this.b.d;
        }
        byteBuffer.position(iLimit);
        byteBufferE.flip();
    }

    @Override // defpackage.wu40
    public final jt40 c(jt40 jt40Var) throws zzcf {
        int[] iArr = this.i;
        if (iArr == null) {
            return jt40.e;
        }
        int i = jt40Var.c;
        int i2 = jt40Var.b;
        if (i != 2) {
            throw new zzcf(jt40Var);
        }
        boolean z = i2 != iArr.length;
        int i3 = 0;
        while (true) {
            int length = iArr.length;
            if (i3 >= length) {
                return z ? new jt40(jt40Var.a, length, 2) : jt40.e;
            }
            int i4 = iArr[i3];
            if (i4 >= i2) {
                throw new zzcf(jt40Var);
            }
            z |= i4 != i3;
            i3++;
        }
    }

    @Override // defpackage.wu40
    public final void j() {
        this.j = this.i;
    }

    @Override // defpackage.wu40
    public final void m() {
        this.j = null;
        this.i = null;
    }
}
