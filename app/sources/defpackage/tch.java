package defpackage;

import ch.qos.logback.core.CoreConstants;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class tch implements p79 {
    public final wbh b;
    public final wbh c;
    public final jos d;

    public tch(jos josVar, bmr bmrVar, qch qchVar, boolean z, o79 o79Var) {
        josVar.getClass();
        bmrVar.getClass();
        qchVar.getClass();
        o79Var.getClass();
        wbh wbhVar = new wbh(wbh.b(zms.a(josVar.a)));
        k3g k3gVar = josVar.b;
        wbh wbhVar2 = null;
        String str = ((blh) k3gVar.d) != blh.MULTIFILE_CLASS_PART ? null : k3gVar.b;
        if (str != null && str.length() > 0) {
            wbhVar2 = new wbh(str);
        }
        new ixq(z);
        this.b = wbhVar;
        this.c = wbhVar2;
        this.d = josVar;
        uhe uheVar = ndh.k;
        uheVar.getClass();
        Integer num = (Integer) z7j.K(bmrVar, uheVar);
        if (num != null) {
            qchVar.getString(num.intValue());
        }
    }

    public final jn4 a() {
        evd evdVar;
        wbh wbhVar = this.b;
        String str = wbhVar.a;
        int iLastIndexOf = str.lastIndexOf("/");
        if (iLastIndexOf == -1) {
            evdVar = evd.c;
            if (evdVar == null) {
                wbh.a(9);
                throw null;
            }
        } else {
            evdVar = new evd(str.substring(0, iLastIndexOf).replace('/', CoreConstants.DOT));
        }
        String str2 = wbhVar.a;
        if (str2 != null) {
            return new jn4(evdVar, ckl.e(StringsKt.k0('/', str2, str2)));
        }
        wbh.a(10);
        throw null;
    }

    @Override // defpackage.p79
    public final String j() {
        return u.o(new StringBuilder("Class '"), a().a().a.a, CoreConstants.SINGLE_QUOTE_CHAR);
    }

    public final String toString() {
        return tch.class.getSimpleName() + ": " + this.b;
    }
}
