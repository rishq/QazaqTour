package defpackage;

import android.os.Looper;
import java.io.IOException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class ba1 extends unh implements Function1 {
    public final /* synthetic */ byte h;
    public final /* synthetic */ Object i;
    public final /* synthetic */ Object j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ba1(Object obj, Object obj2, byte b) {
        super(1);
        this.h = b;
        this.i = obj;
        this.j = obj2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.h) {
            case 0:
                aa1 aa1Var = (aa1) this.i;
                ca1 ca1Var = (ca1) this.j;
                synchronized (aa1Var.d) {
                    aa1Var.f.remove(ca1Var);
                }
                return Unit.a;
            case 1:
                ((bvh) this.i).h0(((o7l) obj).d((o7l) this.j));
                return Unit.a;
            case 2:
                idq.y((idq) obj, (jdq) this.i, 0, 0, ((je3) this.j).p, 4);
                return Unit.a;
            case 3:
                ((IOException) obj).getClass();
                yh9 yh9Var = (yh9) this.i;
                oh9 oh9Var = (oh9) this.j;
                synchronized (yh9Var) {
                    oh9Var.e();
                }
                return Unit.a;
            case 4:
                idq.y((idq) obj, (jdq) this.i, 0, 0, ((hcw) this.j).C, 4);
                return Unit.a;
            case 5:
                mk5 mk5Var = (mk5) obj;
                gh5 gh5Var = (gh5) this.j;
                qa30 qa30Var = (qa30) this.i;
                if (!qa30Var.d) {
                    m7i lifecycle = mk5Var.l().getLifecycle();
                    qa30Var.f = gh5Var;
                    if (qa30Var.e == null) {
                        if (Intrinsics.f(Looper.myLooper(), mk5Var.o().getHandler().getLooper())) {
                            qa30Var.e = lifecycle;
                            lifecycle.a(qa30Var);
                        } else {
                            mk5Var.o().post(new w0v(qa30Var, lifecycle, (byte) 23));
                        }
                    } else if (lifecycle.b().isAtLeast(k7i.CREATED)) {
                        qa30Var.c.A(new gh5(true, -1723985096, new puh(qa30Var, mk5Var, gh5Var)));
                    }
                }
                return Unit.a;
            default:
                ((idq) obj).h((jdq) this.i, 0, 0, ((ue30) this.j).p);
                return Unit.a;
        }
    }
}
