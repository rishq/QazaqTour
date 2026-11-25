package defpackage;

import java.io.EOFException;
import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public abstract class y040 {
    public static final Logger b = Logger.getLogger(y040.class.getName());
    public final t0b a = new t0b(9);

    /* JADX WARN: Multi-variable type inference failed */
    public final h140 a(gp8 gp8Var, ll60 ll60Var) throws EOFException {
        int iE;
        long jLimit;
        h140 k140Var;
        h140 h140Var;
        long jF = gp8Var.f();
        ByteBuffer byteBuffer = (ByteBuffer) gp8Var.c;
        t0b t0bVar = this.a;
        ((ByteBuffer) t0bVar.get()).rewind().limit(8);
        do {
            iE = gp8Var.e((ByteBuffer) t0bVar.get());
            if (iE == 8) {
                ((ByteBuffer) t0bVar.get()).rewind();
                long jX = scj.X((ByteBuffer) t0bVar.get());
                if (jX < 8 && jX > 1) {
                    Level level = Level.SEVERE;
                    StringBuilder sb = new StringBuilder(80);
                    sb.append("Plausibility check failed: size < 8 (size = ");
                    sb.append(jX);
                    sb.append("). Stop parsing!");
                    b.logp(level, "com.coremedia.iso.AbstractBoxParser", "parseBox", sb.toString());
                    return null;
                }
                byte[] bArr = new byte[4];
                ((ByteBuffer) t0bVar.get()).get(bArr);
                try {
                    String str = new String(bArr, "ISO-8859-1");
                    if (jX == 1) {
                        ((ByteBuffer) t0bVar.get()).limit(16);
                        gp8Var.e((ByteBuffer) t0bVar.get());
                        ((ByteBuffer) t0bVar.get()).position(8);
                        jLimit = scj.Y((ByteBuffer) t0bVar.get()) - 16;
                    } else {
                        jLimit = jX == 0 ? ((long) byteBuffer.limit()) - gp8Var.f() : jX - 8;
                    }
                    if ("uuid".equals(str)) {
                        ((ByteBuffer) t0bVar.get()).limit(((ByteBuffer) t0bVar.get()).limit() + 16);
                        gp8Var.e((ByteBuffer) t0bVar.get());
                        byte[] bArr2 = new byte[16];
                        for (int iPosition = ((ByteBuffer) t0bVar.get()).position() - 16; iPosition < ((ByteBuffer) t0bVar.get()).position(); iPosition++) {
                            bArr2[iPosition - (((ByteBuffer) t0bVar.get()).position() - 16)] = ((ByteBuffer) t0bVar.get()).get(iPosition);
                        }
                        jLimit -= 16;
                    }
                    long j = jLimit;
                    if (ll60Var instanceof h140) {
                    }
                    if (!"moov".equals(str)) {
                        if ("mvhd".equals(str)) {
                            j140 j140Var = new j140("mvhd");
                            j140Var.o = 1.0d;
                            j140Var.p = 1.0f;
                            j140Var.q = ol60.j;
                            h140Var = j140Var;
                        } else {
                            k140Var = new k140(str, (byte) 0);
                        }
                        ((ByteBuffer) t0bVar.get()).rewind();
                        h140Var.a(gp8Var, (ByteBuffer) t0bVar.get(), j, this);
                        return h140Var;
                    }
                    k140Var = new i140();
                    h140Var = k140Var;
                    ((ByteBuffer) t0bVar.get()).rewind();
                    h140Var.a(gp8Var, (ByteBuffer) t0bVar.get(), j, this);
                    return h140Var;
                } catch (UnsupportedEncodingException e) {
                    i1f.q(e);
                    return null;
                }
            }
        } while (iE >= 0);
        byteBuffer.position((int) jF);
        k530.g();
        return null;
    }
}
