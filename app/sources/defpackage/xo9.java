package defpackage;

import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class xo9 implements Function2 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ wo9 d;
    public final /* synthetic */ List e;
    public final /* synthetic */ Function1 f;
    public final /* synthetic */ Function0 g;

    public /* synthetic */ xo9(boolean z, wo9 wo9Var, List list, Function1 function1, Function0 function0) {
        this.b = (byte) 1;
        this.c = z;
        this.d = wo9Var;
        this.e = list;
        this.f = function1;
        this.g = function0;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.b) {
            case 0:
                ((Integer) obj2).getClass();
                c0f.i(this.c, this.d, this.e, this.f, this.g, (rk5) obj, p45.i0(1));
                break;
            case 1:
                rk5 rk5Var = (rk5) obj;
                int iIntValue = ((Integer) obj2).intValue();
                wce wceVar = (wce) rk5Var;
                if (wceVar.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                    c0f.g(this.c, this.d, this.e, this.f, this.g, wceVar, 0);
                } else {
                    wceVar.w0();
                }
                break;
            case 2:
                ((Integer) obj2).getClass();
                c0f.i(this.c, this.d, this.e, this.f, this.g, (rk5) obj, p45.i0(1));
                break;
            default:
                ((Integer) obj2).getClass();
                c0f.g(this.c, this.d, this.e, this.f, this.g, (rk5) obj, p45.i0(1));
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ xo9(boolean z, wo9 wo9Var, List list, Function1 function1, Function0 function0, int i, byte b) {
        this.b = b;
        this.c = z;
        this.d = wo9Var;
        this.e = list;
        this.f = function1;
        this.g = function0;
    }
}
