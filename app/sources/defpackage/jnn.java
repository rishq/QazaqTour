package defpackage;

import ch.qos.logback.classic.Level;
import com.qazaqtour.qazaqtour.util.network.ExecuteNetworkCall$ResponseFailureException;
import com.qazaqtour.qazaqtour.util.network.NetworkDisconnectedException;
import com.qazaqtour.observations.data.models.NoObservationAssetException;
import com.qazaqtour.observations.data.models.NoSuggestionObservationException;
import com.qazaqtour.observations.data.models.UnidentifiableObservationException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.TimeoutCancellationException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class jnn implements dsn {
    public final kha a;
    public final yza b;
    public final dc8 c;
    public final io6 d;
    public final qon e;
    public final mq50 f;
    public final ofy g;

    public jnn(kha khaVar, yza yzaVar, dc8 dc8Var, io6 io6Var, qon qonVar, mq50 mq50Var, ofy ofyVar) {
        khaVar.getClass();
        yzaVar.getClass();
        dc8Var.getClass();
        io6Var.getClass();
        qonVar.getClass();
        ofyVar.getClass();
        this.a = khaVar;
        this.b = yzaVar;
        this.c = dc8Var;
        this.d = io6Var;
        this.e = qonVar;
        this.f = mq50Var;
        this.g = ofyVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0057, code lost:
    
        if (e(r0) == r1) goto L24;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(defpackage.yk6 r7) {
        /*
            r6 = this;
            boolean r0 = r7 instanceof defpackage.hmn
            if (r0 == 0) goto L13
            r0 = r7
            hmn r0 = (defpackage.hmn) r0
            int r1 = r0.j
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.j = r1
            goto L18
        L13:
            hmn r0 = new hmn
            r0.<init>(r6, r7)
        L18:
            java.lang.Object r7 = r0.h
            vo6 r1 = defpackage.vo6.COROUTINE_SUSPENDED
            int r2 = r0.j
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L35
            if (r2 == r4) goto L31
            if (r2 != r3) goto L2a
            defpackage.hzg.W(r7)
            goto L5a
        L2a:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.k530.f(r6)
            r6 = 0
            return r6
        L31:
            defpackage.hzg.W(r7)
            goto L51
        L35:
            defpackage.hzg.W(r7)
            r0.j = r4
            dc8 r7 = r6.c
            bvt r7 = r7.a
            xb8 r2 = new xb8
            r5 = 4
            r2.<init>(r5)
            r5 = 0
            java.lang.Object r7 = defpackage.khg.z0(r7, r5, r4, r2, r0)
            if (r7 != r1) goto L4c
            goto L4e
        L4c:
            kotlin.Unit r7 = kotlin.Unit.a
        L4e:
            if (r7 != r1) goto L51
            goto L59
        L51:
            r0.j = r3
            java.lang.Object r6 = r6.e(r0)
            if (r6 != r1) goto L5a
        L59:
            return r1
        L5a:
            kotlin.Unit r6 = kotlin.Unit.a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jnn.a(yk6):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:26:0x006a  */
    /* JADX WARN: Code duplicated, block: B:31:0x007a  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0074, code lost:
    
        if (q(r9, r0) == r1) goto L28;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object b(defpackage.yk6 r9) {
        /*
            r8 = this;
            boolean r0 = r9 instanceof defpackage.imn
            if (r0 == 0) goto L13
            r0 = r9
            imn r0 = (defpackage.imn) r0
            int r1 = r0.j
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.j = r1
            goto L18
        L13:
            imn r0 = new imn
            r0.<init>(r8, r9)
        L18:
            java.lang.Object r9 = r0.h
            vo6 r1 = defpackage.vo6.COROUTINE_SUSPENDED
            int r2 = r0.j
            r3 = 0
            r4 = 3
            r5 = 2
            r6 = 1
            if (r2 == 0) goto L3c
            if (r2 == r6) goto L38
            if (r2 == r5) goto L34
            if (r2 != r4) goto L2e
            defpackage.hzg.W(r9)
            goto L77
        L2e:
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.k530.f(r8)
            return r3
        L34:
            defpackage.hzg.W(r9)
            goto L64
        L38:
            defpackage.hzg.W(r9)
            goto L52
        L3c:
            defpackage.hzg.W(r9)
            r0.j = r6
            dc8 r9 = r8.c
            bvt r9 = r9.a
            xb8 r2 = new xb8
            r2.<init>(r4)
            r7 = 0
            java.lang.Object r9 = defpackage.khg.z0(r9, r7, r6, r2, r0)
            if (r9 != r1) goto L52
            goto L76
        L52:
            r0.j = r5
            ka4 r9 = new ka4
            r2 = 20
            r9.<init>(r8, r2, r3, r3)
            io6 r2 = r8.d
            java.lang.Object r9 = defpackage.ln1.K0(r2, r9, r0)
            if (r9 != r1) goto L64
            goto L76
        L64:
            csn r9 = (defpackage.csn) r9
            boolean r2 = r9 instanceof defpackage.bsn
            if (r2 == 0) goto L7a
            bsn r9 = (defpackage.bsn) r9
            java.util.List r9 = r9.a
            r0.j = r4
            java.lang.Object r8 = r8.q(r9, r0)
            if (r8 != r1) goto L77
        L76:
            return r1
        L77:
            kotlin.Unit r8 = kotlin.Unit.a
            return r8
        L7a:
            kotlin.Unit r8 = kotlin.Unit.a
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jnn.b(yk6):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object c(long j, yk6 yk6Var) {
        kmn kmnVar;
        if (yk6Var instanceof kmn) {
            kmnVar = (kmn) yk6Var;
            int i = kmnVar.j;
            if ((i & Level.ALL_INT) != 0) {
                kmnVar.j = i - Level.ALL_INT;
            } else {
                kmnVar = new kmn(this, yk6Var);
            }
        } else {
            kmnVar = new kmn(this, yk6Var);
        }
        Object obj = kmnVar.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = kmnVar.j;
        if (i2 == 0) {
            hzg.W(obj);
            kmnVar.j = 1;
            if (khg.z0(this.c.a, false, true, new n9(j, (byte) 20), kmnVar) == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(obj);
        }
        return Unit.a;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0016  */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0074, code lost:
    
        if (c(r2, r6) == r7) goto L25;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object d(long r13, long r15, defpackage.yk6 r17) {
        /*
            r12 = this;
            r0 = r17
            boolean r2 = r0 instanceof defpackage.lmn
            if (r2 == 0) goto L16
            r2 = r0
            lmn r2 = (defpackage.lmn) r2
            int r3 = r2.l
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            r5 = r3 & r4
            if (r5 == 0) goto L16
            int r3 = r3 - r4
            r2.l = r3
        L14:
            r6 = r2
            goto L1c
        L16:
            lmn r2 = new lmn
            r2.<init>(r12, r0)
            goto L14
        L1c:
            java.lang.Object r0 = r6.j
            vo6 r7 = defpackage.vo6.COROUTINE_SUSPENDED
            int r2 = r6.l
            r8 = 2
            r9 = 1
            if (r2 == 0) goto L44
            if (r2 == r9) goto L35
            if (r2 != r8) goto L2e
            defpackage.hzg.W(r0)
            goto L77
        L2e:
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.k530.f(r0)
            r0 = 0
            return r0
        L35:
            long r2 = r6.i
            long r4 = r6.h
            defpackage.hzg.W(r0)
            gct r0 = (defpackage.gct) r0
            java.lang.Object r0 = r0.b
            r10 = r4
            r4 = r2
            r2 = r10
            goto L62
        L44:
            defpackage.hzg.W(r0)
            ii1 r0 = new ii1
            r5 = 22
            r4 = 0
            r1 = r12
            r2 = r15
            r0.<init>(r1, r2, r4, r5)
            r6.h = r13
            r4 = r15
            r6.i = r4
            r6.l = r9
            yza r9 = r12.b
            java.lang.Object r0 = r9.b(r0, r6)
            if (r0 != r7) goto L61
            goto L76
        L61:
            r2 = r13
        L62:
            java.lang.Throwable r9 = defpackage.gct.b(r0)
            if (r9 != 0) goto L7a
            kotlin.Unit r0 = (kotlin.Unit) r0
            r6.h = r2
            r6.i = r4
            r6.l = r8
            java.lang.Object r0 = r12.c(r2, r6)
            if (r0 != r7) goto L77
        L76:
            return r7
        L77:
            trn r0 = defpackage.trn.a
            return r0
        L7a:
            boolean r0 = r9 instanceof com.qazaqtour.qazaqtour.util.network.NetworkDisconnectedException
            if (r0 == 0) goto L81
            srn r0 = defpackage.srn.a
            return r0
        L81:
            rrn r0 = new rrn
            r0.<init>(r9)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jnn.d(long, long, yk6):java.lang.Object");
    }

    public final Object e(yk6 yk6Var) {
        Object objZ0 = khg.z0(this.c.a, false, true, new ub8(fra.Observation.getId(), (byte) 12), yk6Var);
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        if (objZ0 != vo6Var) {
            objZ0 = Unit.a;
        }
        return objZ0 == vo6Var ? objZ0 : Unit.a;
    }

    public final dbe f() {
        dc8 dc8Var = this.c;
        return new dbe(mwr.F(dc8Var.a, true, new String[]{"table_observation_suggestion_image", "table_observation_suggestion", "table_observation"}, new tb8(dc8Var, (byte) 2)), (byte) 1);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object g(yk6 yk6Var) {
        omn omnVar;
        if (yk6Var instanceof omn) {
            omnVar = (omn) yk6Var;
            int i = omnVar.j;
            if ((i & Level.ALL_INT) != 0) {
                omnVar.j = i - Level.ALL_INT;
            } else {
                omnVar = new omn(this, yk6Var);
            }
        } else {
            omnVar = new omn(this, yk6Var);
        }
        Object objZ0 = omnVar.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = omnVar.j;
        try {
            if (i2 == 0) {
                hzg.W(objZ0);
                dc8 dc8Var = this.c;
                omnVar.j = 1;
                objZ0 = khg.z0(dc8Var.a, true, true, new tb8(dc8Var, (byte) 5), omnVar);
                if (objZ0 == vo6Var) {
                    return vo6Var;
                }
            } else {
                if (i2 != 1) {
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                hzg.W(objZ0);
            }
            Iterable iterable = (Iterable) objZ0;
            ArrayList arrayList = new ArrayList(jz4.q(10, iterable));
            Iterator it = iterable.iterator();
            while (it.hasNext()) {
                arrayList.add(dl5.N((d8h) it.next()));
            }
            return new bsn(arrayList, null);
        } catch (Exception e) {
            return t(e);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object h(yk6 yk6Var) {
        pmn pmnVar;
        if (yk6Var instanceof pmn) {
            pmnVar = (pmn) yk6Var;
            int i = pmnVar.j;
            if ((i & Level.ALL_INT) != 0) {
                pmnVar.j = i - Level.ALL_INT;
            } else {
                pmnVar = new pmn(this, yk6Var);
            }
        } else {
            pmnVar = new pmn(this, yk6Var);
        }
        Object objZ0 = pmnVar.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = pmnVar.j;
        try {
            if (i2 == 0) {
                hzg.W(objZ0);
                dc8 dc8Var = this.c;
                pmnVar.j = 1;
                objZ0 = khg.z0(dc8Var.a, true, true, new tb8(dc8Var, (byte) 4), pmnVar);
                if (objZ0 == vo6Var) {
                    return vo6Var;
                }
            } else {
                if (i2 != 1) {
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                hzg.W(objZ0);
            }
            Iterable iterable = (Iterable) objZ0;
            ArrayList arrayList = new ArrayList(jz4.q(10, iterable));
            Iterator it = iterable.iterator();
            while (it.hasNext()) {
                arrayList.add(dl5.N((d8h) it.next()));
            }
            return new bsn(arrayList, null);
        } catch (Exception e) {
            return t(e);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object i(int i, String str, yk6 yk6Var) {
        qmn qmnVar;
        Object objA;
        if (yk6Var instanceof qmn) {
            qmnVar = (qmn) yk6Var;
            int i2 = qmnVar.j;
            if ((i2 & Level.ALL_INT) != 0) {
                qmnVar.j = i2 - Level.ALL_INT;
            } else {
                qmnVar = new qmn(this, yk6Var);
            }
        } else {
            qmnVar = new qmn(this, yk6Var);
        }
        Object obj = qmnVar.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i3 = qmnVar.j;
        Continuation continuation = null;
        if (i3 == 0) {
            hzg.W(obj);
            rmn rmnVar = new rmn(this, i, str, null);
            nm9 nm9Var = new nm9(2, continuation, (byte) 29);
            qmnVar.j = 1;
            objA = this.b.a(rmnVar, nm9Var, qmnVar);
            if (objA == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i3 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(obj);
            objA = ((gct) obj).b;
        }
        Throwable thB = gct.b(objA);
        if (thB != null) {
            return t(thB);
        }
        Pair pair = (Pair) objA;
        return new bsn((List) pair.b, (String) pair.c);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object j(long j, yk6 yk6Var) {
        smn smnVar;
        if (yk6Var instanceof smn) {
            smnVar = (smn) yk6Var;
            int i = smnVar.j;
            if ((i & Level.ALL_INT) != 0) {
                smnVar.j = i - Level.ALL_INT;
            } else {
                smnVar = new smn(this, yk6Var);
            }
        } else {
            smnVar = new smn(this, yk6Var);
        }
        Object objI = smnVar.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = smnVar.j;
        if (i2 == 0) {
            hzg.W(objI);
            smnVar.j = 1;
            objI = this.c.I(j, smnVar);
            if (objI == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(objI);
        }
        d8h d8hVar = (d8h) objI;
        if (d8hVar != null) {
            return dl5.N(d8hVar);
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object k(long j, yk6 yk6Var) {
        tmn tmnVar;
        if (yk6Var instanceof tmn) {
            tmnVar = (tmn) yk6Var;
            int i = tmnVar.j;
            if ((i & Level.ALL_INT) != 0) {
                tmnVar.j = i - Level.ALL_INT;
            } else {
                tmnVar = new tmn(this, yk6Var);
            }
        } else {
            tmnVar = new tmn(this, yk6Var);
        }
        Object objZ0 = tmnVar.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = tmnVar.j;
        if (i2 == 0) {
            hzg.W(objZ0);
            tmnVar.j = 1;
            dc8 dc8Var = this.c;
            objZ0 = khg.z0(dc8Var.a, true, true, new nb8(j, dc8Var, (byte) 4), tmnVar);
            if (objZ0 == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(objZ0);
        }
        d8h d8hVar = (d8h) objZ0;
        if (d8hVar != null) {
            return dl5.N(d8hVar);
        }
        return null;
    }

    public final dbe l() {
        return new dbe(mwr.F(this.c.a, false, new String[]{"table_observation_stats"}, new tt7((byte) 26)), (byte) 2);
    }

    public final dbe m(final long j) {
        final dc8 dc8Var = this.c;
        return new dbe(mwr.F(dc8Var.a, true, new String[]{"table_observation_suggestion_image", "table_observation_suggestion", "table_observation"}, new Function1(j, dc8Var) { // from class: mb8
            public final /* synthetic */ byte b;
            public final /* synthetic */ dc8 c;

            /* JADX WARN: Type inference failed for: r1v1, types: [byte, int] */
            {
                this.b = (int) j;
                this.c = dc8Var;
            }

            /* JADX WARN: Code duplicated, block: B:110:0x0277 A[SYNTHETIC] */
            /* JADX WARN: Code duplicated, block: B:67:0x01a1 A[Catch: all -> 0x00aa, TryCatch #0 {all -> 0x00aa, blocks: (B:3:0x0015, B:4:0x0088, B:6:0x008e, B:8:0x009a, B:13:0x00b0, B:14:0x00bf, B:16:0x00c5, B:20:0x00dc, B:24:0x00eb, B:28:0x00fe, B:30:0x0104, B:32:0x010a, B:34:0x0110, B:36:0x0116, B:38:0x011e, B:40:0x0126, B:42:0x012e, B:44:0x0136, B:55:0x0178, B:57:0x0182, B:59:0x0188, B:61:0x018e, B:63:0x0194, B:72:0x01d6, B:74:0x01dc, B:76:0x01e2, B:86:0x0210, B:87:0x0219, B:89:0x021f, B:94:0x022f, B:95:0x0244, B:97:0x0255, B:98:0x0277, B:99:0x027e, B:81:0x01ed, B:85:0x0208, B:84:0x01fe, B:67:0x01a1, B:71:0x01c4, B:70:0x01b6, B:27:0x00f8, B:23:0x00e5, B:19:0x00d2), top: B:104:0x0015 }] */
            /* JADX WARN: Code duplicated, block: B:69:0x01af  */
            /* JADX WARN: Code duplicated, block: B:70:0x01b6 A[Catch: all -> 0x00aa, TryCatch #0 {all -> 0x00aa, blocks: (B:3:0x0015, B:4:0x0088, B:6:0x008e, B:8:0x009a, B:13:0x00b0, B:14:0x00bf, B:16:0x00c5, B:20:0x00dc, B:24:0x00eb, B:28:0x00fe, B:30:0x0104, B:32:0x010a, B:34:0x0110, B:36:0x0116, B:38:0x011e, B:40:0x0126, B:42:0x012e, B:44:0x0136, B:55:0x0178, B:57:0x0182, B:59:0x0188, B:61:0x018e, B:63:0x0194, B:72:0x01d6, B:74:0x01dc, B:76:0x01e2, B:86:0x0210, B:87:0x0219, B:89:0x021f, B:94:0x022f, B:95:0x0244, B:97:0x0255, B:98:0x0277, B:99:0x027e, B:81:0x01ed, B:85:0x0208, B:84:0x01fe, B:67:0x01a1, B:71:0x01c4, B:70:0x01b6, B:27:0x00f8, B:23:0x00e5, B:19:0x00d2), top: B:104:0x0015 }] */
            /* JADX WARN: Code duplicated, block: B:81:0x01ed A[Catch: all -> 0x00aa, TryCatch #0 {all -> 0x00aa, blocks: (B:3:0x0015, B:4:0x0088, B:6:0x008e, B:8:0x009a, B:13:0x00b0, B:14:0x00bf, B:16:0x00c5, B:20:0x00dc, B:24:0x00eb, B:28:0x00fe, B:30:0x0104, B:32:0x010a, B:34:0x0110, B:36:0x0116, B:38:0x011e, B:40:0x0126, B:42:0x012e, B:44:0x0136, B:55:0x0178, B:57:0x0182, B:59:0x0188, B:61:0x018e, B:63:0x0194, B:72:0x01d6, B:74:0x01dc, B:76:0x01e2, B:86:0x0210, B:87:0x0219, B:89:0x021f, B:94:0x022f, B:95:0x0244, B:97:0x0255, B:98:0x0277, B:99:0x027e, B:81:0x01ed, B:85:0x0208, B:84:0x01fe, B:67:0x01a1, B:71:0x01c4, B:70:0x01b6, B:27:0x00f8, B:23:0x00e5, B:19:0x00d2), top: B:104:0x0015 }] */
            /* JADX WARN: Code duplicated, block: B:83:0x01fb  */
            /* JADX WARN: Code duplicated, block: B:84:0x01fe A[Catch: all -> 0x00aa, TryCatch #0 {all -> 0x00aa, blocks: (B:3:0x0015, B:4:0x0088, B:6:0x008e, B:8:0x009a, B:13:0x00b0, B:14:0x00bf, B:16:0x00c5, B:20:0x00dc, B:24:0x00eb, B:28:0x00fe, B:30:0x0104, B:32:0x010a, B:34:0x0110, B:36:0x0116, B:38:0x011e, B:40:0x0126, B:42:0x012e, B:44:0x0136, B:55:0x0178, B:57:0x0182, B:59:0x0188, B:61:0x018e, B:63:0x0194, B:72:0x01d6, B:74:0x01dc, B:76:0x01e2, B:86:0x0210, B:87:0x0219, B:89:0x021f, B:94:0x022f, B:95:0x0244, B:97:0x0255, B:98:0x0277, B:99:0x027e, B:81:0x01ed, B:85:0x0208, B:84:0x01fe, B:67:0x01a1, B:71:0x01c4, B:70:0x01b6, B:27:0x00f8, B:23:0x00e5, B:19:0x00d2), top: B:104:0x0015 }] */
            /* JADX WARN: Code duplicated, block: B:89:0x021f A[Catch: all -> 0x00aa, TryCatch #0 {all -> 0x00aa, blocks: (B:3:0x0015, B:4:0x0088, B:6:0x008e, B:8:0x009a, B:13:0x00b0, B:14:0x00bf, B:16:0x00c5, B:20:0x00dc, B:24:0x00eb, B:28:0x00fe, B:30:0x0104, B:32:0x010a, B:34:0x0110, B:36:0x0116, B:38:0x011e, B:40:0x0126, B:42:0x012e, B:44:0x0136, B:55:0x0178, B:57:0x0182, B:59:0x0188, B:61:0x018e, B:63:0x0194, B:72:0x01d6, B:74:0x01dc, B:76:0x01e2, B:86:0x0210, B:87:0x0219, B:89:0x021f, B:94:0x022f, B:95:0x0244, B:97:0x0255, B:98:0x0277, B:99:0x027e, B:81:0x01ed, B:85:0x0208, B:84:0x01fe, B:67:0x01a1, B:71:0x01c4, B:70:0x01b6, B:27:0x00f8, B:23:0x00e5, B:19:0x00d2), top: B:104:0x0015 }] */
            /* JADX WARN: Code duplicated, block: B:91:0x0227  */
            /* JADX WARN: Code duplicated, block: B:92:0x0228  */
            /* JADX WARN: Code duplicated, block: B:93:0x022d  */
            /* JADX WARN: Code duplicated, block: B:97:0x0255 A[Catch: all -> 0x00aa, LOOP:1: B:14:0x00bf->B:97:0x0255, LOOP_END, TryCatch #0 {all -> 0x00aa, blocks: (B:3:0x0015, B:4:0x0088, B:6:0x008e, B:8:0x009a, B:13:0x00b0, B:14:0x00bf, B:16:0x00c5, B:20:0x00dc, B:24:0x00eb, B:28:0x00fe, B:30:0x0104, B:32:0x010a, B:34:0x0110, B:36:0x0116, B:38:0x011e, B:40:0x0126, B:42:0x012e, B:44:0x0136, B:55:0x0178, B:57:0x0182, B:59:0x0188, B:61:0x018e, B:63:0x0194, B:72:0x01d6, B:74:0x01dc, B:76:0x01e2, B:86:0x0210, B:87:0x0219, B:89:0x021f, B:94:0x022f, B:95:0x0244, B:97:0x0255, B:98:0x0277, B:99:0x027e, B:81:0x01ed, B:85:0x0208, B:84:0x01fe, B:67:0x01a1, B:71:0x01c4, B:70:0x01b6, B:27:0x00f8, B:23:0x00e5, B:19:0x00d2), top: B:104:0x0015 }] */
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) throws Exception {
                int i;
                int i2;
                int i3;
                int i4;
                int i5;
                int i6;
                jqa jqaVar;
                int i7;
                kqa kqaVar;
                nqa nqaVar;
                Object objC;
                Double dValueOf;
                mqa mqaVar;
                Double dValueOf2;
                iqa iqaVar;
                long j2 = this.b;
                dc8 dc8Var2 = this.c;
                ofu ofuVar = (ofu) obj;
                ofuVar.getClass();
                ufu ufuVarI1 = ofuVar.i1("\n                SELECT * FROM table_observation\n                ORDER BY datetime_millis DESC\n                LIMIT ?\n            ");
                try {
                    ufuVarI1.p(1, j2);
                    int iG = syi.G(ufuVarI1, "local_id");
                    int iG2 = syi.G(ufuVarI1, "canonical_id");
                    int iG3 = syi.G(ufuVarI1, "default_name");
                    int iG4 = syi.G(ufuVarI1, "image_file_name");
                    int iG5 = syi.G(ufuVarI1, "image_file_name_compressed");
                    int iG6 = syi.G(ufuVarI1, "datetime_millis");
                    int iG7 = syi.G(ufuVarI1, "trail_id");
                    int iG8 = syi.G(ufuVarI1, "name");
                    int iG9 = syi.G(ufuVarI1, "rating");
                    int iG10 = syi.G(ufuVarI1, "difficulty");
                    int iG11 = syi.G(ufuVarI1, "distance_meters");
                    int iG12 = syi.G(ufuVarI1, "latitude");
                    int iG13 = syi.G(ufuVarI1, "longitude");
                    int iG14 = syi.G(ufuVarI1, "elevation");
                    int iG15 = syi.G(ufuVarI1, "created_at_millis");
                    int iG16 = syi.G(ufuVarI1, "status");
                    int i8 = iG12;
                    qjj qjjVar = new qjj((Object) null);
                    while (ufuVarI1.g1()) {
                        iG11 = iG11;
                        long j3 = ufuVarI1.getLong(iG);
                        if (!qjjVar.b(j3)) {
                            qjjVar.g(j3, new ArrayList());
                            iG10 = iG10;
                        }
                    }
                    int i9 = iG10;
                    int i10 = iG11;
                    ufuVarI1.reset();
                    dc8Var2.k(ofuVar, qjjVar);
                    ArrayList arrayList = new ArrayList();
                    while (ufuVarI1.g1()) {
                        long j4 = ufuVarI1.getLong(iG);
                        Long lValueOf = ufuVarI1.isNull(iG2) ? null : Long.valueOf(ufuVarI1.getLong(iG2));
                        String strQ0 = ufuVarI1.isNull(iG3) ? null : ufuVarI1.Q0(iG3);
                        String strQ1 = ufuVarI1.Q0(iG4);
                        String strQ2 = ufuVarI1.isNull(iG5) ? null : ufuVarI1.Q0(iG5);
                        if (ufuVarI1.isNull(iG6) && ufuVarI1.isNull(iG7) && ufuVarI1.isNull(iG8) && ufuVarI1.isNull(iG9)) {
                            i4 = i9;
                            if (ufuVarI1.isNull(i4)) {
                                i3 = i10;
                                if (ufuVarI1.isNull(i3)) {
                                    i2 = i8;
                                    if (ufuVarI1.isNull(i2)) {
                                        i = iG13;
                                        if (ufuVarI1.isNull(i)) {
                                            iG2 = iG2;
                                            i5 = iG14;
                                            if (ufuVarI1.isNull(i5)) {
                                                i6 = i5;
                                                iG5 = iG5;
                                                iG6 = iG6;
                                                jqaVar = null;
                                            } else {
                                                long j5 = ufuVarI1.getLong(iG6);
                                                if (!ufuVarI1.isNull(iG7) && ufuVarI1.isNull(iG8) && ufuVarI1.isNull(iG9) && ufuVarI1.isNull(i4) && ufuVarI1.isNull(i3)) {
                                                    iG5 = iG5;
                                                    iG6 = iG6;
                                                    mqaVar = null;
                                                } else {
                                                    long j6 = ufuVarI1.getLong(iG7);
                                                    String strQ3 = ufuVarI1.Q0(iG8);
                                                    if (ufuVarI1.isNull(iG9)) {
                                                        dValueOf = null;
                                                    } else {
                                                        dValueOf = Double.valueOf(ufuVarI1.getDouble(iG9));
                                                    }
                                                    mqaVar = new mqa(j6, strQ3, dValueOf, (int) ufuVarI1.getLong(i4), ufuVarI1.getDouble(i3));
                                                }
                                                if (!ufuVarI1.isNull(i2) && ufuVarI1.isNull(i) && ufuVarI1.isNull(i5)) {
                                                    iqaVar = null;
                                                } else {
                                                    double d = ufuVarI1.getDouble(i2);
                                                    double d2 = ufuVarI1.getDouble(i);
                                                    if (ufuVarI1.isNull(i5)) {
                                                        dValueOf2 = null;
                                                    } else {
                                                        dValueOf2 = Double.valueOf(ufuVarI1.getDouble(i5));
                                                    }
                                                    iqaVar = new iqa(d, d2, dValueOf2);
                                                }
                                                i6 = i5;
                                                jqaVar = new jqa(mqaVar, iqaVar, j5);
                                            }
                                        }
                                        iG15 = iG15;
                                        if (ufuVarI1.isNull(iG15)) {
                                            i7 = iG16;
                                            if (!ufuVarI1.isNull(i7)) {
                                                kqaVar = null;
                                            }
                                            nqaVar = new nqa(j4, lValueOf, strQ0, strQ1, strQ2, jqaVar, kqaVar);
                                            objC = qjjVar.c(ufuVarI1.getLong(iG));
                                            if (objC != null) {
                                                throw new IllegalStateException("Required value was null.");
                                            }
                                            arrayList.add(new d8h(nqaVar, (List) objC));
                                            iG2 = iG2;
                                            iG16 = i7;
                                            iG13 = i;
                                            iG4 = iG4;
                                            iG5 = iG5;
                                            iG6 = iG6;
                                            iG3 = iG3;
                                            i9 = i4;
                                            i10 = i3;
                                            i8 = i2;
                                            iG14 = i6;
                                        } else {
                                            i7 = iG16;
                                        }
                                        kqaVar = new kqa(ufuVarI1.getLong(iG15), dc8.d(ufuVarI1.Q0(i7)));
                                        nqaVar = new nqa(j4, lValueOf, strQ0, strQ1, strQ2, jqaVar, kqaVar);
                                        objC = qjjVar.c(ufuVarI1.getLong(iG));
                                        if (objC != null) {
                                            throw new IllegalStateException("Required value was null.");
                                        }
                                        arrayList.add(new d8h(nqaVar, (List) objC));
                                        iG2 = iG2;
                                        iG16 = i7;
                                        iG13 = i;
                                        iG4 = iG4;
                                        iG5 = iG5;
                                        iG6 = iG6;
                                        iG3 = iG3;
                                        i9 = i4;
                                        i10 = i3;
                                        i8 = i2;
                                        iG14 = i6;
                                    } else {
                                        i = iG13;
                                    }
                                } else {
                                    i = iG13;
                                    i2 = i8;
                                }
                            } else {
                                i = iG13;
                                i2 = i8;
                                i3 = i10;
                            }
                        } else {
                            i = iG13;
                            i2 = i8;
                            i3 = i10;
                            i4 = i9;
                        }
                        i5 = iG14;
                        long j7 = ufuVarI1.getLong(iG6);
                        if (!ufuVarI1.isNull(iG7)) {
                            long j8 = ufuVarI1.getLong(iG7);
                            String strQ4 = ufuVarI1.Q0(iG8);
                            if (ufuVarI1.isNull(iG9)) {
                                dValueOf = null;
                            } else {
                                dValueOf = Double.valueOf(ufuVarI1.getDouble(iG9));
                            }
                            mqaVar = new mqa(j8, strQ4, dValueOf, (int) ufuVarI1.getLong(i4), ufuVarI1.getDouble(i3));
                        } else {
                            long j9 = ufuVarI1.getLong(iG7);
                            String strQ5 = ufuVarI1.Q0(iG8);
                            if (ufuVarI1.isNull(iG9)) {
                                dValueOf = null;
                            } else {
                                dValueOf = Double.valueOf(ufuVarI1.getDouble(iG9));
                            }
                            mqaVar = new mqa(j9, strQ5, dValueOf, (int) ufuVarI1.getLong(i4), ufuVarI1.getDouble(i3));
                        }
                        if (!ufuVarI1.isNull(i2)) {
                            double d3 = ufuVarI1.getDouble(i2);
                            double d4 = ufuVarI1.getDouble(i);
                            if (ufuVarI1.isNull(i5)) {
                                dValueOf2 = null;
                            } else {
                                dValueOf2 = Double.valueOf(ufuVarI1.getDouble(i5));
                            }
                            iqaVar = new iqa(d3, d4, dValueOf2);
                        } else {
                            double d5 = ufuVarI1.getDouble(i2);
                            double d6 = ufuVarI1.getDouble(i);
                            if (ufuVarI1.isNull(i5)) {
                                dValueOf2 = null;
                            } else {
                                dValueOf2 = Double.valueOf(ufuVarI1.getDouble(i5));
                            }
                            iqaVar = new iqa(d5, d6, dValueOf2);
                        }
                        i6 = i5;
                        jqaVar = new jqa(mqaVar, iqaVar, j7);
                        iG15 = iG15;
                        if (ufuVarI1.isNull(iG15)) {
                            i7 = iG16;
                            if (!ufuVarI1.isNull(i7)) {
                                kqaVar = null;
                            }
                            nqaVar = new nqa(j4, lValueOf, strQ0, strQ1, strQ2, jqaVar, kqaVar);
                            objC = qjjVar.c(ufuVarI1.getLong(iG));
                            if (objC != null) {
                                throw new IllegalStateException("Required value was null.");
                            }
                            arrayList.add(new d8h(nqaVar, (List) objC));
                            iG2 = iG2;
                            iG16 = i7;
                            iG13 = i;
                            iG4 = iG4;
                            iG5 = iG5;
                            iG6 = iG6;
                            iG3 = iG3;
                            i9 = i4;
                            i10 = i3;
                            i8 = i2;
                            iG14 = i6;
                        } else {
                            i7 = iG16;
                        }
                        kqaVar = new kqa(ufuVarI1.getLong(iG15), dc8.d(ufuVarI1.Q0(i7)));
                        nqaVar = new nqa(j4, lValueOf, strQ0, strQ1, strQ2, jqaVar, kqaVar);
                        objC = qjjVar.c(ufuVarI1.getLong(iG));
                        if (objC != null) {
                            throw new IllegalStateException("Required value was null.");
                        }
                        arrayList.add(new d8h(nqaVar, (List) objC));
                        iG2 = iG2;
                        iG16 = i7;
                        iG13 = i;
                        iG4 = iG4;
                        iG5 = iG5;
                        iG6 = iG6;
                        iG3 = iG3;
                        i9 = i4;
                        i10 = i3;
                        i8 = i2;
                        iG14 = i6;
                    }
                    ufuVarI1.close();
                    return arrayList;
                } catch (Throwable th) {
                    ufuVarI1.close();
                    throw th;
                }
            }
        }), (byte) 3);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object n(yk6 yk6Var) {
        ann annVar;
        if (yk6Var instanceof ann) {
            annVar = (ann) yk6Var;
            int i = annVar.j;
            if ((i & Level.ALL_INT) != 0) {
                annVar.j = i - Level.ALL_INT;
            } else {
                annVar = new ann(this, yk6Var);
            }
        } else {
            annVar = new ann(this, yk6Var);
        }
        Object objZ0 = annVar.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = annVar.j;
        if (i2 == 0) {
            hzg.W(objZ0);
            long id = fra.Observation.getId();
            annVar.j = 1;
            objZ0 = khg.z0(this.c.a, true, false, new n9(id, (byte) 22), annVar);
            if (objZ0 == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(objZ0);
        }
        gra graVar = (gra) objZ0;
        if (graVar == null) {
            return null;
        }
        return new lzs(graVar.a, graVar.c, graVar.b);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object o(yk6 yk6Var) {
        bnn bnnVar;
        if (yk6Var instanceof bnn) {
            bnnVar = (bnn) yk6Var;
            int i = bnnVar.j;
            if ((i & Level.ALL_INT) != 0) {
                bnnVar.j = i - Level.ALL_INT;
            } else {
                bnnVar = new bnn(this, yk6Var);
            }
        } else {
            bnnVar = new bnn(this, yk6Var);
        }
        Object objZ0 = bnnVar.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = bnnVar.j;
        try {
            if (i2 == 0) {
                hzg.W(objZ0);
                dc8 dc8Var = this.c;
                bnnVar.j = 1;
                objZ0 = khg.z0(dc8Var.a, true, true, new tb8(dc8Var, (byte) 0), bnnVar);
                if (objZ0 == vo6Var) {
                    return vo6Var;
                }
            } else {
                if (i2 != 1) {
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                hzg.W(objZ0);
            }
            Iterable iterable = (Iterable) objZ0;
            ArrayList arrayList = new ArrayList(jz4.q(10, iterable));
            Iterator it = iterable.iterator();
            while (it.hasNext()) {
                arrayList.add(dl5.N((d8h) it.next()));
            }
            return new bsn(arrayList, null);
        } catch (Exception e) {
            return t(e);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object p(yk6 yk6Var) {
        enn ennVar;
        if (yk6Var instanceof enn) {
            ennVar = (enn) yk6Var;
            int i = ennVar.j;
            if ((i & Level.ALL_INT) != 0) {
                ennVar.j = i - Level.ALL_INT;
            } else {
                ennVar = new enn(this, yk6Var);
            }
        } else {
            ennVar = new enn(this, yk6Var);
        }
        Object objF = ennVar.h;
        Object obj = vo6.COROUTINE_SUSPENDED;
        int i2 = ennVar.j;
        byte b = 1;
        if (i2 == 0) {
            hzg.W(objF);
            ennVar.j = 1;
            objF = f();
            if (objF == obj) {
                return obj;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(objF);
        }
        return new ycn((ycd) objF, b);
    }

    /* JADX WARN: Code duplicated, block: B:157:0x0195 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:158:0x019c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:159:? A[LOOP:0: B:42:0x0182->B:159:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:44:0x0188  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:142:0x04b1 -> B:143:0x04bb). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:149:0x04ea -> B:150:0x04f0). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:39:0x017b -> B:47:0x0195). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:43:0x0186 -> B:47:0x0195). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object q(java.util.List r38, defpackage.yk6 r39) {
        /*
            Method dump skipped, instruction units count: 1296
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jnn.q(java.util.List, yk6):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object r(String str, yk6 yk6Var) {
        hnn hnnVar;
        if (yk6Var instanceof hnn) {
            hnnVar = (hnn) yk6Var;
            int i = hnnVar.j;
            if ((i & Level.ALL_INT) != 0) {
                hnnVar.j = i - Level.ALL_INT;
            } else {
                hnnVar = new hnn(this, yk6Var);
            }
        } else {
            hnnVar = new hnn(this, yk6Var);
        }
        Object obj = hnnVar.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = hnnVar.j;
        if (i2 == 0) {
            hzg.W(obj);
            gra graVar = new gra(fra.Observation.getId(), System.currentTimeMillis(), str);
            hnnVar.j = 1;
            dc8 dc8Var = this.c;
            if (khg.z0(dc8Var.a, false, true, new ob8(dc8Var, graVar, (byte) 10), hnnVar) == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(obj);
        }
        return Unit.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object s(yk6 yk6Var) {
        inn innVar;
        if (yk6Var instanceof inn) {
            innVar = (inn) yk6Var;
            int i = innVar.j;
            if ((i & Level.ALL_INT) != 0) {
                innVar.j = i - Level.ALL_INT;
            } else {
                innVar = new inn(this, yk6Var);
            }
        } else {
            innVar = new inn(this, yk6Var);
        }
        Object obj = innVar.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = innVar.j;
        Continuation continuation = null;
        if (i2 == 0) {
            hzg.W(obj);
            hp2 hp2Var = new hp2((Object) this, continuation, (byte) 11);
            qcm qcmVar = new qcm(this, continuation, (byte) 14);
            innVar.j = 1;
            if (this.b.a(hp2Var, qcmVar, innVar) == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(obj);
            Object obj2 = ((gct) obj).b;
        }
        return Unit.a;
    }

    public final asn t(Throwable th) {
        if (th instanceof NoObservationAssetException) {
            return new xrn(th);
        }
        if ((th instanceof UnidentifiableObservationException) || (th instanceof NoSuggestionObservationException)) {
            return new zrn(th);
        }
        if (!(th instanceof ExecuteNetworkCall$ResponseFailureException)) {
            return ((th instanceof NetworkDisconnectedException) || (th instanceof TimeoutCancellationException)) ? new wrn(th) : new vrn(th);
        }
        int i = ((ExecuteNetworkCall$ResponseFailureException) th).b;
        if (i == 400) {
            tfj.h(this.g.a(), "ObservationDataRepository", "400 received when attempting to create an observation", th, null, luv.b(pfj.a), 8);
            return new vrn(th);
        }
        if (i != 402) {
            return (i == 502 || i == 556) ? new wrn(th) : new vrn(th);
        }
        return new yrn(th);
    }
}
