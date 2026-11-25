package defpackage;

import androidx.compose.runtime.b;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class zyu implements ozu {
    public static final fzq j = new fzq(new etu(21), new ftu(7), 19);
    public final hqw a;
    public float f;
    public final k49 h;
    public final k49 i;
    public final hqw b = b.b(0);
    public final hqw c = b.b(0);
    public final lgl d = new lgl();
    public final hqw e = b.b(Integer.MAX_VALUE);
    public final nq8 g = new nq8(new vz(this, 27));

    public zyu(int i) {
        this.a = b.b(i);
        final byte b = 0;
        this.h = pqw.b(new Function0(this) { // from class: yyu
            public final /* synthetic */ zyu c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                byte b2 = b;
                zyu zyuVar = this.c;
                switch (b2) {
                    case 0:
                        return Boolean.valueOf(zyuVar.g() < zyuVar.f());
                    default:
                        return Boolean.valueOf(zyuVar.g() > 0);
                }
            }
        });
        final byte b2 = 1;
        this.i = pqw.b(new Function0(this) { // from class: yyu
            public final /* synthetic */ zyu c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                byte b3 = b2;
                zyu zyuVar = this.c;
                switch (b3) {
                    case 0:
                        return Boolean.valueOf(zyuVar.g() < zyuVar.f());
                    default:
                        return Boolean.valueOf(zyuVar.g() > 0);
                }
            }
        });
    }

    @Override // defpackage.ozu
    public final Object a(fil filVar, Function2 function2, Continuation continuation) {
        Object objA = this.g.a(filVar, function2, continuation);
        return objA == vo6.COROUTINE_SUSPENDED ? objA : Unit.a;
    }

    @Override // defpackage.ozu
    public final boolean b() {
        return this.g.b();
    }

    @Override // defpackage.ozu
    public final boolean c() {
        return ((Boolean) this.i.getValue()).booleanValue();
    }

    @Override // defpackage.ozu
    public final boolean d() {
        return ((Boolean) this.h.getValue()).booleanValue();
    }

    @Override // defpackage.ozu
    public final float e(float f) {
        return this.g.e(f);
    }

    public final int f() {
        return this.e.g();
    }

    public final int g() {
        return this.a.g();
    }

    public final Object h(int i, lwx lwxVar) {
        return thj.P(this, i - g(), lwxVar);
    }
}
