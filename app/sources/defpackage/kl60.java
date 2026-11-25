package defpackage;

import java.io.IOException;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public abstract class kl60 implements h140 {
    public static final ml60 i = ml60.b(kl60.class);
    public final String b;
    public ByteBuffer e;
    public long f;
    public gp8 h;
    public long g = -1;
    public boolean d = true;
    public boolean c = true;

    public kl60(String str) {
        this.b = str;
    }

    @Override // defpackage.h140
    public final void a(gp8 gp8Var, ByteBuffer byteBuffer, long j, y040 y040Var) {
        this.f = gp8Var.f();
        byteBuffer.remaining();
        this.g = j;
        this.h = gp8Var;
        ((ByteBuffer) gp8Var.c).position((int) (gp8Var.f() + j));
        this.d = false;
        this.c = false;
        d();
    }

    public final synchronized void b() {
        try {
            if (this.d) {
                return;
            }
            try {
                ml60 ml60Var = i;
                String str = this.b;
                ml60Var.a(str.length() != 0 ? "mem mapping ".concat(str) : new String("mem mapping "));
                gp8 gp8Var = this.h;
                long j = this.f;
                long j2 = this.g;
                ByteBuffer byteBuffer = (ByteBuffer) gp8Var.c;
                int iPosition = byteBuffer.position();
                byteBuffer.position((int) j);
                ByteBuffer byteBufferSlice = byteBuffer.slice();
                byteBufferSlice.limit((int) j2);
                byteBuffer.position(iPosition);
                this.e = byteBufferSlice;
                this.d = true;
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public abstract void c(ByteBuffer byteBuffer);

    public final synchronized void d() {
        try {
            b();
            ml60 ml60Var = i;
            String str = this.b;
            ml60Var.a(str.length() != 0 ? "parsing details of ".concat(str) : new String("parsing details of "));
            ByteBuffer byteBuffer = this.e;
            if (byteBuffer != null) {
                this.c = true;
                byteBuffer.rewind();
                c(byteBuffer);
                if (byteBuffer.remaining() > 0) {
                    byteBuffer.slice();
                }
                this.e = null;
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
