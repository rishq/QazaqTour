package defpackage;

import androidx.compose.runtime.b;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class n83 implements njy {
    public final gh5 a;
    public final kil b = new kil();
    public final uhl c = b.d(null, vlf.t);

    public n83(gh5 gh5Var) {
        this.a = gh5Var;
    }

    @Override // defpackage.njy
    public final Object a(ejy ejyVar, lwx lwxVar) {
        Object objA = kil.a(this.b, new g60(this, new m83(ejyVar), null, (byte) 5), lwxVar);
        return objA == vo6.COROUTINE_SUSPENDED ? objA : Unit.a;
    }

    public final void b(final Function0 function0, rk5 rk5Var, final int i) {
        final Function0 function1;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(723898654);
        int i2 = (wceVar.h(this) ? 32 : 16) | i;
        final byte b = 0;
        final byte b2 = 1;
        if (wceVar.t0(i2 & 1, (i2 & 19) != 18)) {
            m83 m83Var = (m83) ((nqw) this.c).getValue();
            if (m83Var == null) {
                f6s f6sVarE = wceVar.E();
                if (f6sVarE != null) {
                    f6sVarE.d = new Function2(this, function0, i, b) { // from class: l83
                        public final /* synthetic */ byte b;
                        public final /* synthetic */ n83 c;
                        public final /* synthetic */ Function0 d;

                        {
                            this.b = b;
                            this.c = this;
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            byte b3 = this.b;
                            rk5 rk5Var2 = (rk5) obj;
                            ((Integer) obj2).getClass();
                            switch (b3) {
                                case 0:
                                    this.c.b(this.d, rk5Var2, p45.i0(7));
                                    break;
                                default:
                                    this.c.b(this.d, rk5Var2, p45.i0(7));
                                    break;
                            }
                            return Unit.a;
                        }
                    };
                    return;
                }
                return;
            }
            function1 = function0;
            this.a.invoke(m83Var, m83Var.a, function1, wceVar, 384);
        } else {
            function1 = function0;
            wceVar.w0();
        }
        f6s f6sVarE2 = wceVar.E();
        if (f6sVarE2 != null) {
            f6sVarE2.d = new Function2(this, function1, i, b2) { // from class: l83
                public final /* synthetic */ byte b;
                public final /* synthetic */ n83 c;
                public final /* synthetic */ Function0 d;

                {
                    this.b = b2;
                    this.c = this;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    byte b3 = this.b;
                    rk5 rk5Var2 = (rk5) obj;
                    ((Integer) obj2).getClass();
                    switch (b3) {
                        case 0:
                            this.c.b(this.d, rk5Var2, p45.i0(7));
                            break;
                        default:
                            this.c.b(this.d, rk5Var2, p45.i0(7));
                            break;
                    }
                    return Unit.a;
                }
            };
        }
    }
}
