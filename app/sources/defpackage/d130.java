package defpackage;

import io.netty.handler.codec.http.HttpConstants;
import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.net.ProtocolException;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class d130 implements Closeable {
    public final ym3 b;
    public final l2s c;
    public final boolean d;
    public final boolean e;
    public boolean f;
    public int g;
    public long h;
    public boolean i;
    public boolean j;
    public boolean k;
    public final fm3 l;
    public final fm3 m;
    public l1l n;
    public final byte[] o;

    public d130(ym3 ym3Var, l2s l2sVar, boolean z, boolean z2) {
        l2sVar.getClass();
        this.b = ym3Var;
        this.c = l2sVar;
        this.d = z;
        this.e = z2;
        this.l = new fm3();
        this.m = new fm3();
        this.o = null;
    }

    public final void a() throws ProtocolException, EOFException {
        String strW;
        short s;
        d130 d130Var;
        e130 e130Var;
        String strF;
        long j = this.h;
        if (j > 0) {
            this.b.D(this.l, j);
        }
        switch (this.g) {
            case 8:
                fm3 fm3Var = this.l;
                long j2 = fm3Var.c;
                if (j2 == 1) {
                    throw new ProtocolException("Malformed close payload length of 1.");
                }
                p1s p1sVar = null;
                if (j2 != 0) {
                    s = fm3Var.readShort();
                    strW = this.l.w();
                    if (s < 1000 || s >= 5000) {
                        strF = fbu.f(s, "Code must be in range [1000,5000): ");
                    } else {
                        strF = ((1004 > s || s >= 1007) && (1015 > s || s >= 3000)) ? null : d6e.h(s, "Code ", " is reserved and may not be used.");
                    }
                    if (strF != null) {
                        throw new ProtocolException(strF);
                    }
                } else {
                    strW = "";
                    s = 1005;
                }
                l2s l2sVar = this.c;
                l2sVar.getClass();
                if (s == -1) {
                    k530.l("Failed requirement.");
                    return;
                }
                synchronized (l2sVar) {
                    try {
                        if (l2sVar.s != -1) {
                            throw new IllegalStateException("already closed");
                        }
                        l2sVar.s = s;
                        l2sVar.t = strW;
                        if (l2sVar.r && l2sVar.p.isEmpty()) {
                            p1s p1sVar2 = l2sVar.n;
                            l2sVar.n = null;
                            d130Var = l2sVar.j;
                            l2sVar.j = null;
                            e130Var = l2sVar.k;
                            l2sVar.k = null;
                            l2sVar.l.f();
                            p1sVar = p1sVar2;
                        } else {
                            d130Var = null;
                            e130Var = null;
                        }
                        Unit unit = Unit.a;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                try {
                    l2sVar.b.onClosing(l2sVar, s, strW);
                    if (p1sVar != null) {
                        l2sVar.b.onClosed(l2sVar, s, strW);
                        break;
                    }
                    if (p1sVar != null) {
                        ua20.d(p1sVar);
                    }
                    if (d130Var != null) {
                        ua20.d(d130Var);
                    }
                    if (e130Var != null) {
                        ua20.d(e130Var);
                    }
                    this.f = true;
                    return;
                } catch (Throwable th2) {
                    if (p1sVar != null) {
                        ua20.d(p1sVar);
                    }
                    if (d130Var != null) {
                        ua20.d(d130Var);
                    }
                    if (e130Var != null) {
                        ua20.d(e130Var);
                    }
                    throw th2;
                }
            case 9:
                l2s l2sVar2 = this.c;
                fm3 fm3Var2 = this.l;
                cs3 cs3VarO0 = fm3Var2.o0(fm3Var2.c);
                synchronized (l2sVar2) {
                    try {
                        cs3VarO0.getClass();
                        if (!l2sVar2.u && (!l2sVar2.r || !l2sVar2.p.isEmpty())) {
                            l2sVar2.o.add(cs3VarO0);
                            l2sVar2.g();
                            return;
                        }
                        return;
                    } catch (Throwable th3) {
                        throw th3;
                    }
                }
            case 10:
                l2s l2sVar3 = this.c;
                fm3 fm3Var3 = this.l;
                cs3 cs3VarO1 = fm3Var3.o0(fm3Var3.c);
                synchronized (l2sVar3) {
                    cs3VarO1.getClass();
                    l2sVar3.w = false;
                }
                return;
            default:
                int i = this.g;
                byte[] bArr = ua20.a;
                String hexString = Integer.toHexString(i);
                hexString.getClass();
                throw new ProtocolException("Unknown control opcode: ".concat(hexString));
        }
    }

    public final void b() throws IOException {
        boolean z;
        TimeUnit timeUnit = TimeUnit.NANOSECONDS;
        if (this.f) {
            k530.n("closed");
            return;
        }
        ym3 ym3Var = this.b;
        long jH = ym3Var.timeout().h();
        ym3Var.timeout().b();
        try {
            byte b = ym3Var.readByte();
            byte[] bArr = ua20.a;
            ym3Var.timeout().g(jH, timeUnit);
            int i = b & 15;
            this.g = i;
            boolean z2 = (b & 128) != 0;
            this.i = z2;
            boolean z3 = (b & 8) != 0;
            this.j = z3;
            if (z3 && !z2) {
                throw new ProtocolException("Control frames must be final.");
            }
            boolean z4 = (b & 64) != 0;
            if (i == 1 || i == 2) {
                if (!z4) {
                    z = false;
                } else {
                    if (!this.d) {
                        throw new ProtocolException("Unexpected rsv1 flag");
                    }
                    z = true;
                }
                this.k = z;
            } else if (z4) {
                throw new ProtocolException("Unexpected rsv1 flag");
            }
            if ((b & HttpConstants.SP) != 0) {
                throw new ProtocolException("Unexpected rsv2 flag");
            }
            if ((b & 16) != 0) {
                throw new ProtocolException("Unexpected rsv3 flag");
            }
            byte b2 = ym3Var.readByte();
            boolean z5 = (b2 & 128) != 0;
            if (z5) {
                throw new ProtocolException("Server-sent frames must not be masked.");
            }
            long j = b2 & 127;
            this.h = j;
            if (j == 126) {
                j = ym3Var.readShort() & 65535;
                this.h = j;
            } else if (j == 127) {
                j = ym3Var.readLong();
                this.h = j;
                if (j < 0) {
                    String hexString = Long.toHexString(this.h);
                    hexString.getClass();
                    throw new ProtocolException("Frame length 0x" + hexString + " > 0x7FFFFFFFFFFFFFFF");
                }
            }
            if (this.j && j > 125) {
                throw new ProtocolException("Control frame must be less than 125B.");
            }
            if (z5) {
                byte[] bArr2 = this.o;
                bArr2.getClass();
                ym3Var.readFully(bArr2);
            }
        } catch (Throwable th) {
            ym3Var.timeout().g(jH, timeUnit);
            throw th;
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        l1l l1lVar = this.n;
        if (l1lVar != null) {
            l1lVar.close();
        }
    }
}
