package defpackage;

import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class g140 extends ll60 {
    static {
        ml60.b(g140.class);
    }

    public g140(gp8 gp8Var, y040 y040Var) {
        ByteBuffer byteBuffer = (ByteBuffer) gp8Var.c;
        long jLimit = byteBuffer.limit();
        this.c = gp8Var;
        this.e = gp8Var.f();
        byteBuffer.position((int) (gp8Var.f() + jLimit));
        this.f = gp8Var.f();
        this.b = y040Var;
    }

    @Override // defpackage.ll60
    public final String toString() {
        String string = this.c.toString();
        StringBuilder sb = new StringBuilder(String.valueOf(string).length() + 7);
        sb.append("model(");
        sb.append(string);
        sb.append(")");
        return sb.toString();
    }

    @Override // defpackage.ll60, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
    }
}
