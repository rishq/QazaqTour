package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class fc4 implements Function0 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ s6w c;

    public /* synthetic */ fc4(s6w s6wVar, byte b) {
        this.b = b;
        this.c = s6wVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        wwx wwxVar;
        byte b = this.b;
        s6w s6wVar = this.c;
        switch (b) {
            case 0:
                s6wVar.a(f7w.Hidden);
                return Unit.a;
            case 1:
                s6wVar.a(f7w.Hidden);
                return Unit.a;
            case 2:
                return s6wVar.g().a;
            case 3:
                return Float.valueOf(s6wVar.c());
            case 4:
                return Boolean.valueOf(s6wVar.g().a == f7w.MidExpanded);
            case 5:
                s6wVar.a(f7w.Hidden);
                return Unit.a;
            case 6:
                s6wVar.a(f7w.Hidden);
                return Unit.a;
            case 7:
                s6wVar.a(f7w.Hidden);
                return Unit.a;
            case 8:
                s6wVar.a(f7w.Hidden);
                return Unit.a;
            case 9:
                s6wVar.a(f7w.Hidden);
                return Unit.a;
            case 10:
                float fC = s6wVar.c();
                h7w h7wVar = (h7w) s6wVar.f.get(f7w.MidExpanded);
                return Boolean.valueOf(fC < (h7wVar != null ? h7wVar.a : Float.MIN_VALUE));
            case 11:
                return Float.valueOf(s6wVar.d());
            case 12:
                return Float.valueOf(s6wVar.c.e());
            case 13:
                hm8 hm8VarD = s6wVar.c.d();
                r5w r5wVarG = s6wVar.g();
                float fE = hm8VarD.e(r5wVarG.a);
                float fE2 = hm8VarD.e(r5wVarG.b) - fE;
                float fAbs = Math.abs(fE2);
                float f = 1.0f;
                if (!Float.isNaN(fAbs) && fAbs > 1.0E-6f) {
                    float fC2 = (s6wVar.c() - fE) / fE2;
                    if (fC2 < 1.0E-6f) {
                        f = 0.0f;
                    } else if (fC2 <= 0.999999f) {
                        f = fC2;
                    }
                }
                return Float.valueOf(f);
            case 14:
                float fC3 = s6wVar.c();
                e21 e21Var = s6wVar.c;
                qv3 qv3Var = s6wVar.d;
                float f2 = qv3Var.a;
                if (fC3 > f2) {
                    wwxVar = wwx.DOWN;
                } else {
                    wwxVar = fC3 < f2 ? wwx.UP : wwx.NONE;
                }
                qv3Var.a = fC3;
                f7w f7wVar = (f7w) e21Var.d().b(fC3, wwxVar == wwx.UP);
                if (f7wVar == null) {
                    f7wVar = f7w.Hidden;
                }
                f7w f7wVar2 = (f7w) e21Var.d().b(fC3, wwxVar == wwx.DOWN);
                if (f7wVar2 == null) {
                    f7wVar2 = f7w.Hidden;
                }
                return new r5w(f7wVar, f7wVar2);
            case 15:
                s6wVar.a(f7w.Hidden);
                return Unit.a;
            default:
                s6wVar.a(f7w.Hidden);
                return Unit.a;
        }
    }
}
