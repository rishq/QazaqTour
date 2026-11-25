package defpackage;

import io.netty.util.internal.shaded.org.jctools.util.Pow2;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class b93 extends ai8 {
    public long k;
    public int l;
    public byte m;

    @Override // defpackage.ai8
    public final void g() {
        super.g();
        this.l = 0;
    }

    public final boolean m(ai8 ai8Var) {
        ByteBuffer byteBuffer;
        ln1.w(!ai8Var.e(Pow2.MAX_POW2));
        ln1.w(!ai8Var.e(268435456));
        ln1.w(!ai8Var.e(4));
        if (n()) {
            if (this.l >= this.m) {
                return false;
            }
            ByteBuffer byteBuffer2 = ai8Var.f;
            if (byteBuffer2 != null && (byteBuffer = this.f) != null) {
                if (byteBuffer2.remaining() + byteBuffer.position() > 3072000) {
                    return false;
                }
            }
        }
        int i = this.l;
        this.l = i + 1;
        if (i == 0) {
            this.h = ai8Var.h;
            if (ai8Var.e(1)) {
                this.c = 1;
            }
        }
        ByteBuffer byteBuffer3 = ai8Var.f;
        if (byteBuffer3 != null) {
            i(byteBuffer3.remaining());
            this.f.put(byteBuffer3);
        }
        this.k = ai8Var.h;
        return true;
    }

    public final boolean n() {
        return this.l > 0;
    }
}
