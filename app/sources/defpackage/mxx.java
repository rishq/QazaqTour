package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class mxx extends lwx implements Function2 {
    public boolean h;
    public /* synthetic */ Object i;
    public final /* synthetic */ sxx j;
    public final /* synthetic */ float k;
    public final /* synthetic */ te1 l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mxx(sxx sxxVar, float f, te1 te1Var, Continuation continuation) {
        super(2, continuation);
        this.j = sxxVar;
        this.k = f;
        this.l = te1Var;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        mxx mxxVar = new mxx(this.j, this.k, this.l, continuation);
        mxxVar.i = obj;
        return mxxVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((mxx) create((er9) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        sxx sxxVar = this.j;
        uhl uhlVar = sxxVar.d;
        uhl uhlVar2 = sxxVar.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        boolean z = this.h;
        try {
            if (!z) {
                hzg.W(obj);
                er9 er9Var = (er9) this.i;
                bls blsVar = new bls();
                blsVar.b = sxxVar.g.g();
                float f = this.k;
                ((nqw) uhlVar2).setValue(new Float(f));
                ((nqw) uhlVar).setValue(Boolean.TRUE);
                hb1 hb1VarA = cn3.a(blsVar.b);
                Float f2 = new Float(f);
                te1 te1Var = this.l;
                um2 um2Var = new um2(er9Var, blsVar, (byte) 18);
                this.h = true;
                obj = hb1.b(hb1VarA, f2, te1Var, um2Var, this, 4);
                if (obj == vo6Var) {
                    return vo6Var;
                }
            } else {
                if (!z) {
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                hzg.W(obj);
            }
            ((nqw) uhlVar2).setValue(null);
            ((nqw) uhlVar).setValue(Boolean.FALSE);
            return Unit.a;
        } catch (Throwable th) {
            ((nqw) uhlVar2).setValue(null);
            ((nqw) uhlVar).setValue(Boolean.FALSE);
            throw th;
        }
    }
}
