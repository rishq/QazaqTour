package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class odp {
    public final lr7 a;

    public odp(lr7 lr7Var) {
        this.a = lr7Var;
    }

    public final void a(s7e s7eVar, c8e c8eVar) {
        wi0 wi0VarA;
        aj0 aj0Var;
        long j = c8eVar.l;
        lr7 lr7Var = this.a;
        hz0 hz0Var = lr7Var.b;
        if (s7eVar instanceof m7e) {
            m7e m7eVar = (m7e) s7eVar;
            lr7Var.f(m7eVar.a, c8eVar, m7eVar.b);
            return;
        }
        if (s7eVar instanceof n7e) {
            n7e n7eVar = (n7e) s7eVar;
            lr7Var.g(n7eVar.a, c8eVar, n7eVar.b);
            return;
        }
        if (s7eVar instanceof o7e) {
            lr7Var.h(((o7e) s7eVar).a, c8eVar);
            return;
        }
        if (s7eVar instanceof i7e) {
            String str = ((i7e) s7eVar).a;
            wi0.Companion.getClass();
            lr7Var.a(vi0.a(str), c8eVar);
            return;
        }
        if (s7eVar instanceof j7e) {
            j7e j7eVar = (j7e) s7eVar;
            aj0 analyticsValue = j7eVar.b.getAnalyticsValue();
            String str2 = j7eVar.a;
            wi0.Companion.getClass();
            lr7Var.b(analyticsValue, vi0.a(str2), c8eVar);
            return;
        }
        if (s7eVar instanceof k7e) {
            lr7Var.c(c8eVar);
            return;
        }
        if (s7eVar instanceof l7e) {
            l7e l7eVar = (l7e) s7eVar;
            aj0 analyticsValue2 = l7eVar.b.getAnalyticsValue();
            String str3 = l7eVar.a;
            wi0.Companion.getClass();
            lr7Var.e(analyticsValue2, vi0.a(str3), c8eVar);
            return;
        }
        if (s7eVar instanceof p7e) {
            p7e p7eVar = (p7e) s7eVar;
            i8e i8eVar = p7eVar.b;
            String str4 = p7eVar.a;
            wi0.Companion.getClass();
            lr7Var.i(vi0.a(str4), i8eVar.getToggle().getAnalyticsValue(), i8eVar.getAnalyticsValue(), c8eVar);
            return;
        }
        if (!(s7eVar instanceof h7e)) {
            if (!(s7eVar instanceof r7e)) {
                if (s7eVar instanceof q7e) {
                    hz0Var.b(new jop(Long.valueOf(j), Long.valueOf(((q7e) s7eVar).a)));
                    return;
                } else {
                    k530.a();
                    return;
                }
            }
            r7e r7eVar = (r7e) s7eVar;
            String str5 = r7eVar.a;
            wi0.Companion.getClass();
            wi0 wi0VarA2 = vi0.a(str5);
            String strValueOf = String.valueOf(Long.valueOf(j).longValue());
            if (strValueOf == null) {
                strValueOf = "";
            }
            String str6 = r7eVar.b;
            wi0VarA2.getClass();
            str6.getClass();
            hz0Var.b(new chz(ov0.ParksPage, ae0.ParksPageGallery, wi0VarA2, null, null, null, null, strValueOf, null, cv0.Card, str6, 1703409));
            return;
        }
        h7e h7eVar = (h7e) s7eVar;
        String str7 = h7eVar.b;
        int i = h7eVar.a;
        if (str7.equals("Sights")) {
            wi0VarA = null;
        } else {
            wi0.Companion.getClass();
            wi0VarA = vi0.a(str7);
        }
        wi0 wi0Var = wi0VarA;
        wo0 wo0Var = str7.equals("Sights") ? wo0.TopSightsGallery : wo0.PhotosGallery;
        v7e v7eVar = h7eVar.c;
        wo0Var.getClass();
        v7eVar.getClass();
        long j2 = i;
        int i2 = t7e.a[v7eVar.ordinal()];
        if (i2 == 1) {
            aj0Var = aj0.Fullscreen;
        } else {
            if (i2 != 2) {
                k530.a();
                return;
            }
            aj0Var = aj0.List;
        }
        lr7Var.b.b(new w7p(j2, wi0Var, aj0Var, c8eVar.l, wo0Var, 32));
    }
}
