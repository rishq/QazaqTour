package defpackage;

import android.net.Uri;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class u370 {
    public final Uri a;
    public final xd60 b;
    public final xd50 c;
    public final j470 d;
    public final eig e;
    public volatile boolean g;
    public long i;
    public s160 j;
    public xs30 k;
    public boolean l;
    public final /* synthetic */ j470 m;
    public final s5d f = new s5d();
    public boolean h = true;

    public u370(j470 j470Var, Uri uri, uy50 uy50Var, xd50 xd50Var, j470 j470Var2, eig eigVar) {
        this.m = j470Var;
        this.a = uri;
        this.b = new xd60(uy50Var);
        this.c = xd50Var;
        this.d = j470Var2;
        this.e = eigVar;
        r270.a.getAndIncrement();
        this.j = b(0L);
    }

    /* JADX WARN: Code duplicated, block: B:114:0x0210  */
    /* JADX WARN: Code duplicated, block: B:116:0x021a  */
    /* JADX WARN: Code duplicated, block: B:137:0x01b9 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:139:0x01bc A[EXC_TOP_SPLITTER, LOOP:2: B:139:0x01bc->B:174:?, LOOP_START, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:155:0x011e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:159:0x01b5 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:160:0x01ef A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:164:0x0248 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:166:? A[LOOP:0: B:3:0x0006->B:166:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:168:0x020c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:169:0x01ec A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:171:0x01b3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:34:0x00b0 A[Catch: all -> 0x0170, TryCatch #3 {all -> 0x0170, blocks: (B:32:0x00a5, B:34:0x00b0, B:36:0x00bc, B:38:0x00c6, B:40:0x00d2, B:42:0x00dc, B:44:0x00e8, B:46:0x00f2, B:48:0x0104, B:50:0x010e, B:51:0x0114, B:60:0x0142, B:61:0x0149, B:63:0x0153, B:65:0x0157, B:69:0x0174, B:71:0x018d, B:74:0x0196, B:76:0x019a, B:77:0x019e, B:79:0x01a2, B:55:0x011e, B:58:0x0134, B:27:0x0078, B:30:0x0093), top: B:143:0x00a5 }] */
    /* JADX WARN: Code duplicated, block: B:35:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:38:0x00c6 A[Catch: all -> 0x0170, TryCatch #3 {all -> 0x0170, blocks: (B:32:0x00a5, B:34:0x00b0, B:36:0x00bc, B:38:0x00c6, B:40:0x00d2, B:42:0x00dc, B:44:0x00e8, B:46:0x00f2, B:48:0x0104, B:50:0x010e, B:51:0x0114, B:60:0x0142, B:61:0x0149, B:63:0x0153, B:65:0x0157, B:69:0x0174, B:71:0x018d, B:74:0x0196, B:76:0x019a, B:77:0x019e, B:79:0x01a2, B:55:0x011e, B:58:0x0134, B:27:0x0078, B:30:0x0093), top: B:143:0x00a5 }] */
    /* JADX WARN: Code duplicated, block: B:39:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:42:0x00dc A[Catch: all -> 0x0170, TryCatch #3 {all -> 0x0170, blocks: (B:32:0x00a5, B:34:0x00b0, B:36:0x00bc, B:38:0x00c6, B:40:0x00d2, B:42:0x00dc, B:44:0x00e8, B:46:0x00f2, B:48:0x0104, B:50:0x010e, B:51:0x0114, B:60:0x0142, B:61:0x0149, B:63:0x0153, B:65:0x0157, B:69:0x0174, B:71:0x018d, B:74:0x0196, B:76:0x019a, B:77:0x019e, B:79:0x01a2, B:55:0x011e, B:58:0x0134, B:27:0x0078, B:30:0x0093), top: B:143:0x00a5 }] */
    /* JADX WARN: Code duplicated, block: B:43:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:46:0x00f2 A[Catch: all -> 0x0170, TryCatch #3 {all -> 0x0170, blocks: (B:32:0x00a5, B:34:0x00b0, B:36:0x00bc, B:38:0x00c6, B:40:0x00d2, B:42:0x00dc, B:44:0x00e8, B:46:0x00f2, B:48:0x0104, B:50:0x010e, B:51:0x0114, B:60:0x0142, B:61:0x0149, B:63:0x0153, B:65:0x0157, B:69:0x0174, B:71:0x018d, B:74:0x0196, B:76:0x019a, B:77:0x019e, B:79:0x01a2, B:55:0x011e, B:58:0x0134, B:27:0x0078, B:30:0x0093), top: B:143:0x00a5 }] */
    /* JADX WARN: Code duplicated, block: B:47:0x0102  */
    /* JADX WARN: Code duplicated, block: B:50:0x010e A[Catch: all -> 0x0170, TRY_LEAVE, TryCatch #3 {all -> 0x0170, blocks: (B:32:0x00a5, B:34:0x00b0, B:36:0x00bc, B:38:0x00c6, B:40:0x00d2, B:42:0x00dc, B:44:0x00e8, B:46:0x00f2, B:48:0x0104, B:50:0x010e, B:51:0x0114, B:60:0x0142, B:61:0x0149, B:63:0x0153, B:65:0x0157, B:69:0x0174, B:71:0x018d, B:74:0x0196, B:76:0x019a, B:77:0x019e, B:79:0x01a2, B:55:0x011e, B:58:0x0134, B:27:0x0078, B:30:0x0093), top: B:143:0x00a5 }] */
    /* JADX WARN: Code duplicated, block: B:53:0x011a  */
    /* JADX WARN: Code duplicated, block: B:56:0x0130  */
    /* JADX WARN: Code duplicated, block: B:60:0x0142 A[Catch: all -> 0x0170, TryCatch #3 {all -> 0x0170, blocks: (B:32:0x00a5, B:34:0x00b0, B:36:0x00bc, B:38:0x00c6, B:40:0x00d2, B:42:0x00dc, B:44:0x00e8, B:46:0x00f2, B:48:0x0104, B:50:0x010e, B:51:0x0114, B:60:0x0142, B:61:0x0149, B:63:0x0153, B:65:0x0157, B:69:0x0174, B:71:0x018d, B:74:0x0196, B:76:0x019a, B:77:0x019e, B:79:0x01a2, B:55:0x011e, B:58:0x0134, B:27:0x0078, B:30:0x0093), top: B:143:0x00a5 }] */
    /* JADX WARN: Code duplicated, block: B:68:0x0173  */
    /* JADX WARN: Code duplicated, block: B:79:0x01a2 A[Catch: all -> 0x0170, TRY_LEAVE, TryCatch #3 {all -> 0x0170, blocks: (B:32:0x00a5, B:34:0x00b0, B:36:0x00bc, B:38:0x00c6, B:40:0x00d2, B:42:0x00dc, B:44:0x00e8, B:46:0x00f2, B:48:0x0104, B:50:0x010e, B:51:0x0114, B:60:0x0142, B:61:0x0149, B:63:0x0153, B:65:0x0157, B:69:0x0174, B:71:0x018d, B:74:0x0196, B:76:0x019a, B:77:0x019e, B:79:0x01a2, B:55:0x011e, B:58:0x0134, B:27:0x0078, B:30:0x0093), top: B:143:0x00a5 }] */
    /* JADX WARN: Code duplicated, block: B:88:0x01c0 A[Catch: all -> 0x01c4, TRY_LEAVE, TryCatch #1 {all -> 0x01c4, blocks: (B:86:0x01bc, B:88:0x01c0), top: B:139:0x01bc }] */
    public final void a() throws Throwable {
        long j;
        boolean z;
        int i;
        List list;
        String str;
        boolean z2;
        List list2;
        String str2;
        boolean z3;
        List list3;
        String str3;
        boolean z4;
        List list4;
        boolean zEquals;
        boolean z5;
        List list5;
        int i2;
        boolean z6;
        xd60 xd60Var;
        iu30 iu30Var;
        uy50 uy50Var;
        int iL;
        xd50 xd50Var;
        eig eigVar;
        long jE;
        eig eigVar2;
        cs30 cs30Var;
        int i3;
        String str4;
        int i4;
        boolean z7;
        int i5;
        boolean z8;
        while (!this.g) {
            int i6 = 0;
            int i7 = 0;
            i6 = 0;
            try {
                long j2 = this.f.b;
                s160 s160VarB = b(j2);
                this.j = s160VarB;
                long jT = this.b.t(s160VarB);
                if (this.g) {
                    xd50 xd50Var2 = this.c;
                    if (xd50Var2.e() != -1) {
                        this.f.b = xd50Var2.e();
                    }
                    try {
                        this.b.k();
                        return;
                    } catch (IOException unused) {
                        return;
                    }
                }
                if (jT != -1) {
                    jT += j2;
                    j470 j470Var = this.m;
                    j470Var.n.post(new s370(j470Var, i6 == true ? (byte) 1 : (byte) 0));
                }
                long j3 = jT;
                j470 j470Var2 = this.m;
                Map mapC = this.b.b.c();
                List list6 = (List) mapC.get("icy-br");
                try {
                    try {
                        if (list6 != null) {
                            String str5 = (String) list6.get(0);
                            try {
                                i5 = Integer.parseInt(str5) * 1000;
                                if (i5 > 0) {
                                    j = -1;
                                    z8 = true;
                                    i = i5;
                                    z = z8;
                                    list = (List) mapC.get("icy-genre");
                                    if (list != null) {
                                        str = (String) list.get(0);
                                        z2 = true;
                                    } else {
                                        str = null;
                                        z2 = z;
                                    }
                                    list2 = (List) mapC.get("icy-name");
                                    if (list2 != null) {
                                        str2 = (String) list2.get(0);
                                        z3 = true;
                                    } else {
                                        str2 = null;
                                        z3 = z2;
                                    }
                                    list3 = (List) mapC.get("icy-url");
                                    if (list3 != null) {
                                        str3 = (String) list3.get(0);
                                        z4 = true;
                                    } else {
                                        str3 = null;
                                        z4 = z3;
                                    }
                                    list4 = (List) mapC.get("icy-pub");
                                    if (list4 != null) {
                                        zEquals = ((String) list4.get(0)).equals("1");
                                        z5 = true;
                                    } else {
                                        zEquals = false;
                                        z5 = z4;
                                    }
                                    list5 = (List) mapC.get("icy-metaint");
                                    if (list5 != null) {
                                        str4 = (String) list5.get(0);
                                        try {
                                            i4 = Integer.parseInt(str4);
                                            if (i4 > 0) {
                                                z7 = true;
                                                i2 = i4;
                                                z6 = z7;
                                            } else {
                                                try {
                                                    uwm.T("IcyHeaders", "Invalid metadata interval: " + str4);
                                                    i2 = -1;
                                                    z6 = z5;
                                                } catch (NumberFormatException unused2) {
                                                    uwm.T("IcyHeaders", "Invalid metadata interval: ".concat(String.valueOf(str4)));
                                                    z7 = z5;
                                                    i2 = i4;
                                                    z6 = z7;
                                                }
                                            }
                                        } catch (NumberFormatException unused3) {
                                            i4 = -1;
                                        }
                                    } else {
                                        i2 = -1;
                                        z6 = z5;
                                    }
                                    j470Var2.p = z6 ? new iu30(i, i2, str, str2, str3, zEquals) : null;
                                    xd60Var = this.b;
                                    iu30Var = this.m.p;
                                    if (iu30Var != null || (i3 = iu30Var.f) == -1) {
                                        uy50Var = xd60Var;
                                    } else {
                                        q270 q270Var = new q270(xd60Var, i3, this);
                                        xs30 xs30VarQ = this.m.q(new i470(0, true));
                                        this.k = xs30VarQ;
                                        xs30VarQ.f(j470.O);
                                        uy50Var = q270Var;
                                    }
                                    this.c.o(uy50Var, this.a, this.b.b.c(), j2, j3, this.d);
                                    if (this.m.p != null && (cs30Var = (cs30) this.c.d) != null && (cs30Var instanceof qv30)) {
                                        ((qv30) cs30Var).p = true;
                                    }
                                    if (this.h) {
                                        xd50 xd50Var3 = this.c;
                                        long j4 = this.i;
                                        cs30 cs30Var2 = (cs30) xd50Var3.d;
                                        cs30Var2.getClass();
                                        cs30Var2.m(j2, j4);
                                        this.h = false;
                                    }
                                    iL = 0;
                                    while (iL == 0) {
                                        try {
                                            if (!this.g) {
                                                iL = 0;
                                                break;
                                            }
                                            try {
                                                eigVar = this.e;
                                                synchronized (eigVar) {
                                                    while (!eigVar.c) {
                                                        try {
                                                            eigVar.wait();
                                                        } catch (Throwable th) {
                                                            throw th;
                                                        }
                                                    }
                                                }
                                                xd50 xd50Var4 = this.c;
                                                s5d s5dVar = this.f;
                                                cs30 cs30Var3 = (cs30) xd50Var4.d;
                                                cs30Var3.getClass();
                                                tr30 tr30Var = (tr30) xd50Var4.e;
                                                tr30Var.getClass();
                                                iL = cs30Var3.l(tr30Var, s5dVar);
                                                jE = this.c.e();
                                                if (jE > this.m.g + j2) {
                                                    eigVar2 = this.e;
                                                    synchronized (eigVar2) {
                                                        eigVar2.c = false;
                                                    }
                                                    j470 j470Var3 = this.m;
                                                    j470Var3.n.post(j470Var3.m);
                                                    j2 = jE;
                                                }
                                            } catch (InterruptedException unused4) {
                                                throw new InterruptedIOException();
                                            }
                                        } catch (Throwable th2) {
                                            th = th2;
                                            i6 = iL;
                                            if (i6 != 1) {
                                                xd50 xd50Var5 = this.c;
                                                if (xd50Var5.e() != j) {
                                                    this.f.b = xd50Var5.e();
                                                }
                                            }
                                            try {
                                                this.b.k();
                                            } catch (IOException unused5) {
                                            }
                                            throw th;
                                        }
                                    }
                                    if (iL != 1) {
                                        xd50Var = this.c;
                                        if (xd50Var.e() != j) {
                                            this.f.b = xd50Var.e();
                                        }
                                        i7 = iL;
                                    }
                                    this.b.k();
                                    if (i7 != 0) {
                                        return;
                                    }
                                } else {
                                    j = -1;
                                    try {
                                        uwm.T("IcyHeaders", "Invalid bitrate: " + str5);
                                    } catch (NumberFormatException unused6) {
                                        uwm.T("IcyHeaders", "Invalid bitrate header: ".concat(String.valueOf(str5)));
                                        z8 = false;
                                        i = i5;
                                        z = z8;
                                    }
                                }
                            } catch (NumberFormatException unused7) {
                                j = -1;
                                i5 = -1;
                            }
                        } else {
                            j = -1;
                        }
                        this.b.k();
                    } catch (IOException unused8) {
                    }
                    list = (List) mapC.get("icy-genre");
                    if (list != null) {
                        str = (String) list.get(0);
                        z2 = true;
                    } else {
                        str = null;
                        z2 = z;
                    }
                    list2 = (List) mapC.get("icy-name");
                    if (list2 != null) {
                        str2 = (String) list2.get(0);
                        z3 = true;
                    } else {
                        str2 = null;
                        z3 = z2;
                    }
                    list3 = (List) mapC.get("icy-url");
                    if (list3 != null) {
                        str3 = (String) list3.get(0);
                        z4 = true;
                    } else {
                        str3 = null;
                        z4 = z3;
                    }
                    list4 = (List) mapC.get("icy-pub");
                    if (list4 != null) {
                        zEquals = ((String) list4.get(0)).equals("1");
                        z5 = true;
                    } else {
                        zEquals = false;
                        z5 = z4;
                    }
                    list5 = (List) mapC.get("icy-metaint");
                    if (list5 != null) {
                        str4 = (String) list5.get(0);
                        i4 = Integer.parseInt(str4);
                        if (i4 > 0) {
                            z7 = true;
                            i2 = i4;
                            z6 = z7;
                        } else {
                            uwm.T("IcyHeaders", "Invalid metadata interval: " + str4);
                            i2 = -1;
                            z6 = z5;
                        }
                    } else {
                        i2 = -1;
                        z6 = z5;
                    }
                    j470Var2.p = z6 ? new iu30(i, i2, str, str2, str3, zEquals) : null;
                    xd60Var = this.b;
                    iu30Var = this.m.p;
                    if (iu30Var != null) {
                        uy50Var = xd60Var;
                    } else {
                        uy50Var = xd60Var;
                    }
                    this.c.o(uy50Var, this.a, this.b.b.c(), j2, j3, this.d);
                    if (this.m.p != null) {
                        ((qv30) cs30Var).p = true;
                    }
                    if (this.h) {
                        xd50 xd50Var6 = this.c;
                        long j5 = this.i;
                        cs30 cs30Var4 = (cs30) xd50Var6.d;
                        cs30Var4.getClass();
                        cs30Var4.m(j2, j5);
                        this.h = false;
                    }
                    iL = 0;
                    while (iL == 0) {
                        if (!this.g) {
                            iL = 0;
                            break;
                        }
                        eigVar = this.e;
                        synchronized (eigVar) {
                            while (!eigVar.c) {
                                eigVar.wait();
                            }
                            xd50 xd50Var7 = this.c;
                            s5d s5dVar2 = this.f;
                            cs30 cs30Var5 = (cs30) xd50Var7.d;
                            cs30Var5.getClass();
                            tr30 tr30Var2 = (tr30) xd50Var7.e;
                            tr30Var2.getClass();
                            iL = cs30Var5.l(tr30Var2, s5dVar2);
                            jE = this.c.e();
                            if (jE > this.m.g + j2) {
                                eigVar2 = this.e;
                                synchronized (eigVar2) {
                                    eigVar2.c = false;
                                    j470 j470Var4 = this.m;
                                    j470Var4.n.post(j470Var4.m);
                                    j2 = jE;
                                }
                            }
                        }
                    }
                    if (iL != 1) {
                        xd50Var = this.c;
                        if (xd50Var.e() != j) {
                            this.f.b = xd50Var.e();
                        }
                        i7 = iL;
                    }
                    if (i7 != 0) {
                        return;
                    }
                } catch (Throwable th3) {
                    th = th3;
                }
                z = false;
                i = -1;
            } catch (Throwable th4) {
                th = th4;
                j = -1;
            }
        }
    }

    public final s160 b(long j) {
        Map map = Collections.EMPTY_MAP;
        Map map2 = j470.N;
        Uri uri = this.a;
        if (uri != null) {
            return new s160(uri, map2, j, -1L, 6);
        }
        k530.f("The uri must be set.");
        return null;
    }
}
