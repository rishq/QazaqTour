package defpackage;

import java.util.List;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicReference;
import java.util.function.UnaryOperator;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class v7b implements bib {
    public final ofy b;
    public final AtomicReference c = new AtomicReference(r7b.m);
    public final ConcurrentLinkedQueue d = new ConcurrentLinkedQueue();
    public final qj2 e;
    public final p8b f;
    public final xib g;
    public final p9b h;

    public v7b(ofy ofyVar, hz0 hz0Var, s0o s0oVar) {
        this.b = ofyVar;
        this.e = new qj2(hz0Var, (byte) 2);
        this.f = new p8b(hz0Var, 0);
        this.g = new xib(hz0Var, (byte) 0);
        this.h = new p9b(hz0Var, s0oVar, (byte) 0);
    }

    public static void c(v7b v7bVar, yd0 yd0Var, long j, ce0 ce0Var, Integer num) {
        v7bVar.getClass();
        yd0Var.getClass();
        ce0Var.getClass();
        v7bVar.b(new r8b(yd0Var, j, ce0Var, num, false));
    }

    public final void a(uh0 uh0Var) {
        uh0Var.getClass();
        this.d.add(uh0Var);
    }

    public final void b(w7b w7bVar) {
        ei0 ei0Var;
        Integer num;
        uih uihVar;
        List listW;
        List listW2;
        List listW3;
        List listW4;
        hz0 hz0Var = this.e.a;
        Long lValueOf = null;
        lValueOf = null;
        if (w7bVar instanceof ymb) {
            r7b r7bVarF = f(new oq9(w7bVar, (byte) 14));
            uh0 uh0Var = (uh0) this.d.poll();
            if (uh0Var == null) {
                uh0Var = uh0.Unknown;
            }
            uh0 uh0Var2 = uh0Var;
            uh0Var2.getClass();
            if (uh0Var2 == uh0.MapInteraction) {
                return;
            }
            Double d = r7bVarF.d;
            ai0 ai0Var = r7bVarF.k;
            if (ai0Var == null) {
                ai0Var = ai0.Unknown;
            }
            ai0 ai0Var2 = ai0Var;
            List list = r7bVarF.i;
            vie vieVar = r7bVarF.a;
            if (vieVar == null || (listW4 = hj30.W(vieVar)) == null) {
                listW4 = y9a.b;
            }
            List list2 = listW4;
            q7b q7bVar = r7bVarF.g;
            Long l = q7bVar != null ? q7bVar.a : null;
            wk0 wk0Var = q7bVar != null ? q7bVar.b : null;
            al0 al0Var = r7bVarF.e;
            List list3 = r7bVarF.f;
            Double d2 = r7bVarF.c;
            Double d3 = r7bVarF.b;
            Integer num2 = r7bVarF.h;
            long jIntValue = num2 != null ? num2.intValue() : 0L;
            Integer num3 = r7bVarF.j;
            hz0Var.b(new qlb(uh0Var2, d, list2, ai0Var2, list, l, wk0Var, al0Var, list3, Long.valueOf(num3 != null ? num3.intValue() : 0L), jIntValue, d2, d3));
            return;
        }
        boolean z = w7bVar instanceof l0c;
        AtomicReference atomicReference = this.c;
        if (z) {
            l0c l0cVar = (l0c) w7bVar;
            Object obj = atomicReference.get();
            obj.getClass();
            r7b r7bVar = (r7b) obj;
            u3c u3cVar = l0cVar.c;
            ai0 ai0Var3 = l0cVar.a;
            ai0 ai0Var4 = l0cVar.b;
            u3cVar.getClass();
            ai0Var3.getClass();
            ai0Var4.getClass();
            String value = u3cVar.getValue();
            Double d4 = r7bVar.d;
            ai0 ai0Var5 = r7bVar.k;
            if (ai0Var5 == null) {
                ai0Var5 = ai0.Unknown;
            }
            ai0 ai0Var6 = ai0Var5;
            List list4 = r7bVar.i;
            vie vieVar2 = r7bVar.a;
            if (vieVar2 == null || (listW3 = hj30.W(vieVar2)) == null) {
                listW3 = y9a.b;
            }
            List list5 = listW3;
            q7b q7bVar2 = r7bVar.g;
            Long l2 = q7bVar2 != null ? q7bVar2.a : null;
            wk0 wk0Var2 = q7bVar2 != null ? q7bVar2.b : null;
            al0 al0Var2 = r7bVar.e;
            List list6 = r7bVar.f;
            Double d5 = r7bVar.c;
            Double d6 = r7bVar.b;
            Integer num4 = r7bVar.h;
            long jIntValue2 = num4 != null ? num4.intValue() : 0L;
            Integer num5 = r7bVar.j;
            hz0Var.b(new t3c(d4, list5, ai0Var6, list4, l2, wk0Var2, al0Var2, list6, value, ai0Var3, Long.valueOf(num5 != null ? num5.intValue() : 0L), Long.valueOf(jIntValue2), d5, ai0Var4, d6));
            return;
        }
        if (!(w7bVar instanceof t8b)) {
            if (w7bVar instanceof bjb) {
                bjb bjbVar = (bjb) w7bVar;
                hz0 hz0Var2 = this.g.a;
                if (bjbVar instanceof ajb) {
                    hz0Var2.b(new qen(yn0.Explore, ((ajb) bjbVar).a, null, 9));
                    return;
                } else if (!(bjbVar instanceof zib)) {
                    k530.a();
                    return;
                } else {
                    zib zibVar = (zib) bjbVar;
                    hz0Var2.b(new fen(zibVar.b, yn0.Explore, zibVar.a, null, 17));
                    return;
                }
            }
            if (!(w7bVar instanceof z9b)) {
                k530.a();
                return;
            }
            z9b z9bVar = (z9b) w7bVar;
            p9b p9bVar = this.h;
            hz0 hz0Var3 = (hz0) p9bVar.c;
            if (z9bVar instanceof y9b) {
                y9b y9bVar = (y9b) z9bVar;
                vrb vrbVar = y9bVar.a;
                trb trbVar = vrbVar.o;
                yo0 yo0Var = y9bVar.b;
                String strValueOf = String.valueOf(vrbVar.a);
                Double dValueOf = (trbVar == null || (uihVar = trbVar.a) == null) ? null : Double.valueOf(uihVar.c().a);
                if (trbVar != null && (num = trbVar.c) != null) {
                    lValueOf = Long.valueOf(num.intValue());
                }
                hz0Var3.b(new kcp(yo0Var, dValueOf, lValueOf, strValueOf));
                return;
            }
            if (!(z9bVar instanceof x9b)) {
                k530.a();
                return;
            }
            x9b x9bVar = (x9b) z9bVar;
            ci0 ci0Var = ci0.ExploreMap;
            sm30 sm30Var = x9bVar.a;
            if (sm30Var instanceof u7b) {
                ei0Var = ei0.DownloadArea;
            } else {
                if (!(sm30Var instanceof t7b)) {
                    k530.a();
                    return;
                }
                ei0Var = ei0.BuildCustomRoute;
            }
            hz0Var3.b(new i7c(ci0Var, ei0Var, Boolean.valueOf(x9bVar.e), Long.valueOf(x9bVar.c), Long.valueOf(x9bVar.b), Boolean.valueOf(((s0o) p9bVar.d).isConnected()), Boolean.valueOf(x9bVar.d)));
            return;
        }
        t8b t8bVar = (t8b) w7bVar;
        Object obj2 = atomicReference.get();
        obj2.getClass();
        r7b r7bVar2 = (r7b) obj2;
        xh00 xh00Var = r7bVar2.l;
        hz0 hz0Var4 = this.f.a;
        Integer num6 = r7bVar2.h;
        q7b q7bVar3 = r7bVar2.g;
        vie vieVar3 = r7bVar2.a;
        ai0 ai0Var7 = r7bVar2.k;
        if (t8bVar instanceof r8b) {
            r8b r8bVar = (r8b) t8bVar;
            yd0 yd0Var = r8bVar.a;
            long j = r8bVar.b;
            ce0 ce0Var = r8bVar.c;
            Integer num7 = r8bVar.d;
            boolean z2 = r8bVar.e;
            yd0Var.getClass();
            ce0Var.getClass();
            long jIntValue3 = num7 != null ? num7.intValue() : 0L;
            boolean z3 = z2 && xh00Var == xh00.RecentlyViewed;
            boolean z4 = z2 && xh00Var == xh00.Recommended;
            Double d7 = r7bVar2.d;
            y9a y9aVar = y9a.b;
            if (ai0Var7 == null) {
                ai0Var7 = ai0.Unknown;
            }
            hz0Var4.b(new q8b(d7, yd0Var, j, jIntValue3, ce0Var, y9aVar, (vieVar3 == null || (listW2 = hj30.W(vieVar3)) == null) ? y9aVar : listW2, ai0Var7, r7bVar2.i, Boolean.valueOf(z3), Boolean.valueOf(z4), q7bVar3 != null ? q7bVar3.a : null, q7bVar3 != null ? q7bVar3.b : null, r7bVar2.e, r7bVar2.f, num6 != null ? num6.intValue() : 0L, r7bVar2.c, r7bVar2.b));
            return;
        }
        if (!(t8bVar instanceof s8b)) {
            k530.a();
            return;
        }
        y8b y8bVar = ((s8b) t8bVar).a;
        long j2 = y8bVar.a;
        ce0 ce0Var2 = y8bVar.c;
        int i = y8bVar.b;
        boolean z5 = y8bVar.d;
        ce0Var2.getClass();
        long j3 = i;
        boolean z6 = z5 && xh00Var == xh00.RecentlyViewed;
        boolean z7 = z5 && xh00Var == xh00.Recommended;
        Double d8 = r7bVar2.d;
        if (ai0Var7 == null) {
            ai0Var7 = ai0.Unknown;
        }
        ai0 ai0Var8 = ai0Var7;
        List list7 = r7bVar2.i;
        if (vieVar3 == null || (listW = hj30.W(vieVar3)) == null) {
            listW = y9a.b;
        }
        hz0Var4.b(new z8b(d8, j2, j3, ce0Var2, listW, ai0Var8, list7, Boolean.valueOf(z6), Boolean.valueOf(z7), q7bVar3 != null ? q7bVar3.a : null, q7bVar3 != null ? q7bVar3.b : null, r7bVar2.e, r7bVar2.f, num6 != null ? num6.intValue() : 0L, r7bVar2.c, r7bVar2.b));
    }

    public final void d(ai0 ai0Var, ai0 ai0Var2, u3c u3cVar) {
        ai0Var.getClass();
        ai0Var2.getClass();
        u3cVar.getClass();
        b(new l0c(ai0Var, ai0Var2, u3cVar));
    }

    public final void e(int i, int i2) {
        b(new ymb(i, i2));
    }

    public final r7b f(final Function1 function1) {
        tfj.i(this.b.a(), "ExploreAnalyticsLogger", "Updating Explore analytics context", null, 12);
        Object objUpdateAndGet = this.c.updateAndGet(new UnaryOperator() { // from class: s7b
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                r7b r7bVar = (r7b) obj;
                p7b p7bVar = new p7b();
                p7bVar.a = r7bVar.a;
                p7bVar.b = r7bVar.b;
                p7bVar.c = r7bVar.c;
                p7bVar.d = r7bVar.d;
                p7bVar.e = r7bVar.e;
                p7bVar.f = r7bVar.f;
                p7bVar.g = r7bVar.g;
                p7bVar.h = r7bVar.h;
                p7bVar.i = r7bVar.i;
                p7bVar.j = r7bVar.j;
                p7bVar.k = r7bVar.k;
                p7bVar.l = r7bVar.l;
                function1.invoke(p7bVar);
                return new r7b(p7bVar.a, p7bVar.b, p7bVar.c, p7bVar.d, p7bVar.e, p7bVar.f, p7bVar.g, p7bVar.h, p7bVar.i, p7bVar.j, p7bVar.k, p7bVar.l);
            }
        });
        objUpdateAndGet.getClass();
        return (r7b) objUpdateAndGet;
    }

    @Override // defpackage.bib
    public final void k3(aib aibVar) {
        if (aibVar instanceof w7b) {
            b((w7b) aibVar);
        }
    }
}
