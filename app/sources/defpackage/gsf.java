package defpackage;

import com.qazaqtour.qazaqtour.R;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class gsf extends lwx implements Function2 {
    public Object h;
    public hsf i;
    public ae0 j;
    public hrf k;
    public boolean l;
    public boolean m;
    public byte n;
    public final /* synthetic */ hsf o;
    public final /* synthetic */ String p;
    public final /* synthetic */ boolean q;
    public final /* synthetic */ boolean r;
    public final /* synthetic */ ae0 s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gsf(hsf hsfVar, String str, boolean z, boolean z2, ae0 ae0Var, Continuation continuation) {
        super(2, continuation);
        this.o = hsfVar;
        this.p = str;
        this.q = z;
        this.r = z2;
        this.s = ae0Var;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        return new gsf(this.o, this.p, this.q, this.r, this.s, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((gsf) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0092  */
    /* JADX WARN: Code duplicated, block: B:27:0x009b  */
    /* JADX WARN: Code duplicated, block: B:30:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:33:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:34:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:37:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:38:0x00da  */
    /* JADX WARN: Code duplicated, block: B:44:0x010b  */
    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        Object objD;
        boolean z;
        Object objC;
        hsf hsfVar;
        hrf hrfVar;
        ae0 ae0Var;
        boolean z2;
        duf bufVar;
        xme xmeVar;
        ctf ctfVar;
        ws10 ws10Var;
        w30 w30Var;
        long j;
        boolean zB;
        hsf hsfVar2 = this.o;
        e6x e6xVar = hsfVar2.g;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        byte b = this.n;
        if (b == 0) {
            hzg.W(obj);
            e6xVar.m(null, jsf.a);
            auf aufVar = hsfVar2.c;
            this.n = (byte) 1;
            objD = aufVar.d(this.p, this);
            if (objD != vo6Var) {
            }
            return vo6Var;
        }
        if (b == 1) {
            hzg.W(obj);
            objD = ((gct) obj).b;
        } else {
            if (b != 2) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            z2 = this.m;
            boolean z3 = this.l;
            hrfVar = this.k;
            ae0 ae0Var2 = this.j;
            hsfVar = this.i;
            Object obj2 = this.h;
            hzg.W(obj);
            z = z3;
            ae0Var = ae0Var2;
            objD = obj2;
            objC = obj;
        }
        htf htfVar = (htf) objC;
        if (z) {
            bufVar = new buf(R.string.hike_together_event_created);
        } else {
            bufVar = cuf.a;
        }
        hsfVar.E6(hrfVar, htfVar, bufVar);
        euf eufVar = hrfVar.d;
        xmeVar = hsfVar.f;
        ctfVar = hrfVar.c;
        if (z2) {
            xmeVar.A(new arf(xme.i(ctfVar), xme.E(ctfVar), hrfVar.a));
        }
        ws10Var = hsfVar.d.a.k;
        ws10Var.getClass();
        if (ws10Var.t()) {
            w30Var = new w30(ws10Var.p());
        } else {
            w30Var = null;
        }
        j = eufVar.a;
        if (w30Var == null) {
            zB = false;
        } else {
            zB = w30.b(w30Var.a, j);
        }
        xmeVar.A(new yqf(xme.i(ctfVar), ae0Var, hrfVar.a, Boolean.valueOf(z2), Boolean.valueOf(zB), String.valueOf(eufVar.a), xme.E(ctfVar)));
        if (gct.b(objD) != null) {
            hsfVar2.l = null;
            e6xVar.m(null, isf.a);
        }
        return Unit.a;
        ect ectVar = gct.c;
        if (!(objD instanceof fct)) {
            hrf hrfVar2 = (hrf) objD;
            dl dlVar = hsfVar2.e;
            ctf ctfVar2 = hrfVar2.c;
            this.h = objD;
            this.i = hsfVar2;
            ae0 ae0Var3 = this.s;
            this.j = ae0Var3;
            this.k = hrfVar2;
            z = this.q;
            this.l = z;
            boolean z4 = this.r;
            this.m = z4;
            this.n = (byte) 2;
            if (ctfVar2 instanceof btf) {
                objC = dlVar.A(((btf) ctfVar2).a, this);
            } else {
                if (!(ctfVar2 instanceof atf)) {
                    k530.a();
                    return null;
                }
                objC = dlVar.c(((atf) ctfVar2).a, this);
            }
            if (objC != vo6Var) {
                hsfVar = hsfVar2;
                hrfVar = hrfVar2;
                ae0Var = ae0Var3;
                z2 = z4;
                htf htfVar2 = (htf) objC;
                if (z) {
                    bufVar = new buf(R.string.hike_together_event_created);
                } else {
                    bufVar = cuf.a;
                }
                hsfVar.E6(hrfVar, htfVar2, bufVar);
                euf eufVar2 = hrfVar.d;
                xmeVar = hsfVar.f;
                ctfVar = hrfVar.c;
                if (z2) {
                    xmeVar.A(new arf(xme.i(ctfVar), xme.E(ctfVar), hrfVar.a));
                }
                ws10Var = hsfVar.d.a.k;
                ws10Var.getClass();
                if (ws10Var.t()) {
                    w30Var = new w30(ws10Var.p());
                } else {
                    w30Var = null;
                }
                j = eufVar2.a;
                if (w30Var == null) {
                    zB = false;
                } else {
                    zB = w30.b(w30Var.a, j);
                }
                xmeVar.A(new yqf(xme.i(ctfVar), ae0Var, hrfVar.a, Boolean.valueOf(z2), Boolean.valueOf(zB), String.valueOf(eufVar2.a), xme.E(ctfVar)));
            }
            return vo6Var;
        }
        if (gct.b(objD) != null) {
            hsfVar2.l = null;
            e6xVar.m(null, isf.a);
        }
        return Unit.a;
    }
}
