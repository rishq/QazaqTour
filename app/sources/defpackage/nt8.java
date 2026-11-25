package defpackage;

import ch.qos.logback.core.CoreConstants;
import java.io.IOException;
import java.util.zip.Deflater;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class nt8 implements ygw {
    public final /* synthetic */ byte b = 0;
    public boolean c;
    public final Object d;
    public final Object e;

    public nt8(i3g i3gVar) {
        this.e = i3gVar;
        this.d = new cvd(i3gVar.d.timeout());
    }

    @Override // defpackage.ygw
    public final void S(fm3 fm3Var, long j) throws IOException {
        byte b = this.b;
        Object obj = this.e;
        fm3Var.getClass();
        switch (b) {
            case 0:
                o41.h(fm3Var.c, 0L, j);
                while (j > 0) {
                    pbv pbvVar = fm3Var.b;
                    pbvVar.getClass();
                    int iMin = (int) Math.min(j, pbvVar.c - pbvVar.b);
                    ((Deflater) obj).setInput(pbvVar.a, pbvVar.b, iMin);
                    a(false);
                    long j2 = iMin;
                    fm3Var.c -= j2;
                    int i = pbvVar.b + iMin;
                    pbvVar.b = i;
                    if (i == pbvVar.c) {
                        fm3Var.b = pbvVar.a();
                        vcv.a(pbvVar);
                    }
                    j -= j2;
                }
                return;
            default:
                if (this.c) {
                    k530.f("closed");
                    return;
                }
                long j3 = fm3Var.c;
                byte[] bArr = ua20.a;
                if (j < 0 || 0 > j3 || j3 < j) {
                    throw new ArrayIndexOutOfBoundsException();
                }
                ((i3g) obj).d.S(fm3Var, j);
                return;
        }
    }

    public void a(boolean z) throws IOException {
        pbv pbvVarE;
        int iDeflate;
        Deflater deflater = (Deflater) this.e;
        i1s i1sVar = (i1s) this.d;
        fm3 fm3Var = i1sVar.c;
        while (true) {
            pbvVarE = fm3Var.E(1);
            byte[] bArr = pbvVarE.a;
            int i = pbvVarE.c;
            if (z) {
                try {
                    iDeflate = deflater.deflate(bArr, i, 8192 - i, 2);
                } catch (NullPointerException e) {
                    throw new IOException("Deflater already closed", e);
                }
            } else {
                iDeflate = deflater.deflate(bArr, i, 8192 - i);
            }
            if (iDeflate > 0) {
                pbvVarE.c += iDeflate;
                fm3Var.c += (long) iDeflate;
                i1sVar.a();
            } else if (deflater.needsInput()) {
                break;
            }
        }
        if (pbvVarE.b == pbvVarE.c) {
            fm3Var.b = pbvVarE.a();
            vcv.a(pbvVarE);
        }
    }

    @Override // defpackage.ygw, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        byte b = this.b;
        Object obj = this.d;
        Object obj2 = this.e;
        switch (b) {
            case 0:
                Deflater deflater = (Deflater) obj2;
                if (this.c) {
                    return;
                }
                deflater.finish();
                a(false);
                th = null;
                try {
                    deflater.end();
                    break;
                } catch (Throwable th) {
                    if (th == null) {
                        th = th;
                    }
                }
                try {
                    ((i1s) obj).close();
                    break;
                } catch (Throwable th2) {
                    if (th == null) {
                        th = th2;
                    }
                }
                this.c = true;
                if (th != null) {
                    throw th;
                }
                return;
            default:
                i3g i3gVar = (i3g) obj2;
                if (this.c) {
                    return;
                }
                this.c = true;
                cvd cvdVar = (cvd) obj;
                evy evyVar = cvdVar.e;
                cvdVar.e = evy.d;
                evyVar.a();
                evyVar.b();
                i3gVar.e = (byte) 3;
                return;
        }
    }

    @Override // defpackage.ygw, java.io.Flushable
    public final void flush() throws IOException {
        switch (this.b) {
            case 0:
                a(true);
                ((i1s) this.d).flush();
                break;
            default:
                if (!this.c) {
                    ((i3g) this.e).d.flush();
                    break;
                }
                break;
        }
    }

    @Override // defpackage.ygw
    public final evy timeout() {
        byte b = this.b;
        Object obj = this.d;
        switch (b) {
            case 0:
                return ((i1s) obj).b.timeout();
            default:
                return (cvd) obj;
        }
    }

    public String toString() {
        switch (this.b) {
            case 0:
                return "DeflaterSink(" + ((i1s) this.d) + CoreConstants.RIGHT_PARENTHESIS_CHAR;
            default:
                return super.toString();
        }
    }

    public nt8(fm3 fm3Var, Deflater deflater) {
        this.d = new i1s(fm3Var);
        this.e = deflater;
    }
}
