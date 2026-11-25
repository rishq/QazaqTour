package defpackage;

import android.content.Context;
import android.os.Build;
import android.os.Trace;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class ktp implements itp {
    public final v2y a;
    public final c1g b;
    public final qsa c;
    public final hys d;
    public final skd e;
    public final j7a f;
    public final ov9 g;

    /* JADX WARN: Code duplicated, block: B:108:0x024a A[Catch: all -> 0x014a, TRY_ENTER, TryCatch #6 {all -> 0x014a, blocks: (B:54:0x0146, B:57:0x014d, B:108:0x024a, B:109:0x024d), top: B:121:0x0121 }] */
    /* JADX WARN: Code duplicated, block: B:45:0x0119  */
    /* JADX WARN: Code duplicated, block: B:47:0x011c A[Catch: all -> 0x0114, TRY_LEAVE, TryCatch #3 {all -> 0x0114, blocks: (B:40:0x010c, B:47:0x011c), top: B:123:0x010c }] */
    /* JADX WARN: Code duplicated, block: B:54:0x0146 A[Catch: all -> 0x014a, TRY_ENTER, TryCatch #6 {all -> 0x014a, blocks: (B:54:0x0146, B:57:0x014d, B:108:0x024a, B:109:0x024d), top: B:121:0x0121 }] */
    /* JADX WARN: Code duplicated, block: B:59:0x0167  */
    /* JADX WARN: Code duplicated, block: B:65:0x0178  */
    /* JADX WARN: Code duplicated, block: B:67:0x017b  */
    /* JADX WARN: Code duplicated, block: B:70:0x0190  */
    /* JADX WARN: Code duplicated, block: B:73:0x01a0  */
    /* JADX WARN: Code duplicated, block: B:74:0x01a7  */
    /* JADX WARN: Code duplicated, block: B:80:0x01c5  */
    /* JADX WARN: Code duplicated, block: B:82:0x01c9  */
    /* JADX WARN: Code duplicated, block: B:85:0x01f1  */
    /* JADX WARN: Code duplicated, block: B:89:0x01f9  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r31v1 */
    /* JADX WARN: Type inference failed for: r31v2 */
    /* JADX WARN: Type inference failed for: r31v5 */
    public ktp(zkg zkgVar, n640 n640Var, ka30 ka30Var, qua quaVar, xs5 xs5Var, a9o a9oVar, ary aryVar, ov9 ov9Var) throws Throwable {
        c1g yufVar;
        boolean z;
        ?? r31;
        Throwable th;
        boolean z2;
        boolean z3;
        boolean z4;
        ov9 ov9Var2;
        zk60 zk60Var;
        boolean z5;
        zkgVar.getClass();
        n640Var.getClass();
        ka30Var.getClass();
        quaVar.getClass();
        xs5Var.getClass();
        a9oVar.getClass();
        this.a = myh.b(new ijd(n640Var, xs5Var, ka30Var, (byte) 21));
        a4a a4aVar = a4a.a;
        int i = Build.VERSION.SDK_INT;
        boolean z6 = i >= 29 && Trace.isEnabled();
        if (z6) {
            Trace.beginSection("emb-session-payload-source");
        }
        try {
            zs5 zs5Var = (zs5) xs5Var;
            Map map = (Map) zs5Var.A.getValue();
            p27 p27Var = ((d9o) a9oVar).q;
            euw euwVar = ((d9o) a9oVar).l;
            obr obrVar = ((rua) quaVar).a;
            cr4 cr4Var = ((blg) zkgVar).b;
            xxg xxgVar = ((blg) zkgVar).a;
            p27Var.getClass();
            euwVar.getClass();
            obrVar.getClass();
            ov9 ov9Var3 = new ov9();
            ov9Var3.b = map;
            ov9Var3.c = p27Var;
            ov9Var3.d = euwVar;
            ov9Var3.f = aryVar;
            ov9Var3.g = obrVar;
            ov9Var3.h = cr4Var;
            ov9Var3.e = xxgVar;
            if (z6) {
                Trace.endSection();
            }
            yuf yufVar2 = new yuf(((d9o) a9oVar).m);
            int i2 = jtp.a[zs5Var.y.ordinal()];
            if (i2 == 1) {
                yufVar = new yuf(n640Var.y());
            } else if (i2 == 2) {
                yufVar = new j3h(n640Var.y());
            } else if (i2 != 3) {
                yufVar = new ga6();
            } else {
                aih aihVarY = n640Var.y();
                aihVarY.getClass();
                xp30 xp30Var = new xp30();
                xp30Var.b = aihVarY;
                yufVar = xp30Var;
            }
            c1g c1gVar = yufVar;
            this.b = c1gVar;
            xm1 xm1Var = (((Context) n640Var.c).getApplicationInfo().flags & 2) != 0 ? xm1.DEV : xm1.PROD;
            boolean z7 = i >= 29 && Trace.isEnabled();
            if (z7) {
                Trace.beginSection("emb-resource-source");
            }
            if (i < 29) {
                z = false;
                if (z) {
                    Trace.beginSection("emb-deviceImpl");
                }
                ym6 ym6Var = new ym6(n640Var, (byte) 7);
                da30 da30Var = da30.f;
                z3 = z7;
                z2 = z;
                ia9 ia9Var = new ia9(ym6Var, ka30Var.a(da30Var), ((blg) zkgVar).c, ((blg) zkgVar).a);
                if (z2) {
                    Trace.endSection();
                }
                qsa qsaVar = new qsa(zs5Var, c1gVar, xm1Var, ia9Var, StringsKt.toIntOrNull("53"), new qyn(this, (byte) 15));
                if (z3) {
                    Trace.endSection();
                }
                this.c = qsaVar;
                if (i >= 29) {
                    z4 = false;
                } else {
                    z4 = false;
                }
                if (z4) {
                    Trace.beginSection("emb-metadata-source");
                }
                ox50 ox50Var = new ox50(new qyn(quaVar, (byte) 16), (byte) 22);
                if (z4) {
                    Trace.endSection();
                }
                this.d = new hys(ox50Var, qsaVar, ov9Var3, (byte) 5);
                ov9Var2 = null;
                if (ov9Var != null) {
                    zk60Var = (zk60) ov9Var.e;
                } else {
                    zk60Var = null;
                }
                this.e = new skd(ox50Var, qsaVar, yufVar2, zk60Var, (byte) 24);
                a4a a4aVar2 = a4a.a;
                if (i >= 29) {
                    z5 = false;
                } else {
                    z5 = false;
                }
                if (z5) {
                    Trace.beginSection("emb-metadata-service-init");
                }
                j7a j7aVar = new j7a(new hlg(qsaVar), (Context) n640Var.c, zs5Var, n640Var.y(), ((blg) zkgVar).b, ka30Var.a(da30Var));
                if (z5) {
                    Trace.endSection();
                }
                this.f = j7aVar;
                if (ov9Var != null) {
                    yug yugVar = (yug) ov9Var.f;
                    zxm zxmVar = (zxm) ov9Var.b;
                    zxm zxmVar2 = (zxm) ov9Var.c;
                    zk60 zk60Var2 = (zk60) ov9Var.e;
                    blg blgVar = (blg) zkgVar;
                    xxg xxgVar2 = blgVar.a;
                    t7a t7aVarB = blgVar.b();
                    t7aVarB.getClass();
                    ov9Var2 = new ov9();
                    ov9Var2.b = yugVar;
                    ov9Var2.c = zxmVar;
                    ov9Var2.d = zxmVar2;
                    ov9Var2.f = zk60Var2;
                    ov9Var2.g = xxgVar2;
                    ov9Var2.h = t7aVarB;
                    ov9Var2.e = new CopyOnWriteArrayList();
                }
                this.g = ov9Var2;
                return;
            }
            try {
                if (Trace.isEnabled()) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    Trace.beginSection("emb-deviceImpl");
                }
                try {
                    try {
                        ym6 ym6Var2 = new ym6(n640Var, (byte) 7);
                        da30 da30Var2 = da30.f;
                        z3 = z7;
                        try {
                            z2 = z;
                            try {
                                ia9 ia9Var2 = new ia9(ym6Var2, ka30Var.a(da30Var2), ((blg) zkgVar).c, ((blg) zkgVar).a);
                                if (z2) {
                                    Trace.endSection();
                                }
                                qsa qsaVar2 = new qsa(zs5Var, c1gVar, xm1Var, ia9Var2, StringsKt.toIntOrNull("53"), new qyn(this, (byte) 15));
                                if (z3) {
                                    Trace.endSection();
                                }
                                this.c = qsaVar2;
                                if (i >= 29 || !Trace.isEnabled()) {
                                    z4 = false;
                                } else {
                                    z4 = true;
                                }
                                if (z4) {
                                    Trace.beginSection("emb-metadata-source");
                                }
                                try {
                                    ox50 ox50Var2 = new ox50(new qyn(quaVar, (byte) 16), (byte) 22);
                                    if (z4) {
                                        Trace.endSection();
                                    }
                                    this.d = new hys(ox50Var2, qsaVar2, ov9Var3, (byte) 5);
                                    ov9Var2 = null;
                                    if (ov9Var != null) {
                                        zk60Var = (zk60) ov9Var.e;
                                    } else {
                                        zk60Var = null;
                                    }
                                    this.e = new skd(ox50Var2, qsaVar2, yufVar2, zk60Var, (byte) 24);
                                    a4a a4aVar3 = a4a.a;
                                    if (i >= 29 || !Trace.isEnabled()) {
                                        z5 = false;
                                    } else {
                                        z5 = true;
                                    }
                                    if (z5) {
                                        Trace.beginSection("emb-metadata-service-init");
                                    }
                                    try {
                                        j7a j7aVar2 = new j7a(new hlg(qsaVar2), (Context) n640Var.c, zs5Var, n640Var.y(), ((blg) zkgVar).b, ka30Var.a(da30Var2));
                                        if (z5) {
                                            Trace.endSection();
                                        }
                                        this.f = j7aVar2;
                                        if (ov9Var != null) {
                                            yug yugVar2 = (yug) ov9Var.f;
                                            zxm zxmVar3 = (zxm) ov9Var.b;
                                            zxm zxmVar4 = (zxm) ov9Var.c;
                                            zk60 zk60Var3 = (zk60) ov9Var.e;
                                            blg blgVar2 = (blg) zkgVar;
                                            xxg xxgVar3 = blgVar2.a;
                                            t7a t7aVarB2 = blgVar2.b();
                                            t7aVarB2.getClass();
                                            ov9Var2 = new ov9();
                                            ov9Var2.b = yugVar2;
                                            ov9Var2.c = zxmVar3;
                                            ov9Var2.d = zxmVar4;
                                            ov9Var2.f = zk60Var3;
                                            ov9Var2.g = xxgVar3;
                                            ov9Var2.h = t7aVarB2;
                                            ov9Var2.e = new CopyOnWriteArrayList();
                                        }
                                        this.g = ov9Var2;
                                        return;
                                    } catch (Throwable th2) {
                                        if (z5) {
                                            Trace.endSection();
                                        }
                                        throw th2;
                                    }
                                } catch (Throwable th3) {
                                    if (z4) {
                                        Trace.endSection();
                                    }
                                    throw th3;
                                }
                            } catch (Throwable th4) {
                                th = th4;
                                if (z2) {
                                    Trace.endSection();
                                }
                                throw th;
                            }
                        } catch (Throwable th5) {
                            th = th5;
                            z2 = z;
                            if (z2) {
                                Trace.endSection();
                            }
                            throw th;
                        }
                    } catch (Throwable th6) {
                        th = th6;
                    }
                } catch (Throwable th7) {
                    th = th7;
                    r31 = xs5Var;
                }
            } catch (Throwable th8) {
                th = th8;
                r31 = z7;
            }
            if (r31 != 0) {
                Trace.endSection();
            }
            throw th;
        } catch (Throwable th9) {
            if (z6) {
                Trace.endSection();
            }
            throw th9;
        }
    }
}
