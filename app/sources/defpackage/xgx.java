package defpackage;

import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class xgx implements y3e {
    public final /* synthetic */ rhw b;
    public final /* synthetic */ gh5 c;
    public final /* synthetic */ n72 d;
    public final /* synthetic */ String e;
    public final /* synthetic */ zy f;
    public final /* synthetic */ zh6 g;

    public xgx(rhw rhwVar, gh5 gh5Var, n72 n72Var, String str, zy zyVar, zh6 zh6Var) {
        this.b = rhwVar;
        this.c = gh5Var;
        this.d = n72Var;
        this.e = str;
        this.f = zyVar;
        this.g = zh6Var;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0030  */
    @Override // defpackage.y3e
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        ik3 ik3Var = (ik3) obj;
        rk5 rk5Var = (rk5) obj2;
        int iIntValue = ((Number) obj3).intValue();
        if ((iIntValue & 14) == 0) {
            iIntValue |= ((wce) rk5Var).h(ik3Var) ? 4 : 2;
        }
        if ((iIntValue & 91) == 18) {
            wce wceVar = (wce) rk5Var;
            if (wceVar.W()) {
                wceVar.w0();
            } else {
                ((i96) this.b).b.m(null, new b96(ik3Var.b));
                this.c.invoke(new f2s(ik3Var, this.d, this.e, this.f, this.g), rk5Var, 0);
            }
        } else {
            ((i96) this.b).b.m(null, new b96(ik3Var.b));
            this.c.invoke(new f2s(ik3Var, this.d, this.e, this.f, this.g), rk5Var, 0);
        }
        return Unit.a;
    }
}
