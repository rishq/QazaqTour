package defpackage;

import io.netty.util.internal.StringUtil;
import java.time.ZonedDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public abstract class iio {
    public static final upf a;

    static {
        tpf tpfVar;
        npf npfVar = new npf();
        npfVar.a = true;
        rpf rpfVar = npfVar.b;
        if (rpfVar == null) {
            rpfVar = new rpf();
            npfVar.b = rpfVar;
        }
        if (StringsKt.M("#", '\n') || StringsKt.M("#", StringUtil.CARRIAGE_RETURN)) {
            k530.l("LF and CR characters are prohibited in prefix, but was #");
            return;
        }
        rpfVar.a = "#";
        boolean z = npfVar.a;
        ppf.a.getClass();
        ppf ppfVar = ppf.b;
        rpf rpfVar2 = npfVar.b;
        if (rpfVar2 != null) {
            tpfVar = new tpf(rpfVar2.a);
        } else {
            tpf.d.getClass();
            tpfVar = tpf.e;
        }
        a = new upf(z, ppfVar, tpfVar);
    }

    public static final kfo a(jgo jgoVar, int i) {
        jgoVar.getClass();
        String str = jgoVar.b;
        igo igoVar = jgoVar.f;
        int i2 = jgoVar.c;
        Integer numValueOf = i2 == 0 ? null : Integer.valueOf(i2);
        ZonedDateTime zonedDateTime = ZonedDateTime.parse(jgoVar.d);
        zonedDateTime.getClass();
        List list = jgoVar.e;
        String str2 = igoVar.a;
        str2.getClass();
        return new kfo(str, numValueOf, zonedDateTime, list, new jfo(str2, igoVar.b, igoVar.c), i);
    }

    public static final ArrayList b(List list) {
        mz20 oz20Var;
        list.getClass();
        List<z230> list2 = list;
        ArrayList arrayList = new ArrayList(jz4.q(10, list2));
        for (z230 z230Var : list2) {
            String str = z230Var.a;
            String str2 = z230Var.c;
            if (str2 == null || str2.length() <= 0) {
                String str3 = z230Var.b;
                str3.getClass();
                oz20Var = new oz20(str3);
            } else {
                oz20Var = new nz20(str2);
            }
            arrayList.add(new pz20(str, oz20Var));
        }
        return arrayList;
    }

    public static final ArrayList c(List list, boolean z) {
        list.getClass();
        List<f330> list2 = list;
        ArrayList arrayList = new ArrayList(jz4.q(10, list2));
        for (f330 f330Var : list2) {
            String str = f330Var.a;
            ub10 ub10VarE = e(f330Var.b, z);
            ub10 ub10VarE2 = e(f330Var.c, z);
            List<r3f> list3 = f330Var.d;
            ArrayList arrayList2 = new ArrayList(jz4.q(10, list3));
            for (r3f r3fVar : list3) {
                arrayList2.add(new sz20(d(r3fVar.b), r3fVar.a));
            }
            arrayList.add(new tz20(str, ub10VarE, ub10VarE2, arrayList2));
        }
        return arrayList;
    }

    public static final long d(String str) {
        Object fctVar;
        try {
            ect ectVar = gct.c;
            String upperCase = str.toUpperCase(Locale.ROOT);
            upperCase.getClass();
            fctVar = Long.valueOf(mpf.b(upperCase, a) + 4278190080L);
        } catch (Throwable th) {
            ect ectVar2 = gct.c;
            fctVar = new fct(th);
        }
        if (gct.b(fctVar) != null) {
            fctVar = 0L;
        }
        return ((Number) fctVar).longValue();
    }

    public static final ub10 e(double d, boolean z) {
        return z ? new o9c(d) : new mc4(d);
    }
}
