package defpackage;

import ch.qos.logback.core.CoreConstants;
import io.netty.handler.codec.http.HttpHeaders;
import java.net.ProtocolException;
import java.util.ArrayDeque;
import java.util.List;
import java.util.Random;
import java.util.concurrent.TimeUnit;
import java.util.zip.Inflater;
import kotlin.Unit;
import kotlin.collections.a;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.OkHttpClient;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class l2s implements a130 {
    public static final List x = a.c(aor.HTTP_1_1);
    public final n6t a;
    public final c130 b;
    public final Random c;
    public final long d;
    public b130 e;
    public final long f;
    public final String g;
    public n1s h;
    public k2s i;
    public d130 j;
    public e130 k;
    public final ley l;
    public String m;
    public p1s n;
    public final ArrayDeque o;
    public final ArrayDeque p;
    public long q;
    public boolean r;
    public int s;
    public String t;
    public boolean u;
    public int v;
    public boolean w;

    public l2s(mey meyVar, n6t n6tVar, c130 c130Var, Random random, long j, long j2) {
        meyVar.getClass();
        n6tVar.getClass();
        c130Var.getClass();
        this.a = n6tVar;
        this.b = c130Var;
        this.c = random;
        this.d = j;
        this.e = null;
        this.f = j2;
        this.l = meyVar.d();
        this.o = new ArrayDeque();
        this.p = new ArrayDeque();
        this.s = -1;
        String str = n6tVar.b;
        if (!"GET".equals(str)) {
            bwm.s(str, "Request must be GET: ");
            throw null;
        }
        cs3 cs3Var = cs3.e;
        byte[] bArr = new byte[16];
        random.nextBytes(bArr);
        Unit unit = Unit.a;
        this.g = hct.B(-1234567890, bArr).a();
    }

    public final void a(kbt kbtVar, oza ozaVar) {
        vkf vkfVar = kbtVar.g;
        int i = kbtVar.e;
        if (i != 101) {
            StringBuilder sb = new StringBuilder("Expected HTTP 101 response but was '");
            sb.append(i);
            sb.append(' ');
            throw new ProtocolException(u.o(sb, kbtVar.d, CoreConstants.SINGLE_QUOTE_CHAR));
        }
        String strF = vkfVar.f("Connection");
        if (strF == null) {
            strF = null;
        }
        if (!"Upgrade".equalsIgnoreCase(strF)) {
            throw new ProtocolException(fbu.d(CoreConstants.SINGLE_QUOTE_CHAR, "Expected 'Connection' header value 'Upgrade' but was '", strF));
        }
        String strF2 = vkfVar.f("Upgrade");
        if (strF2 == null) {
            strF2 = null;
        }
        if (!"websocket".equalsIgnoreCase(strF2)) {
            throw new ProtocolException(fbu.d(CoreConstants.SINGLE_QUOTE_CHAR, "Expected 'Upgrade' header value 'websocket' but was '", strF2));
        }
        String strF3 = vkfVar.f(HttpHeaders.Names.SEC_WEBSOCKET_ACCEPT);
        String str = strF3 != null ? strF3 : null;
        cs3 cs3Var = cs3.e;
        String strA = hct.s(this.g + "258EAFA5-E914-47DA-95CA-C5AB0DC85B11").c("SHA-1").a();
        if (Intrinsics.f(strA, str)) {
            if (ozaVar == null) {
                throw new ProtocolException("Web Socket exchange missing: bad interceptor?");
            }
            return;
        }
        throw new ProtocolException("Expected 'Sec-WebSocket-Accept' header value '" + strA + "' but was '" + str + CoreConstants.SINGLE_QUOTE_CHAR);
    }

    public final boolean b(int i, String str) {
        String str2;
        synchronized (this) {
            cs3 cs3VarS = null;
            try {
                if (i < 1000 || i >= 5000) {
                    str2 = "Code must be in range [1000,5000): " + i;
                } else if ((1004 > i || i >= 1007) && (1015 > i || i >= 3000)) {
                    str2 = null;
                } else {
                    str2 = "Code " + i + " is reserved and may not be used.";
                }
                if (str2 != null) {
                    throw new IllegalArgumentException(str2.toString());
                }
                if (str != null) {
                    cs3 cs3Var = cs3.e;
                    cs3VarS = hct.s(str);
                    if (cs3VarS.b.length > 123) {
                        throw new IllegalArgumentException("reason.size() > 123: ".concat(str).toString());
                    }
                }
                if (!this.u && !this.r) {
                    this.r = true;
                    this.p.add(new i2s(i, cs3VarS));
                    g();
                    return true;
                }
                return false;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void c(OkHttpClient okHttpClient) {
        n6t n6tVar = this.a;
        n6tVar.getClass();
        if (n6tVar.c.f("Sec-WebSocket-Extensions") != null) {
            d(new ProtocolException("Request header not permitted: 'Sec-WebSocket-Extensions'"), null);
            return;
        }
        t2o t2oVarNewBuilder = okHttpClient.newBuilder();
        pxa pxaVar = pxa.NONE;
        t2oVarNewBuilder.getClass();
        pxaVar.getClass();
        byte[] bArr = ua20.a;
        t2oVarNewBuilder.e = new o6s(pxaVar, (byte) 17);
        t2oVarNewBuilder.e(x);
        OkHttpClient okHttpClientB = t2oVarNewBuilder.b();
        m6t m6tVarB = n6tVar.b();
        m6tVarB.e("Upgrade", "websocket");
        m6tVarB.e("Connection", "Upgrade");
        m6tVarB.e(HttpHeaders.Names.SEC_WEBSOCKET_KEY, this.g);
        m6tVarB.e(HttpHeaders.Names.SEC_WEBSOCKET_VERSION, "13");
        m6tVarB.e("Sec-WebSocket-Extensions", "permessage-deflate");
        n6t n6tVarB = m6tVarB.b();
        n1s n1sVar = new n1s(okHttpClientB, n6tVarB, true);
        this.h = n1sVar;
        n1sVar.c(new zxm(this, n6tVarB, (byte) 9));
    }

    public final void d(Exception exc, kbt kbtVar) {
        synchronized (this) {
            if (this.u) {
                return;
            }
            this.u = true;
            p1s p1sVar = this.n;
            this.n = null;
            d130 d130Var = this.j;
            this.j = null;
            e130 e130Var = this.k;
            this.k = null;
            this.l.f();
            Unit unit = Unit.a;
            try {
                this.b.onFailure(this, exc, kbtVar);
            } finally {
                if (p1sVar != null) {
                    ua20.d(p1sVar);
                }
                if (d130Var != null) {
                    ua20.d(d130Var);
                }
                if (e130Var != null) {
                    ua20.d(e130Var);
                }
            }
        }
    }

    public final void e(String str, p1s p1sVar) {
        l2s l2sVar;
        b130 b130Var = this.e;
        b130Var.getClass();
        synchronized (this) {
            try {
                this.m = str;
                this.n = p1sVar;
                this.k = new e130((xm3) p1sVar.d, this.c, b130Var.a, b130Var.c, this.f);
                this.i = new k2s(this);
                long j = this.d;
                if (j != 0) {
                    long nanos = TimeUnit.MILLISECONDS.toNanos(j);
                    l2sVar = this;
                    try {
                        this.l.c(new s3g(str.concat(" ping"), l2sVar, nanos, (byte) 1), nanos);
                    } catch (Throwable th) {
                        th = th;
                        Throwable th2 = th;
                        throw th2;
                    }
                } else {
                    l2sVar = this;
                }
                if (!l2sVar.p.isEmpty()) {
                    l2sVar.g();
                }
                Unit unit = Unit.a;
                l2sVar.j = new d130((ym3) p1sVar.c, l2sVar, b130Var.a, b130Var.e);
            } catch (Throwable th3) {
                th = th3;
                l2sVar = this;
            }
        }
    }

    public final void f() {
        while (this.s == -1) {
            d130 d130Var = this.j;
            d130Var.getClass();
            d130Var.b();
            if (d130Var.j) {
                d130Var.a();
            } else {
                fm3 fm3Var = d130Var.m;
                int i = d130Var.g;
                if (i != 1 && i != 2) {
                    byte[] bArr = ua20.a;
                    String hexString = Integer.toHexString(i);
                    hexString.getClass();
                    throw new ProtocolException("Unknown opcode: ".concat(hexString));
                }
                while (true) {
                    if (!d130Var.f) {
                        long j = d130Var.h;
                        if (j > 0) {
                            d130Var.b.D(fm3Var, j);
                        }
                        if (d130Var.i) {
                            if (d130Var.k) {
                                l1l l1lVar = d130Var.n;
                                if (l1lVar == null) {
                                    l1lVar = new l1l(d130Var.e, (byte) 1);
                                    d130Var.n = l1lVar;
                                }
                                Inflater inflater = (Inflater) l1lVar.e;
                                fm3 fm3Var2 = l1lVar.d;
                                if (fm3Var2.c != 0) {
                                    k530.l("Failed requirement.");
                                    return;
                                }
                                if (l1lVar.c) {
                                    inflater.reset();
                                }
                                fm3Var2.f1(fm3Var);
                                fm3Var2.m418writeInt(65535);
                                long bytesRead = inflater.getBytesRead() + fm3Var2.c;
                                do {
                                    ((ikg) l1lVar.f).a(fm3Var, Long.MAX_VALUE);
                                } while (inflater.getBytesRead() < bytesRead);
                            }
                            l2s l2sVar = d130Var.c;
                            if (i != 1) {
                                cs3 cs3VarO0 = fm3Var.o0(fm3Var.c);
                                l2sVar.getClass();
                                cs3VarO0.getClass();
                                l2sVar.b.onMessage(l2sVar, cs3VarO0);
                                break;
                            }
                            String strW = fm3Var.w();
                            l2sVar.getClass();
                            l2sVar.b.onMessage(l2sVar, strW);
                            break;
                        }
                        while (!d130Var.f) {
                            d130Var.b();
                            if (!d130Var.j) {
                                break;
                            } else {
                                d130Var.a();
                            }
                        }
                        if (d130Var.g != 0) {
                            int i2 = d130Var.g;
                            byte[] bArr2 = ua20.a;
                            String hexString2 = Integer.toHexString(i2);
                            hexString2.getClass();
                            throw new ProtocolException("Expected continuation opcode. Got: ".concat(hexString2));
                        }
                    } else {
                        k530.n("closed");
                        return;
                    }
                }
            }
        }
    }

    public final void g() {
        byte[] bArr = ua20.a;
        k2s k2sVar = this.i;
        if (k2sVar != null) {
            this.l.c(k2sVar, 0L);
        }
    }

    public final synchronized boolean h(int i, cs3 cs3Var) {
        if (!this.u && !this.r) {
            long j = this.q;
            byte[] bArr = cs3Var.b;
            if (((long) bArr.length) + j > 16777216) {
                b(1001, null);
                return false;
            }
            this.q = j + ((long) bArr.length);
            this.p.add(new j2s(i, cs3Var));
            g();
            return true;
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0072 A[Catch: all -> 0x007e, TRY_ENTER, TryCatch #3 {all -> 0x007e, blocks: (B:28:0x0072, B:31:0x0081, B:33:0x0085, B:34:0x0091, B:36:0x009d, B:39:0x00a1, B:40:0x00a2, B:41:0x00a3, B:43:0x00a7, B:73:0x0119, B:75:0x011d, B:84:0x0136, B:85:0x0138, B:61:0x00d2, B:65:0x00f7, B:66:0x0100, B:62:0x00e6, B:67:0x0101, B:69:0x010b, B:70:0x010e, B:86:0x0139, B:87:0x013e, B:35:0x0092, B:72:0x0116), top: B:103:0x0070, inners: #0, #1 }] */
    /* JADX WARN: Code duplicated, block: B:31:0x0081 A[Catch: all -> 0x007e, TryCatch #3 {all -> 0x007e, blocks: (B:28:0x0072, B:31:0x0081, B:33:0x0085, B:34:0x0091, B:36:0x009d, B:39:0x00a1, B:40:0x00a2, B:41:0x00a3, B:43:0x00a7, B:73:0x0119, B:75:0x011d, B:84:0x0136, B:85:0x0138, B:61:0x00d2, B:65:0x00f7, B:66:0x0100, B:62:0x00e6, B:67:0x0101, B:69:0x010b, B:70:0x010e, B:86:0x0139, B:87:0x013e, B:35:0x0092, B:72:0x0116), top: B:103:0x0070, inners: #0, #1 }] */
    /* JADX WARN: Code duplicated, block: B:33:0x0085 A[Catch: all -> 0x007e, TryCatch #3 {all -> 0x007e, blocks: (B:28:0x0072, B:31:0x0081, B:33:0x0085, B:34:0x0091, B:36:0x009d, B:39:0x00a1, B:40:0x00a2, B:41:0x00a3, B:43:0x00a7, B:73:0x0119, B:75:0x011d, B:84:0x0136, B:85:0x0138, B:61:0x00d2, B:65:0x00f7, B:66:0x0100, B:62:0x00e6, B:67:0x0101, B:69:0x010b, B:70:0x010e, B:86:0x0139, B:87:0x013e, B:35:0x0092, B:72:0x0116), top: B:103:0x0070, inners: #0, #1 }] */
    /* JADX WARN: Code duplicated, block: B:41:0x00a3 A[Catch: all -> 0x007e, TryCatch #3 {all -> 0x007e, blocks: (B:28:0x0072, B:31:0x0081, B:33:0x0085, B:34:0x0091, B:36:0x009d, B:39:0x00a1, B:40:0x00a2, B:41:0x00a3, B:43:0x00a7, B:73:0x0119, B:75:0x011d, B:84:0x0136, B:85:0x0138, B:61:0x00d2, B:65:0x00f7, B:66:0x0100, B:62:0x00e6, B:67:0x0101, B:69:0x010b, B:70:0x010e, B:86:0x0139, B:87:0x013e, B:35:0x0092, B:72:0x0116), top: B:103:0x0070, inners: #0, #1 }] */
    /* JADX WARN: Code duplicated, block: B:43:0x00a7 A[Catch: all -> 0x007e, TryCatch #3 {all -> 0x007e, blocks: (B:28:0x0072, B:31:0x0081, B:33:0x0085, B:34:0x0091, B:36:0x009d, B:39:0x00a1, B:40:0x00a2, B:41:0x00a3, B:43:0x00a7, B:73:0x0119, B:75:0x011d, B:84:0x0136, B:85:0x0138, B:61:0x00d2, B:65:0x00f7, B:66:0x0100, B:62:0x00e6, B:67:0x0101, B:69:0x010b, B:70:0x010e, B:86:0x0139, B:87:0x013e, B:35:0x0092, B:72:0x0116), top: B:103:0x0070, inners: #0, #1 }] */
    /* JADX WARN: Code duplicated, block: B:46:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:47:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:49:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:62:0x00e6 A[Catch: all -> 0x007e, TryCatch #3 {all -> 0x007e, blocks: (B:28:0x0072, B:31:0x0081, B:33:0x0085, B:34:0x0091, B:36:0x009d, B:39:0x00a1, B:40:0x00a2, B:41:0x00a3, B:43:0x00a7, B:73:0x0119, B:75:0x011d, B:84:0x0136, B:85:0x0138, B:61:0x00d2, B:65:0x00f7, B:66:0x0100, B:62:0x00e6, B:67:0x0101, B:69:0x010b, B:70:0x010e, B:86:0x0139, B:87:0x013e, B:35:0x0092, B:72:0x0116), top: B:103:0x0070, inners: #0, #1 }] */
    /* JADX WARN: Code duplicated, block: B:64:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:65:0x00f7 A[Catch: all -> 0x007e, TryCatch #3 {all -> 0x007e, blocks: (B:28:0x0072, B:31:0x0081, B:33:0x0085, B:34:0x0091, B:36:0x009d, B:39:0x00a1, B:40:0x00a2, B:41:0x00a3, B:43:0x00a7, B:73:0x0119, B:75:0x011d, B:84:0x0136, B:85:0x0138, B:61:0x00d2, B:65:0x00f7, B:66:0x0100, B:62:0x00e6, B:67:0x0101, B:69:0x010b, B:70:0x010e, B:86:0x0139, B:87:0x013e, B:35:0x0092, B:72:0x0116), top: B:103:0x0070, inners: #0, #1 }] */
    /* JADX WARN: Code duplicated, block: B:69:0x010b A[Catch: all -> 0x007e, TryCatch #3 {all -> 0x007e, blocks: (B:28:0x0072, B:31:0x0081, B:33:0x0085, B:34:0x0091, B:36:0x009d, B:39:0x00a1, B:40:0x00a2, B:41:0x00a3, B:43:0x00a7, B:73:0x0119, B:75:0x011d, B:84:0x0136, B:85:0x0138, B:61:0x00d2, B:65:0x00f7, B:66:0x0100, B:62:0x00e6, B:67:0x0101, B:69:0x010b, B:70:0x010e, B:86:0x0139, B:87:0x013e, B:35:0x0092, B:72:0x0116), top: B:103:0x0070, inners: #0, #1 }] */
    /* JADX WARN: Code duplicated, block: B:75:0x011d A[Catch: all -> 0x007e, TRY_LEAVE, TryCatch #3 {all -> 0x007e, blocks: (B:28:0x0072, B:31:0x0081, B:33:0x0085, B:34:0x0091, B:36:0x009d, B:39:0x00a1, B:40:0x00a2, B:41:0x00a3, B:43:0x00a7, B:73:0x0119, B:75:0x011d, B:84:0x0136, B:85:0x0138, B:61:0x00d2, B:65:0x00f7, B:66:0x0100, B:62:0x00e6, B:67:0x0101, B:69:0x010b, B:70:0x010e, B:86:0x0139, B:87:0x013e, B:35:0x0092, B:72:0x0116), top: B:103:0x0070, inners: #0, #1 }] */
    /* JADX WARN: Code duplicated, block: B:77:0x0127  */
    /* JADX WARN: Code duplicated, block: B:79:0x012c  */
    /* JADX WARN: Code duplicated, block: B:81:0x0131  */
    /* JADX WARN: Code duplicated, block: B:86:0x0139 A[Catch: all -> 0x007e, TryCatch #3 {all -> 0x007e, blocks: (B:28:0x0072, B:31:0x0081, B:33:0x0085, B:34:0x0091, B:36:0x009d, B:39:0x00a1, B:40:0x00a2, B:41:0x00a3, B:43:0x00a7, B:73:0x0119, B:75:0x011d, B:84:0x0136, B:85:0x0138, B:61:0x00d2, B:65:0x00f7, B:66:0x0100, B:62:0x00e6, B:67:0x0101, B:69:0x010b, B:70:0x010e, B:86:0x0139, B:87:0x013e, B:35:0x0092, B:72:0x0116), top: B:103:0x0070, inners: #0, #1 }] */
    /* JADX WARN: Code duplicated, block: B:97:0x0092 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Instruction removed from duplicated block: B:62:0x00e6, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v2, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r8v1, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* JADX WARN: Type inference failed for: r8v6 */
    /* JADX WARN: Type inference failed for: r8v7 */
    /* JADX WARN: Type inference failed for: r9v1, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r9v5 */
    /* JADX WARN: Type inference failed for: r9v7 */
    /* JADX WARN: Type inference failed for: r9v8 */
    public final boolean i() {
        Object objPoll;
        String str;
        int i;
        ?? r5;
        ?? r9;
        ?? r8;
        int i2;
        cs3 cs3Var;
        cs3 cs3VarO0;
        fm3 fm3Var;
        j2s j2sVar;
        synchronized (this) {
            try {
                if (this.u) {
                    return false;
                }
                e130 e130Var = this.k;
                Object objPoll2 = this.o.poll();
                byte b = 1;
                String str2 = null;
                try {
                    if (objPoll2 == null) {
                        objPoll = this.p.poll();
                        if (objPoll instanceof i2s) {
                            i = this.s;
                            str = this.t;
                            if (i != -1) {
                                p1s p1sVar = this.n;
                                this.n = null;
                                d130 d130Var = this.j;
                                this.j = null;
                                e130 e130Var2 = this.k;
                                this.k = null;
                                this.l.f();
                                r5 = p1sVar;
                                r8 = d130Var;
                                r9 = e130Var2;
                            } else {
                                this.l.c(new k2s(b, this, this.m + " cancel"), 60000000000L);
                                r5 = 0;
                                r8 = 0;
                                r9 = 0;
                            }
                        } else {
                            if (objPoll == null) {
                                return false;
                            }
                            str = null;
                        }
                        Unit unit = Unit.a;
                        if (objPoll2 != null) {
                            e130Var.getClass();
                            e130Var.a(10, (cs3) objPoll2);
                        } else if (objPoll instanceof j2s) {
                            j2sVar = (j2s) objPoll;
                            e130Var.getClass();
                            e130Var.b(j2sVar.a, j2sVar.b);
                            synchronized (this) {
                                this.q -= (long) j2sVar.b.b.length;
                            }
                        } else {
                            if (objPoll instanceof i2s) {
                                throw new AssertionError();
                            }
                            i2s i2sVar = (i2s) objPoll;
                            e130Var.getClass();
                            i2 = i2sVar.a;
                            cs3Var = i2sVar.b;
                            cs3VarO0 = cs3.e;
                            if (i2 == 0 || cs3Var != null) {
                                if (i2 != 0) {
                                    if (i2 >= 1000 || i2 >= 5000) {
                                        str2 = "Code must be in range [1000,5000): " + i2;
                                    } else if ((1004 <= i2 && i2 < 1007) || (1015 <= i2 && i2 < 3000)) {
                                        str2 = "Code " + i2 + " is reserved and may not be used.";
                                    }
                                    if (str2 != null) {
                                        throw new IllegalArgumentException(str2.toString());
                                    }
                                }
                                fm3Var = new fm3();
                                fm3Var.R(i2);
                                if (cs3Var != null) {
                                    fm3Var.G(cs3Var);
                                }
                                cs3VarO0 = fm3Var.o0(fm3Var.c);
                            }
                            try {
                                e130Var.a(8, cs3VarO0);
                                e130Var.i = true;
                                if (r5 != 0) {
                                    c130 c130Var = this.b;
                                    str.getClass();
                                    c130Var.onClosed(this, i, str);
                                }
                            } catch (Throwable th) {
                                e130Var.i = true;
                                throw th;
                            }
                        }
                        if (r5 != 0) {
                            ua20.d(r5);
                        }
                        if (r8 != 0) {
                            ua20.d(r8);
                        }
                        if (r9 != 0) {
                            ua20.d(r9);
                        }
                        return true;
                    }
                    objPoll = null;
                    str = null;
                    if (objPoll2 != null) {
                        e130Var.getClass();
                        e130Var.a(10, (cs3) objPoll2);
                    } else if (objPoll instanceof j2s) {
                        j2sVar = (j2s) objPoll;
                        e130Var.getClass();
                        e130Var.b(j2sVar.a, j2sVar.b);
                        synchronized (this) {
                            this.q -= (long) j2sVar.b.b.length;
                        }
                    } else {
                        if (objPoll instanceof i2s) {
                            throw new AssertionError();
                        }
                        i2s i2sVar2 = (i2s) objPoll;
                        e130Var.getClass();
                        i2 = i2sVar2.a;
                        cs3Var = i2sVar2.b;
                        cs3VarO0 = cs3.e;
                        if (i2 == 0) {
                            if (i2 != 0) {
                                if (i2 >= 1000) {
                                    str2 = "Code must be in range [1000,5000): " + i2;
                                } else {
                                    str2 = "Code must be in range [1000,5000): " + i2;
                                }
                                if (str2 != null) {
                                    throw new IllegalArgumentException(str2.toString());
                                }
                            }
                            fm3Var = new fm3();
                            fm3Var.R(i2);
                            if (cs3Var != null) {
                                fm3Var.G(cs3Var);
                            }
                            cs3VarO0 = fm3Var.o0(fm3Var.c);
                        } else {
                            if (i2 != 0) {
                                if (i2 >= 1000) {
                                    str2 = "Code must be in range [1000,5000): " + i2;
                                } else {
                                    str2 = "Code must be in range [1000,5000): " + i2;
                                }
                                if (str2 != null) {
                                    throw new IllegalArgumentException(str2.toString());
                                }
                            }
                            fm3Var = new fm3();
                            fm3Var.R(i2);
                            if (cs3Var != null) {
                                fm3Var.G(cs3Var);
                            }
                            cs3VarO0 = fm3Var.o0(fm3Var.c);
                        }
                        e130Var.a(8, cs3VarO0);
                        e130Var.i = true;
                        if (r5 != 0) {
                            c130 c130Var2 = this.b;
                            str.getClass();
                            c130Var2.onClosed(this, i, str);
                        }
                    }
                    if (r5 != 0) {
                        ua20.d(r5);
                    }
                    if (r8 != 0) {
                        ua20.d(r8);
                    }
                    if (r9 != 0) {
                        ua20.d(r9);
                    }
                    return true;
                } catch (Throwable th2) {
                    if (r5 != 0) {
                        ua20.d(r5);
                    }
                    if (r8 != 0) {
                        ua20.d(r8);
                    }
                    if (r9 != 0) {
                        ua20.d(r9);
                    }
                    throw th2;
                }
                String str3 = str;
                String str4 = str3;
                i = -1;
                r5 = str4;
                r8 = str3;
                r9 = str4;
                Unit unit2 = Unit.a;
            } catch (Throwable th3) {
                throw th3;
            }
        }
    }
}
