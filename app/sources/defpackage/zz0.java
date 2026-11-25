package defpackage;

import android.icu.text.DecimalFormat;
import android.net.Uri;
import com.alltrails.alltrails.R;
import com.alltrails.infra.deeplink.navtypes.ResultEntryPoint;
import io.netty.handler.codec.http.HttpConstants;
import java.io.File;
import java.text.SimpleDateFormat;
import java.time.ZonedDateTime;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class zz0 extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public Object i;
    public byte j;
    public Object k;
    public Object l;
    public Object m;
    public final /* synthetic */ Object n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zz0(yq7 yq7Var, ArrayList arrayList, bfl bflVar, List list, br7 br7Var, Continuation continuation) {
        super(2, continuation);
        this.h = (byte) 2;
        this.i = yq7Var;
        this.k = arrayList;
        this.l = bflVar;
        this.m = list;
        this.n = br7Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x005a, code lost:
    
        if (defpackage.cn1.I(2000, r10) == r1) goto L17;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final java.lang.Object b(java.lang.Object r13) {
        /*
            r12 = this;
            java.lang.Object r0 = r12.i
            to6 r0 = (defpackage.to6) r0
            vo6 r1 = defpackage.vo6.COROUTINE_SUSPENDED
            byte r2 = r12.j
            r3 = 0
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L21
            if (r2 == r5) goto L1c
            if (r2 != r4) goto L16
            defpackage.hzg.W(r13)
            r10 = r12
            goto L5d
        L16:
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.k530.f(r12)
            return r3
        L1c:
            defpackage.hzg.W(r13)
            r10 = r12
            goto L50
        L21:
            defpackage.hzg.W(r13)
            java.lang.Object r13 = r12.l
            uhl r13 = (defpackage.uhl) r13
            java.lang.Object r13 = r13.getValue()
            java.lang.Boolean r13 = (java.lang.Boolean) r13
            boolean r13 = r13.booleanValue()
            if (r13 == 0) goto L7c
            java.lang.Object r13 = r12.k
            r6 = r13
            hb1 r6 = (defpackage.hb1) r6
            java.lang.Float r7 = new java.lang.Float
            r13 = 1065353216(0x3f800000, float:1.0)
            r7.<init>(r13)
            r12.i = r0
            r12.j = r5
            r8 = 0
            r9 = 0
            r11 = 14
            r10 = r12
            java.lang.Object r12 = defpackage.hb1.b(r6, r7, r8, r9, r10, r11)
            if (r12 != r1) goto L50
            goto L5c
        L50:
            r10.i = r0
            r10.j = r4
            r12 = 2000(0x7d0, double:9.88E-321)
            java.lang.Object r12 = defpackage.cn1.I(r12, r10)
            if (r12 != r1) goto L5d
        L5c:
            return r1
        L5d:
            v3k r12 = new v3k
            java.lang.Object r13 = r10.k
            hb1 r13 = (defpackage.hb1) r13
            java.lang.Object r1 = r10.m
            kotlin.jvm.functions.Function0 r1 = (kotlin.jvm.functions.Function0) r1
            r2 = 28
            r12.<init>(r13, r1, r3, r2)
            r13 = 3
            defpackage.ln1.f0(r0, r3, r3, r12, r13)
            mw9 r12 = new mw9
            java.lang.Object r1 = r10.n
            hb1 r1 = (defpackage.hb1) r1
            r12.<init>(r1, r3, r4)
            defpackage.ln1.f0(r0, r3, r3, r12, r13)
        L7c:
            kotlin.Unit r12 = kotlin.Unit.a
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zz0.b(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x004e, code lost:
    
        if (r9.collect(r0, r8) == r4) goto L24;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final java.lang.Object e(java.lang.Object r9) {
        /*
            r8 = this;
            java.lang.Object r0 = r8.m
            fqw r0 = (defpackage.fqw) r0
            java.lang.Object r1 = r8.n
            uhl r1 = (defpackage.uhl) r1
            java.lang.Object r2 = r8.k
            qj5 r2 = (defpackage.qj5) r2
            java.lang.Object r3 = r8.l
            uhl r3 = (defpackage.uhl) r3
            vo6 r4 = defpackage.vo6.COROUTINE_SUSPENDED
            byte r5 = r8.j
            r6 = 1
            r7 = 2
            if (r5 == 0) goto L33
            if (r5 == r6) goto L2f
            if (r5 != r7) goto L28
            java.lang.Object r8 = r8.i
            nml r8 = (defpackage.nml) r8
            defpackage.hzg.W(r9)     // Catch: java.lang.Throwable -> L25
            goto L9b
        L25:
            r8 = move-exception
            goto La7
        L28:
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.k530.f(r8)
            r8 = 0
            return r8
        L2f:
            defpackage.hzg.W(r9)
            goto L51
        L33:
            defpackage.hzg.W(r9)
            java.lang.Object r9 = r8.i
            ycd r9 = (defpackage.ycd) r9
            java.lang.Object r5 = r3.getValue()
            java.util.List r5 = (java.util.List) r5
            int r5 = r5.size()
            if (r5 >= r7) goto L54
            hol r0 = defpackage.hol.c
            r8.j = r6
            java.lang.Object r8 = r9.collect(r0, r8)
            if (r8 != r4) goto L51
            goto L99
        L51:
            kotlin.Unit r8 = kotlin.Unit.a
            return r8
        L54:
            r5 = 0
            r0.h(r5)
            java.lang.Object r5 = r3.getValue()
            java.util.List r5 = (java.util.List) r5
            java.lang.Object r5 = kotlin.collections.CollectionsKt.d0(r5)
            nml r5 = (defpackage.nml) r5
            sml r6 = r2.b()
            r6.f(r5)
            java.lang.Object r6 = r3.getValue()
            java.util.List r6 = (java.util.List) r6
            java.lang.Object r3 = r3.getValue()
            java.util.List r3 = (java.util.List) r3
            int r3 = r3.size()
            int r3 = r3 - r7
            java.lang.Object r3 = r6.get(r3)
            nml r3 = (defpackage.nml) r3
            sml r6 = r2.b()
            r6.f(r3)
            ybk r3 = new ybk     // Catch: java.lang.Throwable -> L25
            r6 = 6
            r3.<init>(r1, r0, r6)     // Catch: java.lang.Throwable -> L25
            r8.i = r5     // Catch: java.lang.Throwable -> L25
            r8.j = r7     // Catch: java.lang.Throwable -> L25
            java.lang.Object r8 = r9.collect(r3, r8)     // Catch: java.lang.Throwable -> L25
            if (r8 != r4) goto L9a
        L99:
            return r4
        L9a:
            r8 = r5
        L9b:
            r9 = 0
            r2.i(r8, r9)     // Catch: java.lang.Throwable -> L25
            java.lang.Boolean r8 = java.lang.Boolean.FALSE
            r1.setValue(r8)
            kotlin.Unit r8 = kotlin.Unit.a
            return r8
        La7:
            java.lang.Boolean r9 = java.lang.Boolean.FALSE
            r1.setValue(r9)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zz0.e(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0073  */
    /* JADX WARN: Code duplicated, block: B:21:0x0077  */
    /* JADX WARN: Code duplicated, block: B:25:0x007e  */
    private final Object f(Object obj) throws Throwable {
        et8 et8VarI;
        List list;
        List list2;
        dke dkeVar = (dke) this.n;
        zum zumVar = (zum) this.m;
        to6 to6Var = (to6) this.l;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        byte b = this.j;
        Continuation continuation = null;
        if (b == 0) {
            hzg.W(obj);
            et8 et8VarI2 = ln1.i(to6Var, null, new qcm(zumVar, dkeVar, continuation, (byte) 10), 3);
            et8VarI = ln1.i(to6Var, null, new qcm(dkeVar, zumVar, continuation, (byte) 9), 3);
            this.l = null;
            this.i = et8VarI;
            this.j = (byte) 1;
            obj = et8VarI2.s(this);
            if (obj != vo6Var) {
            }
            return vo6Var;
        }
        if (b == 1) {
            et8VarI = (et8) this.i;
            hzg.W(obj);
        } else {
            if (b != 2) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            list = (List) this.k;
            hzg.W(obj);
        }
        list2 = (List) obj;
        if (list != null) {
            zumVar.x = list;
        }
        if (list2 != null) {
            zumVar.y = list2;
        }
        if (list != null || list2 == null) {
            dkeVar = null;
        }
        zumVar.w = dkeVar;
        return Unit.a;
        List list3 = (List) obj;
        this.l = null;
        this.i = null;
        this.k = list3;
        this.j = (byte) 2;
        Object objG = et8VarI.g(this);
        if (objG != vo6Var) {
            obj = objG;
            list = list3;
            list2 = (List) obj;
            if (list != null) {
                zumVar.x = list;
            }
            if (list2 != null) {
                zumVar.y = list2;
            }
            if (list != null) {
                dkeVar = null;
            } else {
                dkeVar = null;
            }
            zumVar.w = dkeVar;
            return Unit.a;
        }
        return vo6Var;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x007e  */
    /* JADX WARN: Code duplicated, block: B:24:0x0082  */
    /* JADX WARN: Code duplicated, block: B:25:0x0084  */
    /* JADX WARN: Code duplicated, block: B:27:0x0088  */
    /* JADX WARN: Code duplicated, block: B:29:0x0092  */
    /* JADX WARN: Code duplicated, block: B:31:0x009c  */
    /* JADX WARN: Code duplicated, block: B:32:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:37:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:39:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:40:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:44:0x00e7 A[PHI: r2 r4
  0x00e7: PHI (r2v10 gmn) = (r2v8 gmn), (r2v21 gmn) binds: [B:42:0x00e3, B:11:0x002e] A[DONT_GENERATE, DONT_INLINE]
  0x00e7: PHI (r4v15 java.lang.Object) = (r4v12 java.lang.Object), (r4v21 java.lang.Object) binds: [B:42:0x00e3, B:11:0x002e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:46:0x00fd A[LOOP:0: B:46:0x00fd->B:52:0x014c, LOOP_START, PHI: r7 r8
  0x00fd: PHI (r7v7 arn) = (r7v6 arn), (r7v10 arn) binds: [B:45:0x00fb, B:52:0x014c] A[DONT_GENERATE, DONT_INLINE]
  0x00fd: PHI (r8v2 e6x) = (r8v1 e6x), (r8v5 e6x) binds: [B:45:0x00fb, B:52:0x014c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:52:0x014c A[LOOP:0: B:46:0x00fd->B:52:0x014c, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:53:0x0150  */
    /* JADX WARN: Code duplicated, block: B:61:0x011f A[EDGE_INSN: B:61:0x011f->B:48:0x011f BREAK  A[LOOP:0: B:46:0x00fd->B:52:0x014c], SYNTHETIC] */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x0162, code lost:
    
        if (r3.emit(r6, r17) == r10) goto L55;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final java.lang.Object g(java.lang.Object r18) {
        /*
            Method dump skipped, instruction units count: 378
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zz0.g(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0087  */
    /* JADX WARN: Code duplicated, block: B:26:0x008e A[ADDED_TO_REGION] */
    /* JADX WARN: Multi-variable type inference failed */
    private final Object h(Object obj) throws Throwable {
        File file;
        File file2;
        Object objC;
        File file3;
        File file4;
        File file5;
        File file6;
        oon oonVar = (oon) this.m;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        byte b = this.j;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        if (b == 0) {
            hzg.W(obj);
            mq50 mq50Var = oonVar.a;
            Uri uri = (Uri) this.n;
            this.j = (byte) 1;
            obj = ln1.K0((io6) mq50Var.d, new fl(mq50Var, uri, objArr == true ? 1 : 0, (byte) 15), this);
            if (obj != vo6Var) {
            }
            return vo6Var;
        }
        if (b == 1) {
            hzg.W(obj);
        } else {
            if (b == 2) {
                file = (File) this.i;
                hzg.W(obj);
                file2 = (File) obj;
                mq50 mq50Var2 = oonVar.a;
                this.i = file;
                this.k = file2;
                this.j = (byte) 3;
                objC = mq50Var2.c(this);
                if (objC != vo6Var) {
                    file3 = file2;
                    obj = objC;
                    File file7 = (File) obj;
                    if (file != null) {
                    }
                    k530.n("Failed to create image files on disk");
                    return null;
                }
                return vo6Var;
            }
            if (b == 3) {
                File file8 = (File) this.k;
                File file9 = (File) this.i;
                hzg.W(obj);
                file3 = file8;
                file = file9;
                File file10 = (File) obj;
                if (file != null || file3 == null || file10 == null) {
                    k530.n("Failed to create image files on disk");
                    return null;
                }
                if (oonVar.c.h(file, file3, 7680, 4320) == null) {
                    k530.n("Failed to compress observation photo");
                    return null;
                }
                if (oonVar.c.h(file, file10, 1200, 1200) == null) {
                    k530.n("Failed to compress observation photo");
                    return null;
                }
                bpe bpeVar = oonVar.d;
                this.i = file;
                this.k = file3;
                this.l = file10;
                this.j = (byte) 4;
                Object objK0 = ln1.K0(bpeVar.b, new hkd(file, bpeVar, objArr2 == true ? 1 : 0, (byte) 16), this);
                if (objK0 != vo6Var) {
                    file4 = file10;
                    obj = objK0;
                    file5 = file;
                    file6 = file3;
                }
                return vo6Var;
            }
            if (b != 4) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            file4 = (File) this.l;
            file6 = (File) this.k;
            file5 = (File) this.i;
            hzg.W(obj);
        }
        ape apeVar = (ape) obj;
        if (apeVar != null) {
            oonVar.getClass();
            k1b k1bVar = new k1b(file6.getAbsolutePath());
            Long l = apeVar.d;
            if (l != null) {
                k1bVar.L(Long.valueOf(l.longValue()));
            }
            qt8 qt8Var = apeVar.a;
            Double dValueOf = qt8Var != null ? Double.valueOf(qt8Var.a) : null;
            qt8 qt8Var2 = apeVar.b;
            Double dValueOf2 = qt8Var2 != null ? Double.valueOf(qt8Var2.a) : null;
            if (dValueOf != null && dValueOf2 != null) {
                k1bVar.M(dValueOf.doubleValue(), dValueOf2.doubleValue());
            }
            n3l n3lVar = apeVar.c;
            if (n3lVar != null) {
                k1bVar.J(n3lVar.a);
            }
            k1bVar.F();
        }
        file5.delete();
        return new Pair(file6, file4);
        file = (File) obj;
        mq50 mq50Var3 = oonVar.a;
        this.i = file;
        this.j = (byte) 2;
        obj = mq50Var3.c(this);
        if (obj != vo6Var) {
            file2 = (File) obj;
            mq50 mq50Var4 = oonVar.a;
            this.i = file;
            this.k = file2;
            this.j = (byte) 3;
            objC = mq50Var4.c(this);
            if (objC != vo6Var) {
                file3 = file2;
                obj = objC;
                File file11 = (File) obj;
                if (file != null) {
                }
                k530.n("Failed to create image files on disk");
                return null;
            }
        }
        return vo6Var;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x005e  */
    /* JADX WARN: Code duplicated, block: B:23:0x006b  */
    /* JADX WARN: Code duplicated, block: B:26:0x007a A[LOOP:0: B:21:0x0065->B:26:0x007a, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:30:0x008b  */
    /* JADX WARN: Code duplicated, block: B:33:0x007d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:34:0x007e A[EDGE_INSN: B:34:0x007e->B:28:0x007e BREAK  A[LOOP:0: B:21:0x0065->B:26:0x007a], SYNTHETIC] */
    private final Object j(Object obj) {
        htn htnVar;
        rsn rsnVar;
        qsn qsnVar;
        zjn zjnVar;
        Iterator it;
        int i;
        uun uunVar;
        htn htnVar2 = (htn) this.m;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        byte b = this.j;
        if (b == 0) {
            hzg.W(obj);
            m4w m4wVar = htnVar2.B;
            this.j = (byte) 1;
            obj = cn3.M(m4wVar, this);
            if (obj != vo6Var) {
            }
            return vo6Var;
        }
        if (b == 1) {
            hzg.W(obj);
        } else {
            if (b != 2) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            qsnVar = (qsn) this.l;
            rsnVar = (rsn) this.k;
            htn htnVar3 = (htn) this.i;
            hzg.W(obj);
            htnVar = htnVar3;
        }
        zjnVar = (zjn) obj;
        if (zjnVar != null) {
            List list = zjnVar.d;
            it = list.iterator();
            i = 0;
            while (true) {
                if (it.hasNext()) {
                    i = -1;
                    break;
                }
                if (((uun) it.next()).a == qsnVar.b) {
                    break;
                }
                i++;
            }
            uunVar = (uun) CollectionsKt.W(rsnVar.getOffset() + i, list);
            if (uunVar != null) {
                long j = uunVar.a;
                id0 id0Var = id0.ResultsPagePaddle;
                htnVar.getClass();
                id0Var.getClass();
                ln1.f0(a930.G(htnVar), null, null, new dtn(htnVar, j, id0Var, null), 3);
            }
        }
        return Unit.a;
        rsn rsnVar2 = (rsn) this.n;
        qsn qsnVar2 = (qsn) obj;
        dsn dsnVar = htnVar2.j;
        long j2 = qsnVar2.a;
        this.i = htnVar2;
        this.k = rsnVar2;
        this.l = qsnVar2;
        this.j = (byte) 2;
        Object objJ = ((jnn) dsnVar).j(j2, this);
        if (objJ != vo6Var) {
            htnVar = htnVar2;
            rsnVar = rsnVar2;
            qsnVar = qsnVar2;
            obj = objJ;
            zjnVar = (zjn) obj;
            if (zjnVar != null) {
                List list2 = zjnVar.d;
                it = list2.iterator();
                i = 0;
                while (true) {
                    if (it.hasNext()) {
                        i = -1;
                        break;
                    }
                    if (((uun) it.next()).a == qsnVar.b) {
                        break;
                        break;
                    }
                    i++;
                }
                uunVar = (uun) CollectionsKt.W(rsnVar.getOffset() + i, list2);
                if (uunVar != null) {
                    long j3 = uunVar.a;
                    id0 id0Var2 = id0.ResultsPagePaddle;
                    htnVar.getClass();
                    id0Var2.getClass();
                    ln1.f0(a930.G(htnVar), null, null, new dtn(htnVar, j3, id0Var2, null), 3);
                }
            }
            return Unit.a;
        }
        return vo6Var;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x02fc A[Catch: Exception -> 0x0301, TRY_LEAVE, TryCatch #0 {Exception -> 0x0301, blocks: (B:98:0x02f6, B:100:0x02fc), top: B:188:0x02f6 }] */
    /* JADX WARN: Code duplicated, block: B:104:0x0317  */
    /* JADX WARN: Code duplicated, block: B:111:0x0327  */
    /* JADX WARN: Code duplicated, block: B:117:0x0338 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:118:0x033a  */
    /* JADX WARN: Code duplicated, block: B:119:0x0345  */
    /* JADX WARN: Code duplicated, block: B:122:0x0351  */
    /* JADX WARN: Code duplicated, block: B:124:0x037f  */
    /* JADX WARN: Code duplicated, block: B:127:0x03b7  */
    /* JADX WARN: Code duplicated, block: B:129:0x03ba  */
    /* JADX WARN: Code duplicated, block: B:131:0x03bd  */
    /* JADX WARN: Code duplicated, block: B:133:0x03c0  */
    /* JADX WARN: Code duplicated, block: B:137:0x03cf  */
    /* JADX WARN: Code duplicated, block: B:138:0x03d8  */
    /* JADX WARN: Code duplicated, block: B:139:0x03e1  */
    /* JADX WARN: Code duplicated, block: B:142:0x03f5  */
    /* JADX WARN: Code duplicated, block: B:143:0x03fa  */
    /* JADX WARN: Code duplicated, block: B:146:0x0406  */
    /* JADX WARN: Code duplicated, block: B:148:0x040d  */
    /* JADX WARN: Code duplicated, block: B:150:0x0424  */
    /* JADX WARN: Code duplicated, block: B:153:0x042e  */
    /* JADX WARN: Code duplicated, block: B:154:0x0454  */
    /* JADX WARN: Code duplicated, block: B:156:0x0458  */
    /* JADX WARN: Code duplicated, block: B:157:0x045d  */
    /* JADX WARN: Code duplicated, block: B:160:0x048f  */
    /* JADX WARN: Code duplicated, block: B:161:0x0492  */
    /* JADX WARN: Code duplicated, block: B:163:0x04a1  */
    /* JADX WARN: Code duplicated, block: B:166:0x04b6  */
    /* JADX WARN: Code duplicated, block: B:167:0x04bb  */
    /* JADX WARN: Code duplicated, block: B:170:0x04c6  */
    /* JADX WARN: Code duplicated, block: B:173:0x04d5 A[LOOP:6: B:168:0x04c0->B:173:0x04d5, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:177:0x04e3  */
    /* JADX WARN: Code duplicated, block: B:178:0x04e5  */
    /* JADX WARN: Code duplicated, block: B:187:0x0546 A[LOOP:2: B:40:0x00fa->B:187:0x0546, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:188:0x02f6 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:196:0x03cb A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:197:0x050c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:200:0x0212 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:205:0x04d8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:206:0x04d2 A[EDGE_INSN: B:206:0x04d2->B:172:0x04d2 BREAK  A[LOOP:6: B:168:0x04c0->B:173:0x04d5], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:207:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:27:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:38:0x00e8 A[LOOP:1: B:36:0x00e2->B:38:0x00e8, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:42:0x013d  */
    /* JADX WARN: Code duplicated, block: B:43:0x0146  */
    /* JADX WARN: Code duplicated, block: B:46:0x0158  */
    /* JADX WARN: Code duplicated, block: B:47:0x0164  */
    /* JADX WARN: Code duplicated, block: B:50:0x016a  */
    /* JADX WARN: Code duplicated, block: B:53:0x017d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:54:0x017f  */
    /* JADX WARN: Code duplicated, block: B:55:0x0181  */
    /* JADX WARN: Code duplicated, block: B:59:0x019f A[LOOP:3: B:57:0x0199->B:59:0x019f, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:61:0x01c7  */
    /* JADX WARN: Code duplicated, block: B:63:0x01cf  */
    /* JADX WARN: Code duplicated, block: B:66:0x01df  */
    /* JADX WARN: Code duplicated, block: B:69:0x01fe  */
    /* JADX WARN: Code duplicated, block: B:72:0x0216  */
    /* JADX WARN: Code duplicated, block: B:76:0x0231  */
    /* JADX WARN: Code duplicated, block: B:78:0x0247  */
    /* JADX WARN: Code duplicated, block: B:80:0x0277  */
    /* JADX WARN: Code duplicated, block: B:83:0x0288  */
    /* JADX WARN: Code duplicated, block: B:84:0x0294  */
    /* JADX WARN: Code duplicated, block: B:87:0x02b6  */
    /* JADX WARN: Code duplicated, block: B:90:0x02bc  */
    /* JADX WARN: Code duplicated, block: B:92:0x02c4  */
    /* JADX WARN: Code duplicated, block: B:94:0x02ca  */
    /* JADX WARN: Code duplicated, block: B:96:0x02e9  */
    /* JADX WARN: Multi-variable type inference failed */
    private final Object k(Object obj) {
        Object objJ;
        List list;
        qsn qsnVar;
        zjn zjnVar;
        Object objF6;
        qsn qsnVar2;
        t60 t60Var;
        ArrayList arrayList;
        Iterator it;
        Set setQ0;
        e6x e6xVar;
        Object value;
        long j;
        long j2;
        File file;
        Set set;
        String str;
        ArrayList arrayList2;
        uun uunVarA;
        List list2;
        fun funVar;
        List list3;
        List list4;
        vun vunVar;
        knn knnVar;
        wun wunVar;
        Object obj2;
        long j3;
        mnn mnnVar;
        Iterator it2;
        int i;
        boolean z;
        int size;
        int i2;
        gso gsoVar;
        ArrayList arrayList3;
        e6x e6xVar2;
        xvn xvnVar;
        long j4;
        long j5;
        ResultEntryPoint resultEntryPoint;
        Object obj3;
        vie vieVar;
        zun zunVar;
        n030 n030Var;
        yhz yhzVar;
        String strO;
        n3l n3lVar;
        boolean z2;
        Double dValueOf;
        c6x c6xVarO;
        k70 k70Var;
        String str2;
        String str3;
        Double d;
        double d2;
        int i3;
        uoy uoyVarE;
        int i4;
        bpy bpyVar;
        long j6;
        long j7;
        uun uunVarA2;
        ArrayList arrayList4;
        Iterator it3;
        ArrayList arrayList5;
        Iterator it4;
        List list5;
        String string;
        vun vunVar2;
        Object next;
        boolean z3;
        ArrayList arrayList6;
        Iterator it5;
        x120 x120Var;
        htn htnVar = (htn) this.n;
        Pair pair = (Pair) this.m;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        byte b = this.j;
        Set set2 = null;
        if (b == 0) {
            hzg.W(obj);
            qsn qsnVar3 = (qsn) pair.b;
            List list6 = (List) pair.c;
            dsn dsnVar = htnVar.j;
            long j8 = qsnVar3.a;
            this.m = null;
            this.i = qsnVar3;
            this.k = list6;
            this.j = (byte) 1;
            objJ = ((jnn) dsnVar).j(j8, this);
            if (objJ != vo6Var) {
                list = list6;
                qsnVar = qsnVar3;
            }
            return vo6Var;
        }
        if (b == 1) {
            List list7 = (List) this.k;
            qsn qsnVar4 = (qsn) this.i;
            hzg.W(obj);
            list = list7;
            qsnVar = qsnVar4;
            objJ = obj;
        } else if (b == 2) {
            zjn zjnVar2 = (zjn) this.l;
            list = (List) this.k;
            qsn qsnVar5 = (qsn) this.i;
            hzg.W(obj);
            objF6 = obj;
            qsnVar2 = qsnVar5;
            zjnVar = zjnVar2;
            t60Var = (t60) objF6;
            ArrayList arrayList7 = new ArrayList();
            for (Object obj4 : list) {
                e120 e120Var = (e120) obj4;
                x120Var = e120Var.c;
                long j9 = e120Var.d;
                if (x120Var != x120.Trail && !l220.b(j9, 1001L) && !l220.b(j9, 1003L)) {
                    arrayList7.add(obj4);
                }
            }
            arrayList = new ArrayList(jz4.q(10, arrayList7));
            it = arrayList7.iterator();
            while (it.hasNext()) {
                phd.g(((e120) it.next()).a, arrayList);
            }
            setQ0 = CollectionsKt.Q0(arrayList);
            e6xVar = htnVar.w;
            while (true) {
                value = e6xVar.getValue();
                j = qsnVar2.a;
                j2 = qsnVar2.b;
                file = qsnVar2.c;
                set = set2;
                str = qsnVar2.e;
                arrayList2 = new ArrayList();
                uunVarA = zjnVar.a(j2);
                list2 = zjnVar.d;
                funVar = uunVarA.i;
                long j10 = uunVarA.a;
                long j11 = uunVarA.j;
                String str4 = uunVarA.d;
                String str5 = uunVarA.e;
                list3 = uunVarA.g;
                list4 = list3;
                if (list4.isEmpty()) {
                    vunVar = set;
                } else {
                    vunVar = (vun) list3.get(0);
                }
                arrayList2.add(new qtn(j10, j11, str4, str5, vunVar, 12));
                knnVar = uunVarA.f;
                if (knnVar != null) {
                    arrayList2.add(new ktn(knnVar, false));
                }
                wunVar = uunVarA.h;
                if (wunVar != null) {
                    arrayList2.add(new ttn(wunVar));
                }
                arrayList2.add(otn.a);
                if (list4.isEmpty()) {
                    obj2 = value;
                } else {
                    if (funVar == null) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    List list8 = list3;
                    arrayList6 = new ArrayList(jz4.q(10, list8));
                    it5 = list8.iterator();
                    while (it5.hasNext()) {
                        vun vunVar3 = (vun) it5.next();
                        arrayList6.add(new vun(vunVar3.a, vunVar3.b, vunVar3.c));
                        it5 = it5;
                        value = value;
                    }
                    obj2 = value;
                    arrayList2.add(new rtn(arrayList6, z3));
                }
                if (funVar != null) {
                    arrayList2.add(new stn(funVar));
                }
                if (list2.size() > 1) {
                    List listF0 = CollectionsKt.F0(5, list2);
                    uunVarA2 = zjnVar.a(j2);
                    double d3 = uunVarA.c;
                    arrayList4 = new ArrayList();
                    it3 = listF0.iterator();
                    while (it3.hasNext()) {
                        next = it3.next();
                        long j12 = j2;
                        Iterator it6 = it3;
                        if (((uun) next).a == uunVarA2.a) {
                            arrayList4.add(next);
                        }
                        it3 = it6;
                        j2 = j12;
                    }
                    j3 = j2;
                    arrayList5 = new ArrayList(jz4.q(10, arrayList4));
                    for (it4 = arrayList4.iterator(); it4.hasNext(); it4 = it4) {
                        uun uunVar = (uun) it4.next();
                        long j13 = uunVar.a;
                        list5 = uunVar.g;
                        long j14 = uunVar.j;
                        string = uunVar.d;
                        if (string.length() > 0) {
                            StringBuilder sb = new StringBuilder();
                            String strValueOf = String.valueOf(string.charAt(0));
                            strValueOf.getClass();
                            String upperCase = strValueOf.toUpperCase(Locale.ROOT);
                            upperCase.getClass();
                            sb.append((Object) upperCase);
                            sb.append(string.substring(1));
                            string = sb.toString();
                        }
                        String str6 = string;
                        String str7 = uunVar.e;
                        if (list5.isEmpty()) {
                            vunVar2 = set;
                        } else {
                            vunVar2 = (vun) list5.get(0);
                        }
                        arrayList5.add(new qtn(j13, j14, str6, str7, vunVar2, 12));
                    }
                    arrayList2.add(new itn(arrayList5, d3));
                } else {
                    j3 = j2;
                }
                mnnVar = zjnVar.e;
                if (mnnVar != null) {
                    vieVar = mnnVar.b;
                    zunVar = mnnVar.a;
                    n030Var = htnVar.h;
                    if (zunVar != null) {
                        int i5 = zunVar.d;
                        dValueOf = zunVar.c;
                        if (t60Var != null) {
                            om9 om9Var = htnVar.e;
                            y60 y60Var = t60Var.f;
                            c6xVarO = oo3.U(om9Var.a(y60Var.b, y60Var.d), a930.G(htnVar), i5w.b, pm9.c);
                        } else {
                            c6xVarO = al6.O(pm9.c);
                        }
                        c6x c6xVar = c6xVarO;
                        if (t60Var != null) {
                            try {
                                k70Var = t60Var.c.f;
                                if (k70Var != null) {
                                    str2 = k70Var.f;
                                } else {
                                    str2 = set;
                                }
                            } catch (Exception e) {
                                tfj.k(htnVar.g.a(), "ObservationPageViewModel", "Error creating encoder", e, null, null, 24);
                            }
                        } else {
                            str2 = set;
                        }
                        long j15 = zunVar.a;
                        if (t60Var != null || (str3 = t60Var.c.c) == null) {
                            str3 = zunVar.b;
                        }
                        String str8 = str3;
                        if (dValueOf == null && !Intrinsics.a(0.0d, dValueOf)) {
                            d = dValueOf;
                        } else if (t60Var != null) {
                            dValueOf = Double.valueOf(t60Var.l.a.e);
                            d = dValueOf;
                        } else {
                            d = set;
                        }
                        d2 = zunVar.e;
                        if (n030Var.k() == vok.Imperial) {
                            DecimalFormat decimalFormat = new DecimalFormat();
                            decimalFormat.setMinimumFractionDigits(1);
                            decimalFormat.setMaximumFractionDigits(1);
                            Unit unit = Unit.a;
                            String str9 = decimalFormat.format(n3l.j(d2));
                            str9.getClass();
                            uoyVarE = dpy.e(R.string.distance_miles_label, new apy(str9));
                            i3 = 1;
                        } else {
                            DecimalFormat decimalFormat2 = new DecimalFormat();
                            decimalFormat2.setMaximumFractionDigits(0);
                            Unit unit2 = Unit.a;
                            String str10 = decimalFormat2.format(n3l.i(d2));
                            str10.getClass();
                            i3 = 1;
                            uoyVarE = dpy.e(R.string.distance_kilometers_label, new apy(str10));
                        }
                        uoy uoyVar = uoyVarE;
                        i4 = ssn.a[k600.Companion.parseFromRating(i5).ordinal()];
                        if (i4 != i3) {
                            bpyVar = new bpy(R.string.trail_difficulty_easy);
                        } else if (i4 != 2) {
                            bpyVar = new bpy(R.string.trail_difficulty_medium);
                        } else if (i4 != 3) {
                            bpyVar = new bpy(R.string.trail_difficulty_hard);
                        } else {
                            if (i4 == 4) {
                                k530.a();
                                return set;
                            }
                            bpyVar = new bpy(R.string.trail_difficulty_strenuous);
                        }
                        bpy bpyVar2 = bpyVar;
                        sf9 sf9VarE = sm30.E(Integer.valueOf(i5));
                        if (t60Var != null) {
                            j6 = t60Var.f.b;
                        } else {
                            j6 = zunVar.a;
                        }
                        boolean zContains = setQ0.contains(Long.valueOf(j6));
                        if (t60Var != null) {
                            j7 = t60Var.f.d;
                        } else {
                            j7 = 0;
                        }
                        yhzVar = new yhz(j15, d, str8, uoyVar, bpyVar2, sf9VarE, str2, zContains, j7, c6xVar, false, false, null, 31744);
                    } else {
                        arrayList2 = arrayList2;
                        yhzVar = set;
                    }
                    long j16 = mnnVar.c;
                    if (vieVar != null) {
                        double d4 = vieVar.b;
                        DecimalFormat decimalFormat3 = new DecimalFormat();
                        decimalFormat3.setMaximumFractionDigits(5);
                        String str11 = decimalFormat3.format(d4);
                        double d5 = vieVar.c;
                        DecimalFormat decimalFormat4 = new DecimalFormat();
                        decimalFormat4.setMaximumFractionDigits(5);
                        strO = d6e.o(str11, ", ", decimalFormat4.format(d5));
                    } else {
                        strO = set;
                    }
                    if (vieVar != null) {
                        n3lVar = vieVar.d;
                    } else {
                        n3lVar = set;
                    }
                    String str12 = new SimpleDateFormat("MMMM dd, yyyy", Locale.getDefault()).format(new Date(j16));
                    String str13 = new SimpleDateFormat("hh:mm a", Locale.getDefault()).format(new Date(j16));
                    if (n030Var.k() == vok.Metric) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    arrayList2 = arrayList2;
                    arrayList2.add(new ltn(yhzVar, strO, n3lVar, str12, str13, z2));
                }
                arrayList2.add(new jtn(new isn(htnVar, (byte) 1)));
                if (list2.size() == 1) {
                    z = true;
                    gsoVar = set;
                } else {
                    it2 = list2.iterator();
                    i = 0;
                    while (true) {
                        if (it2.hasNext()) {
                            i = -1;
                            break;
                        }
                        if (((uun) it2.next()).a == j3) {
                            break;
                        }
                        i++;
                    }
                    z = true;
                    int i6 = i + 1;
                    size = list2.size();
                    if (size > 5) {
                        i2 = 5;
                    } else {
                        i2 = size;
                    }
                    gsoVar = new gso(i6, i2, R.plurals.x_out_of_y_results, false);
                }
                arrayList3 = arrayList2;
                e6xVar2 = e6xVar;
                if (e6xVar2.k(obj2, new ytn(j, file, arrayList3, gsoVar, qsnVar2.f, str, 624))) {
                    ofy ofyVar = htnVar.p.a;
                    tfj.i(ofyVar.a(), "ObservationPerformanceLogger", "Loading/Backend process end process", set, 12);
                    ofyVar.c(zqn.LoadingFlow);
                    xvnVar = htnVar.i;
                    j4 = qsnVar2.a;
                    j5 = qsnVar2.b;
                    resultEntryPoint = qsnVar2.d;
                    this.m = set;
                    this.i = set;
                    this.k = set;
                    this.l = set;
                    this.j = (byte) 3;
                    obj3 = vo6Var;
                    if (xvnVar.g(j4, j5, resultEntryPoint, this) == obj3) {
                        return obj3;
                    }
                } else {
                    e6xVar = e6xVar2;
                    set2 = set;
                    vo6Var = vo6Var;
                }
            }
        } else {
            if (b != 3) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(obj);
        }
        return Unit.a;
        zjnVar = (zjn) objJ;
        if (zjnVar == null) {
            return Unit.a;
        }
        this.m = null;
        this.i = qsnVar;
        this.k = list;
        this.l = zjnVar;
        this.j = (byte) 2;
        objF6 = htnVar.F6(zjnVar, this);
        if (objF6 != vo6Var) {
            qsnVar2 = qsnVar;
            t60Var = (t60) objF6;
            ArrayList arrayList8 = new ArrayList();
            while (r2.hasNext()) {
                e120 e120Var2 = (e120) obj4;
                x120Var = e120Var2.c;
                long j17 = e120Var2.d;
                if (x120Var != x120.Trail) {
                }
            }
            arrayList = new ArrayList(jz4.q(10, arrayList8));
            it = arrayList8.iterator();
            while (it.hasNext()) {
                phd.g(((e120) it.next()).a, arrayList);
            }
            setQ0 = CollectionsKt.Q0(arrayList);
            e6xVar = htnVar.w;
            while (true) {
                value = e6xVar.getValue();
                j = qsnVar2.a;
                j2 = qsnVar2.b;
                file = qsnVar2.c;
                set = set2;
                str = qsnVar2.e;
                arrayList2 = new ArrayList();
                uunVarA = zjnVar.a(j2);
                list2 = zjnVar.d;
                funVar = uunVarA.i;
                long j18 = uunVarA.a;
                long j19 = uunVarA.j;
                String str14 = uunVarA.d;
                String str15 = uunVarA.e;
                list3 = uunVarA.g;
                list4 = list3;
                if (list4.isEmpty()) {
                    vunVar = (vun) list3.get(0);
                } else {
                    vunVar = set;
                }
                arrayList2.add(new qtn(j18, j19, str14, str15, vunVar, 12));
                knnVar = uunVarA.f;
                if (knnVar != null) {
                    arrayList2.add(new ktn(knnVar, false));
                }
                wunVar = uunVarA.h;
                if (wunVar != null) {
                    arrayList2.add(new ttn(wunVar));
                }
                arrayList2.add(otn.a);
                if (list4.isEmpty()) {
                    if (funVar == null) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    List list9 = list3;
                    arrayList6 = new ArrayList(jz4.q(10, list9));
                    it5 = list9.iterator();
                    while (it5.hasNext()) {
                        vun vunVar4 = (vun) it5.next();
                        arrayList6.add(new vun(vunVar4.a, vunVar4.b, vunVar4.c));
                        it5 = it5;
                        value = value;
                    }
                    obj2 = value;
                    arrayList2.add(new rtn(arrayList6, z3));
                } else {
                    obj2 = value;
                }
                if (funVar != null) {
                    arrayList2.add(new stn(funVar));
                }
                if (list2.size() > 1) {
                    List listF1 = CollectionsKt.F0(5, list2);
                    uunVarA2 = zjnVar.a(j2);
                    double d6 = uunVarA.c;
                    arrayList4 = new ArrayList();
                    it3 = listF1.iterator();
                    while (it3.hasNext()) {
                        next = it3.next();
                        long j110 = j2;
                        Iterator it7 = it3;
                        if (((uun) next).a == uunVarA2.a) {
                            arrayList4.add(next);
                        }
                        it3 = it7;
                        j2 = j110;
                    }
                    j3 = j2;
                    arrayList5 = new ArrayList(jz4.q(10, arrayList4));
                    while (it4.hasNext()) {
                        uun uunVar2 = (uun) it4.next();
                        long j111 = uunVar2.a;
                        list5 = uunVar2.g;
                        long j112 = uunVar2.j;
                        string = uunVar2.d;
                        if (string.length() > 0) {
                            StringBuilder sb2 = new StringBuilder();
                            String strValueOf2 = String.valueOf(string.charAt(0));
                            strValueOf2.getClass();
                            String upperCase2 = strValueOf2.toUpperCase(Locale.ROOT);
                            upperCase2.getClass();
                            sb2.append((Object) upperCase2);
                            sb2.append(string.substring(1));
                            string = sb2.toString();
                        }
                        String str16 = string;
                        String str17 = uunVar2.e;
                        if (list5.isEmpty()) {
                            vunVar2 = (vun) list5.get(0);
                        } else {
                            vunVar2 = set;
                        }
                        arrayList5.add(new qtn(j111, j112, str16, str17, vunVar2, 12));
                    }
                    arrayList2.add(new itn(arrayList5, d6));
                } else {
                    j3 = j2;
                }
                mnnVar = zjnVar.e;
                if (mnnVar != null) {
                    vieVar = mnnVar.b;
                    zunVar = mnnVar.a;
                    n030Var = htnVar.h;
                    if (zunVar != null) {
                        int i7 = zunVar.d;
                        dValueOf = zunVar.c;
                        if (t60Var != null) {
                            om9 om9Var2 = htnVar.e;
                            y60 y60Var2 = t60Var.f;
                            c6xVarO = oo3.U(om9Var2.a(y60Var2.b, y60Var2.d), a930.G(htnVar), i5w.b, pm9.c);
                        } else {
                            c6xVarO = al6.O(pm9.c);
                        }
                        c6x c6xVar2 = c6xVarO;
                        if (t60Var != null) {
                            k70Var = t60Var.c.f;
                            if (k70Var != null) {
                                str2 = k70Var.f;
                            } else {
                                str2 = set;
                            }
                        } else {
                            str2 = set;
                        }
                        long j113 = zunVar.a;
                        if (t60Var != null) {
                            str3 = zunVar.b;
                        } else {
                            str3 = zunVar.b;
                        }
                        String str18 = str3;
                        if (dValueOf == null) {
                            if (t60Var != null) {
                                dValueOf = Double.valueOf(t60Var.l.a.e);
                                d = dValueOf;
                            } else {
                                d = set;
                            }
                        } else if (t60Var != null) {
                            dValueOf = Double.valueOf(t60Var.l.a.e);
                            d = dValueOf;
                        } else {
                            d = set;
                        }
                        d2 = zunVar.e;
                        if (n030Var.k() == vok.Imperial) {
                            DecimalFormat decimalFormat5 = new DecimalFormat();
                            decimalFormat5.setMinimumFractionDigits(1);
                            decimalFormat5.setMaximumFractionDigits(1);
                            Unit unit3 = Unit.a;
                            String str19 = decimalFormat5.format(n3l.j(d2));
                            str19.getClass();
                            uoyVarE = dpy.e(R.string.distance_miles_label, new apy(str19));
                            i3 = 1;
                        } else {
                            DecimalFormat decimalFormat6 = new DecimalFormat();
                            decimalFormat6.setMaximumFractionDigits(0);
                            Unit unit4 = Unit.a;
                            String str110 = decimalFormat6.format(n3l.i(d2));
                            str110.getClass();
                            i3 = 1;
                            uoyVarE = dpy.e(R.string.distance_kilometers_label, new apy(str110));
                        }
                        uoy uoyVar2 = uoyVarE;
                        i4 = ssn.a[k600.Companion.parseFromRating(i7).ordinal()];
                        if (i4 != i3) {
                            bpyVar = new bpy(R.string.trail_difficulty_easy);
                        } else if (i4 != 2) {
                            bpyVar = new bpy(R.string.trail_difficulty_medium);
                        } else if (i4 != 3) {
                            bpyVar = new bpy(R.string.trail_difficulty_hard);
                        } else {
                            if (i4 == 4) {
                                k530.a();
                                return set;
                            }
                            bpyVar = new bpy(R.string.trail_difficulty_strenuous);
                        }
                        bpy bpyVar3 = bpyVar;
                        sf9 sf9VarE2 = sm30.E(Integer.valueOf(i7));
                        if (t60Var != null) {
                            j6 = t60Var.f.b;
                        } else {
                            j6 = zunVar.a;
                        }
                        boolean zContains2 = setQ0.contains(Long.valueOf(j6));
                        if (t60Var != null) {
                            j7 = t60Var.f.d;
                        } else {
                            j7 = 0;
                        }
                        yhzVar = new yhz(j113, d, str18, uoyVar2, bpyVar3, sf9VarE2, str2, zContains2, j7, c6xVar2, false, false, null, 31744);
                    } else {
                        arrayList2 = arrayList2;
                        yhzVar = set;
                    }
                    long j114 = mnnVar.c;
                    if (vieVar != null) {
                        double d7 = vieVar.b;
                        DecimalFormat decimalFormat7 = new DecimalFormat();
                        decimalFormat7.setMaximumFractionDigits(5);
                        String str111 = decimalFormat7.format(d7);
                        double d8 = vieVar.c;
                        DecimalFormat decimalFormat8 = new DecimalFormat();
                        decimalFormat8.setMaximumFractionDigits(5);
                        strO = d6e.o(str111, ", ", decimalFormat8.format(d8));
                    } else {
                        strO = set;
                    }
                    if (vieVar != null) {
                        n3lVar = vieVar.d;
                    } else {
                        n3lVar = set;
                    }
                    String str112 = new SimpleDateFormat("MMMM dd, yyyy", Locale.getDefault()).format(new Date(j114));
                    String str113 = new SimpleDateFormat("hh:mm a", Locale.getDefault()).format(new Date(j114));
                    if (n030Var.k() == vok.Metric) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    arrayList2 = arrayList2;
                    arrayList2.add(new ltn(yhzVar, strO, n3lVar, str112, str113, z2));
                }
                arrayList2.add(new jtn(new isn(htnVar, (byte) 1)));
                if (list2.size() == 1) {
                    z = true;
                    gsoVar = set;
                } else {
                    it2 = list2.iterator();
                    i = 0;
                    while (true) {
                        if (it2.hasNext()) {
                            i = -1;
                            break;
                        }
                        if (((uun) it2.next()).a == j3) {
                            break;
                            break;
                        }
                        i++;
                    }
                    z = true;
                    int i8 = i + 1;
                    size = list2.size();
                    if (size > 5) {
                        i2 = 5;
                    } else {
                        i2 = size;
                    }
                    gsoVar = new gso(i8, i2, R.plurals.x_out_of_y_results, false);
                }
                arrayList3 = arrayList2;
                e6xVar2 = e6xVar;
                if (e6xVar2.k(obj2, new ytn(j, file, arrayList3, gsoVar, qsnVar2.f, str, 624))) {
                    ofy ofyVar2 = htnVar.p.a;
                    tfj.i(ofyVar2.a(), "ObservationPerformanceLogger", "Loading/Backend process end process", set, 12);
                    ofyVar2.c(zqn.LoadingFlow);
                    xvnVar = htnVar.i;
                    j4 = qsnVar2.a;
                    j5 = qsnVar2.b;
                    resultEntryPoint = qsnVar2.d;
                    this.m = set;
                    this.i = set;
                    this.k = set;
                    this.l = set;
                    this.j = (byte) 3;
                    obj3 = vo6Var;
                    if (xvnVar.g(j4, j5, resultEntryPoint, this) == obj3) {
                        return obj3;
                    }
                    return Unit.a;
                }
                e6xVar = e6xVar2;
                set2 = set;
                vo6Var = vo6Var;
            }
        }
        return vo6Var;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0071 A[Catch: all -> 0x0035, TryCatch #0 {all -> 0x0035, blocks: (B:13:0x0031, B:24:0x0068, B:26:0x0071, B:27:0x007d, B:29:0x0081, B:30:0x0088, B:31:0x0089, B:32:0x008e, B:21:0x004c), top: B:48:0x0011 }] */
    /* JADX WARN: Code duplicated, block: B:27:0x007d A[Catch: all -> 0x0035, TryCatch #0 {all -> 0x0035, blocks: (B:13:0x0031, B:24:0x0068, B:26:0x0071, B:27:0x007d, B:29:0x0081, B:30:0x0088, B:31:0x0089, B:32:0x008e, B:21:0x004c), top: B:48:0x0011 }] */
    /* JADX WARN: Code duplicated, block: B:29:0x0081 A[Catch: all -> 0x0035, TryCatch #0 {all -> 0x0035, blocks: (B:13:0x0031, B:24:0x0068, B:26:0x0071, B:27:0x007d, B:29:0x0081, B:30:0x0088, B:31:0x0089, B:32:0x008e, B:21:0x004c), top: B:48:0x0011 }] */
    /* JADX WARN: Code duplicated, block: B:31:0x0089 A[Catch: all -> 0x0035, TryCatch #0 {all -> 0x0035, blocks: (B:13:0x0031, B:24:0x0068, B:26:0x0071, B:27:0x007d, B:29:0x0081, B:30:0x0088, B:31:0x0089, B:32:0x008e, B:21:0x004c), top: B:48:0x0011 }] */
    /* JADX WARN: Code duplicated, block: B:36:0x009c  */
    /* JADX WARN: Code duplicated, block: B:39:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:41:0x00c3 A[PHI: r12
  0x00c3: PHI (r12v4 java.lang.Object) = (r12v3 java.lang.Object), (r12v6 java.lang.Object) binds: [B:35:0x009a, B:40:0x00c2] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:43:0x00c9  */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00d5, code lost:
    
        if (r1.emit(defpackage.dno.a, r11) == r2) goto L45;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final java.lang.Object l(java.lang.Object r12) {
        /*
            Method dump skipped, instruction units count: 219
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zz0.l(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:31:0x00b9 A[Catch: all -> 0x00d5, TryCatch #1 {, blocks: (B:29:0x00b1, B:31:0x00b9, B:32:0x00c2), top: B:59:0x00b1 }] */
    /* JADX WARN: Code duplicated, block: B:41:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:45:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:49:0x0111  */
    /* JADX WARN: Code duplicated, block: B:59:0x00b1 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    private final Object m(Object obj) {
        qcw qcwVar;
        szs szsVar;
        x1p x1pVarA;
        oil oilVar;
        tto ttoVar;
        qcw qcwVar2;
        pl40 pl40Var;
        h9 h9Var;
        tto ttoVar2;
        oil oilVar2;
        qcw qcwVar3;
        mil milVar;
        tto ttoVar3;
        c1j c1jVarI;
        sto stoVar = (sto) this.n;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        byte b = this.j;
        Continuation continuation = null;
        try {
            if (b != 0) {
                if (b == 1) {
                    oilVar = (oil) this.l;
                    ttoVar = (tto) this.k;
                    szsVar = (szs) this.i;
                    qcwVar = (qcw) this.m;
                    hzg.W(obj);
                } else {
                    if (b == 2) {
                        qcwVar2 = (qcw) this.m;
                        hzg.W(obj);
                        ttoVar2 = stoVar.l;
                        oilVar2 = ttoVar2.a;
                        this.m = qcwVar2;
                        this.i = ttoVar2;
                        this.k = oilVar2;
                        this.j = (byte) 3;
                        if (oilVar2.a(this) != vo6Var) {
                            qcwVar3 = qcwVar2;
                            milVar = oilVar2;
                            ttoVar3 = ttoVar2;
                        }
                        return vo6Var;
                    }
                    if (b != 3) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    milVar = (mil) this.k;
                    ttoVar3 = (tto) this.i;
                    qcwVar3 = (qcw) this.m;
                    hzg.W(obj);
                }
                try {
                    c1jVarI = ttoVar3.b.m.i(h1j.REFRESH);
                    milVar.c(null);
                    if (!(c1jVarI instanceof z0j)) {
                        stoVar.m(qcwVar3);
                    }
                    return Unit.a;
                } catch (Throwable th) {
                    milVar.c(null);
                    throw th;
                }
            }
            hzg.W(obj);
            qcwVar = (qcw) this.m;
            if (!stoVar.j.compareAndSet(false, true)) {
                k530.f("Attempt to collect twice from pageEventFlow, which is an illegal operation. Did you forget to call Flow<PagingData<*>>.cachedIn(coroutineScope)?");
                return null;
            }
            ln1.f0(qcwVar, null, null, new xko((Object) stoVar, (Object) qcwVar, continuation, (byte) 4), 3);
            sm3 sm3VarI = ut3.I(0, null, null, 6);
            ln1.f0(qcwVar, null, null, new xko((Object) stoVar, (Object) sm3VarI, continuation, (byte) 5), 3);
            ln1.f0(qcwVar, null, null, new qcm(sm3VarI, stoVar, continuation, (byte) 20), 3);
            szsVar = stoVar.f;
            if (szsVar == null) {
                this.m = qcwVar;
                this.i = null;
                this.k = null;
                this.l = null;
                this.j = (byte) 2;
                if (stoVar.c(this) != vo6Var) {
                    qcwVar2 = qcwVar;
                    ttoVar2 = stoVar.l;
                    oilVar2 = ttoVar2.a;
                    this.m = qcwVar2;
                    this.i = ttoVar2;
                    this.k = oilVar2;
                    this.j = (byte) 3;
                    if (oilVar2.a(this) != vo6Var) {
                        qcwVar3 = qcwVar2;
                        milVar = oilVar2;
                        ttoVar3 = ttoVar2;
                        c1jVarI = ttoVar3.b.m.i(h1j.REFRESH);
                        milVar.c(null);
                        if (!(c1jVarI instanceof z0j)) {
                            stoVar.m(qcwVar3);
                        }
                        return Unit.a;
                    }
                }
            } else {
                x1pVarA = stoVar.g;
                if (x1pVarA == null) {
                    tto ttoVar4 = stoVar.l;
                    oilVar = ttoVar4.a;
                    this.m = qcwVar;
                    this.i = szsVar;
                    this.k = ttoVar4;
                    this.l = oilVar;
                    this.j = (byte) 1;
                    if (oilVar.a(this) != vo6Var) {
                        ttoVar = ttoVar4;
                    }
                } else {
                    szsVar.getClass();
                    pl40Var = szsVar.c;
                    synchronized (((iyu) pl40Var.c)) {
                        h9Var = (h9) pl40Var.e;
                        if (h9Var.d) {
                            h9Var.d = false;
                            szsVar.c(szsVar.c, h1j.REFRESH, x1pVarA);
                        }
                        Unit unit = Unit.a;
                        ((e6x) pl40Var.d).m(null, ((h9) pl40Var.e).b());
                    }
                    this.m = qcwVar;
                    this.i = null;
                    this.k = null;
                    this.l = null;
                    this.j = (byte) 2;
                    if (stoVar.c(this) != vo6Var) {
                        qcwVar2 = qcwVar;
                        ttoVar2 = stoVar.l;
                        oilVar2 = ttoVar2.a;
                        this.m = qcwVar2;
                        this.i = ttoVar2;
                        this.k = oilVar2;
                        this.j = (byte) 3;
                        if (oilVar2.a(this) != vo6Var) {
                            qcwVar3 = qcwVar2;
                            milVar = oilVar2;
                            ttoVar3 = ttoVar2;
                            c1jVarI = ttoVar3.b.m.i(h1j.REFRESH);
                            milVar.c(null);
                            if (!(c1jVarI instanceof z0j)) {
                                stoVar.m(qcwVar3);
                            }
                            return Unit.a;
                        }
                    }
                }
            }
            return vo6Var;
            x1pVarA = ttoVar.b.a(null);
            oilVar.c(null);
            szsVar.getClass();
            pl40Var = szsVar.c;
            synchronized (((iyu) pl40Var.c)) {
                h9Var = (h9) pl40Var.e;
                if (h9Var.d) {
                    h9Var.d = false;
                    szsVar.c(szsVar.c, h1j.REFRESH, x1pVarA);
                }
                Unit unit2 = Unit.a;
                ((e6x) pl40Var.d).m(null, ((h9) pl40Var.e).b());
                this.m = qcwVar;
                this.i = null;
                this.k = null;
                this.l = null;
                this.j = (byte) 2;
                if (stoVar.c(this) != vo6Var) {
                    qcwVar2 = qcwVar;
                    ttoVar2 = stoVar.l;
                    oilVar2 = ttoVar2.a;
                    this.m = qcwVar2;
                    this.i = ttoVar2;
                    this.k = oilVar2;
                    this.j = (byte) 3;
                    if (oilVar2.a(this) != vo6Var) {
                        qcwVar3 = qcwVar2;
                        milVar = oilVar2;
                        ttoVar3 = ttoVar2;
                        c1jVarI = ttoVar3.b.m.i(h1j.REFRESH);
                        milVar.c(null);
                        if (!(c1jVarI instanceof z0j)) {
                            stoVar.m(qcwVar3);
                        }
                        return Unit.a;
                    }
                }
                return vo6Var;
            }
        } catch (Throwable th2) {
            oilVar.c(null);
            throw th2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:52:0x00e2  */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x00fa, code lost:
    
        if (r0.H(defpackage.x3t.b, r19) == r5) goto L54;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final java.lang.Object o(java.lang.Object r20) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 256
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zz0.o(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:41:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:43:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:45:0x00df  */
    /* JADX WARN: Code duplicated, block: B:50:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:51:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:54:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:56:0x0100  */
    /* JADX WARN: Code duplicated, block: B:57:0x0103  */
    /* JADX WARN: Code duplicated, block: B:59:0x0113  */
    /* JADX WARN: Code duplicated, block: B:60:0x0115  */
    /* JADX WARN: Code duplicated, block: B:65:0x0122  */
    /* JADX WARN: Code duplicated, block: B:69:0x012e  */
    /* JADX WARN: Code duplicated, block: B:71:0x0136  */
    /* JADX WARN: Code duplicated, block: B:76:0x0178  */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x0181, code lost:
    
        if (r3.B0(r24) == r4) goto L78;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final java.lang.Object p(java.lang.Object r25) {
        /*
            Method dump skipped, instruction units count: 399
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zz0.p(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x007c, code lost:
    
        if (r0.f(r2, r9) == r4) goto L20;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final java.lang.Object q(java.lang.Object r10) {
        /*
            r9 = this;
            java.lang.Object r0 = r9.m
            hb1 r0 = (defpackage.hb1) r0
            java.lang.Object r1 = r9.n
            uhl r1 = (defpackage.uhl) r1
            java.lang.Object r2 = r9.k
            ndv r2 = (defpackage.ndv) r2
            java.lang.Object r3 = r9.i
            to6 r3 = (defpackage.to6) r3
            vo6 r4 = defpackage.vo6.COROUTINE_SUSPENDED
            byte r5 = r9.j
            r6 = 2
            r7 = 1
            r8 = 0
            if (r5 == 0) goto L2b
            if (r5 == r7) goto L27
            if (r5 != r6) goto L21
            defpackage.hzg.W(r10)
            goto L7f
        L21:
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.k530.f(r9)
            return r8
        L27:
            defpackage.hzg.W(r10)
            goto L6c
        L2b:
            defpackage.hzg.W(r10)
            ndv r10 = defpackage.ndv.c
            boolean r10 = r2.equals(r10)
            if (r10 != 0) goto L84
            java.lang.Object r10 = r1.getValue()
            java.lang.Boolean r10 = (java.lang.Boolean) r10
            boolean r10 = r10.booleanValue()
            java.lang.Object r5 = r9.l
            hb1 r5 = (defpackage.hb1) r5
            if (r10 == 0) goto L59
            pdv r9 = new pdv
            r10 = 0
            r9.<init>(r5, r2, r8, r10)
            r10 = 3
            defpackage.ln1.f0(r3, r8, r8, r9, r10)
            pdv r9 = new pdv
            r9.<init>(r0, r2, r8, r7)
            defpackage.ln1.f0(r3, r8, r8, r9, r10)
            goto L84
        L59:
            int r10 = r2.a
            float r10 = (float) r10
            java.lang.Float r3 = new java.lang.Float
            r3.<init>(r10)
            r9.i = r8
            r9.j = r7
            java.lang.Object r10 = r5.f(r3, r9)
            if (r10 != r4) goto L6c
            goto L7e
        L6c:
            int r10 = r2.b
            float r10 = (float) r10
            java.lang.Float r2 = new java.lang.Float
            r2.<init>(r10)
            r9.i = r8
            r9.j = r6
            java.lang.Object r9 = r0.f(r2, r9)
            if (r9 != r4) goto L7f
        L7e:
            return r4
        L7f:
            java.lang.Boolean r9 = java.lang.Boolean.TRUE
            r1.setValue(r9)
        L84:
            kotlin.Unit r9 = kotlin.Unit.a
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zz0.q(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:43:0x00ba, code lost:
    
        if (r15 == r6) goto L44;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final java.lang.Object s(java.lang.Object r15) {
        /*
            Method dump skipped, instruction units count: 297
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zz0.s(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0082  */
    /* JADX WARN: Code duplicated, block: B:25:0x0083 A[Catch: all -> 0x0026, PHI: r2 r5 r7 r8
  0x0083: PHI (r2v3 java.lang.Object) = (r2v2 java.lang.Object), (r2v7 java.lang.Object) binds: [B:23:0x0080, B:15:0x003d] A[DONT_GENERATE, DONT_INLINE]
  0x0083: PHI (r5v7 ??) = (r5v12 ??), (r5v13 ??) binds: [B:23:0x0080, B:15:0x003d] A[DONT_GENERATE, DONT_INLINE]
  0x0083: PHI (r7v4 ??) = (r7v9 ??), (r7v10 ??) binds: [B:23:0x0080, B:15:0x003d] A[DONT_GENERATE, DONT_INLINE]
  0x0083: PHI (r8v3 add) = (r8v2 add), (r8v7 add) binds: [B:23:0x0080, B:15:0x003d] A[DONT_GENERATE, DONT_INLINE], TryCatch #1 {all -> 0x0026, blocks: (B:15:0x003d, B:25:0x0083, B:22:0x0072, B:27:0x008d, B:8:0x0022), top: B:44:0x000c }] */
    /* JADX WARN: Code duplicated, block: B:27:0x008d A[Catch: all -> 0x0026, TRY_LEAVE, TryCatch #1 {all -> 0x0026, blocks: (B:15:0x003d, B:25:0x0083, B:22:0x0072, B:27:0x008d, B:8:0x0022), top: B:44:0x000c }] */
    /* JADX WARN: Code duplicated, block: B:30:0x009e  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v2, types: [zpw] */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v12 */
    /* JADX WARN: Type inference failed for: r5v13 */
    /* JADX WARN: Type inference failed for: r5v14 */
    /* JADX WARN: Type inference failed for: r5v15 */
    /* JADX WARN: Type inference failed for: r5v16 */
    /* JADX WARN: Type inference failed for: r5v2, types: [ch4] */
    /* JADX WARN: Type inference failed for: r5v3 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6, types: [d3s, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v7, types: [ch4, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v1, types: [ymg] */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v12 */
    /* JADX WARN: Type inference failed for: r7v13 */
    /* JADX WARN: Type inference failed for: r7v14 */
    /* JADX WARN: Type inference failed for: r7v2, types: [java.lang.Object, ymg] */
    /* JADX WARN: Type inference failed for: r7v3, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v4, types: [java.lang.Object, ymg] */
    /* JADX WARN: Type inference failed for: r7v9 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x008b -> B:22:0x0072). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:30:0x009e -> B:22:0x0072). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private final java.lang.Object t(java.lang.Object r11) {
        /*
            r10 = this;
            java.lang.Object r0 = r10.n
            kotlin.jvm.functions.Function0 r0 = (kotlin.jvm.functions.Function0) r0
            vo6 r1 = defpackage.vo6.COROUTINE_SUSPENDED
            byte r2 = r10.j
            r3 = 3
            r4 = 2
            r5 = 1
            r6 = 0
            if (r2 == 0) goto L41
            if (r2 == r5) goto L14
            if (r2 == r4) goto L2f
            if (r2 != r3) goto L29
        L14:
            java.lang.Object r2 = r10.l
            java.lang.Object r5 = r10.k
            ch4 r5 = (defpackage.ch4) r5
            java.lang.Object r7 = r10.i
            ymg r7 = (defpackage.ymg) r7
            java.lang.Object r8 = r10.m
            add r8 = (defpackage.add) r8
            defpackage.hzg.W(r11)     // Catch: java.lang.Throwable -> L26
            goto L72
        L26:
            r10 = move-exception
            goto La2
        L29:
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.k530.f(r10)
            return r6
        L2f:
            java.lang.Object r2 = r10.l
            java.lang.Object r5 = r10.k
            ch4 r5 = (defpackage.ch4) r5
            java.lang.Object r7 = r10.i
            ymg r7 = (defpackage.ymg) r7
            java.lang.Object r8 = r10.m
            add r8 = (defpackage.add) r8
            defpackage.hzg.W(r11)     // Catch: java.lang.Throwable -> L26
            goto L83
        L41:
            defpackage.hzg.W(r11)
            java.lang.Object r11 = r10.m
            r8 = r11
            add r8 = (defpackage.add) r8
            ymg r7 = new ymg
            r11 = 24
            r7.<init>(r11)
            mgw r11 = new mgw
            r11.<init>()
            r7.c = r11
            r11 = 6
            sm3 r11 = defpackage.ut3.I(r5, r6, r6, r11)
            java.lang.Object r2 = r7.y(r11, r0)     // Catch: java.lang.Throwable -> La0
            r10.m = r8     // Catch: java.lang.Throwable -> La0
            r10.i = r7     // Catch: java.lang.Throwable -> La0
            r10.k = r11     // Catch: java.lang.Throwable -> La0
            r10.l = r2     // Catch: java.lang.Throwable -> La0
            r10.j = r5     // Catch: java.lang.Throwable -> La0
            java.lang.Object r5 = r8.emit(r2, r10)     // Catch: java.lang.Throwable -> La0
            if (r5 != r1) goto L71
            goto L9d
        L71:
            r5 = r11
        L72:
            r10.m = r8     // Catch: java.lang.Throwable -> L26
            r10.i = r7     // Catch: java.lang.Throwable -> L26
            r10.k = r5     // Catch: java.lang.Throwable -> L26
            r10.l = r2     // Catch: java.lang.Throwable -> L26
            r10.j = r4     // Catch: java.lang.Throwable -> L26
            java.lang.Object r11 = r5.receive(r10)     // Catch: java.lang.Throwable -> L26
            if (r11 != r1) goto L83
            goto L9d
        L83:
            java.lang.Object r11 = r7.y(r5, r0)     // Catch: java.lang.Throwable -> L26
            boolean r9 = kotlin.jvm.internal.Intrinsics.f(r11, r2)     // Catch: java.lang.Throwable -> L26
            if (r9 != 0) goto L72
            r10.m = r8     // Catch: java.lang.Throwable -> L26
            r10.i = r7     // Catch: java.lang.Throwable -> L26
            r10.k = r5     // Catch: java.lang.Throwable -> L26
            r10.l = r11     // Catch: java.lang.Throwable -> L26
            r10.j = r3     // Catch: java.lang.Throwable -> L26
            java.lang.Object r2 = r8.emit(r11, r10)     // Catch: java.lang.Throwable -> L26
            if (r2 != r1) goto L9e
        L9d:
            return r1
        L9e:
            r2 = r11
            goto L72
        La0:
            r10 = move-exception
            r5 = r11
        La2:
            java.lang.Object r11 = r7.c
            zpw r11 = (defpackage.zpw) r11
            if (r11 == 0) goto Lab
            r11.e(r5)
        Lab:
            java.lang.Object r11 = r7.c
            zpw r11 = (defpackage.zpw) r11
            if (r11 == 0) goto Lb2
            goto Lb7
        Lb2:
            java.lang.String r0 = "Called dispose on a manager that has been disposed of"
            defpackage.fyq.b(r0)
        Lb7:
            r11.c()
            r7.c = r6
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zz0.t(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:17:0x004d  */
    /* JADX WARN: Code duplicated, block: B:18:0x0057  */
    /* JADX WARN: Code duplicated, block: B:22:0x0069  */
    /* JADX WARN: Code duplicated, block: B:25:0x0092  */
    /* JADX WARN: Code duplicated, block: B:27:0x0095  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x0069 -> B:7:0x0022). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private final java.lang.Object u(java.lang.Object r15) {
        /*
            r14 = this;
            java.lang.Object r0 = r14.n
            t1x r0 = (defpackage.t1x) r0
            vo6 r1 = defpackage.vo6.COROUTINE_SUSPENDED
            byte r2 = r14.j
            r3 = 0
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L2e
            if (r2 == r5) goto L2a
            if (r2 != r4) goto L24
            java.lang.Object r0 = r14.m
            java.lang.Object r2 = r14.l
            t1x r2 = (defpackage.t1x) r2
            java.lang.Object r5 = r14.k
            e6x r5 = (defpackage.e6x) r5
            java.lang.Object r6 = r14.i
            tfg r6 = (defpackage.tfg) r6
            defpackage.hzg.W(r15)
        L22:
            r8 = r6
            goto L6e
        L24:
            java.lang.String r14 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.k530.f(r14)
            return r3
        L2a:
            defpackage.hzg.W(r15)
            goto L3a
        L2e:
            defpackage.hzg.W(r15)
            r14.j = r5
            java.lang.Object r15 = r0.B6(r14)
            if (r15 != r1) goto L3a
            goto L68
        L3a:
            tfg r15 = (defpackage.tfg) r15
            e6x r2 = r0.i
            r6 = r15
            r5 = r2
        L40:
            java.lang.Object r15 = r5.getValue()
            r2 = r15
            u1x r2 = (defpackage.u1x) r2
            skd r2 = r0.e
            java.lang.Long r7 = r0.g
            if (r7 == 0) goto L57
            long r7 = r7.longValue()
            s30 r9 = new s30
            r9.<init>(r7)
            goto L58
        L57:
            r9 = r3
        L58:
            r14.i = r6
            r14.k = r5
            r14.l = r0
            r14.m = r15
            r14.j = r4
            java.lang.Object r2 = r2.w(r9, r14)
            if (r2 != r1) goto L69
        L68:
            return r1
        L69:
            r8 = r0
            r0 = r15
            r15 = r2
            r2 = r8
            goto L22
        L6e:
            java.util.Collection r15 = (java.util.Collection) r15
            tfg r15 = defpackage.isg.c0(r15)
            u1x r13 = new u1x
            k3w r6 = new k3w
            tjf r7 = defpackage.u1x.c
            java.util.List r9 = r15.b
            int r9 = r9.size()
            r11 = 1058642330(0x3f19999a, float:0.6)
            r12 = 120(0x78, float:1.68E-43)
            r10 = 0
            r6.<init>(r7, r8, r9, r10, r11, r12)
            r13.<init>(r15, r6)
            boolean r15 = r5.k(r0, r13)
            if (r15 == 0) goto L95
            kotlin.Unit r14 = kotlin.Unit.a
            return r14
        L95:
            r0 = r2
            r6 = r8
            goto L40
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zz0.u(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x007e, code lost:
    
        if (r10 == r2) goto L22;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final java.lang.Object w(java.lang.Object r10) throws java.lang.Throwable {
        /*
            r9 = this;
            java.lang.Object r0 = r9.n
            f2w r0 = (defpackage.f2w) r0
            java.lang.Object r1 = r9.m
            to6 r1 = (defpackage.to6) r1
            vo6 r2 = defpackage.vo6.COROUTINE_SUSPENDED
            byte r3 = r9.j
            jc30 r4 = defpackage.jc30.a
            r5 = 2
            r6 = 1
            r7 = 0
            if (r3 == 0) goto L3c
            if (r3 == r6) goto L34
            if (r3 != r5) goto L2e
            java.lang.Object r0 = r9.l
            vhl r0 = (defpackage.vhl) r0
            java.lang.Object r1 = r9.k
            f2w r1 = (defpackage.f2w) r1
            java.lang.Object r9 = r9.i
            e6x r9 = (defpackage.e6x) r9
            to6 r9 = (defpackage.to6) r9
            defpackage.hzg.W(r10)     // Catch: java.lang.Throwable -> L2c
            r8 = r1
            r1 = r0
            r0 = r8
            goto L81
        L2c:
            r9 = move-exception
            goto L93
        L2e:
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.k530.f(r9)
            return r7
        L34:
            java.lang.Object r1 = r9.i
            e6x r1 = (defpackage.e6x) r1
            defpackage.hzg.W(r10)
            goto L5b
        L3c:
            defpackage.hzg.W(r10)
            java.lang.Object r10 = r0.g
            e6x r10 = (defpackage.e6x) r10
            java.lang.Object r3 = r0.e
            qf4 r3 = (defpackage.qf4) r3
            r9.m = r1
            r9.i = r10
            r9.j = r6
            hgc r1 = r3.a
            ggc r3 = defpackage.ggc.YearInReview
            java.lang.Object r1 = r1.b(r3, r9)
            if (r1 != r2) goto L58
            goto L80
        L58:
            r8 = r1
            r1 = r10
            r10 = r8
        L5b:
            java.lang.Boolean r10 = (java.lang.Boolean) r10
            boolean r10 = r10.booleanValue()
            if (r10 == 0) goto Lb0
            ect r10 = defpackage.gct.c     // Catch: java.lang.Throwable -> L91
            java.lang.Object r10 = r0.f     // Catch: java.lang.Throwable -> L91
            io6 r10 = (defpackage.io6) r10     // Catch: java.lang.Throwable -> L91
            j5z r3 = new j5z     // Catch: java.lang.Throwable -> L91
            r6 = 18
            r3.<init>(r0, r7, r6)     // Catch: java.lang.Throwable -> L91
            r9.m = r7     // Catch: java.lang.Throwable -> L91
            r9.i = r7     // Catch: java.lang.Throwable -> L91
            r9.k = r0     // Catch: java.lang.Throwable -> L91
            r9.l = r1     // Catch: java.lang.Throwable -> L91
            r9.j = r5     // Catch: java.lang.Throwable -> L91
            java.lang.Object r10 = defpackage.ln1.K0(r10, r3, r9)     // Catch: java.lang.Throwable -> L91
            if (r10 != r2) goto L81
        L80:
            return r2
        L81:
            gc30 r10 = (defpackage.gc30) r10     // Catch: java.lang.Throwable -> L91
            java.lang.Object r9 = r0.d     // Catch: java.lang.Throwable -> L91
            nc30 r9 = (defpackage.nc30) r9     // Catch: java.lang.Throwable -> L91
            r9.getClass()     // Catch: java.lang.Throwable -> L91
            lc30 r9 = defpackage.nc30.a(r10)     // Catch: java.lang.Throwable -> L91
            ect r10 = defpackage.gct.c     // Catch: java.lang.Throwable -> L91
            goto L9c
        L91:
            r9 = move-exception
            r0 = r1
        L93:
            ect r10 = defpackage.gct.c
            fct r10 = new fct
            r10.<init>(r9)
            r9 = r10
            r1 = r0
        L9c:
            java.lang.Throwable r10 = defpackage.gct.b(r9)
            if (r10 == 0) goto La8
            boolean r0 = r10 instanceof java.util.concurrent.CancellationException
            if (r0 != 0) goto La7
            goto La8
        La7:
            throw r10
        La8:
            boolean r10 = r9 instanceof defpackage.fct
            if (r10 == 0) goto Lad
            goto Lae
        Lad:
            r4 = r9
        Lae:
            lc30 r4 = (defpackage.lc30) r4
        Lb0:
            e6x r1 = (defpackage.e6x) r1
            r1.getClass()
            r1.m(r7, r4)
            kotlin.Unit r9 = kotlin.Unit.a
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zz0.w(java.lang.Object):java.lang.Object");
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        Object obj2 = this.n;
        switch (b) {
            case 0:
                return new zz0((b01) this.k, continuation, (b01) this.l, (String) this.m, (ec3) obj2);
            case 1:
                return new zz0(this.m, obj2, continuation, (byte) 1);
            case 2:
                return new zz0((yq7) this.i, (ArrayList) this.k, (bfl) this.l, (List) this.m, (br7) obj2, continuation);
            case 3:
                zz0 zz0Var = new zz0(this.k, this.l, this.m, obj2, continuation, (byte) 3);
                zz0Var.i = obj;
                return zz0Var;
            case 4:
                return new zz0(this.m, obj2, continuation, (byte) 4);
            case 5:
                return new zz0(obj2, continuation, (byte) 5);
            case 6:
                return new zz0(obj2, continuation, (byte) 6);
            case 7:
                return new zz0((ArrayList) this.l, (tsk) obj2, continuation);
            case 8:
                zz0 zz0Var2 = new zz0(this.k, this.l, this.m, obj2, continuation, (byte) 8);
                zz0Var2.i = obj;
                return zz0Var2;
            case 9:
                zz0 zz0Var3 = new zz0(this.k, this.l, this.m, obj2, continuation, (byte) 9);
                zz0Var3.i = obj;
                return zz0Var3;
            case 10:
                zz0 zz0Var4 = new zz0(this.m, obj2, continuation, (byte) 10);
                zz0Var4.l = obj;
                return zz0Var4;
            case 11:
                return new zz0(this.l, this.m, obj2, continuation, (byte) 11);
            case 12:
                return new zz0(this.m, obj2, continuation, (byte) 12);
            case 13:
                return new zz0((htn) this.m, (rsn) obj2, continuation, HttpConstants.CR);
            case 14:
                zz0 zz0Var5 = new zz0(obj2, continuation, (byte) 14);
                zz0Var5.m = obj;
                return zz0Var5;
            case 15:
                zz0 zz0Var6 = new zz0(continuation, (ipo) this.l, (fa00) this.m, (ZonedDateTime) obj2);
                zz0Var6.k = obj;
                return zz0Var6;
            case 16:
                zz0 zz0Var7 = new zz0(obj2, continuation, (byte) 16);
                zz0Var7.m = obj;
                return zz0Var7;
            case 17:
                zz0 zz0Var8 = new zz0(this.l, this.m, obj2, continuation, (byte) 17);
                zz0Var8.k = obj;
                return zz0Var8;
            case 18:
                return new zz0(this.l, this.m, obj2, continuation, (byte) 18);
            case 19:
                return new zz0(this.l, this.m, obj2, continuation, (byte) 19);
            case 20:
                zz0 zz0Var9 = new zz0(this.k, this.l, this.m, obj2, continuation, (byte) 20);
                zz0Var9.i = obj;
                return zz0Var9;
            case 21:
                return new zz0(this.k, this.l, this.m, obj2, continuation, (byte) 21);
            case 22:
                zz0 zz0Var10 = new zz0(obj2, continuation, (byte) 22);
                zz0Var10.m = obj;
                return zz0Var10;
            case 23:
                return new zz0(obj2, continuation, (byte) 23);
            case 24:
                zz0 zz0Var11 = new zz0(obj2, continuation, (byte) 24);
                zz0Var11.m = obj;
                return zz0Var11;
            default:
                zz0 zz0Var12 = new zz0(obj2, continuation, (byte) 25);
                zz0Var12.m = obj;
                return zz0Var12;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.h) {
            case 0:
                return ((zz0) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 1:
                return ((zz0) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 2:
                return ((zz0) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 3:
                return ((zz0) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 4:
                return ((zz0) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 5:
                return ((zz0) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 6:
                return ((zz0) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 7:
                return ((zz0) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 8:
                return ((zz0) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 9:
                return ((zz0) create((ycd) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 10:
                return ((zz0) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 11:
                return ((zz0) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 12:
                return ((zz0) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 13:
                return ((zz0) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 14:
                return ((zz0) create((Pair) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 15:
                return ((zz0) create((add) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 16:
                return ((zz0) create((qcw) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 17:
                return ((zz0) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 18:
                return ((zz0) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 19:
                return ((zz0) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 20:
                return ((zz0) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 21:
                return ((zz0) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 22:
                return ((zz0) create((add) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 23:
                return ((zz0) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 24:
                return ((zz0) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            default:
                return ((zz0) create((add) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
        }
    }

    /* JADX WARN: Code duplicated, block: B:116:0x020e  */
    /* JADX WARN: Code duplicated, block: B:119:0x0225  */
    /* JADX WARN: Code duplicated, block: B:123:0x0246  */
    /* JADX WARN: Code duplicated, block: B:138:0x02b0 A[PHI: r3 r4 r5
  0x02b0: PHI (r3v49 java.util.List) = (r3v48 java.util.List), (r3v77 java.util.List) binds: [B:175:0x041a, B:137:0x029f] A[DONT_GENERATE, DONT_INLINE]
  0x02b0: PHI (r4v30 java.util.List) = (r4v29 java.util.List), (r4v43 java.util.List) binds: [B:175:0x041a, B:137:0x029f] A[DONT_GENERATE, DONT_INLINE]
  0x02b0: PHI (r5v35 ??) = (r5v34 ??), (r5v53 ??) binds: [B:175:0x041a, B:137:0x029f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:168:0x03db  */
    /* JADX WARN: Code duplicated, block: B:174:0x0403 A[LOOP:8: B:172:0x03fd->B:174:0x0403, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:180:0x042f  */
    /* JADX WARN: Code duplicated, block: B:182:0x043e  */
    /* JADX WARN: Code duplicated, block: B:187:0x0461  */
    /* JADX WARN: Code duplicated, block: B:189:0x0471  */
    /* JADX WARN: Code duplicated, block: B:194:0x04d9 A[LOOP:4: B:192:0x04d3->B:194:0x04d9, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:198:0x051a  */
    /* JADX WARN: Code duplicated, block: B:203:0x0539  */
    /* JADX WARN: Code duplicated, block: B:204:0x053b  */
    /* JADX WARN: Code duplicated, block: B:207:0x0546  */
    /* JADX WARN: Code duplicated, block: B:210:0x0558  */
    /* JADX WARN: Code duplicated, block: B:215:0x0564  */
    /* JADX WARN: Code duplicated, block: B:216:0x0567  */
    /* JADX WARN: Code duplicated, block: B:219:0x056c  */
    /* JADX WARN: Code duplicated, block: B:222:0x058f  */
    /* JADX WARN: Code duplicated, block: B:226:0x059d A[LOOP:1: B:224:0x0597->B:226:0x059d, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:252:0x0677  */
    /* JADX WARN: Code duplicated, block: B:254:0x067b  */
    /* JADX WARN: Code duplicated, block: B:255:0x0680  */
    /* JADX WARN: Code duplicated, block: B:257:0x0684  */
    /* JADX WARN: Code duplicated, block: B:268:0x06b8  */
    /* JADX WARN: Code duplicated, block: B:270:0x06bc  */
    /* JADX WARN: Code duplicated, block: B:271:0x06c1  */
    /* JADX WARN: Code duplicated, block: B:273:0x06c5  */
    /* JADX WARN: Code duplicated, block: B:305:0x078f  */
    /* JADX WARN: Code duplicated, block: B:308:0x079f  */
    /* JADX WARN: Code duplicated, block: B:311:0x07b4 A[PHI: r0 r6 r10
  0x07b4: PHI (r0v91 java.lang.Object) = (r0v76 java.lang.Object), (r0v98 java.lang.Object) binds: [B:309:0x07b1, B:235:0x05ec] A[DONT_GENERATE, DONT_INLINE]
  0x07b4: PHI (r6v43 dki) = (r6v39 dki), (r6v44 dki) binds: [B:309:0x07b1, B:235:0x05ec] A[DONT_GENERATE, DONT_INLINE]
  0x07b4: PHI (r10v18 kotlin.coroutines.Continuation) = (r10v15 kotlin.coroutines.Continuation), (r10v19 kotlin.coroutines.Continuation) binds: [B:309:0x07b1, B:235:0x05ec] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:495:0x0446 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:498:0x0473 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:501:0x052b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:503:0x0514 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:508:0x03ec A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:510:0x03d5 A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v46, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r3v47 */
    /* JADX WARN: Type inference failed for: r3v74 */
    /* JADX WARN: Type inference failed for: r4v26, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r4v27 */
    /* JADX WARN: Type inference failed for: r4v39 */
    /* JADX WARN: Type inference failed for: r5v34, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r5v35 */
    /* JADX WARN: Type inference failed for: r5v53 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:123:0x0246 -> B:114:0x0208). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // defpackage.x23
    public final java.lang.Object invokeSuspend(java.lang.Object r31) {
        /*
            Method dump skipped, instruction units count: 2966
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zz0.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zz0(b01 b01Var, Continuation continuation, b01 b01Var2, String str, ec3 ec3Var) {
        super(2, continuation);
        this.h = (byte) 0;
        this.k = b01Var;
        this.l = b01Var2;
        this.m = str;
        this.n = ec3Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ zz0(Object obj, Object obj2, Object obj3, Object obj4, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.k = obj;
        this.l = obj2;
        this.m = obj3;
        this.n = obj4;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ zz0(Object obj, Object obj2, Object obj3, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.l = obj;
        this.m = obj2;
        this.n = obj3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ zz0(Object obj, Object obj2, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.m = obj;
        this.n = obj2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ zz0(Object obj, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.n = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zz0(ArrayList arrayList, tsk tskVar, Continuation continuation) {
        super(2, continuation);
        this.h = (byte) 7;
        this.l = arrayList;
        this.n = tskVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zz0(Continuation continuation, ipo ipoVar, fa00 fa00Var, ZonedDateTime zonedDateTime) {
        super(2, continuation);
        this.h = (byte) 15;
        this.l = ipoVar;
        this.m = fa00Var;
        this.n = zonedDateTime;
    }
}
