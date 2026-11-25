package defpackage;

import ch.qos.logback.classic.Level;
import java.io.File;
import java.io.IOException;
import java.util.Date;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Pair;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class yl4 {
    public static final List f = iz4.j(200, 201, 202, 204, 308);
    public static final List g = iz4.j(408, 502, 503, 504);
    public final rl4 a;
    public final ch10 b;
    public final rhl c;
    public sl4 d;
    public et8 e;

    public yl4(rl4 rl4Var, ch10 ch10Var, rhl rhlVar) {
        this.a = rl4Var;
        this.b = ch10Var;
        this.c = rhlVar;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public static final Object b(yl4 yl4Var, Function1 function1, int i, yk6 yk6Var) {
        xl4 xl4Var;
        yl4 yl4Var2;
        yl4 yl4Var3;
        if (yk6Var instanceof xl4) {
            xl4Var = (xl4) yk6Var;
            int i2 = xl4Var.l;
            if ((i2 & Level.ALL_INT) != 0) {
                xl4Var.l = i2 - Level.ALL_INT;
            } else {
                xl4Var = new xl4(yk6Var);
            }
        } else {
            xl4Var = new xl4(yk6Var);
        }
        xl4 xl4Var2 = xl4Var;
        Object objE = xl4Var2.k;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i3 = xl4Var2.l;
        Continuation continuation = null;
        try {
            if (i3 == 0) {
                hzg.W(objE);
                try {
                    xl4Var2.h = yl4Var;
                    xl4Var2.i = function1;
                    xl4Var2.j = i;
                    xl4Var2.l = 1;
                    try {
                        yl4Var.getClass();
                        try {
                            yl4Var2 = yl4Var;
                            try {
                                vl4 vl4Var = new vl4((Object) yl4Var2, System.currentTimeMillis(), continuation, (byte) 0);
                                xrx xrxVar = new xrx(xl4Var2, xl4Var2.getContext());
                                objE = wsy.e(xrxVar, true, xrxVar, vl4Var);
                                if (objE != vo6Var) {
                                    yl4Var3 = yl4Var2;
                                }
                            } catch (Exception e) {
                                e = e;
                                e = e;
                                yl4Var = yl4Var2;
                                if (!((Boolean) function1.invoke(new Integer(i))).booleanValue()) {
                                    ect ectVar = gct.c;
                                    return new fct(e);
                                }
                                xl4Var2.h = null;
                                xl4Var2.i = null;
                                xl4Var2.l = 3;
                                Object objB = b(yl4Var, function1, i + 1, xl4Var2);
                                if (objB != vo6Var) {
                                    return objB;
                                }
                            }
                        } catch (Exception e2) {
                            e = e2;
                            yl4Var2 = yl4Var;
                        }
                    } catch (Exception e3) {
                        e = e3;
                        yl4Var2 = yl4Var;
                    }
                } catch (Exception e4) {
                    e = e4;
                }
            }
            if (i3 != 1) {
                if (i3 != 2) {
                    if (i3 == 3) {
                        hzg.W(objE);
                        return ((gct) objE).b;
                    }
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                int i4 = xl4Var2.j;
                Function1 function2 = xl4Var2.i;
                yl4 yl4Var4 = xl4Var2.h;
                hzg.W(objE);
                return ((gct) objE).b;
            }
            i = xl4Var2.j;
            function1 = xl4Var2.i;
            yl4Var3 = xl4Var2.h;
            hzg.W(objE);
            Pair pair = (Pair) objE;
            qil qilVar = (qil) pair.b;
            kbt kbtVar = (kbt) pair.c;
            List list = f;
            int i5 = kbtVar.e;
            String str = kbtVar.d;
            if (list.contains(new Integer(i5))) {
                ect ectVar2 = gct.c;
                return qilVar;
            }
            if (!g.contains(new Integer(i5))) {
                ect ectVar3 = gct.c;
                return new fct(new IOException("Upload request failed: " + i5 + '/' + str));
            }
            if (((Boolean) function1.invoke(new Integer(i))).booleanValue()) {
                xl4Var2.h = yl4Var3;
                xl4Var2.i = function1;
                xl4Var2.j = i;
                xl4Var2.l = 2;
                Object objB2 = b(yl4Var3, function1, i + 1, xl4Var2);
                return objB2 == vo6Var ? vo6Var : objB2;
            }
            ect ectVar4 = gct.c;
            return new fct(new IOException("Upload request failed: " + i5 + '/' + str));
        } catch (Exception e5) {
            e = e5;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final Object a(yk6 yk6Var) {
        wl4 wl4Var;
        Object objB;
        yl4 yl4Var = this;
        if (yk6Var instanceof wl4) {
            wl4Var = (wl4) yk6Var;
            int i = wl4Var.k;
            if ((i & Level.ALL_INT) != 0) {
                wl4Var.k = i - Level.ALL_INT;
            } else {
                wl4Var = new wl4(yl4Var, yk6Var);
            }
        } else {
            wl4Var = new wl4(yl4Var, yk6Var);
        }
        Object obj = wl4Var.i;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = wl4Var.k;
        byte b = 1;
        if (i2 == 0) {
            hzg.W(obj);
            z64 z64Var = new z64(yl4Var, b);
            wl4Var.h = yl4Var;
            wl4Var.k = 1;
            objB = b(yl4Var, z64Var, 0, wl4Var);
            if (objB == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            yl4Var = wl4Var.h;
            hzg.W(obj);
            objB = ((gct) obj).b;
        }
        hzg.W(objB);
        qil qilVar = (qil) objB;
        ch10 ch10Var = yl4Var.b;
        qilVar.getClass();
        gjk gjkVar = gjk.u;
        File file = ch10Var.c;
        String string = ch10Var.b.toString();
        string.getClass();
        yg10 yg10Var = new yg10(file, string, ch10Var.e, ch10Var.f, ch10Var.g, new Date().getTime(), !ch10Var.a() ? 1 : 0, qilVar.a);
        synchronized (gjkVar) {
            if (gjk.v == null) {
                throw new IllegalStateException("UploadPersistence wasn't initialized. Have you called MuxUploadSdk.initialize(Context)?");
            }
            LinkedHashMap linkedHashMapP0 = gjkVar.P0();
            linkedHashMapP0.put(file.getAbsolutePath(), yg10Var);
            gjkVar.Z0(linkedHashMapP0);
        }
        return objB;
    }
}
