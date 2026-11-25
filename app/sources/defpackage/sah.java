package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class sah extends act implements y3e {
    public uah h;
    public boolean i;
    public /* synthetic */ zj8 j;
    public final /* synthetic */ uah k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sah(uah uahVar, Continuation continuation) {
        super(3, continuation);
        this.k = uahVar;
    }

    @Override // defpackage.y3e
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        sah sahVar = new sah(this.k, (Continuation) obj3);
        sahVar.j = (zj8) obj;
        return sahVar.invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        uah uahVar = this.k;
        short s = uahVar.c;
        m3 m3Var = uahVar.a;
        zj8 zj8Var = this.j;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        boolean z = this.i;
        if (!z) {
            hzg.W(obj);
            byte bV = m3Var.v();
            if (bV == 1) {
                return uahVar.d(true);
            }
            if (bV == 0) {
                return uahVar.d(false);
            }
            if (bV != 6) {
                if (bV != 8) {
                    m3.q(m3Var, "Can't begin reading element, unexpected token", 0, null, 6);
                    throw null;
                }
                int i = uahVar.d + 1;
                uahVar.d = i;
                if (i >= s) {
                    keh.l0(s);
                    throw null;
                }
                w8h w8hVarB = uahVar.b();
                uahVar.d--;
                return w8hVarB;
            }
            int i2 = uahVar.d + 1;
            uahVar.d = i2;
            if (i2 >= s) {
                keh.l0(s);
                throw null;
            }
            this.j = null;
            this.h = uahVar;
            this.i = true;
            obj = uahVar.c(zj8Var, this);
            if (obj == vo6Var) {
                return vo6Var;
            }
        } else {
            if (!z) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            uahVar = this.h;
            hzg.W(obj);
        }
        k9h k9hVar = (k9h) obj;
        uahVar.d--;
        return k9hVar;
    }
}
