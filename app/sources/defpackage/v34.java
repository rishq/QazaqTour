package defpackage;

import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class v34 extends f63 {
    public final ai8 u;
    public final lop v;
    public u34 w;
    public long x;

    public v34() {
        super(6);
        this.u = new ai8(1);
        this.v = new lop();
    }

    @Override // defpackage.f63, defpackage.viq
    public final void a(int i, Object obj) {
        if (i == 8) {
            this.w = (u34) obj;
        }
    }

    @Override // defpackage.f63
    public final void p() {
        u34 u34Var = this.w;
        if (u34Var != null) {
            u34Var.c();
        }
    }

    @Override // defpackage.f63
    public final void r(long j, boolean z, boolean z2) {
        this.x = Long.MIN_VALUE;
        u34 u34Var = this.w;
        if (u34Var != null) {
            u34Var.c();
        }
    }

    @Override // defpackage.f63
    public final void z(long j, long j2) {
        float[] fArr;
        while (!l() && this.x < 100000 + j) {
            ai8 ai8Var = this.u;
            ai8Var.g();
            anc ancVar = this.d;
            ancVar.c();
            if (y(ancVar, ai8Var, 0) != -4 || ai8Var.e(4)) {
                return;
            }
            long j3 = ai8Var.h;
            this.x = j3;
            boolean z = j3 < this.m;
            if (this.w != null && !z) {
                ai8Var.l();
                ByteBuffer byteBuffer = ai8Var.f;
                String str = va20.a;
                if (byteBuffer.remaining() != 16) {
                    fArr = null;
                } else {
                    byte[] bArrArray = byteBuffer.array();
                    int iLimit = byteBuffer.limit();
                    lop lopVar = this.v;
                    lopVar.K(iLimit, bArrArray);
                    lopVar.M(byteBuffer.arrayOffset() + 4);
                    float[] fArr2 = new float[3];
                    for (int i = 0; i < 3; i++) {
                        fArr2[i] = Float.intBitsToFloat(lopVar.o());
                    }
                    fArr = fArr2;
                }
                if (fArr != null) {
                    this.w.b(this.x - this.l, fArr);
                }
            }
        }
    }
}
