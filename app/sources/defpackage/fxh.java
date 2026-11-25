package defpackage;

import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class fxh implements Function0 {
    public final /* synthetic */ byte b;
    public final gxh c;

    public /* synthetic */ fxh(gxh gxhVar, byte b) {
        this.b = b;
        this.c = gxhVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() throws IllegalAccessException, InvocationTargetException {
        byte b = this.b;
        gxh gxhVar = this.c;
        switch (b) {
            case 0:
                return zms.a(vbh.E(vbh.A(gxhVar.b.a))).a();
            case 1:
                evd evdVarE = gxhVar.e();
                ans ansVar = gxhVar.b;
                opv opvVar = gxhVar.a;
                if (evdVarE == null) {
                    return oua.c(mua.NOT_FOUND_FQNAME_FOR_JAVA_ANNOTATION, ansVar.toString());
                }
                b00 b00Var = (b00) opvVar.b;
                zkh zkhVar = ((aal) b00Var.h).f;
                zkhVar.getClass();
                String str = v6h.a;
                jn4 jn4VarF = v6h.f(evdVarE);
                x9l x9lVarJ = jn4VarF != null ? zkhVar.j(jn4VarF.a()) : null;
                if (x9lVarJ == null) {
                    kns knsVar = new kns(vbh.E(vbh.A(ansVar.a)));
                    un8 un8Var = (un8) ((c6j) b00Var.f).c;
                    if (un8Var == null) {
                        Intrinsics.l("resolver");
                        throw null;
                    }
                    x9lVarJ = un8Var.N(knsVar);
                    if (x9lVarJ == null) {
                        x9lVarJ = vbh.v((aal) b00Var.h, new jn4(evdVarE.b(), evdVarE.a.g()), ((r79) b00Var.d).c().l);
                    }
                }
                return x9lVarJ.H();
            default:
                ArrayList<bns> arrayListC = gxhVar.b.c();
                ArrayList arrayList = new ArrayList();
                for (bns bnsVar : arrayListC) {
                    ckl cklVar = bnsVar.a;
                    if (cklVar == null) {
                        cklVar = bbh.b;
                    }
                    z66 z66VarA = gxhVar.a(bnsVar);
                    Pair pair = z66VarA != null ? new Pair(cklVar, z66VarA) : null;
                    if (pair != null) {
                        arrayList.add(pair);
                    }
                }
                return sjk.l(arrayList);
        }
    }
}
