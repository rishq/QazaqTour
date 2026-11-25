package defpackage;

import java.util.EnumMap;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class qt50 implements hg60, o33, g750, zv50, it60 {
    public Object b;

    public /* synthetic */ qt50(Object obj) {
        this.b = obj;
    }

    @Override // defpackage.g750
    /* JADX INFO: renamed from: a */
    public void mo635a(Object obj) {
        ow60 ow60Var = (ow60) obj;
        int i = fq60.Z;
        int i2 = ((at60) this.b).e;
        gu60 gu60VarG = ow60Var.g();
        ow60Var.i(gu60VarG, 4, new ad2(gu60VarG, i2));
    }

    public void b(jo joVar, long j, Long l, String str) {
        f000 f000VarA = ((pa50) this.b).a();
        f000VarA.B("plaac_ts", Long.toString(j));
        f000VarA.B("ad_format", joVar.name());
        f000VarA.B("action", "is_ad_available");
        if (l != null) {
            f000VarA.B("plaay_ts", Long.toString(l.longValue()));
        }
        if (str != null) {
            f000VarA.B("gqi", str);
        }
        f000VarA.Q();
    }

    public void c(EnumMap enumMap, long j) {
        f000 f000VarA = ((pa50) this.b).a();
        f000VarA.B("action", "start_preload");
        f000VarA.B("sp_ts", Long.toString(j));
        for (jo joVar : enumMap.keySet()) {
            String strValueOf = String.valueOf(joVar.name().toLowerCase(Locale.ENGLISH));
            f000VarA.B(strValueOf.concat("_count"), Integer.toString(((Integer) enumMap.get(joVar)).intValue()));
        }
        f000VarA.Q();
    }

    @Override // defpackage.it60
    public boolean d(Class cls) {
        for (it60 it60Var : (it60[]) this.b) {
            if (it60Var.d(cls)) {
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.zv50
    public void e(int i, long j) {
        ((es60) this.b).i.v(i, System.currentTimeMillis() - j);
    }

    public void f(jo joVar, String str, String str2, long j, String str3) {
        f000 f000VarA = ((pa50) this.b).a();
        f000VarA.B(str2, Long.toString(j));
        f000VarA.B("ad_format", joVar == null ? "unknown" : joVar.name());
        if (str != null) {
            f000VarA.B("action", str);
        }
        if (str3 != null) {
            f000VarA.B("gqi", str3);
        }
        f000VarA.Q();
    }

    @Override // defpackage.zv50
    public void g(int i, long j, String str) {
        ((es60) this.b).i.w(i, System.currentTimeMillis() - j, null, null, str);
    }

    @Override // defpackage.it60
    public nu60 h(Class cls) {
        for (it60 it60Var : (it60[]) this.b) {
            if (it60Var.d(cls)) {
                return it60Var.h(cls);
            }
        }
        k530.o("No factory is available for message type: ".concat(cls.getName()));
        return null;
    }

    @Override // defpackage.o33
    public void j(ict ictVar) {
        al60 al60Var = (al60) ictVar;
        boolean zIsSuccess = al60Var.b.isSuccess();
        hey heyVar = (hey) this.b;
        if (zIsSuccess) {
            heyVar.b(al60Var.c);
        } else {
            heyVar.a(p510.Q(al60Var.b));
        }
    }

    @Override // defpackage.hg60
    public Object l(String str) {
        return ((jg60) this.b).c(str, null);
    }
}
