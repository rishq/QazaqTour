package defpackage;

import android.os.Build;
import android.util.Log;
import ch.qos.logback.classic.Level;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class sto {
    public final Object a;
    public final w1p b;
    public final o0p c;
    public final ku5 d;
    public final int e;
    public final szs f;
    public final x1p g;
    public final Function0 h;
    public final pxm i;
    public final AtomicBoolean j;
    public final sm3 k;
    public final tto l;
    public final n7h m;
    public final ced n;

    public sto(Object obj, w1p w1pVar, o0p o0pVar, ku5 ku5Var, int i, szs szsVar, x1p x1pVar, Function0 function0) {
        w1pVar.getClass();
        this.a = obj;
        this.b = w1pVar;
        this.c = o0pVar;
        this.d = ku5Var;
        this.e = i;
        this.f = szsVar;
        this.g = x1pVar;
        this.h = function0;
        this.i = new pxm((byte) 25);
        this.j = new AtomicBoolean(false);
        Continuation continuation = null;
        this.k = ut3.I(-2, null, null, 6);
        this.l = new tto(o0pVar);
        n7h n7hVarH = cn3.h();
        this.m = n7hVarH;
        this.n = new ced(pgj.R(new p1(n7hVarH, new zz0((Object) this, continuation, (byte) 16), continuation, (byte) 18)), new yz0((Object) this, continuation, (byte) 17));
    }

    public static String h(h1j h1jVar, Object obj, v1p v1pVar) {
        if (v1pVar == null) {
            return "End " + h1jVar + " with loadkey " + obj + ". Load CANCELLED.";
        }
        return "End " + h1jVar + " with loadKey " + obj + ". Returned " + v1pVar;
    }

    public final Object a(ced cedVar, h1j h1jVar, lwx lwxVar) {
        Continuation continuation = null;
        ycd ycdVarR = pgj.R(new gdd(cedVar, new gto(null, this, h1jVar), continuation, (byte) 1));
        d90 d90Var = new d90(h1jVar, continuation, (byte) 17);
        ycdVarR.getClass();
        Object objCollect = p45.r(new cgu(new gdd(ycdVarR, d90Var, continuation, (byte) 0)), -1).collect(new ybk((Object) this, (Object) h1jVar, (byte) 22), lwxVar);
        return objCollect == vo6.COROUTINE_SUSPENDED ? objCollect : Unit.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(yk6 yk6Var) {
        jto jtoVar;
        tto ttoVar;
        oil oilVar;
        if (yk6Var instanceof jto) {
            jtoVar = (jto) yk6Var;
            int i = jtoVar.l;
            if ((i & Level.ALL_INT) != 0) {
                jtoVar.l = i - Level.ALL_INT;
            } else {
                jtoVar = new jto(this, yk6Var);
            }
        } else {
            jtoVar = new jto(this, yk6Var);
        }
        Object obj = jtoVar.j;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = jtoVar.l;
        if (i2 == 0) {
            hzg.W(obj);
            tto ttoVar2 = this.l;
            oil oilVar2 = ttoVar2.a;
            jtoVar.h = ttoVar2;
            jtoVar.i = oilVar2;
            jtoVar.l = 1;
            if (oilVar2.a(jtoVar) == vo6Var) {
                return vo6Var;
            }
            ttoVar = ttoVar2;
            oilVar = oilVar2;
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            oilVar = jtoVar.i;
            ttoVar = jtoVar.h;
            hzg.W(obj);
        }
        try {
            return ttoVar.b.a((yn20) ((skd) this.i.b).d);
        } finally {
            oilVar.c(null);
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0200  */
    /* JADX WARN: Code duplicated, block: B:104:0x0209  */
    /* JADX WARN: Code duplicated, block: B:110:0x0219  */
    /* JADX WARN: Code duplicated, block: B:112:0x021d  */
    /* JADX WARN: Code duplicated, block: B:114:0x0221  */
    /* JADX WARN: Code duplicated, block: B:120:0x0244  */
    /* JADX WARN: Code duplicated, block: B:124:0x0263  */
    /* JADX WARN: Code duplicated, block: B:132:0x0272  */
    /* JADX WARN: Code duplicated, block: B:134:0x0276  */
    /* JADX WARN: Code duplicated, block: B:136:0x027a  */
    /* JADX WARN: Code duplicated, block: B:142:0x0295  */
    /* JADX WARN: Code duplicated, block: B:39:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:40:0x00d7 A[Catch: all -> 0x00a0, PHI: r4
  0x00d7: PHI (r4v9 ??) = (r4v44 ??), (r4v45 ??) binds: [B:38:0x00d3, B:28:0x009c] A[DONT_GENERATE, DONT_INLINE], TRY_LEAVE, TryCatch #0 {all -> 0x00a0, blocks: (B:28:0x009c, B:40:0x00d7, B:37:0x00c5), top: B:146:0x002f }] */
    /* JADX WARN: Code duplicated, block: B:43:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:49:0x0111 A[PHI: r1
  0x0111: PHI (r1v9 java.lang.Object) = (r1v8 java.lang.Object), (r1v1 java.lang.Object) binds: [B:47:0x010d, B:26:0x0093] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:51:0x0117  */
    /* JADX WARN: Code duplicated, block: B:54:0x012a  */
    /* JADX WARN: Code duplicated, block: B:58:0x0148 A[Catch: all -> 0x014e, TRY_ENTER, TryCatch #5 {all -> 0x014e, blocks: (B:55:0x012c, B:58:0x0148, B:61:0x0151, B:63:0x0158), top: B:155:0x012c }] */
    /* JADX WARN: Code duplicated, block: B:63:0x0158 A[Catch: all -> 0x014e, TRY_LEAVE, TryCatch #5 {all -> 0x014e, blocks: (B:55:0x012c, B:58:0x0148, B:61:0x0151, B:63:0x0158), top: B:155:0x012c }] */
    /* JADX WARN: Code duplicated, block: B:66:0x0162  */
    /* JADX WARN: Code duplicated, block: B:68:0x0166  */
    /* JADX WARN: Code duplicated, block: B:74:0x0186  */
    /* JADX WARN: Code duplicated, block: B:77:0x01a5  */
    /* JADX WARN: Code duplicated, block: B:78:0x01a7  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code duplicated, block: B:83:0x01b2  */
    /* JADX WARN: Code duplicated, block: B:85:0x01b6  */
    /* JADX WARN: Code duplicated, block: B:90:0x01c7  */
    /* JADX WARN: Code duplicated, block: B:92:0x01ce  */
    /* JADX WARN: Code duplicated, block: B:97:0x01e5  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r16v0, types: [sto] */
    /* JADX WARN: Type inference failed for: r4v0, types: [int] */
    /* JADX WARN: Type inference failed for: r4v1, types: [mil] */
    /* JADX WARN: Type inference failed for: r4v2, types: [mil] */
    /* JADX WARN: Type inference failed for: r4v35, types: [mil] */
    /* JADX WARN: Type inference failed for: r4v41 */
    /* JADX WARN: Type inference failed for: r4v42 */
    /* JADX WARN: Type inference failed for: r4v44 */
    /* JADX WARN: Type inference failed for: r4v45 */
    /* JADX WARN: Type inference failed for: r4v9, types: [mil] */
    public final Object c(yk6 yk6Var) throws Throwable {
        kto ktoVar;
        mil milVar;
        tto ttoVar;
        wto wtoVar;
        h1j h1jVar;
        v1p v1pVar;
        oil oilVar;
        v1p v1pVar2;
        oil oilVar2;
        v1p v1pVar3;
        tto ttoVar2;
        h1j h1jVar2;
        boolean zF;
        vge vgeVar;
        Object obj;
        b1j b1jVar;
        v1p v1pVar4;
        oil oilVar3;
        oil oilVar4;
        tto ttoVar3;
        v1p v1pVar5;
        sm3 sm3Var;
        nso nsoVarG;
        u1p u1pVar;
        oil oilVar5;
        oil oilVar6;
        v1p v1pVar6;
        x1p x1pVarA;
        u1p u1pVar2;
        mil milVar2;
        wto wtoVar2;
        z0j z0jVar;
        h1j h1jVar3;
        if (yk6Var instanceof kto) {
            ktoVar = (kto) yk6Var;
            int i = ktoVar.m;
            if ((i & Level.ALL_INT) != 0) {
                ktoVar.m = i - Level.ALL_INT;
            } else {
                ktoVar = new kto(this, yk6Var);
            }
        } else {
            ktoVar = new kto(this, yk6Var);
        }
        Object objC = ktoVar.k;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        ?? r4 = ktoVar.m;
        w1p w1pVar = this.b;
        szs szsVar = this.f;
        tto ttoVar4 = this.l;
        Object obj2 = this.a;
        try {
            try {
                switch (r4) {
                    case 0:
                        hzg.W(objC);
                        oil oilVar7 = ttoVar4.a;
                        ktoVar.h = ttoVar4;
                        ktoVar.i = oilVar7;
                        ktoVar.m = 1;
                        if (oilVar7.a(ktoVar) != vo6Var) {
                            milVar = oilVar7;
                            ttoVar = ttoVar4;
                            wtoVar = ttoVar.b;
                            h1jVar = h1j.REFRESH;
                            ktoVar.h = milVar;
                            ktoVar.i = null;
                            ktoVar.m = 2;
                            r4 = milVar;
                            if (l(wtoVar, h1jVar, ktoVar) == vo6Var) {
                                Unit unit = Unit.a;
                                r4.c(null);
                                r1p r1pVarG = g(h1j.REFRESH, obj2);
                                if (Build.ID != null && Log.isLoggable("Paging", 3)) {
                                    Log.d("Paging", "Start REFRESH with loadKey " + obj2 + " on " + w1pVar, null);
                                }
                                ktoVar.h = null;
                                ktoVar.m = 3;
                                objC = w1pVar.c(r1pVarG, ktoVar);
                                if (objC != vo6Var) {
                                    v1pVar = (v1p) objC;
                                    if (v1pVar instanceof u1p) {
                                        oilVar2 = ttoVar4.a;
                                        ktoVar.h = v1pVar;
                                        ktoVar.i = ttoVar4;
                                        ktoVar.j = oilVar2;
                                        ktoVar.m = 4;
                                        if (oilVar2.a(ktoVar) != vo6Var) {
                                            v1pVar3 = v1pVar;
                                            ttoVar2 = ttoVar4;
                                            try {
                                                wto wtoVar3 = ttoVar2.b;
                                                h1jVar2 = h1j.REFRESH;
                                                zF = wtoVar3.f(0, h1jVar2, (u1p) v1pVar3, obj2);
                                                vgeVar = wtoVar3.m;
                                                vgeVar.H(h1jVar2, b1j.c);
                                                obj = ((u1p) v1pVar3).c;
                                                b1jVar = b1j.b;
                                                if (obj == null) {
                                                    vgeVar.H(h1j.PREPEND, b1jVar);
                                                }
                                                if (((u1p) v1pVar3).d == null) {
                                                    vgeVar.H(h1j.APPEND, b1jVar);
                                                }
                                                oilVar2.c(null);
                                                if (!zF) {
                                                    if (Build.ID != null && Log.isLoggable("Paging", 2)) {
                                                        Log.v("Paging", h(h1jVar2, obj2, null), null);
                                                    }
                                                    v1pVar4 = v1pVar3;
                                                    if (szsVar != null) {
                                                        u1pVar = (u1p) v1pVar4;
                                                        if (u1pVar.c != null) {
                                                        }
                                                        oilVar5 = ttoVar4.a;
                                                        ktoVar.h = v1pVar4;
                                                        ktoVar.i = ttoVar4;
                                                        ktoVar.j = oilVar5;
                                                        ktoVar.m = 7;
                                                        if (oilVar5.a(ktoVar) != vo6Var) {
                                                            oilVar6 = oilVar5;
                                                            v1pVar6 = v1pVar4;
                                                            x1pVarA = ttoVar4.b.a((yn20) ((skd) this.i.b).d);
                                                            oilVar6.c(null);
                                                            u1pVar2 = (u1p) v1pVar6;
                                                            if (u1pVar2.c == null) {
                                                                szsVar.b(h1j.PREPEND, x1pVarA);
                                                            }
                                                            if (u1pVar2.d == null) {
                                                                szsVar.b(h1j.APPEND, x1pVarA);
                                                            }
                                                        }
                                                    }
                                                    return Unit.a;
                                                }
                                                if (Build.ID != null && Log.isLoggable("Paging", 3)) {
                                                    Log.d("Paging", h(h1jVar2, obj2, v1pVar3), null);
                                                }
                                                oilVar3 = ttoVar4.a;
                                                ktoVar.h = v1pVar3;
                                                ktoVar.i = ttoVar4;
                                                ktoVar.j = oilVar3;
                                                ktoVar.m = 5;
                                                if (oilVar3.a(ktoVar) != vo6Var) {
                                                    oilVar4 = oilVar3;
                                                    ttoVar3 = ttoVar4;
                                                    v1pVar5 = v1pVar3;
                                                    wto wtoVar4 = ttoVar3.b;
                                                    sm3Var = this.k;
                                                    nsoVarG = wtoVar4.g((u1p) v1pVar5, h1j.REFRESH);
                                                    ktoVar.h = v1pVar5;
                                                    ktoVar.i = oilVar4;
                                                    ktoVar.j = null;
                                                    ktoVar.m = 6;
                                                    if (sm3Var.send(nsoVarG, ktoVar) == vo6Var) {
                                                        v1pVar4 = v1pVar5;
                                                        r4 = oilVar4;
                                                        Unit unit2 = Unit.a;
                                                        r4.c(null);
                                                        if (szsVar != null) {
                                                            u1pVar = (u1p) v1pVar4;
                                                            if (u1pVar.c != null || u1pVar.d == null) {
                                                                oilVar5 = ttoVar4.a;
                                                                ktoVar.h = v1pVar4;
                                                                ktoVar.i = ttoVar4;
                                                                ktoVar.j = oilVar5;
                                                                ktoVar.m = 7;
                                                                if (oilVar5.a(ktoVar) != vo6Var) {
                                                                    oilVar6 = oilVar5;
                                                                    v1pVar6 = v1pVar4;
                                                                    try {
                                                                        x1pVarA = ttoVar4.b.a((yn20) ((skd) this.i.b).d);
                                                                        oilVar6.c(null);
                                                                        u1pVar2 = (u1p) v1pVar6;
                                                                        if (u1pVar2.c == null) {
                                                                            szsVar.b(h1j.PREPEND, x1pVarA);
                                                                        }
                                                                        if (u1pVar2.d == null) {
                                                                            szsVar.b(h1j.APPEND, x1pVarA);
                                                                        }
                                                                    } catch (Throwable th) {
                                                                        oilVar6.c(null);
                                                                        throw th;
                                                                    }
                                                                }
                                                            }
                                                        }
                                                        return Unit.a;
                                                    }
                                                }
                                            } catch (Throwable th2) {
                                                oilVar2.c(null);
                                                throw th2;
                                            }
                                        }
                                        break;
                                    } else {
                                        if (v1pVar instanceof s1p) {
                                            if (v1pVar instanceof t1p) {
                                                k530.a();
                                                return null;
                                            }
                                            if (Build.ID != null && Log.isLoggable("Paging", 2)) {
                                                Log.v("Paging", h(h1j.REFRESH, obj2, v1pVar), null);
                                            }
                                            this.m.a(null);
                                            w1pVar.b();
                                            return Unit.a;
                                        }
                                        if (Build.ID != null && Log.isLoggable("Paging", 2)) {
                                            Log.v("Paging", h(h1j.REFRESH, obj2, v1pVar), null);
                                        }
                                        oilVar = ttoVar4.a;
                                        ktoVar.h = v1pVar;
                                        ktoVar.i = ttoVar4;
                                        ktoVar.j = oilVar;
                                        ktoVar.m = 8;
                                        if (oilVar.a(ktoVar) != vo6Var) {
                                            v1pVar2 = v1pVar;
                                            try {
                                                wtoVar2 = ttoVar4.b;
                                                z0jVar = new z0j(((s1p) v1pVar2).b);
                                                h1jVar3 = h1j.REFRESH;
                                                ktoVar.h = oilVar;
                                                ktoVar.i = null;
                                                ktoVar.j = null;
                                                ktoVar.m = 9;
                                                if (k(wtoVar2, h1jVar3, z0jVar, ktoVar) != vo6Var) {
                                                    milVar2 = oilVar;
                                                    Unit unit3 = Unit.a;
                                                    milVar2.c(null);
                                                    return Unit.a;
                                                }
                                            } catch (Throwable th3) {
                                                th = th3;
                                                milVar2 = oilVar;
                                                milVar2.c(null);
                                                throw th;
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        return vo6Var;
                    case 1:
                        mil milVar3 = (mil) ktoVar.i;
                        ttoVar = (tto) ktoVar.h;
                        hzg.W(objC);
                        milVar = milVar3;
                        wtoVar = ttoVar.b;
                        h1jVar = h1j.REFRESH;
                        ktoVar.h = milVar;
                        ktoVar.i = null;
                        ktoVar.m = 2;
                        r4 = milVar;
                        if (l(wtoVar, h1jVar, ktoVar) == vo6Var) {
                            Unit unit4 = Unit.a;
                            r4.c(null);
                            r1p r1pVarG2 = g(h1j.REFRESH, obj2);
                            if (Build.ID != null) {
                                Log.d("Paging", "Start REFRESH with loadKey " + obj2 + " on " + w1pVar, null);
                            }
                            ktoVar.h = null;
                            ktoVar.m = 3;
                            objC = w1pVar.c(r1pVarG2, ktoVar);
                            if (objC != vo6Var) {
                                v1pVar = (v1p) objC;
                                if (v1pVar instanceof u1p) {
                                    oilVar2 = ttoVar4.a;
                                    ktoVar.h = v1pVar;
                                    ktoVar.i = ttoVar4;
                                    ktoVar.j = oilVar2;
                                    ktoVar.m = 4;
                                    if (oilVar2.a(ktoVar) != vo6Var) {
                                        v1pVar3 = v1pVar;
                                        ttoVar2 = ttoVar4;
                                        wto wtoVar5 = ttoVar2.b;
                                        h1jVar2 = h1j.REFRESH;
                                        zF = wtoVar5.f(0, h1jVar2, (u1p) v1pVar3, obj2);
                                        vgeVar = wtoVar5.m;
                                        vgeVar.H(h1jVar2, b1j.c);
                                        obj = ((u1p) v1pVar3).c;
                                        b1jVar = b1j.b;
                                        if (obj == null) {
                                            vgeVar.H(h1j.PREPEND, b1jVar);
                                        }
                                        if (((u1p) v1pVar3).d == null) {
                                            vgeVar.H(h1j.APPEND, b1jVar);
                                        }
                                        oilVar2.c(null);
                                        if (!zF) {
                                            if (Build.ID != null) {
                                                Log.v("Paging", h(h1jVar2, obj2, null), null);
                                            }
                                            v1pVar4 = v1pVar3;
                                            if (szsVar != null) {
                                                u1pVar = (u1p) v1pVar4;
                                                if (u1pVar.c != null) {
                                                }
                                                oilVar5 = ttoVar4.a;
                                                ktoVar.h = v1pVar4;
                                                ktoVar.i = ttoVar4;
                                                ktoVar.j = oilVar5;
                                                ktoVar.m = 7;
                                                if (oilVar5.a(ktoVar) != vo6Var) {
                                                    oilVar6 = oilVar5;
                                                    v1pVar6 = v1pVar4;
                                                    x1pVarA = ttoVar4.b.a((yn20) ((skd) this.i.b).d);
                                                    oilVar6.c(null);
                                                    u1pVar2 = (u1p) v1pVar6;
                                                    if (u1pVar2.c == null) {
                                                        szsVar.b(h1j.PREPEND, x1pVarA);
                                                    }
                                                    if (u1pVar2.d == null) {
                                                        szsVar.b(h1j.APPEND, x1pVarA);
                                                    }
                                                }
                                                break;
                                            }
                                            return Unit.a;
                                        }
                                        if (Build.ID != null) {
                                            Log.d("Paging", h(h1jVar2, obj2, v1pVar3), null);
                                        }
                                        oilVar3 = ttoVar4.a;
                                        ktoVar.h = v1pVar3;
                                        ktoVar.i = ttoVar4;
                                        ktoVar.j = oilVar3;
                                        ktoVar.m = 5;
                                        if (oilVar3.a(ktoVar) != vo6Var) {
                                            oilVar4 = oilVar3;
                                            ttoVar3 = ttoVar4;
                                            v1pVar5 = v1pVar3;
                                            wto wtoVar6 = ttoVar3.b;
                                            sm3Var = this.k;
                                            nsoVarG = wtoVar6.g((u1p) v1pVar5, h1j.REFRESH);
                                            ktoVar.h = v1pVar5;
                                            ktoVar.i = oilVar4;
                                            ktoVar.j = null;
                                            ktoVar.m = 6;
                                            if (sm3Var.send(nsoVarG, ktoVar) == vo6Var) {
                                                v1pVar4 = v1pVar5;
                                                r4 = oilVar4;
                                                Unit unit5 = Unit.a;
                                                r4.c(null);
                                                if (szsVar != null) {
                                                    u1pVar = (u1p) v1pVar4;
                                                    if (u1pVar.c != null) {
                                                    }
                                                    oilVar5 = ttoVar4.a;
                                                    ktoVar.h = v1pVar4;
                                                    ktoVar.i = ttoVar4;
                                                    ktoVar.j = oilVar5;
                                                    ktoVar.m = 7;
                                                    if (oilVar5.a(ktoVar) != vo6Var) {
                                                        oilVar6 = oilVar5;
                                                        v1pVar6 = v1pVar4;
                                                        x1pVarA = ttoVar4.b.a((yn20) ((skd) this.i.b).d);
                                                        oilVar6.c(null);
                                                        u1pVar2 = (u1p) v1pVar6;
                                                        if (u1pVar2.c == null) {
                                                            szsVar.b(h1j.PREPEND, x1pVarA);
                                                        }
                                                        if (u1pVar2.d == null) {
                                                            szsVar.b(h1j.APPEND, x1pVarA);
                                                        }
                                                    }
                                                    break;
                                                }
                                                return Unit.a;
                                            }
                                        }
                                    }
                                } else {
                                    if (v1pVar instanceof s1p) {
                                        if (v1pVar instanceof t1p) {
                                            k530.a();
                                            return null;
                                        }
                                        if (Build.ID != null) {
                                            Log.v("Paging", h(h1j.REFRESH, obj2, v1pVar), null);
                                        }
                                        this.m.a(null);
                                        w1pVar.b();
                                        return Unit.a;
                                    }
                                    if (Build.ID != null) {
                                        Log.v("Paging", h(h1j.REFRESH, obj2, v1pVar), null);
                                    }
                                    oilVar = ttoVar4.a;
                                    ktoVar.h = v1pVar;
                                    ktoVar.i = ttoVar4;
                                    ktoVar.j = oilVar;
                                    ktoVar.m = 8;
                                    if (oilVar.a(ktoVar) != vo6Var) {
                                        v1pVar2 = v1pVar;
                                        wtoVar2 = ttoVar4.b;
                                        z0jVar = new z0j(((s1p) v1pVar2).b);
                                        h1jVar3 = h1j.REFRESH;
                                        ktoVar.h = oilVar;
                                        ktoVar.i = null;
                                        ktoVar.j = null;
                                        ktoVar.m = 9;
                                        if (k(wtoVar2, h1jVar3, z0jVar, ktoVar) != vo6Var) {
                                            milVar2 = oilVar;
                                            Unit unit6 = Unit.a;
                                            milVar2.c(null);
                                            return Unit.a;
                                        }
                                    }
                                }
                            }
                            break;
                        }
                        return vo6Var;
                    case 2:
                        mil milVar4 = (mil) ktoVar.h;
                        hzg.W(objC);
                        r4 = milVar4;
                        Unit unit7 = Unit.a;
                        r4.c(null);
                        r1p r1pVarG3 = g(h1j.REFRESH, obj2);
                        if (Build.ID != null) {
                            Log.d("Paging", "Start REFRESH with loadKey " + obj2 + " on " + w1pVar, null);
                        }
                        ktoVar.h = null;
                        ktoVar.m = 3;
                        objC = w1pVar.c(r1pVarG3, ktoVar);
                        if (objC != vo6Var) {
                            v1pVar = (v1p) objC;
                            if (v1pVar instanceof u1p) {
                                oilVar2 = ttoVar4.a;
                                ktoVar.h = v1pVar;
                                ktoVar.i = ttoVar4;
                                ktoVar.j = oilVar2;
                                ktoVar.m = 4;
                                if (oilVar2.a(ktoVar) != vo6Var) {
                                    v1pVar3 = v1pVar;
                                    ttoVar2 = ttoVar4;
                                    wto wtoVar7 = ttoVar2.b;
                                    h1jVar2 = h1j.REFRESH;
                                    zF = wtoVar7.f(0, h1jVar2, (u1p) v1pVar3, obj2);
                                    vgeVar = wtoVar7.m;
                                    vgeVar.H(h1jVar2, b1j.c);
                                    obj = ((u1p) v1pVar3).c;
                                    b1jVar = b1j.b;
                                    if (obj == null) {
                                        vgeVar.H(h1j.PREPEND, b1jVar);
                                    }
                                    if (((u1p) v1pVar3).d == null) {
                                        vgeVar.H(h1j.APPEND, b1jVar);
                                    }
                                    oilVar2.c(null);
                                    if (!zF) {
                                        if (Build.ID != null) {
                                            Log.v("Paging", h(h1jVar2, obj2, null), null);
                                        }
                                        v1pVar4 = v1pVar3;
                                        if (szsVar != null) {
                                            u1pVar = (u1p) v1pVar4;
                                            if (u1pVar.c != null) {
                                            }
                                            oilVar5 = ttoVar4.a;
                                            ktoVar.h = v1pVar4;
                                            ktoVar.i = ttoVar4;
                                            ktoVar.j = oilVar5;
                                            ktoVar.m = 7;
                                            if (oilVar5.a(ktoVar) != vo6Var) {
                                                oilVar6 = oilVar5;
                                                v1pVar6 = v1pVar4;
                                                x1pVarA = ttoVar4.b.a((yn20) ((skd) this.i.b).d);
                                                oilVar6.c(null);
                                                u1pVar2 = (u1p) v1pVar6;
                                                if (u1pVar2.c == null) {
                                                    szsVar.b(h1j.PREPEND, x1pVarA);
                                                }
                                                if (u1pVar2.d == null) {
                                                    szsVar.b(h1j.APPEND, x1pVarA);
                                                }
                                            }
                                            break;
                                        }
                                        return Unit.a;
                                    }
                                    if (Build.ID != null) {
                                        Log.d("Paging", h(h1jVar2, obj2, v1pVar3), null);
                                    }
                                    oilVar3 = ttoVar4.a;
                                    ktoVar.h = v1pVar3;
                                    ktoVar.i = ttoVar4;
                                    ktoVar.j = oilVar3;
                                    ktoVar.m = 5;
                                    if (oilVar3.a(ktoVar) != vo6Var) {
                                        oilVar4 = oilVar3;
                                        ttoVar3 = ttoVar4;
                                        v1pVar5 = v1pVar3;
                                        wto wtoVar8 = ttoVar3.b;
                                        sm3Var = this.k;
                                        nsoVarG = wtoVar8.g((u1p) v1pVar5, h1j.REFRESH);
                                        ktoVar.h = v1pVar5;
                                        ktoVar.i = oilVar4;
                                        ktoVar.j = null;
                                        ktoVar.m = 6;
                                        if (sm3Var.send(nsoVarG, ktoVar) == vo6Var) {
                                            v1pVar4 = v1pVar5;
                                            r4 = oilVar4;
                                            Unit unit8 = Unit.a;
                                            r4.c(null);
                                            if (szsVar != null) {
                                                u1pVar = (u1p) v1pVar4;
                                                if (u1pVar.c != null) {
                                                }
                                                oilVar5 = ttoVar4.a;
                                                ktoVar.h = v1pVar4;
                                                ktoVar.i = ttoVar4;
                                                ktoVar.j = oilVar5;
                                                ktoVar.m = 7;
                                                if (oilVar5.a(ktoVar) != vo6Var) {
                                                    oilVar6 = oilVar5;
                                                    v1pVar6 = v1pVar4;
                                                    x1pVarA = ttoVar4.b.a((yn20) ((skd) this.i.b).d);
                                                    oilVar6.c(null);
                                                    u1pVar2 = (u1p) v1pVar6;
                                                    if (u1pVar2.c == null) {
                                                        szsVar.b(h1j.PREPEND, x1pVarA);
                                                    }
                                                    if (u1pVar2.d == null) {
                                                        szsVar.b(h1j.APPEND, x1pVarA);
                                                    }
                                                }
                                                break;
                                            }
                                            return Unit.a;
                                        }
                                    }
                                }
                            } else {
                                if (v1pVar instanceof s1p) {
                                    if (v1pVar instanceof t1p) {
                                        k530.a();
                                        return null;
                                    }
                                    if (Build.ID != null) {
                                        Log.v("Paging", h(h1j.REFRESH, obj2, v1pVar), null);
                                    }
                                    this.m.a(null);
                                    w1pVar.b();
                                    return Unit.a;
                                }
                                if (Build.ID != null) {
                                    Log.v("Paging", h(h1j.REFRESH, obj2, v1pVar), null);
                                }
                                oilVar = ttoVar4.a;
                                ktoVar.h = v1pVar;
                                ktoVar.i = ttoVar4;
                                ktoVar.j = oilVar;
                                ktoVar.m = 8;
                                if (oilVar.a(ktoVar) != vo6Var) {
                                    v1pVar2 = v1pVar;
                                    wtoVar2 = ttoVar4.b;
                                    z0jVar = new z0j(((s1p) v1pVar2).b);
                                    h1jVar3 = h1j.REFRESH;
                                    ktoVar.h = oilVar;
                                    ktoVar.i = null;
                                    ktoVar.j = null;
                                    ktoVar.m = 9;
                                    if (k(wtoVar2, h1jVar3, z0jVar, ktoVar) != vo6Var) {
                                        milVar2 = oilVar;
                                        Unit unit9 = Unit.a;
                                        milVar2.c(null);
                                        return Unit.a;
                                    }
                                }
                            }
                        }
                        return vo6Var;
                    case 3:
                        hzg.W(objC);
                        v1pVar = (v1p) objC;
                        if (v1pVar instanceof u1p) {
                            oilVar2 = ttoVar4.a;
                            ktoVar.h = v1pVar;
                            ktoVar.i = ttoVar4;
                            ktoVar.j = oilVar2;
                            ktoVar.m = 4;
                            if (oilVar2.a(ktoVar) != vo6Var) {
                                v1pVar3 = v1pVar;
                                ttoVar2 = ttoVar4;
                                wto wtoVar9 = ttoVar2.b;
                                h1jVar2 = h1j.REFRESH;
                                zF = wtoVar9.f(0, h1jVar2, (u1p) v1pVar3, obj2);
                                vgeVar = wtoVar9.m;
                                vgeVar.H(h1jVar2, b1j.c);
                                obj = ((u1p) v1pVar3).c;
                                b1jVar = b1j.b;
                                if (obj == null) {
                                    vgeVar.H(h1j.PREPEND, b1jVar);
                                }
                                if (((u1p) v1pVar3).d == null) {
                                    vgeVar.H(h1j.APPEND, b1jVar);
                                }
                                oilVar2.c(null);
                                if (!zF) {
                                    if (Build.ID != null) {
                                        Log.v("Paging", h(h1jVar2, obj2, null), null);
                                    }
                                    v1pVar4 = v1pVar3;
                                    if (szsVar != null) {
                                        u1pVar = (u1p) v1pVar4;
                                        if (u1pVar.c != null) {
                                        }
                                        oilVar5 = ttoVar4.a;
                                        ktoVar.h = v1pVar4;
                                        ktoVar.i = ttoVar4;
                                        ktoVar.j = oilVar5;
                                        ktoVar.m = 7;
                                        if (oilVar5.a(ktoVar) != vo6Var) {
                                            oilVar6 = oilVar5;
                                            v1pVar6 = v1pVar4;
                                            x1pVarA = ttoVar4.b.a((yn20) ((skd) this.i.b).d);
                                            oilVar6.c(null);
                                            u1pVar2 = (u1p) v1pVar6;
                                            if (u1pVar2.c == null) {
                                                szsVar.b(h1j.PREPEND, x1pVarA);
                                            }
                                            if (u1pVar2.d == null) {
                                                szsVar.b(h1j.APPEND, x1pVarA);
                                            }
                                        }
                                        break;
                                    }
                                    return Unit.a;
                                }
                                if (Build.ID != null) {
                                    Log.d("Paging", h(h1jVar2, obj2, v1pVar3), null);
                                }
                                oilVar3 = ttoVar4.a;
                                ktoVar.h = v1pVar3;
                                ktoVar.i = ttoVar4;
                                ktoVar.j = oilVar3;
                                ktoVar.m = 5;
                                if (oilVar3.a(ktoVar) != vo6Var) {
                                    oilVar4 = oilVar3;
                                    ttoVar3 = ttoVar4;
                                    v1pVar5 = v1pVar3;
                                    wto wtoVar10 = ttoVar3.b;
                                    sm3Var = this.k;
                                    nsoVarG = wtoVar10.g((u1p) v1pVar5, h1j.REFRESH);
                                    ktoVar.h = v1pVar5;
                                    ktoVar.i = oilVar4;
                                    ktoVar.j = null;
                                    ktoVar.m = 6;
                                    if (sm3Var.send(nsoVarG, ktoVar) == vo6Var) {
                                        v1pVar4 = v1pVar5;
                                        r4 = oilVar4;
                                        Unit unit10 = Unit.a;
                                        r4.c(null);
                                        if (szsVar != null) {
                                            u1pVar = (u1p) v1pVar4;
                                            if (u1pVar.c != null) {
                                            }
                                            oilVar5 = ttoVar4.a;
                                            ktoVar.h = v1pVar4;
                                            ktoVar.i = ttoVar4;
                                            ktoVar.j = oilVar5;
                                            ktoVar.m = 7;
                                            if (oilVar5.a(ktoVar) != vo6Var) {
                                                oilVar6 = oilVar5;
                                                v1pVar6 = v1pVar4;
                                                x1pVarA = ttoVar4.b.a((yn20) ((skd) this.i.b).d);
                                                oilVar6.c(null);
                                                u1pVar2 = (u1p) v1pVar6;
                                                if (u1pVar2.c == null) {
                                                    szsVar.b(h1j.PREPEND, x1pVarA);
                                                }
                                                if (u1pVar2.d == null) {
                                                    szsVar.b(h1j.APPEND, x1pVarA);
                                                }
                                            }
                                            break;
                                        }
                                        return Unit.a;
                                    }
                                }
                            }
                            break;
                        } else {
                            if (v1pVar instanceof s1p) {
                                if (v1pVar instanceof t1p) {
                                    k530.a();
                                    return null;
                                }
                                if (Build.ID != null) {
                                    Log.v("Paging", h(h1j.REFRESH, obj2, v1pVar), null);
                                }
                                this.m.a(null);
                                w1pVar.b();
                                return Unit.a;
                            }
                            if (Build.ID != null) {
                                Log.v("Paging", h(h1j.REFRESH, obj2, v1pVar), null);
                            }
                            oilVar = ttoVar4.a;
                            ktoVar.h = v1pVar;
                            ktoVar.i = ttoVar4;
                            ktoVar.j = oilVar;
                            ktoVar.m = 8;
                            if (oilVar.a(ktoVar) != vo6Var) {
                                v1pVar2 = v1pVar;
                                wtoVar2 = ttoVar4.b;
                                z0jVar = new z0j(((s1p) v1pVar2).b);
                                h1jVar3 = h1j.REFRESH;
                                ktoVar.h = oilVar;
                                ktoVar.i = null;
                                ktoVar.j = null;
                                ktoVar.m = 9;
                                if (k(wtoVar2, h1jVar3, z0jVar, ktoVar) != vo6Var) {
                                    milVar2 = oilVar;
                                    Unit unit11 = Unit.a;
                                    milVar2.c(null);
                                    return Unit.a;
                                }
                            }
                        }
                        return vo6Var;
                    case 4:
                        oilVar2 = ktoVar.j;
                        ttoVar2 = (tto) ktoVar.i;
                        v1pVar3 = (v1p) ktoVar.h;
                        hzg.W(objC);
                        wto wtoVar11 = ttoVar2.b;
                        h1jVar2 = h1j.REFRESH;
                        zF = wtoVar11.f(0, h1jVar2, (u1p) v1pVar3, obj2);
                        vgeVar = wtoVar11.m;
                        vgeVar.H(h1jVar2, b1j.c);
                        obj = ((u1p) v1pVar3).c;
                        b1jVar = b1j.b;
                        if (obj == null) {
                            vgeVar.H(h1j.PREPEND, b1jVar);
                        }
                        if (((u1p) v1pVar3).d == null) {
                            vgeVar.H(h1j.APPEND, b1jVar);
                            break;
                        }
                        oilVar2.c(null);
                        if (!zF) {
                            if (Build.ID != null) {
                                Log.v("Paging", h(h1jVar2, obj2, null), null);
                            }
                            v1pVar4 = v1pVar3;
                            if (szsVar != null) {
                                u1pVar = (u1p) v1pVar4;
                                if (u1pVar.c != null) {
                                }
                                oilVar5 = ttoVar4.a;
                                ktoVar.h = v1pVar4;
                                ktoVar.i = ttoVar4;
                                ktoVar.j = oilVar5;
                                ktoVar.m = 7;
                                if (oilVar5.a(ktoVar) != vo6Var) {
                                    oilVar6 = oilVar5;
                                    v1pVar6 = v1pVar4;
                                    x1pVarA = ttoVar4.b.a((yn20) ((skd) this.i.b).d);
                                    oilVar6.c(null);
                                    u1pVar2 = (u1p) v1pVar6;
                                    if (u1pVar2.c == null) {
                                        szsVar.b(h1j.PREPEND, x1pVarA);
                                    }
                                    if (u1pVar2.d == null) {
                                        szsVar.b(h1j.APPEND, x1pVarA);
                                    }
                                }
                                break;
                            }
                            return Unit.a;
                        }
                        if (Build.ID != null) {
                            Log.d("Paging", h(h1jVar2, obj2, v1pVar3), null);
                        }
                        oilVar3 = ttoVar4.a;
                        ktoVar.h = v1pVar3;
                        ktoVar.i = ttoVar4;
                        ktoVar.j = oilVar3;
                        ktoVar.m = 5;
                        if (oilVar3.a(ktoVar) != vo6Var) {
                            oilVar4 = oilVar3;
                            ttoVar3 = ttoVar4;
                            v1pVar5 = v1pVar3;
                            wto wtoVar12 = ttoVar3.b;
                            sm3Var = this.k;
                            nsoVarG = wtoVar12.g((u1p) v1pVar5, h1j.REFRESH);
                            ktoVar.h = v1pVar5;
                            ktoVar.i = oilVar4;
                            ktoVar.j = null;
                            ktoVar.m = 6;
                            if (sm3Var.send(nsoVarG, ktoVar) == vo6Var) {
                                v1pVar4 = v1pVar5;
                                r4 = oilVar4;
                                Unit unit12 = Unit.a;
                                r4.c(null);
                                if (szsVar != null) {
                                    u1pVar = (u1p) v1pVar4;
                                    if (u1pVar.c != null) {
                                    }
                                    oilVar5 = ttoVar4.a;
                                    ktoVar.h = v1pVar4;
                                    ktoVar.i = ttoVar4;
                                    ktoVar.j = oilVar5;
                                    ktoVar.m = 7;
                                    if (oilVar5.a(ktoVar) != vo6Var) {
                                        oilVar6 = oilVar5;
                                        v1pVar6 = v1pVar4;
                                        x1pVarA = ttoVar4.b.a((yn20) ((skd) this.i.b).d);
                                        oilVar6.c(null);
                                        u1pVar2 = (u1p) v1pVar6;
                                        if (u1pVar2.c == null) {
                                            szsVar.b(h1j.PREPEND, x1pVarA);
                                        }
                                        if (u1pVar2.d == null) {
                                            szsVar.b(h1j.APPEND, x1pVarA);
                                        }
                                    }
                                    break;
                                }
                                return Unit.a;
                            }
                        }
                        return vo6Var;
                    case 5:
                        oil oilVar8 = ktoVar.j;
                        ttoVar3 = (tto) ktoVar.i;
                        v1pVar5 = (v1p) ktoVar.h;
                        hzg.W(objC);
                        oilVar4 = oilVar8;
                        wto wtoVar13 = ttoVar3.b;
                        sm3Var = this.k;
                        nsoVarG = wtoVar13.g((u1p) v1pVar5, h1j.REFRESH);
                        ktoVar.h = v1pVar5;
                        ktoVar.i = oilVar4;
                        ktoVar.j = null;
                        ktoVar.m = 6;
                        if (sm3Var.send(nsoVarG, ktoVar) == vo6Var) {
                            v1pVar4 = v1pVar5;
                            r4 = oilVar4;
                            Unit unit13 = Unit.a;
                            r4.c(null);
                            if (szsVar != null) {
                                u1pVar = (u1p) v1pVar4;
                                if (u1pVar.c != null) {
                                }
                                oilVar5 = ttoVar4.a;
                                ktoVar.h = v1pVar4;
                                ktoVar.i = ttoVar4;
                                ktoVar.j = oilVar5;
                                ktoVar.m = 7;
                                if (oilVar5.a(ktoVar) != vo6Var) {
                                    oilVar6 = oilVar5;
                                    v1pVar6 = v1pVar4;
                                    x1pVarA = ttoVar4.b.a((yn20) ((skd) this.i.b).d);
                                    oilVar6.c(null);
                                    u1pVar2 = (u1p) v1pVar6;
                                    if (u1pVar2.c == null) {
                                        szsVar.b(h1j.PREPEND, x1pVarA);
                                    }
                                    if (u1pVar2.d == null) {
                                        szsVar.b(h1j.APPEND, x1pVarA);
                                    }
                                }
                                break;
                            }
                            return Unit.a;
                        }
                        return vo6Var;
                    case 6:
                        mil milVar5 = (mil) ktoVar.i;
                        v1pVar4 = (v1p) ktoVar.h;
                        hzg.W(objC);
                        r4 = milVar5;
                        Unit unit14 = Unit.a;
                        r4.c(null);
                        if (szsVar != null) {
                            u1pVar = (u1p) v1pVar4;
                            if (u1pVar.c != null) {
                                break;
                            }
                            oilVar5 = ttoVar4.a;
                            ktoVar.h = v1pVar4;
                            ktoVar.i = ttoVar4;
                            ktoVar.j = oilVar5;
                            ktoVar.m = 7;
                            if (oilVar5.a(ktoVar) != vo6Var) {
                                oilVar6 = oilVar5;
                                v1pVar6 = v1pVar4;
                                x1pVarA = ttoVar4.b.a((yn20) ((skd) this.i.b).d);
                                oilVar6.c(null);
                                u1pVar2 = (u1p) v1pVar6;
                                if (u1pVar2.c == null) {
                                    szsVar.b(h1j.PREPEND, x1pVarA);
                                }
                                if (u1pVar2.d == null) {
                                    szsVar.b(h1j.APPEND, x1pVarA);
                                }
                            }
                            return vo6Var;
                        }
                        return Unit.a;
                    case 7:
                        oilVar6 = ktoVar.j;
                        ttoVar4 = (tto) ktoVar.i;
                        v1pVar6 = (v1p) ktoVar.h;
                        hzg.W(objC);
                        x1pVarA = ttoVar4.b.a((yn20) ((skd) this.i.b).d);
                        oilVar6.c(null);
                        u1pVar2 = (u1p) v1pVar6;
                        if (u1pVar2.c == null) {
                            szsVar.b(h1j.PREPEND, x1pVarA);
                        }
                        if (u1pVar2.d == null) {
                            szsVar.b(h1j.APPEND, x1pVarA);
                        }
                        return Unit.a;
                    case 8:
                        oilVar = ktoVar.j;
                        ttoVar4 = (tto) ktoVar.i;
                        v1pVar2 = (v1p) ktoVar.h;
                        hzg.W(objC);
                        wtoVar2 = ttoVar4.b;
                        z0jVar = new z0j(((s1p) v1pVar2).b);
                        h1jVar3 = h1j.REFRESH;
                        ktoVar.h = oilVar;
                        ktoVar.i = null;
                        ktoVar.j = null;
                        ktoVar.m = 9;
                        if (k(wtoVar2, h1jVar3, z0jVar, ktoVar) != vo6Var) {
                            milVar2 = oilVar;
                            Unit unit15 = Unit.a;
                            milVar2.c(null);
                            return Unit.a;
                        }
                        return vo6Var;
                    case 9:
                        milVar2 = (mil) ktoVar.h;
                        try {
                            hzg.W(objC);
                            Unit unit16 = Unit.a;
                            milVar2.c(null);
                            return Unit.a;
                        } catch (Throwable th4) {
                            th = th4;
                            milVar2.c(null);
                            throw th;
                        }
                    default:
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                }
            } catch (Throwable th5) {
                r4.c(null);
                throw th5;
            }
        } catch (Throwable th6) {
            r4.c(null);
            throw th6;
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x03bf  */
    /* JADX WARN: Code duplicated, block: B:103:0x03d0  */
    /* JADX WARN: Code duplicated, block: B:105:0x03db  */
    /* JADX WARN: Code duplicated, block: B:107:0x03de  */
    /* JADX WARN: Code duplicated, block: B:108:0x03e4  */
    /* JADX WARN: Code duplicated, block: B:110:0x03ea  */
    /* JADX WARN: Code duplicated, block: B:113:0x03fa  */
    /* JADX WARN: Code duplicated, block: B:116:0x0419  */
    /* JADX WARN: Code duplicated, block: B:125:0x044d  */
    /* JADX WARN: Code duplicated, block: B:127:0x0451  */
    /* JADX WARN: Code duplicated, block: B:130:0x0463 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:133:0x0476  */
    /* JADX WARN: Code duplicated, block: B:146:0x0495  */
    /* JADX WARN: Code duplicated, block: B:150:0x04b9  */
    /* JADX WARN: Code duplicated, block: B:153:0x04ca A[Catch: all -> 0x04f7, TryCatch #4 {all -> 0x04f7, blocks: (B:151:0x04c0, B:153:0x04ca, B:157:0x04f2, B:161:0x04fd, B:163:0x0519, B:165:0x0521, B:167:0x0525, B:169:0x052a, B:168:0x0528, B:170:0x052d), top: B:271:0x04c0 }] */
    /* JADX WARN: Code duplicated, block: B:155:0x04ee  */
    /* JADX WARN: Code duplicated, block: B:156:0x04f0  */
    /* JADX WARN: Code duplicated, block: B:163:0x0519 A[Catch: all -> 0x04f7, TryCatch #4 {all -> 0x04f7, blocks: (B:151:0x04c0, B:153:0x04ca, B:157:0x04f2, B:161:0x04fd, B:163:0x0519, B:165:0x0521, B:167:0x0525, B:169:0x052a, B:168:0x0528, B:170:0x052d), top: B:271:0x04c0 }] */
    /* JADX WARN: Code duplicated, block: B:167:0x0525 A[Catch: all -> 0x04f7, TryCatch #4 {all -> 0x04f7, blocks: (B:151:0x04c0, B:153:0x04ca, B:157:0x04f2, B:161:0x04fd, B:163:0x0519, B:165:0x0521, B:167:0x0525, B:169:0x052a, B:168:0x0528, B:170:0x052d), top: B:271:0x04c0 }] */
    /* JADX WARN: Code duplicated, block: B:168:0x0528 A[Catch: all -> 0x04f7, TryCatch #4 {all -> 0x04f7, blocks: (B:151:0x04c0, B:153:0x04ca, B:157:0x04f2, B:161:0x04fd, B:163:0x0519, B:165:0x0521, B:167:0x0525, B:169:0x052a, B:168:0x0528, B:170:0x052d), top: B:271:0x04c0 }] */
    /* JADX WARN: Code duplicated, block: B:173:0x0555  */
    /* JADX WARN: Code duplicated, block: B:177:0x0564  */
    /* JADX WARN: Code duplicated, block: B:180:0x056d  */
    /* JADX WARN: Code duplicated, block: B:183:0x0572  */
    /* JADX WARN: Code duplicated, block: B:186:0x057a  */
    /* JADX WARN: Code duplicated, block: B:188:0x057d A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:222:0x0633  */
    /* JADX WARN: Code duplicated, block: B:224:0x063d  */
    /* JADX WARN: Code duplicated, block: B:226:0x0641  */
    /* JADX WARN: Code duplicated, block: B:232:0x066b  */
    /* JADX WARN: Code duplicated, block: B:236:0x0690  */
    /* JADX WARN: Code duplicated, block: B:242:0x06a6  */
    /* JADX WARN: Code duplicated, block: B:244:0x06ac  */
    /* JADX WARN: Code duplicated, block: B:246:0x06b0  */
    /* JADX WARN: Code duplicated, block: B:251:0x06cb  */
    /* JADX WARN: Code duplicated, block: B:7:0x001d  */
    /* JADX WARN: Code duplicated, block: B:91:0x036f  */
    /* JADX WARN: Code duplicated, block: B:93:0x0377  */
    /* JADX WARN: Code duplicated, block: B:96:0x03a3  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [sto] */
    /* JADX WARN: Type inference failed for: r0v27 */
    /* JADX WARN: Type inference failed for: r0v58 */
    /* JADX WARN: Type inference failed for: r0v74, types: [sto] */
    /* JADX WARN: Type inference failed for: r0v75 */
    /* JADX WARN: Type inference failed for: r0v78 */
    /* JADX WARN: Type inference failed for: r0v80 */
    /* JADX WARN: Type inference failed for: r0v81 */
    /* JADX WARN: Type inference failed for: r0v82 */
    /* JADX WARN: Type inference failed for: r0v83 */
    /* JADX WARN: Type inference failed for: r14v0 */
    /* JADX WARN: Type inference failed for: r14v1, types: [h1j, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r14v37 */
    /* JADX WARN: Type inference failed for: r15v1 */
    /* JADX WARN: Type inference failed for: r15v12, types: [sto] */
    /* JADX WARN: Type inference failed for: r15v15, types: [sto] */
    /* JADX WARN: Type inference failed for: r15v17 */
    /* JADX WARN: Type inference failed for: r15v18 */
    /* JADX WARN: Type inference failed for: r15v19 */
    /* JADX WARN: Type inference failed for: r15v2 */
    /* JADX WARN: Type inference failed for: r15v20 */
    /* JADX WARN: Type inference failed for: r15v3, types: [sto] */
    /* JADX WARN: Type inference failed for: r15v4 */
    /* JADX WARN: Type inference failed for: r15v7, types: [sto] */
    /* JADX WARN: Type inference failed for: r1v0, types: [h1j] */
    /* JADX WARN: Type inference failed for: r1v1, types: [mil] */
    /* JADX WARN: Type inference failed for: r1v100 */
    /* JADX WARN: Type inference failed for: r1v13 */
    /* JADX WARN: Type inference failed for: r1v15 */
    /* JADX WARN: Type inference failed for: r1v22 */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v55, types: [mil] */
    /* JADX WARN: Type inference failed for: r1v62 */
    /* JADX WARN: Type inference failed for: r1v70 */
    /* JADX WARN: Type inference failed for: r1v74 */
    /* JADX WARN: Type inference failed for: r1v76, types: [h1j, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r1v8, types: [h1j] */
    /* JADX WARN: Type inference failed for: r1v81, types: [h1j, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v82 */
    /* JADX WARN: Type inference failed for: r1v84 */
    /* JADX WARN: Type inference failed for: r1v92 */
    /* JADX WARN: Type inference failed for: r1v93 */
    /* JADX WARN: Type inference failed for: r1v94 */
    /* JADX WARN: Type inference failed for: r1v95 */
    /* JADX WARN: Type inference failed for: r1v97 */
    /* JADX WARN: Type inference failed for: r1v98 */
    /* JADX WARN: Type inference failed for: r1v99 */
    /* JADX WARN: Type inference failed for: r2v31 */
    /* JADX WARN: Type inference failed for: r2v35 */
    /* JADX WARN: Type inference failed for: r2v37 */
    /* JADX WARN: Type inference failed for: r2v38 */
    /* JADX WARN: Type inference failed for: r2v39 */
    /* JADX WARN: Type inference failed for: r2v40 */
    /* JADX WARN: Type inference failed for: r2v43, types: [h1j] */
    /* JADX WARN: Type inference failed for: r2v45, types: [h1j] */
    /* JADX WARN: Type inference failed for: r2v47 */
    /* JADX WARN: Type inference failed for: r2v48, types: [h1j] */
    /* JADX WARN: Type inference failed for: r2v49, types: [h1j, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r2v55 */
    /* JADX WARN: Type inference failed for: r2v59 */
    /* JADX WARN: Type inference failed for: r2v61 */
    /* JADX WARN: Type inference failed for: r2v62 */
    /* JADX WARN: Type inference failed for: r2v63 */
    /* JADX WARN: Type inference failed for: r2v64 */
    /* JADX WARN: Type inference failed for: r2v65 */
    /* JADX WARN: Type inference failed for: r3v55, types: [wto] */
    /* JADX WARN: Type inference failed for: r3v64, types: [wto] */
    /* JADX WARN: Type inference failed for: r3v81 */
    /* JADX WARN: Type inference failed for: r3v94 */
    /* JADX WARN: Type inference failed for: r3v95 */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v6, types: [h1j] */
    /* JADX WARN: Type inference failed for: r4v7 */
    /* JADX WARN: Type inference failed for: r6v61, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r7v10, types: [vge] */
    /* JADX WARN: Type inference failed for: r7v6, types: [bo20] */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v4, types: [bo20] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:195:0x05a9 -> B:265:0x05af). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:208:0x05eb -> B:204:0x05e2). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object d(defpackage.h1j r24, defpackage.aie r25, kotlin.coroutines.Continuation r26) {
        /*
            Method dump skipped, instruction units count: 1796
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sto.d(h1j, aie, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object e(h1j h1jVar, yk6 yk6Var) {
        mto mtoVar;
        oil oilVar;
        tto ttoVar;
        if (yk6Var instanceof mto) {
            mtoVar = (mto) yk6Var;
            int i = mtoVar.m;
            if ((i & Level.ALL_INT) != 0) {
                mtoVar.m = i - Level.ALL_INT;
            } else {
                mtoVar = new mto(this, yk6Var);
            }
        } else {
            mtoVar = new mto(this, yk6Var);
        }
        Object obj = mtoVar.k;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = mtoVar.m;
        if (i2 == 0) {
            hzg.W(obj);
            if (h1jVar == h1j.REFRESH) {
                k530.l("Called for REFRESH but this should only be called for either APPEND or PREPEND loads. This error indicates a bug in the Paging library. Please file a bug report in Buganizer.");
                return null;
            }
            tto ttoVar2 = this.l;
            oilVar = ttoVar2.a;
            mtoVar.h = h1jVar;
            mtoVar.i = ttoVar2;
            mtoVar.j = oilVar;
            mtoVar.m = 1;
            if (oilVar.a(mtoVar) == vo6Var) {
                return vo6Var;
            }
            ttoVar = ttoVar2;
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            oil oilVar2 = mtoVar.j;
            ttoVar = mtoVar.i;
            h1j h1jVar2 = mtoVar.h;
            hzg.W(obj);
            oilVar = oilVar2;
            h1jVar = h1jVar2;
        }
        try {
            wto wtoVar = ttoVar.b;
            int i3 = wtoVar.e;
            ArrayList arrayList = wtoVar.c;
            int i4 = -i3;
            int size = (arrayList.size() - wtoVar.e) - 1;
            if (arrayList.isEmpty()) {
                return Unit.a;
            }
            this.i.q(h1jVar, h1jVar == h1j.APPEND ? new yn20(size, iz4.i(((u1p) CollectionsKt.d0(arrayList)).b), wtoVar.e() - 1, 0, i4, size) : new yn20(i4, 0, 0, wtoVar.e() - 1, i4, size));
            Unit unit = Unit.a;
            return Unit.a;
        } finally {
            oilVar.c(null);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object f(u1p u1pVar, yk6 yk6Var) {
        nto ntoVar;
        u1p u1pVar2;
        tto ttoVar;
        oil oilVar;
        Object obj;
        if (yk6Var instanceof nto) {
            ntoVar = (nto) yk6Var;
            int i = ntoVar.m;
            if ((i & Level.ALL_INT) != 0) {
                ntoVar.m = i - Level.ALL_INT;
            } else {
                ntoVar = new nto(this, yk6Var);
            }
        } else {
            ntoVar = new nto(this, yk6Var);
        }
        Object obj2 = ntoVar.k;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = ntoVar.m;
        if (i2 == 0) {
            hzg.W(obj2);
            tto ttoVar2 = this.l;
            oil oilVar2 = ttoVar2.a;
            ntoVar.h = u1pVar;
            ntoVar.i = ttoVar2;
            ntoVar.j = oilVar2;
            ntoVar.m = 1;
            if (oilVar2.a(ntoVar) == vo6Var) {
                return vo6Var;
            }
            u1pVar2 = u1pVar;
            ttoVar = ttoVar2;
            oilVar = oilVar2;
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            oilVar = ntoVar.j;
            ttoVar = ntoVar.i;
            u1pVar2 = ntoVar.h;
            hzg.W(obj2);
        }
        try {
            wto wtoVar = ttoVar.b;
            u1pVar2.getClass();
            int iHashCode = u1pVar2.hashCode();
            LinkedHashMap linkedHashMap = wtoVar.d;
            if (linkedHashMap.containsKey(Integer.valueOf(iHashCode))) {
                obj = linkedHashMap.get(Integer.valueOf(iHashCode));
            } else {
                i1f.w("Load key not found for Page ", u1pVar2, ". This likely indicates an error in the library. Please file a bug in the Buganizer.");
                obj = null;
            }
            return obj;
        } finally {
            oilVar.c(null);
        }
    }

    public final r1p g(h1j h1jVar, Object obj) {
        int i = h1jVar == h1j.REFRESH ? this.e : this.c.a;
        h1jVar.getClass();
        int i2 = o1p.a[h1jVar.ordinal()];
        if (i2 == 1) {
            return new q1p(i, obj);
        }
        if (i2 == 2) {
            if (obj != null) {
                return new p1p(i, obj);
            }
            k530.l("key cannot be null for prepend");
            return null;
        }
        if (i2 != 3) {
            k530.a();
            return null;
        }
        if (obj != null) {
            return new n1p(i, obj);
        }
        k530.l("key cannot be null for append");
        return null;
    }

    public final Object i(wto wtoVar, h1j h1jVar, int i, int i2) {
        int i3;
        wtoVar.getClass();
        int i4 = uto.a[h1jVar.ordinal()];
        if (i4 == 1) {
            k530.l("Cannot get loadId for loadType: REFRESH");
            return null;
        }
        if (i4 == 2) {
            i3 = wtoVar.h;
        } else {
            if (i4 != 3) {
                k530.a();
                return null;
            }
            i3 = wtoVar.i;
        }
        if (i != i3 || (wtoVar.m.i(h1jVar) instanceof z0j) || i2 >= this.c.b) {
            return null;
        }
        h1j h1jVar2 = h1j.PREPEND;
        ArrayList arrayList = wtoVar.c;
        return h1jVar == h1jVar2 ? ((u1p) CollectionsKt.U(arrayList)).c : ((u1p) CollectionsKt.d0(arrayList)).d;
    }

    public final Object j(h1j h1jVar, bo20 bo20Var, qto qtoVar) throws Throwable {
        if (fto.a[h1jVar.ordinal()] == 1) {
            Object objC = c(qtoVar);
            return objC == vo6.COROUTINE_SUSPENDED ? objC : Unit.a;
        }
        if (bo20Var != null) {
            this.i.q(h1jVar, bo20Var);
            return Unit.a;
        }
        k530.f("Cannot retry APPEND / PREPEND load on PagingSource without ViewportHint");
        return null;
    }

    public final Object k(wto wtoVar, h1j h1jVar, z0j z0jVar, yk6 yk6Var) {
        vge vgeVar = wtoVar.m;
        if (vgeVar.i(h1jVar).equals(z0jVar)) {
            return Unit.a;
        }
        vgeVar.H(h1jVar, z0jVar);
        Object objSend = this.k.send(new oso(vgeVar.I(), null), yk6Var);
        return objSend == vo6.COROUTINE_SUSPENDED ? objSend : Unit.a;
    }

    public final Object l(wto wtoVar, h1j h1jVar, yk6 yk6Var) {
        vge vgeVar = wtoVar.m;
        c1j c1jVarI = vgeVar.i(h1jVar);
        a1j a1jVar = a1j.b;
        if (c1jVarI.equals(a1jVar)) {
            return Unit.a;
        }
        vgeVar.H(h1jVar, a1jVar);
        Object objSend = this.k.send(new oso(vgeVar.I(), null), yk6Var);
        return objSend == vo6.COROUTINE_SUSPENDED ? objSend : Unit.a;
    }

    public final void m(to6 to6Var) {
        Continuation continuation = null;
        ln1.f0(to6Var, null, null, new rto(this, continuation, (byte) 0), 3);
        ln1.f0(to6Var, null, null, new rto(this, continuation, (byte) 1), 3);
    }
}
