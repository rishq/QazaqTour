package defpackage;

import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class em implements Function2 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ q5z c;
    public final /* synthetic */ tfg d;
    public final /* synthetic */ i75 e;
    public final /* synthetic */ c55 f;
    public final /* synthetic */ Map g;
    public final /* synthetic */ jm h;
    public final /* synthetic */ cl i;
    public final /* synthetic */ uhl j;
    public final /* synthetic */ uhl k;

    public /* synthetic */ em(q5z q5zVar, tfg tfgVar, i75 i75Var, c55 c55Var, Map map, jm jmVar, cl clVar, uhl uhlVar, uhl uhlVar2, byte b) {
        this.b = b;
        this.c = q5zVar;
        this.d = tfgVar;
        this.e = i75Var;
        this.f = c55Var;
        this.g = map;
        this.h = jmVar;
        this.i = clVar;
        this.j = uhlVar;
        this.k = uhlVar2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.b) {
            case 0:
                rk5 rk5Var = (rk5) obj;
                int iIntValue = ((Integer) obj2).intValue();
                wce wceVar = (wce) rk5Var;
                if (wceVar.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                    q5z q5zVar = this.c;
                    gh5 gh5VarK = szr.K(-724707255, wceVar, new em(q5zVar, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, (byte) 1));
                    int i = q5z.q;
                    c4z.b(q5zVar, null, 0.0f, 0.0f, null, gh5VarK, wceVar, 196616, 30);
                } else {
                    wceVar.w0();
                }
                break;
            default:
                rk5 rk5Var2 = (rk5) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                wce wceVar2 = (wce) rk5Var2;
                if (wceVar2.t0(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    isg.b(c4z.a.a(this.c), szr.K(1935912201, wceVar2, new ff(this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, (byte) 1)), wceVar2, 48);
                } else {
                    wceVar2.w0();
                }
                break;
        }
        return Unit.a;
    }
}
