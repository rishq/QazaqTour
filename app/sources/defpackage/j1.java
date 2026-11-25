package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class j1 implements Function1 {
    public final /* synthetic */ byte b;
    public Object c;

    public /* synthetic */ j1() {
        this.b = (byte) 8;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        al0 al0Var;
        switch (this.b) {
            case 0:
                k1 k1Var = (k1) this.c;
                ((bnh) obj).getClass();
                return (vcw) k1Var.c.c.invoke();
            case 1:
                ((f74) this.c).cancel();
                return Unit.a;
            case 2:
                p7b p7bVar = (p7b) obj;
                p7bVar.getClass();
                hrj hrjVar = (hrj) this.c;
                p7bVar.g(hrjVar.b());
                p7bVar.i(Double.valueOf(hrjVar.d()));
                p7bVar.d(Double.valueOf(hrjVar.a()));
                p7bVar.h(Double.valueOf(hrjVar.c()));
                return Unit.a;
            case 3:
                p7b p7bVar2 = (p7b) obj;
                p7bVar2.getClass();
                i43 i43VarFromLegacyEquivalent = (i43) this.c;
                i43VarFromLegacyEquivalent.getClass();
                if (i43VarFromLegacyEquivalent.isLegacyType()) {
                    i43VarFromLegacyEquivalent = i43VarFromLegacyEquivalent.fromLegacyEquivalent();
                }
                switch (cz0.c[i43VarFromLegacyEquivalent.ordinal()]) {
                    case 1:
                        al0Var = al0.QazaqTourv2;
                        break;
                    case 2:
                        al0Var = al0.Osm;
                        break;
                    case 3:
                        al0Var = al0.Ocm;
                        break;
                    case 4:
                        al0Var = al0.Road;
                        break;
                    case 5:
                        al0Var = al0.Satellite;
                        break;
                    case 6:
                        al0Var = al0.Topo;
                        break;
                    case 7:
                        al0Var = al0.Terrain;
                        break;
                    case 8:
                        al0Var = al0.Worldtopo;
                        break;
                    case 9:
                        al0Var = al0.IgnPlan;
                        break;
                    case 10:
                        al0Var = al0.IgnScan25;
                        break;
                    case 11:
                        al0Var = al0.BritishOs;
                        break;
                    default:
                        al0Var = al0.Unknown;
                        break;
                }
                p7bVar2.c(al0Var);
                return Unit.a;
            case 4:
                p7b p7bVar3 = (p7b) obj;
                p7bVar3.getClass();
                p7bVar3.b(j62.V(((h0k) this.c).a()));
                return Unit.a;
            case 5:
                ckl cklVar = (ckl) obj;
                aal aalVarL = ((zkh) this.c).l();
                evd evdVar = k2x.k;
                s1i s1iVar = aalVarL.I(evdVar).i;
                if (s1iVar == null) {
                    zkh.a(11);
                    throw null;
                }
                do4 do4VarC = s1iVar.c(cklVar, y3n.FROM_BUILTINS);
                if (do4VarC == null) {
                    ktg.q("Built-in class ", evdVar.a(cklVar), " is not found");
                    return null;
                }
                if (do4VarC instanceof x9l) {
                    return (x9l) do4VarC;
                }
                throw new AssertionError("Must be a class descriptor " + cklVar + ", but was " + do4VarC);
            case 6:
                return ((Function1) this.c).invoke(Long.valueOf(((Number) obj).longValue() / 1000000));
            case 7:
                d74 d74Var = (d74) this.c;
                ect ectVar = gct.c;
                Unit unit = Unit.a;
                d74Var.resumeWith(unit);
                return unit;
            case 8:
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                atq atqVar = (atq) this.c;
                if (atqVar != null) {
                    atqVar.d = zBooleanValue;
                }
                return Unit.a;
            case 9:
                ((cj9) this.c).dispose();
                return Unit.a;
            default:
                float[] fArr = ((hmk) obj).a;
                guh guhVar = (guh) this.c;
                if (guhVar.h()) {
                    szr.t(guhVar).f(guhVar, fArr);
                }
                return Unit.a;
        }
    }

    public /* synthetic */ j1(Object obj, byte b) {
        this.b = b;
        this.c = obj;
    }
}
