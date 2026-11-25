package defpackage;

import io.ktor.http.ContentType;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public abstract class wg1 {
    public static final ckl a = ckl.e(ContentType.Message.TYPE);
    public static final ckl b = ckl.e("replaceWith");
    public static final ckl c = ckl.e("level");
    public static final ckl d = ckl.e("expression");
    public static final ckl e = ckl.e("imports");

    public static final no3 a(zkh zkhVar, String str, String str2, String str3) {
        zkhVar.getClass();
        no3 no3Var = new no3(zkhVar, j2x.o, sjk.e(new Pair(d, new idx((Object) str2)), new Pair(e, new p52(y9a.b, new c1(zkhVar, (byte) 4)))));
        evd evdVar = j2x.m;
        Pair pair = new Pair(a, new idx((Object) str));
        Pair pair2 = new Pair(b, new xg1((Object) no3Var));
        evd evdVar2 = j2x.n;
        evdVar2.getClass();
        return new no3(zkhVar, evdVar, sjk.e(pair, pair2, new Pair(c, new fsa(new jn4(evdVar2.b(), evdVar2.a.g()), ckl.e(str3)))));
    }
}
