package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class aj7 implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ lf7 c;

    public /* synthetic */ aj7(lf7 lf7Var, byte b) {
        this.b = b;
        this.c = lf7Var;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.b) {
            case 0:
                this.c.G1(((Long) obj).longValue());
                break;
            case 1:
                this.c.j0(((Long) obj).longValue());
                break;
            case 2:
                this.c.X3(((Long) obj).longValue());
                break;
            case 3:
                this.c.x5(((Long) obj).longValue());
                break;
            case 4:
                this.c.H1(((Long) obj).longValue());
                break;
            case 5:
                ((Boolean) obj).getClass();
                this.c.I0();
                break;
            default:
                ((s6w) obj).getClass();
                this.c.q4();
                break;
        }
        return Unit.a;
    }
}
