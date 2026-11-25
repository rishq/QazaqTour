package defpackage;

import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class w83 implements Function2 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ o7l c;
    public final /* synthetic */ ioy d;
    public final /* synthetic */ Function1 e;
    public final /* synthetic */ int f;
    public final /* synthetic */ boolean g;
    public final /* synthetic */ int h;
    public final /* synthetic */ boolean i;
    public final /* synthetic */ int j;
    public final /* synthetic */ short k;
    public final /* synthetic */ CharSequence l;
    public final /* synthetic */ Object m;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ w83(CharSequence charSequence, o7l o7lVar, ioy ioyVar, Function1 function1, int i, boolean z, int i2, int i3, Object obj, int i4, int i5, byte b) {
        this.b = b;
        this.l = charSequence;
        this.c = o7lVar;
        this.d = ioyVar;
        this.e = function1;
        this.f = i;
        this.g = z;
        this.h = i2;
        this.i = i3;
        this.m = obj;
        this.j = i4;
        this.k = i5;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.b) {
            case 0:
                ((Integer) obj2).getClass();
                int iI0 = p45.i0(this.j | 1);
                o7l o7lVar = this.c;
                ioy ioyVar = this.d;
                Function1 function1 = this.e;
                int i = this.f;
                boolean z = this.g;
                int i2 = this.h;
                boolean z2 = this.i;
                bb20.b((String) this.l, o7lVar, ioyVar, function1, i, z, i2, z2 ? 1 : 0, (e05) this.m, (rk5) obj, iI0, this.k);
                break;
            default:
                ((Integer) obj2).getClass();
                int iI1 = p45.i0(this.j | 1);
                o7l o7lVar2 = this.c;
                ioy ioyVar2 = this.d;
                Function1 function2 = this.e;
                int i3 = this.f;
                boolean z3 = this.g;
                int i4 = this.h;
                boolean z4 = this.i;
                bb20.a((vf1) this.l, o7lVar2, ioyVar2, function2, i3, z3, i4, z4 ? 1 : 0, (Map) this.m, (rk5) obj, iI1, this.k);
                break;
        }
        return Unit.a;
    }
}
