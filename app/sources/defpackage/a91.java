package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class a91 implements Function2 {
    public final /* synthetic */ byte b = 0;
    public final /* synthetic */ o7l c;
    public final /* synthetic */ Function0 d;
    public final /* synthetic */ byte e;
    public final /* synthetic */ boolean f;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ a91(int i, o7l o7lVar, Function0 function0, boolean z) {
        this.c = o7lVar;
        this.d = function0;
        this.f = z;
        this.e = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        rk5 rk5Var = (rk5) obj;
        ((Integer) obj2).getClass();
        switch (b) {
            case 0:
                coj.q(p45.i0(this.e | 1), rk5Var, this.c, this.d, this.f);
                break;
            default:
                int iI0 = p45.i0(this.e | 1);
                boolean z = this.f;
                e9j.c(iI0, z ? 1 : 0, rk5Var, this.c, this.d);
                break;
        }
        return Unit.a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ a91(o7l o7lVar, Function0 function0, int i, int i2) {
        this.c = o7lVar;
        this.d = function0;
        this.e = i;
        this.f = i2;
    }
}
