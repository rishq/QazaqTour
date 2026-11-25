package defpackage;

import io.netty.util.internal.shaded.org.jctools.util.Pow2;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class f170 extends vj60 {
    public long i;
    public int j;
    public byte k;

    @Override // defpackage.vj60
    public final void a() {
        super.a();
        this.j = 0;
    }

    public final boolean h(vj60 vj60Var) {
        ByteBuffer byteBuffer;
        i150.d(!vj60Var.b(Pow2.MAX_POW2));
        i150.d(!vj60Var.b(268435456));
        i150.d(!vj60Var.b(4));
        if (i()) {
            if (this.j >= this.k) {
                return false;
            }
            ByteBuffer byteBuffer2 = vj60Var.d;
            if (byteBuffer2 != null && (byteBuffer = this.d) != null) {
                if (byteBuffer2.remaining() + byteBuffer.position() > 3072000) {
                    return false;
                }
            }
        }
        int i = this.j;
        this.j = i + 1;
        if (i == 0) {
            this.f = vj60Var.f;
            if (vj60Var.b(1)) {
                this.a = 1;
            }
        }
        ByteBuffer byteBuffer3 = vj60Var.d;
        if (byteBuffer3 != null) {
            d(byteBuffer3.remaining());
            this.d.put(byteBuffer3);
        }
        this.i = vj60Var.f;
        return true;
    }

    public final boolean i() {
        return this.j > 0;
    }
}
