package defpackage;

import com.google.android.gms.dynamite.descriptors.com.google.android.gms.measurement.dynamite.ModuleDescriptor;
import io.netty.handler.codec.http.HttpConstants;
import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.ranges.a;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class y3g implements Closeable {
    public static final Logger e;
    public final ym3 b;
    public final x3g c;
    public final x1g d;

    static {
        Logger logger = Logger.getLogger(j3g.class.getName());
        logger.getClass();
        e = logger;
    }

    public y3g(j1s j1sVar) {
        j1sVar.getClass();
        this.b = j1sVar;
        x3g x3gVar = new x3g(j1sVar);
        this.c = x3gVar;
        this.d = new x1g(x3gVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean a(boolean z, i6 i6Var) throws IOException {
        eta etaVar;
        boolean z2;
        eta etaVar2;
        Object[] array;
        boolean z3 = false;
        try {
            this.b.n(9L);
            int iT = ua20.t(this.b);
            if (iT > 16384) {
                k530.n(fbu.f(iT, "FRAME_SIZE_ERROR: "));
                return false;
            }
            int i = this.b.readByte() & 255;
            byte b = this.b.readByte();
            int i2 = b & 255;
            int i3 = this.b.readInt();
            int i4 = i3 & Integer.MAX_VALUE;
            Logger logger = e;
            if (logger.isLoggable(Level.FINE)) {
                logger.fine(j3g.a(i4, iT, i, i2, true));
            }
            if (z && i != 4) {
                StringBuilder sb = new StringBuilder("Expected a SETTINGS frame but was ");
                String[] strArr = j3g.b;
                sb.append(i < strArr.length ? strArr[i] : ua20.i("0x%02x", Integer.valueOf(i)));
                throw new IOException(sb.toString());
            }
            switch (i) {
                case 0:
                    b(i6Var, iT, i2, i4);
                    return true;
                case 1:
                    e(i6Var, iT, i2, i4);
                    return true;
                case 2:
                    if (iT != 5) {
                        k530.n(d6e.h(iT, "TYPE_PRIORITY length: ", " != 5"));
                        return false;
                    }
                    if (i4 == 0) {
                        k530.n("TYPE_PRIORITY streamId == 0");
                        return false;
                    }
                    ym3 ym3Var = this.b;
                    ym3Var.readInt();
                    ym3Var.readByte();
                    return true;
                case 3:
                    if (iT != 4) {
                        k530.n(d6e.h(iT, "TYPE_RST_STREAM length: ", " != 4"));
                        return false;
                    }
                    if (i4 == 0) {
                        k530.n("TYPE_RST_STREAM streamId == 0");
                        return false;
                    }
                    int i5 = this.b.readInt();
                    eta.Companion.getClass();
                    eta[] etaVarArrValues = eta.values();
                    int length = etaVarArrValues.length;
                    int i6 = 0;
                    while (true) {
                        if (i6 < length) {
                            eta etaVar3 = etaVarArrValues[i6];
                            if (etaVar3.getHttpCode() == i5) {
                                etaVar = etaVar3;
                            } else {
                                i6++;
                            }
                        } else {
                            etaVar = null;
                        }
                    }
                    if (etaVar == null) {
                        k530.n(fbu.f(i5, "TYPE_RST_STREAM unexpected error code: "));
                        return false;
                    }
                    v3g v3gVar = (v3g) i6Var.c;
                    if (i4 != 0 && (i3 & 1) == 0) {
                        v3gVar.j.c(new r3g(v3gVar.d + '[' + i4 + "] onReset", v3gVar, i4, (Object) etaVar, (byte) 2), 0L);
                        return true;
                    }
                    c4g c4gVarC = v3gVar.c(i4);
                    if (c4gVarC == null) {
                        return true;
                    }
                    synchronized (c4gVarC) {
                        if (c4gVarC.m == null) {
                            c4gVarC.m = etaVar;
                            c4gVarC.notifyAll();
                        }
                        break;
                    }
                    return true;
                case 4:
                    ym3 ym3Var2 = this.b;
                    if (i4 != 0) {
                        k530.n("TYPE_SETTINGS streamId != 0");
                        return false;
                    }
                    if ((b & 1) == 0) {
                        if (iT % 6 != 0) {
                            k530.n(fbu.f(iT, "TYPE_SETTINGS length % 6 != 0: "));
                            return false;
                        }
                        suv suvVar = new suv();
                        a aVarK = ixr.k(6, ixr.l(0, iT));
                        int i7 = aVarK.b;
                        int i8 = aVarK.c;
                        int i9 = aVarK.d;
                        if ((i9 > 0 && i7 <= i8) || (i9 < 0 && i8 <= i7)) {
                            while (true) {
                                short s = ym3Var2.readShort();
                                byte[] bArr = ua20.a;
                                int i10 = s & 65535;
                                int i11 = ym3Var2.readInt();
                                if (i10 == 2) {
                                    z2 = z3;
                                    if (i11 != 0 && i11 != 1) {
                                        k530.n("PROTOCOL_ERROR SETTINGS_ENABLE_PUSH != 0 or 1");
                                        return z2;
                                    }
                                } else if (i10 == 3) {
                                    z2 = z3;
                                    i10 = 4;
                                } else if (i10 == 4) {
                                    z2 = z3;
                                    if (i11 < 0) {
                                        k530.n("PROTOCOL_ERROR SETTINGS_INITIAL_WINDOW_SIZE > 2^31 - 1");
                                        return z2;
                                    }
                                    i10 = 7;
                                } else if (i10 != 5) {
                                    z2 = z3;
                                } else {
                                    z2 = z3;
                                    if (i11 < 16384 || i11 > 16777215) {
                                        k530.n(fbu.f(i11, "PROTOCOL_ERROR SETTINGS_MAX_FRAME_SIZE: "));
                                        return z2;
                                    }
                                }
                                suvVar.b(i10, i11);
                                if (i7 != i8) {
                                    i7 += i9;
                                    z3 = z2;
                                }
                            }
                        }
                        v3g v3gVar2 = (v3g) i6Var.c;
                        v3gVar2.i.c(new p3g(u.p(new StringBuilder(), v3gVar2.d, " applyAndAckSettings"), i6Var, suvVar), 0L);
                        return true;
                    }
                    if (iT != 0) {
                        k530.n("FRAME_SIZE_ERROR ack frame should be empty!");
                        return false;
                    }
                    break;
                case 5:
                    f(i6Var, iT, i2, i4);
                    return true;
                case 6:
                    if (iT != 8) {
                        k530.n(fbu.f(iT, "TYPE_PING length != 8: "));
                        return false;
                    }
                    if (i4 != 0) {
                        k530.n("TYPE_PING streamId != 0");
                        return false;
                    }
                    int i12 = this.b.readInt();
                    int i13 = this.b.readInt();
                    Object[] objArr = (b & 1) != 0 ? 1 : 0;
                    v3g v3gVar3 = (v3g) i6Var.c;
                    if (objArr == 0) {
                        v3gVar3.i.c(new o3g(u.p(new StringBuilder(), ((v3g) i6Var.c).d, " ping"), (v3g) i6Var.c, i12, i13), 0L);
                        return true;
                    }
                    synchronized (v3gVar3) {
                        try {
                            if (i12 == 1) {
                                v3gVar3.n++;
                            } else if (i12 != 2) {
                                if (i12 == 3) {
                                    v3gVar3.notifyAll();
                                }
                                Unit unit = Unit.a;
                            } else {
                                v3gVar3.p++;
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    return true;
                case 7:
                    if (iT < 8) {
                        k530.n(fbu.f(iT, "TYPE_GOAWAY length < 8: "));
                        return false;
                    }
                    if (i4 != 0) {
                        k530.n("TYPE_GOAWAY streamId != 0");
                        return false;
                    }
                    int i14 = this.b.readInt();
                    int i15 = this.b.readInt();
                    int i16 = iT - 8;
                    eta.Companion.getClass();
                    eta[] etaVarArrValues2 = eta.values();
                    int length2 = etaVarArrValues2.length;
                    int i17 = 0;
                    while (true) {
                        if (i17 < length2) {
                            eta etaVar4 = etaVarArrValues2[i17];
                            if (etaVar4.getHttpCode() == i15) {
                                etaVar2 = etaVar4;
                            } else {
                                i17++;
                            }
                        } else {
                            etaVar2 = null;
                        }
                    }
                    if (etaVar2 == null) {
                        k530.n(fbu.f(i15, "TYPE_GOAWAY unexpected error code: "));
                        return false;
                    }
                    cs3 cs3VarO0 = cs3.e;
                    if (i16 > 0) {
                        cs3VarO0 = this.b.o0(i16);
                    }
                    cs3VarO0.getClass();
                    cs3VarO0.d();
                    v3g v3gVar4 = (v3g) i6Var.c;
                    synchronized (v3gVar4) {
                        array = v3gVar4.c.values().toArray(new c4g[0]);
                        v3gVar4.g = true;
                        Unit unit2 = Unit.a;
                    }
                    for (c4g c4gVar : (c4g[]) array) {
                        if (c4gVar.a > i14 && c4gVar.g()) {
                            eta etaVar5 = eta.REFUSED_STREAM;
                            synchronized (c4gVar) {
                                etaVar5.getClass();
                                if (c4gVar.m == null) {
                                    c4gVar.m = etaVar5;
                                    c4gVar.notifyAll();
                                }
                                break;
                            }
                            ((v3g) i6Var.c).c(c4gVar.a);
                        }
                    }
                    break;
                    break;
                case 8:
                    if (iT != 4) {
                        k530.n(fbu.f(iT, "TYPE_WINDOW_UPDATE length !=4: "));
                        return false;
                    }
                    long j = 2147483647L & ((long) this.b.readInt());
                    if (j == 0) {
                        k530.n("windowSizeIncrement was 0");
                        return false;
                    }
                    v3g v3gVar5 = (v3g) i6Var.c;
                    if (i4 == 0) {
                        synchronized (v3gVar5) {
                            v3gVar5.w += j;
                            v3gVar5.notifyAll();
                            Unit unit3 = Unit.a;
                        }
                        return true;
                    }
                    c4g c4gVarB = v3gVar5.b(i4);
                    if (c4gVarB != null) {
                        synchronized (c4gVarB) {
                            c4gVarB.f += j;
                            if (j > 0) {
                                c4gVarB.notifyAll();
                            }
                            Unit unit4 = Unit.a;
                        }
                        return true;
                    }
                    break;
                default:
                    this.b.skip(iT);
                    return true;
            }
            return true;
        } catch (EOFException unused) {
            return false;
        }
    }

    public final void b(i6 i6Var, int i, int i2, int i3) throws IOException {
        int i4;
        boolean z;
        boolean z2;
        if (i3 == 0) {
            k530.n("PROTOCOL_ERROR: TYPE_DATA streamId == 0");
            return;
        }
        boolean z3 = (i2 & 1) != 0;
        if ((i2 & 32) != 0) {
            k530.n("PROTOCOL_ERROR: FLAG_COMPRESSED without SETTINGS_COMPRESS_DATA");
            return;
        }
        if ((i2 & 8) != 0) {
            byte b = this.b.readByte();
            byte[] bArr = ua20.a;
            i4 = b & 255;
        } else {
            i4 = 0;
        }
        int iU = p45.U(i, i2, i4);
        ym3 ym3Var = this.b;
        ym3Var.getClass();
        v3g v3gVar = (v3g) i6Var.c;
        if (i3 != 0 && (i3 & 1) == 0) {
            fm3 fm3Var = new fm3();
            long j = iU;
            ym3Var.n(j);
            ym3Var.read(fm3Var, j);
            v3gVar.j.c(new q3g(v3gVar.d + '[' + i3 + "] onData", v3gVar, i3, fm3Var, iU, z3), 0L);
        } else {
            c4g c4gVarB = v3gVar.b(i3);
            if (c4gVarB == null) {
                ((v3g) i6Var.c).h(i3, eta.PROTOCOL_ERROR);
                long j2 = iU;
                ((v3g) i6Var.c).f(j2);
                ym3Var.skip(j2);
            } else {
                byte[] bArr2 = ua20.a;
                a4g a4gVar = c4gVarB.i;
                long j3 = iU;
                a4gVar.getClass();
                long j4 = j3;
                while (true) {
                    c4g c4gVar = a4gVar.g;
                    if (j4 <= 0) {
                        byte[] bArr3 = ua20.a;
                        c4gVar.b.f(j3);
                        break;
                    }
                    synchronized (c4gVar) {
                        z = a4gVar.c;
                        z2 = a4gVar.e.c + j4 > a4gVar.b;
                        Unit unit = Unit.a;
                    }
                    if (z2) {
                        ym3Var.skip(j4);
                        a4gVar.g.e(eta.FLOW_CONTROL_ERROR);
                        break;
                    }
                    if (z) {
                        ym3Var.skip(j4);
                        break;
                    }
                    long j5 = ym3Var.read(a4gVar.d, j4);
                    if (j5 == -1) {
                        k530.g();
                        return;
                    }
                    j4 -= j5;
                    c4g c4gVar2 = a4gVar.g;
                    synchronized (c4gVar2) {
                        try {
                            if (a4gVar.f) {
                                a4gVar.d.a();
                            } else {
                                fm3 fm3Var2 = a4gVar.e;
                                boolean z4 = fm3Var2.c == 0;
                                fm3Var2.f1(a4gVar.d);
                                if (z4) {
                                    c4gVar2.notifyAll();
                                }
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                }
                if (z3) {
                    c4gVarB.i(ua20.b, true);
                }
            }
        }
        this.b.skip(i4);
    }

    public final List c(int i, int i2, int i3, int i4) throws IOException {
        x3g x3gVar = this.c;
        x3gVar.f = i;
        x3gVar.c = i;
        x3gVar.g = i2;
        x3gVar.d = i3;
        x3gVar.e = i4;
        x1g x1gVar = this.d;
        j1s j1sVar = x1gVar.c;
        ArrayList arrayList = x1gVar.b;
        while (!j1sVar.x0()) {
            byte b = j1sVar.readByte();
            byte[] bArr = ua20.a;
            int i5 = b & 255;
            if (i5 == 128) {
                k530.n("index == 0");
                return null;
            }
            if ((b & 128) == 128) {
                int iE = x1gVar.e(i5, ModuleDescriptor.MODULE_VERSION);
                int i6 = iE - 1;
                if (i6 >= 0) {
                    rjf[] rjfVarArr = z1g.a;
                    if (i6 <= rjfVarArr.length - 1) {
                        arrayList.add(rjfVarArr[i6]);
                    }
                }
                int length = x1gVar.e + 1 + (i6 - z1g.a.length);
                if (length >= 0) {
                    rjf[] rjfVarArr2 = x1gVar.d;
                    if (length < rjfVarArr2.length) {
                        rjf rjfVar = rjfVarArr2[length];
                        rjfVar.getClass();
                        arrayList.add(rjfVar);
                    }
                }
                k530.n(fbu.f(iE, "Header index too large "));
                return null;
            }
            if (i5 == 64) {
                rjf[] rjfVarArr3 = z1g.a;
                cs3 cs3VarD = x1gVar.d();
                z1g.a(cs3VarD);
                x1gVar.c(new rjf(cs3VarD, x1gVar.d()));
            } else if ((b & 64) == 64) {
                x1gVar.c(new rjf(x1gVar.b(x1gVar.e(i5, 63) - 1), x1gVar.d()));
            } else if ((b & HttpConstants.SP) == 32) {
                int iE2 = x1gVar.e(i5, 31);
                x1gVar.a = iE2;
                if (iE2 < 0 || iE2 > 4096) {
                    i1f.f(x1gVar.a, "Invalid dynamic table size update ");
                    return null;
                }
                int i7 = x1gVar.g;
                if (iE2 < i7) {
                    if (iE2 == 0) {
                        rjf[] rjfVarArr4 = x1gVar.d;
                        t52.l(0, rjfVarArr4.length, null, rjfVarArr4);
                        x1gVar.e = x1gVar.d.length - 1;
                        x1gVar.f = 0;
                        x1gVar.g = 0;
                    } else {
                        x1gVar.a(i7 - iE2);
                    }
                }
            } else if (i5 == 16 || i5 == 0) {
                rjf[] rjfVarArr5 = z1g.a;
                cs3 cs3VarD2 = x1gVar.d();
                z1g.a(cs3VarD2);
                arrayList.add(new rjf(cs3VarD2, x1gVar.d()));
            } else {
                arrayList.add(new rjf(x1gVar.b(x1gVar.e(i5, 15) - 1), x1gVar.d()));
            }
        }
        List listM0 = CollectionsKt.M0(arrayList);
        arrayList.clear();
        return listM0;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        this.b.close();
    }

    public final void e(i6 i6Var, int i, int i2, int i3) throws IOException {
        int i4;
        if (i3 == 0) {
            k530.n("PROTOCOL_ERROR: TYPE_HEADERS streamId == 0");
            return;
        }
        boolean z = false;
        byte b = 1;
        boolean z2 = (i2 & 1) != 0;
        if ((i2 & 8) != 0) {
            byte b2 = this.b.readByte();
            byte[] bArr = ua20.a;
            i4 = b2 & 255;
        } else {
            i4 = 0;
        }
        if ((i2 & 32) != 0) {
            ym3 ym3Var = this.b;
            ym3Var.readInt();
            ym3Var.readByte();
            byte[] bArr2 = ua20.a;
            i -= 5;
        }
        List listC = c(p45.U(i, i2, i4), i4, i2, i3);
        listC.getClass();
        v3g v3gVar = (v3g) i6Var.c;
        if (i3 != 0 && (i3 & 1) == 0) {
            z = true;
        }
        if (z) {
            v3gVar.j.c(new r3g(v3gVar.d + '[' + i3 + "] onHeaders", v3gVar, i3, listC, z2), 0L);
            return;
        }
        synchronized (v3gVar) {
            c4g c4gVarB = v3gVar.b(i3);
            if (c4gVarB != null) {
                Unit unit = Unit.a;
                c4gVarB.i(ua20.v(listC), z2);
                return;
            }
            if (v3gVar.g) {
                return;
            }
            if (i3 <= v3gVar.e) {
                return;
            }
            if (i3 % 2 == v3gVar.f % 2) {
                return;
            }
            c4g c4gVar = new c4g(i3, v3gVar, false, z2, ua20.v(listC));
            v3gVar.e = i3;
            v3gVar.c.put(Integer.valueOf(i3), c4gVar);
            v3gVar.h.d().c(new n3g(v3gVar.d + '[' + i3 + "] onStream", v3gVar, c4gVar, b), 0L);
        }
    }

    public final void f(i6 i6Var, int i, int i2, int i3) throws IOException {
        int i4;
        if (i3 == 0) {
            k530.n("PROTOCOL_ERROR: TYPE_PUSH_PROMISE streamId == 0");
            return;
        }
        if ((i2 & 8) != 0) {
            byte b = this.b.readByte();
            byte[] bArr = ua20.a;
            i4 = b & 255;
        } else {
            i4 = 0;
        }
        int i5 = this.b.readInt() & Integer.MAX_VALUE;
        List listC = c(p45.U(i - 4, i2, i4), i4, i2, i3);
        listC.getClass();
        v3g v3gVar = (v3g) i6Var.c;
        synchronized (v3gVar) {
            if (v3gVar.A.contains(Integer.valueOf(i5))) {
                v3gVar.h(i5, eta.PROTOCOL_ERROR);
                return;
            }
            v3gVar.A.add(Integer.valueOf(i5));
            v3gVar.j.c(new r3g(v3gVar.d + '[' + i5 + "] onRequest", v3gVar, i5, (Object) listC, (byte) 1), 0L);
        }
    }
}
