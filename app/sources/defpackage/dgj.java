package defpackage;

import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class dgj implements Function2 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ Function1 e;
    public final /* synthetic */ int f;
    public final /* synthetic */ Object g;

    public /* synthetic */ dgj(boolean z, boolean z2, Function0 function0, Function1 function1, int i) {
        this.b = (byte) 1;
        this.c = z;
        this.d = z2;
        this.g = function0;
        this.e = function1;
        this.f = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        int i = this.f;
        Object obj3 = this.g;
        switch (b) {
            case 0:
                ((Integer) obj2).intValue();
                egj.l((List) obj3, this.c, this.d, this.e, (rk5) obj, p45.i0(i | 1));
                break;
            case 1:
                ((Integer) obj2).intValue();
                int iI0 = p45.i0(i | 1);
                boolean z = this.c;
                boolean z2 = this.d;
                s9j.j(z, z2, (Function0) obj3, this.e, (rk5) obj, iI0);
                break;
            default:
                ((Integer) obj2).getClass();
                x2j.p((lj00) obj3, this.c, this.d, this.e, (rk5) obj, p45.i0(i | 1));
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ dgj(Object obj, boolean z, boolean z2, Function1 function1, int i, byte b) {
        this.b = b;
        this.g = obj;
        this.c = z;
        this.d = z2;
        this.e = function1;
        this.f = i;
    }
}
