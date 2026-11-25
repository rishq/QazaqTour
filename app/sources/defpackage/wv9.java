package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class wv9 implements Function2 {
    public final /* synthetic */ byte b = 1;
    public final /* synthetic */ uv9 c;
    public final /* synthetic */ o7l d;
    public final /* synthetic */ gh5 e;

    public /* synthetic */ wv9(uv9 uv9Var, o7l o7lVar, gh5 gh5Var) {
        this.c = uv9Var;
        this.d = o7lVar;
        this.e = gh5Var;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        gh5 gh5Var = this.e;
        o7l o7lVar = this.d;
        uv9 uv9Var = this.c;
        rk5 rk5Var = (rk5) obj;
        Integer num = (Integer) obj2;
        switch (b) {
            case 0:
                num.getClass();
                k4q.f(uv9Var, o7lVar, gh5Var, rk5Var, p45.i0(1));
                break;
            default:
                int iIntValue = num.intValue();
                wce wceVar = (wce) rk5Var;
                if (wceVar.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                    k4q.f(uv9Var, o7lVar, gh5Var, wceVar, 0);
                } else {
                    wceVar.w0();
                }
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ wv9(uv9 uv9Var, o7l o7lVar, gh5 gh5Var, int i) {
        this.c = uv9Var;
        this.d = o7lVar;
        this.e = gh5Var;
    }
}
