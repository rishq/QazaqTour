package defpackage;

import java.io.IOException;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class ep6 extends t6t {
    public final byte[] a;
    public final usk b;
    public final long c;
    public final pg3 d;

    public ep6(byte[] bArr, usk uskVar, long j, pg3 pg3Var) {
        bArr.getClass();
        this.a = bArr;
        this.b = uskVar;
        this.c = j;
        this.d = pg3Var;
    }

    @Override // defpackage.t6t
    public final long contentLength() {
        return this.c;
    }

    @Override // defpackage.t6t
    /* JADX INFO: renamed from: contentType */
    public final usk getContentType() {
        return this.b;
    }

    @Override // defpackage.t6t
    public final void writeTo(xm3 xm3Var) throws IOException {
        long j;
        try {
            byte[] bArr = new byte[262144];
            int i = 0;
            do {
                long j2 = i + 262144;
                j = this.c;
                int i2 = j2 > j ? (int) (j - ((long) i)) : 262144;
                int i3 = i + i2;
                t52.e(this.a, 0, i, i3, bArr);
                xm3Var.getBuffer().m417write(bArr, 0, i2);
                if (i2 >= 0) {
                    this.d.invoke(Long.valueOf(i3));
                    xm3Var.flush();
                    i = i3;
                }
                if (i2 < 0) {
                    break;
                }
            } while (i < j);
            Unit unit = Unit.a;
            xm3Var.close();
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                vbh.o(xm3Var, th);
                throw th2;
            }
        }
    }
}
