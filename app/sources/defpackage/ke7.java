package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class ke7 implements Function0 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ ke7(i77 i77Var, h57 h57Var, Long l, boolean z) {
        this.b = (byte) 0;
        this.d = i77Var;
        this.e = h57Var;
        this.f = l;
        this.c = z;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        cg0 cg0Var;
        byte b = this.b;
        Continuation continuation = null;
        byte b2 = 2;
        Object obj = this.f;
        Object obj2 = this.e;
        Object obj3 = this.d;
        boolean z = this.c;
        switch (b) {
            case 0:
                Long l = (Long) obj;
                hz0 hz0Var = ((i77) obj3).b;
                int i = le7.b[((h57) obj2).ordinal()];
                if (i == 1) {
                    cg0Var = cg0.PhotoTour;
                } else {
                    if (i != 2) {
                        k530.a();
                        return null;
                    }
                    cg0Var = cg0.TrailPreview;
                }
                hz0Var.b(new i57(cg0Var, l, Boolean.valueOf(z)));
                return Unit.a;
            case 1:
                Function0 function0 = (Function0) obj3;
                Function0 function1 = (Function0) obj2;
                ((uhl) obj).setValue(Boolean.FALSE);
                if (z) {
                    function0.invoke();
                } else {
                    function1.invoke();
                }
                return Unit.a;
            case 2:
                ypr yprVar = (ypr) obj3;
                bls blsVar = (bls) obj2;
                bls blsVar2 = (bls) obj;
                boolean zB = yprVar.b();
                to6 to6Var = yprVar.a;
                fqw fqwVar = yprVar.h;
                if (zB != z) {
                    ((nqw) yprVar.d).setValue(Boolean.valueOf(z));
                    yprVar.f.h(0.0f);
                    ln1.f0(to6Var, null, null, new y01(yprVar, z ? fqwVar.g() : 0.0f, continuation, b2), 3);
                }
                yprVar.g.h(blsVar.b);
                float f = blsVar2.b;
                if (fqwVar.g() != f) {
                    fqwVar.h(f);
                    if (yprVar.b()) {
                        ln1.f0(to6Var, null, null, new y01(yprVar, f, continuation, b2), 3);
                    }
                }
                return Unit.a;
            case 3:
                Function1 function2 = (Function1) obj3;
                Function0 function3 = (Function0) obj2;
                Function0 function4 = (Function0) obj;
                if (z) {
                    function2.invoke(dlw.a);
                    function3.invoke();
                } else {
                    function4.invoke();
                }
                return Unit.a;
            default:
                kif kifVar = (kif) obj3;
                Function1 function5 = (Function1) obj2;
                b220 b220Var = (b220) obj;
                if (!z) {
                    ((dfq) kifVar).a(16);
                }
                function5.invoke(b220Var);
                return Unit.a;
        }
    }

    public /* synthetic */ ke7(byte b, b4e b4eVar, Object obj, Object obj2, boolean z) {
        this.b = b;
        this.c = z;
        this.d = obj;
        this.e = b4eVar;
        this.f = obj2;
    }

    public /* synthetic */ ke7(ypr yprVar, boolean z, bls blsVar, bls blsVar2) {
        this.b = (byte) 2;
        this.d = yprVar;
        this.c = z;
        this.e = blsVar;
        this.f = blsVar2;
    }
}
