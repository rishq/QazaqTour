package defpackage;

import io.ktor.http.ContentType;
import java.util.Map;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public abstract class b5h {
    public static final ckl a = ckl.e(ContentType.Message.TYPE);
    public static final ckl b = ckl.e("allowedTargets");
    public static final ckl c = ckl.e("value");
    public static final Map d = sjk.e(new Pair(j2x.t, bbh.c), new Pair(j2x.w, bbh.d), new Pair(j2x.x, bbh.f));

    public static iwq a(evd evdVar, c5h c5hVar, opv opvVar) {
        ans ansVarA;
        evdVar.getClass();
        c5hVar.getClass();
        opvVar.getClass();
        if (evdVar.equals(j2x.m)) {
            evd evdVar2 = bbh.e;
            evdVar2.getClass();
            ans ansVarA2 = c5hVar.a(evdVar2);
            if (ansVarA2 != null) {
                return new k5h(ansVarA2, opvVar);
            }
        }
        evd evdVar3 = (evd) d.get(evdVar);
        if (evdVar3 == null || (ansVarA = c5hVar.a(evdVar3)) == null) {
            return null;
        }
        return b(ansVarA, opvVar, false);
    }

    public static iwq b(ans ansVar, opv opvVar, boolean z) {
        opvVar.getClass();
        jn4 jn4VarA = zms.a(vbh.E(vbh.A(ansVar.a)));
        evd evdVar = bbh.c;
        evdVar.getClass();
        if (jn4VarA.equals(new jn4(evdVar.b(), evdVar.a.g()))) {
            return new t6h(ansVar, opvVar);
        }
        evd evdVar2 = bbh.d;
        evdVar2.getClass();
        if (jn4VarA.equals(new jn4(evdVar2.b(), evdVar2.a.g()))) {
            return new r6h(ansVar, opvVar);
        }
        evd evdVar3 = bbh.f;
        evdVar3.getClass();
        if (jn4VarA.equals(new jn4(evdVar3.b(), evdVar3.a.g()))) {
            return new a5h(opvVar, ansVar, j2x.x);
        }
        evd evdVar4 = bbh.e;
        evdVar4.getClass();
        if (jn4VarA.equals(new jn4(evdVar4.b(), evdVar4.a.g()))) {
            return null;
        }
        return new gxh(ansVar, opvVar, z);
    }
}
