package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class ec4 implements Function2 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ float c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ b4e g;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object i;

    public /* synthetic */ ec4(ks ksVar, q0k q0kVar, Function0 function0, o7l o7lVar, uhl uhlVar, float f, fp9 fp9Var) {
        this.b = (byte) 2;
        this.d = ksVar;
        this.e = q0kVar;
        this.g = function0;
        this.i = o7lVar;
        this.f = uhlVar;
        this.c = f;
        this.h = fp9Var;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        Object obj3 = this.i;
        Object obj4 = this.h;
        b4e b4eVar = this.g;
        Object obj5 = this.f;
        Object obj6 = this.e;
        Object obj7 = this.d;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                sm30.b((cnj) obj7, (String) obj6, (String) obj5, this.c, (Function0) b4eVar, (Function0) obj4, (o7l) obj3, (rk5) obj, p45.i0(1));
                break;
            case 1:
                m1i m1iVar = (m1i) obj7;
                i8e i8eVar = (i8e) obj6;
                Function1 function1 = (Function1) obj5;
                Function1 function2 = (Function1) b4eVar;
                z9e z9eVar = (z9e) obj4;
                i1r i1rVar = (i1r) obj3;
                rk5 rk5Var = (rk5) obj;
                int iIntValue = ((Integer) obj2).intValue();
                wce wceVar = (wce) rk5Var;
                if (wceVar.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                    u8o.i(m1iVar, i8eVar, szr.K(166152330, wceVar, new zt1(function2, (byte) 3)), szr.K(-1294499345, wceVar, new gae(z9eVar, function2, i1rVar, function1, (byte) 0)), this.c, function1, wceVar, 3464);
                } else {
                    wceVar.w0();
                }
                break;
            case 2:
                ks ksVar = (ks) obj7;
                q0k q0kVar = (q0k) obj6;
                Function0 function0 = (Function0) b4eVar;
                o7l o7lVar = (o7l) obj3;
                uhl uhlVar = (uhl) obj5;
                fp9 fp9Var = (fp9) obj4;
                rk5 rk5Var2 = (rk5) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                wce wceVar2 = (wce) rk5Var2;
                if (wceVar2.t0(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    chg.d.k(((Boolean) uhlVar.getValue()).booleanValue(), ksVar, q0kVar.a, function0, o7lVar, null, null, null, null, null, null, szr.K(122819091, wceVar2, new c99(q0kVar, function0, this.c, fp9Var)), wceVar2, 100859904, 1728);
                } else {
                    wceVar2.w0();
                }
                break;
            default:
                ((Integer) obj2).getClass();
                baj.I((kbe) obj7, (dol) obj6, (j9z) obj5, this.c, (Function1) b4eVar, (Function1) obj4, (o7l) obj3, (rk5) obj, p45.i0(513));
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ ec4(m1i m1iVar, i8e i8eVar, float f, Function1 function1, Function1 function2, z9e z9eVar, i1r i1rVar) {
        this.b = (byte) 1;
        this.d = m1iVar;
        this.e = i8eVar;
        this.c = f;
        this.f = function1;
        this.g = function2;
        this.h = z9eVar;
        this.i = i1rVar;
    }

    public /* synthetic */ ec4(Object obj, Object obj2, Object obj3, float f, b4e b4eVar, b4e b4eVar2, o7l o7lVar, int i, byte b) {
        this.b = b;
        this.d = obj;
        this.e = obj2;
        this.f = obj3;
        this.c = f;
        this.g = b4eVar;
        this.h = b4eVar2;
        this.i = o7lVar;
    }
}
