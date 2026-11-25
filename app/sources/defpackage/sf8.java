package defpackage;

import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class sf8 implements Function2 {
    public final /* synthetic */ byte b = 1;
    public final /* synthetic */ Function1 c;
    public final /* synthetic */ Function0 d;
    public final /* synthetic */ Function1 e;
    public final /* synthetic */ long f;
    public final /* synthetic */ boolean g;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object i;

    public /* synthetic */ sf8(String str, Function1 function1, Function0 function0, z2v z2vVar, Function1 function2, long j, boolean z, int i) {
        this.h = str;
        this.c = function1;
        this.d = function0;
        this.i = z2vVar;
        this.e = function2;
        this.f = j;
        this.g = z;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.b) {
            case 0:
                ((Integer) obj2).getClass();
                int iI0 = p45.i0(1);
                uf30.e(this.g, this.c, this.f, this.e, (List) this.i, (Function1) this.h, this.d, (rk5) obj, iI0);
                break;
            default:
                ((Integer) obj2).getClass();
                int iI1 = p45.i0(7);
                uq50.g((String) this.h, this.c, this.d, (z2v) this.i, this.e, this.f, this.g, (rk5) obj, iI1);
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ sf8(boolean z, Function1 function1, long j, Function1 function2, List list, Function1 function3, Function0 function0, int i) {
        this.g = z;
        this.c = function1;
        this.f = j;
        this.e = function2;
        this.i = list;
        this.h = function3;
        this.d = function0;
    }
}
