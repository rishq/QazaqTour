package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class cn6 implements Function2 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ Object d;

    public /* synthetic */ cn6(boolean z, Function0 function0, int i) {
        this.b = (byte) 2;
        this.c = z;
        this.d = function0;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        Object obj3 = this.d;
        boolean z = this.c;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                cn3.k((lly) obj3, z, (rk5) obj, p45.i0(1));
                break;
            case 1:
                ((Integer) obj2).getClass();
                int iI0 = p45.i0(1);
                jq6.h(iI0, (rk5) obj, (o7l) obj3, z);
                break;
            default:
                ((Integer) obj2).getClass();
                a930.i(z, (Function0) obj3, (rk5) obj, p45.i0(1));
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ cn6(Object obj, boolean z, int i, byte b) {
        this.b = b;
        this.d = obj;
        this.c = z;
    }
}
