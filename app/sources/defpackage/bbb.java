package defpackage;

import com.alltrails.infra.plus.upsell.domain.UpsellTrigger;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class bbb implements Function2 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ o7l d;
    public final /* synthetic */ boolean e;
    public final /* synthetic */ short f;
    public final /* synthetic */ byte g;
    public final /* synthetic */ Object h;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ bbb(byte b, int i, int i2, o7l o7lVar, Object obj, Object obj2, boolean z) {
        this.b = b;
        this.h = obj;
        this.c = obj2;
        this.d = o7lVar;
        this.e = z;
        this.f = i;
        this.g = i2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        short s = this.f;
        Object obj3 = this.c;
        Object obj4 = this.h;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                hbb.e((fab) obj4, (Function1) obj3, this.d, this.e, (rk5) obj, p45.i0(s | 1), this.g);
                break;
            case 1:
                ((Integer) obj2).getClass();
                hbb.j((jab) obj4, (Function1) obj3, this.d, this.e, (rk5) obj, p45.i0(s | 1), this.g);
                break;
            case 2:
                ((Integer) obj2).getClass();
                hbb.g((hab) obj4, (Function2) obj3, this.d, this.e, (rk5) obj, p45.i0(s | 1), this.g);
                break;
            default:
                ((Integer) obj2).getClass();
                go10.j((i1r) obj4, (UpsellTrigger) obj3, this.d, this.e, (rk5) obj, p45.i0(s | 1), this.g);
                break;
        }
        return Unit.a;
    }
}
