package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class i49 implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ i49(Object obj, Object obj2, Object obj3, int i, byte b) {
        this.b = b;
        this.d = obj;
        this.e = obj2;
        this.f = obj3;
        this.c = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        byte b = this.b;
        int i = this.c;
        Object obj2 = this.f;
        Object obj3 = this.e;
        Object obj4 = this.d;
        switch (b) {
            case 0:
                rug rugVar = (rug) obj3;
                ugl uglVar = (ugl) obj2;
                if (obj == ((k49) obj4)) {
                    k530.f("A derived state calculation cannot read itself");
                    return null;
                }
                if (obj instanceof k6x) {
                    int i2 = rugVar.a - i;
                    int iD = uglVar.d(obj);
                    uglVar.g(Math.min(i2, iD >= 0 ? uglVar.c[iD] : Integer.MAX_VALUE), obj);
                }
                return Unit.a;
            default:
                t0g t0gVar = (t0g) obj4;
                ook ookVar = (ook) obj3;
                jdq jdqVar = (jdq) obj2;
                idq idqVar = (idq) obj;
                int i3 = t0gVar.c;
                fly flyVar = t0gVar.b;
                uo00 uo00Var = t0gVar.d;
                fny fnyVar = (fny) t0gVar.e.invoke();
                flyVar.b(lbo.Horizontal, uq50.H(idqVar, i3, uo00Var, fnyVar != null ? fnyVar.a : null, ookVar.getLayoutDirection() == huh.Rtl, jdqVar.b), i, jdqVar.b);
                idqVar.r(jdqVar, Math.round(-flyVar.a()), 0, 0.0f);
                return Unit.a;
        }
    }
}
