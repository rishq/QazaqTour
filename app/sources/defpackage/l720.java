package defpackage;

import ch.qos.logback.classic.Level;
import com.google.gson.Gson;
import java.time.ZonedDateTime;
import java.util.HashMap;
import java.util.Map;
import java.util.NoSuchElementException;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class l720 {
    public static final String d = rr4.l("stats_cache_", String.valueOf(ZonedDateTime.now().getYear()));
    public final k98 a;
    public final hm2 b;
    public final Gson c;

    public l720(k98 k98Var, hm2 hm2Var, Gson gson) {
        this.a = k98Var;
        this.b = hm2Var;
        this.c = gson;
    }

    public final d0r a() {
        return new d0r(d + "_" + this.b.k.p());
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(yk6 yk6Var) {
        f720 f720Var;
        String str;
        d820 d820Var;
        if (yk6Var instanceof f720) {
            f720Var = (f720) yk6Var;
            int i = f720Var.j;
            if ((i & Level.ALL_INT) != 0) {
                f720Var.j = i - Level.ALL_INT;
            } else {
                f720Var = new f720(this, yk6Var);
            }
        } else {
            f720Var = new f720(this, yk6Var);
        }
        Object objO = f720Var.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = f720Var.j;
        if (i2 == 0) {
            hzg.W(objO);
            ycd data = this.a.getData();
            f720Var.j = 1;
            objO = cn3.O(data, f720Var);
            if (objO == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(objO);
        }
        ghl ghlVar = (ghl) objO;
        if (ghlVar == null || (str = (String) ghlVar.c(a())) == null || (d820Var = (d820) this.c.fromJson(str, d820.class)) == null) {
            ect ectVar = gct.c;
            return new fct(new NoSuchElementException());
        }
        ect ectVar2 = gct.c;
        return d820Var;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object c(yk6 yk6Var) {
        g720 g720Var;
        String str;
        d820 d820Var;
        if (yk6Var instanceof g720) {
            g720Var = (g720) yk6Var;
            int i = g720Var.j;
            if ((i & Level.ALL_INT) != 0) {
                g720Var.j = i - Level.ALL_INT;
            } else {
                g720Var = new g720(this, yk6Var);
            }
        } else {
            g720Var = new g720(this, yk6Var);
        }
        Object objO = g720Var.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = g720Var.j;
        if (i2 == 0) {
            hzg.W(objO);
            ycd data = this.a.getData();
            g720Var.j = 1;
            objO = cn3.O(data, g720Var);
            if (objO == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(objO);
        }
        ghl ghlVar = (ghl) objO;
        if (ghlVar == null || (str = (String) ghlVar.c(new d0r(d6e.i(this.b.k.p(), "stats_cache_full_")))) == null || (d820Var = (d820) this.c.fromJson(str, d820.class)) == null) {
            ect ectVar = gct.c;
            return new fct(new NoSuchElementException());
        }
        ect ectVar2 = gct.c;
        return d820Var;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object d(d820 d820Var, yk6 yk6Var) {
        h720 h720Var;
        if (yk6Var instanceof h720) {
            h720Var = (h720) yk6Var;
            int i = h720Var.j;
            if ((i & Level.ALL_INT) != 0) {
                h720Var.j = i - Level.ALL_INT;
            } else {
                h720Var = new h720(this, yk6Var);
            }
        } else {
            h720Var = new h720(this, yk6Var);
        }
        Object obj = h720Var.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = h720Var.j;
        Continuation continuation = null;
        if (i2 == 0) {
            hzg.W(obj);
            i720 i720Var = new i720(this, d820Var, continuation, (byte) 0);
            h720Var.j = 1;
            if (jq6.x(this.a, i720Var, h720Var) == vo6Var) {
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
    public final Object e(d820 d820Var, yk6 yk6Var) {
        j720 j720Var;
        if (yk6Var instanceof j720) {
            j720Var = (j720) yk6Var;
            int i = j720Var.j;
            if ((i & Level.ALL_INT) != 0) {
                j720Var.j = i - Level.ALL_INT;
            } else {
                j720Var = new j720(this, yk6Var);
            }
        } else {
            j720Var = new j720(this, yk6Var);
        }
        Object obj = j720Var.h;
        Object obj2 = vo6.COROUTINE_SUSPENDED;
        int i2 = j720Var.j;
        if (i2 == 0) {
            hzg.W(obj);
            Map map = (Map) d820Var.getActivities().get(String.valueOf(ZonedDateTime.now().getYear()));
            if (map != null) {
                d820 d820Var2 = new d820();
                HashMap map2 = new HashMap();
                map2.put(String.valueOf(ZonedDateTime.now().getYear()), map);
                d820Var2.b(map2);
                j720Var.j = 1;
                if (d(d820Var2, j720Var) == obj2) {
                    return obj2;
                }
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
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0054, code lost:
    
        if (defpackage.jq6.x(r6.a, r8, r0) == r1) goto L21;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object f(defpackage.d820 r7, defpackage.yk6 r8) {
        /*
            r6 = this;
            boolean r0 = r8 instanceof defpackage.k720
            if (r0 == 0) goto L13
            r0 = r8
            k720 r0 = (defpackage.k720) r0
            int r1 = r0.k
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.k = r1
            goto L18
        L13:
            k720 r0 = new k720
            r0.<init>(r6, r8)
        L18:
            java.lang.Object r8 = r0.i
            vo6 r1 = defpackage.vo6.COROUTINE_SUSPENDED
            int r2 = r0.k
            r3 = 0
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L37
            if (r2 == r5) goto L31
            if (r2 != r4) goto L2b
            defpackage.hzg.W(r8)
            goto L57
        L2b:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.k530.f(r6)
            return r3
        L31:
            d820 r7 = r0.h
            defpackage.hzg.W(r8)
            goto L45
        L37:
            defpackage.hzg.W(r8)
            r0.h = r7
            r0.k = r5
            java.lang.Object r8 = r6.e(r7, r0)
            if (r8 != r1) goto L45
            goto L56
        L45:
            i720 r8 = new i720
            r8.<init>(r6, r7, r3, r5)
            r0.h = r3
            r0.k = r4
            k98 r6 = r6.a
            java.lang.Object r6 = defpackage.jq6.x(r6, r8, r0)
            if (r6 != r1) goto L57
        L56:
            return r1
        L57:
            kotlin.Unit r6 = kotlin.Unit.a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.l720.f(d820, yk6):java.lang.Object");
    }
}
