package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class dr implements Function2 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ byte c;
    public final /* synthetic */ Object d;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ dr(Object obj, int i, byte b) {
        this.b = b;
        this.d = obj;
        this.c = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        byte b2 = this.c;
        Object obj3 = this.d;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                ((er) obj3).a((rk5) obj, p45.i0(b2 | 1));
                break;
            case 1:
                ((Integer) obj2).getClass();
                mwr.a((Function0) obj3, (rk5) obj, p45.i0(b2 | 1));
                break;
            case 2:
                ((Integer) obj2).getClass();
                ((y94) obj3).a((rk5) obj, p45.i0(b2 | 1));
                break;
            case 3:
                ((Integer) obj2).getClass();
                wx4.h((String) obj3, (rk5) obj, p45.i0(b2 | 1));
                break;
            case 4:
                ((Integer) obj2).getClass();
                fzm.a((c0n) obj3, (rk5) obj, p45.i0(b2 | 1));
                break;
            case 5:
                ((Integer) obj2).getClass();
                qri.x((lnh) obj3, (rk5) obj, p45.i0(b2 | 1));
                break;
            default:
                ((Integer) obj2).getClass();
                mbj.X((Function1) obj3, (rk5) obj, p45.i0(b2 | 1));
                break;
        }
        return Unit.a;
    }
}
