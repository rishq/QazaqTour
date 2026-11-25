package defpackage;

import io.ktor.sse.ServerSentEventKt;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class h510 {
    public static final ThreadLocal d = new ThreadLocal();
    public final int a;
    public final opv b;
    public volatile int c = 0;

    public h510(opv opvVar, int i) {
        this.b = opvVar;
        this.a = i;
    }

    public final int a(int i) {
        u2l u2lVarB = b();
        int iA = u2lVarB.a(16);
        if (iA == 0) {
            return 0;
        }
        ByteBuffer byteBuffer = (ByteBuffer) u2lVarB.e;
        int i2 = iA + u2lVarB.b;
        return byteBuffer.getInt((i * 4) + byteBuffer.getInt(i2) + i2 + 4);
    }

    public final u2l b() {
        ThreadLocal threadLocal = d;
        u2l u2lVar = (u2l) threadLocal.get();
        if (u2lVar == null) {
            u2lVar = new u2l();
            threadLocal.set(u2lVar);
        }
        v2l v2lVar = (v2l) this.b.b;
        int iA = v2lVar.a(6);
        if (iA != 0) {
            int i = iA + v2lVar.b;
            int i2 = (this.a * 4) + ((ByteBuffer) v2lVar.e).getInt(i) + i + 4;
            int i3 = ((ByteBuffer) v2lVar.e).getInt(i2) + i2;
            ByteBuffer byteBuffer = (ByteBuffer) v2lVar.e;
            u2lVar.e = byteBuffer;
            if (byteBuffer != null) {
                u2lVar.b = i3;
                int i4 = i3 - byteBuffer.getInt(i3);
                u2lVar.c = i4;
                u2lVar.d = ((ByteBuffer) u2lVar.e).getShort(i4);
                return u2lVar;
            }
            u2lVar.b = 0;
            u2lVar.c = 0;
            u2lVar.d = 0;
        }
        return u2lVar;
    }

    public final String toString() {
        int i;
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append(", id:");
        u2l u2lVarB = b();
        int iA = u2lVarB.a(4);
        sb.append(Integer.toHexString(iA != 0 ? ((ByteBuffer) u2lVarB.e).getInt(iA + u2lVarB.b) : 0));
        sb.append(", codepoints:");
        u2l u2lVarB2 = b();
        int iA2 = u2lVarB2.a(16);
        if (iA2 != 0) {
            int i2 = iA2 + u2lVarB2.b;
            i = ((ByteBuffer) u2lVarB2.e).getInt(((ByteBuffer) u2lVarB2.e).getInt(i2) + i2);
        } else {
            i = 0;
        }
        for (int i3 = 0; i3 < i; i3++) {
            sb.append(Integer.toHexString(a(i3)));
            sb.append(ServerSentEventKt.SPACE);
        }
        return sb.toString();
    }
}
