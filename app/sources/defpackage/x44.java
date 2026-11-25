package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class x44 implements y3e {
    public static final x44 c = new x44(0);
    public static final x44 d = new x44(1);
    public static final x44 e = new x44(2);
    public final /* synthetic */ byte b;

    public /* synthetic */ x44(byte b) {
        this.b = b;
    }

    @Override // defpackage.y3e
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        boolean z;
        byte b = this.b;
        tqj tqjVar = tqj.a;
        oqj oqjVar = oqj.a;
        switch (b) {
            case 0:
                jrj jrjVar = (jrj) obj;
                erj erjVar = (erj) obj2;
                ofy ofyVar = (ofy) obj3;
                jrjVar.getClass();
                f44 f44Var = jrjVar.k;
                erjVar.getClass();
                ofyVar.getClass();
                switch (jg3.z(erjVar)) {
                    case 0:
                        return o2o.p(jrjVar);
                    case 1:
                        return o2o.q(jrjVar, ofyVar);
                    case 2:
                        return o2o.o(new y34(), jrjVar, (drj) erjVar);
                    case 3:
                        if (f44Var instanceof d44) {
                            pqj pqjVar = (pqj) erjVar;
                            lcw lcwVar = pqjVar.a;
                            return jrj.a(jrjVar, Double.valueOf(lcwVar.getLatitude()), Double.valueOf(lcwVar.getLongitude()), Double.valueOf(pqjVar.b), Double.valueOf(lcwVar.getLatitude()), Double.valueOf(lcwVar.getLongitude()), null, null, null, null, null, null, null, false, false, false, false, false, 524256);
                        }
                        if (f44Var instanceof e44) {
                            pqj pqjVar2 = (pqj) erjVar;
                            lcw lcwVar2 = pqjVar2.a;
                            double latitude = lcwVar2.getLatitude();
                            double longitude = lcwVar2.getLongitude();
                            double latitude2 = lcwVar2.getLatitude();
                            double longitude2 = lcwVar2.getLongitude();
                            double d2 = pqjVar2.b;
                            return jrj.a(jrjVar, Double.valueOf(latitude), Double.valueOf(longitude), Double.valueOf(d2), Double.valueOf(latitude2), Double.valueOf(longitude2), null, Double.valueOf(d2), null, null, null, null, null, false, false, false, false, false, 524192);
                        }
                        if (!(f44Var instanceof y34) && !(f44Var instanceof z34) && !(f44Var instanceof a44) && !Intrinsics.f(f44Var, x34.a) && !Intrinsics.f(f44Var, b44.a)) {
                            k530.a();
                            return null;
                        }
                        pqj pqjVar3 = (pqj) erjVar;
                        lcw lcwVar3 = pqjVar3.a;
                        return jrj.a(jrjVar, Double.valueOf(lcwVar3.getLatitude()), Double.valueOf(lcwVar3.getLongitude()), Double.valueOf(pqjVar3.b), null, null, null, null, null, null, null, null, null, false, false, false, false, false, 524280);
                    case 4:
                        return jrj.a(jrjVar, null, null, null, null, null, null, null, null, null, null, null, null, false, false, false, ((xqj) erjVar).a, false, 393215);
                    case 5:
                        return jrj.a(jrjVar, null, null, null, null, null, null, null, Double.valueOf(0.0d), null, null, o2o.r(f44Var), null, false, false, false, false, false, 523135);
                    case 6:
                        return jrj.a(jrjVar, null, null, null, null, null, null, null, Double.valueOf(45.0d), null, null, o2o.r(f44Var), null, false, false, false, false, false, 523135);
                    case 7:
                    case 8:
                    case 9:
                    case 10:
                        return jrj.a(jrjVar, null, null, null, null, null, null, null, null, null, null, null, null, false, false, false, false, false, 524287);
                    case 11:
                        return a930.U(jrjVar, ((yqj) erjVar).a);
                    case 12:
                        return a930.T(jrjVar, ((nqj) erjVar).a);
                    case 13:
                        return a930.q(this, a930.T(jrjVar, ((uqj) erjVar).a()), new erj[]{oqjVar, tqjVar}, ofyVar);
                    default:
                        k530.a();
                        return null;
                }
            case 1:
                jrj jrjVar2 = (jrj) obj;
                erj erjVar2 = (erj) obj2;
                ofy ofyVar2 = (ofy) obj3;
                Double dValueOf = Double.valueOf(0.0d);
                jrjVar2.getClass();
                f44 f44Var2 = jrjVar2.l;
                f44 y34Var = jrjVar2.k;
                erjVar2.getClass();
                ofyVar2.getClass();
                int iB = jg3.B(erjVar2);
                noj nojVar = noj.b;
                d44 d44Var = d44.a;
                b44 b44Var = b44.a;
                switch (iB) {
                    case 0:
                        switch (jg3.A(y34Var)) {
                            case 0:
                                return jrj.a(a930.y(jrjVar2), null, null, null, null, null, null, null, null, null, null, null, null, false, false, false, false, false, 262143);
                            case 1:
                                return a930.z(jrj.a(jrjVar2, null, null, null, null, null, null, null, null, null, null, null, null, false, false, false, false, true, 262143));
                            case 2:
                            case 3:
                            case 4:
                            case 5:
                            case 6:
                                return jrj.a(jrjVar2, null, null, null, null, null, null, dValueOf, null, null, null, b44Var, y34Var.b() ? y34Var : f44Var2, false, false, false, false, false, 520639);
                            default:
                                k530.a();
                                return null;
                        }
                    case 1:
                        switch (jg3.C(f44Var2)) {
                            case 0:
                                return a930.y(jrjVar2);
                            case 1:
                            case 2:
                            case 3:
                            case 4:
                            case 5:
                            case 6:
                                return a930.z(jrjVar2);
                            default:
                                k530.a();
                                return null;
                        }
                    case 2:
                        y34 y34Var2 = new y34();
                        xq10 xq10Var = ((drj) erjVar2).a;
                        return jrj.a(jrjVar2, null, null, null, Double.valueOf(xq10Var.b()), Double.valueOf(xq10Var.c()), Double.valueOf(xq10Var.e()), Double.valueOf(xq10Var.a()), Double.valueOf(xq10Var.d()), null, null, y34Var2, y34Var.b() ? y34Var : f44Var2, false, false, false, false, false, 520455);
                    case 3:
                        if (y34Var instanceof d44) {
                            pqj pqjVar4 = (pqj) erjVar2;
                            lcw lcwVar4 = pqjVar4.a;
                            return jrj.a(jrjVar2, Double.valueOf(lcwVar4.getLatitude()), Double.valueOf(lcwVar4.getLongitude()), Double.valueOf(pqjVar4.b), Double.valueOf(lcwVar4.getLatitude()), Double.valueOf(lcwVar4.getLongitude()), null, null, null, null, null, null, null, false, false, false, false, false, 524256);
                        }
                        if (y34Var instanceof e44) {
                            pqj pqjVar5 = (pqj) erjVar2;
                            lcw lcwVar5 = pqjVar5.a;
                            double latitude3 = lcwVar5.getLatitude();
                            double longitude3 = lcwVar5.getLongitude();
                            double latitude4 = lcwVar5.getLatitude();
                            double longitude4 = lcwVar5.getLongitude();
                            double d3 = pqjVar5.b;
                            return jrj.a(jrjVar2, Double.valueOf(latitude3), Double.valueOf(longitude3), Double.valueOf(d3), Double.valueOf(latitude4), Double.valueOf(longitude4), null, Double.valueOf(d3), null, null, null, null, null, false, false, false, false, false, 524192);
                        }
                        if (!(y34Var instanceof y34) && !((z = y34Var instanceof z34)) && !z && !(y34Var instanceof a44) && !(y34Var instanceof x34) && !Intrinsics.f(y34Var, b44Var)) {
                            k530.a();
                            return null;
                        }
                        pqj pqjVar6 = (pqj) erjVar2;
                        lcw lcwVar6 = pqjVar6.a;
                        return jrj.a(jrjVar2, Double.valueOf(lcwVar6.getLatitude()), Double.valueOf(lcwVar6.getLongitude()), Double.valueOf(pqjVar6.b), null, null, null, null, null, null, null, null, null, false, false, false, false, false, 524280);
                    case 4:
                        return a930.z(jrj.a(jrjVar2, null, null, null, null, null, null, null, null, null, null, null, null, true, false, true, false, ((sqj) erjVar2).a, 208895));
                    case 5:
                        if (y34Var instanceof e44) {
                            return jrj.a(jrjVar2, null, null, null, null, null, null, null, dValueOf, null, null, null, null, false, false, false, false, false, 491391);
                        }
                        if ((y34Var instanceof y34) || (y34Var instanceof z34) || (y34Var instanceof a44) || (y34Var instanceof x34) || Intrinsics.f(y34Var, b44Var) || Intrinsics.f(y34Var, d44Var)) {
                            return jrj.a(jrjVar2, null, null, null, null, null, null, null, null, null, null, null, null, false, false, false, false, false, 491519);
                        }
                        k530.a();
                        return null;
                    case 6:
                        if (y34Var instanceof e44) {
                            rqj rqjVar = (rqj) erjVar2;
                            return jrj.a(jrjVar2, null, null, null, null, null, null, null, Double.valueOf(rqjVar.a ? 45.0d : 0.0d), null, null, null, null, false, false, true, false, rqjVar.a, 229247);
                        }
                        if ((y34Var instanceof y34) || (y34Var instanceof z34) || (y34Var instanceof a44) || (y34Var instanceof x34) || Intrinsics.f(y34Var, b44Var) || Intrinsics.f(y34Var, d44Var)) {
                            return jrj.a(jrjVar2, null, null, null, null, null, null, null, null, null, null, null, null, false, false, true, false, ((rqj) erjVar2).a, 229375);
                        }
                        k530.a();
                        return null;
                    case 7:
                        vqj vqjVar = (vqj) erjVar2;
                        boolean z2 = vqjVar.a;
                        boolean z3 = vqjVar.b;
                        return jrj.a(jrjVar2, null, null, null, null, null, null, null, null, null, null, null, null, z3, !z3, z2, false, false, 471039);
                    case 8:
                        return a930.U(jrjVar2, ((yqj) erjVar2).a);
                    case 9:
                        switch (jg3.D(y34Var)) {
                            case 0:
                            case 1:
                                return a930.T(jrjVar2, ((nqj) erjVar2).a);
                            case 2:
                            case 3:
                            case 4:
                            case 5:
                            case 6:
                                return jrj.a(jrjVar2, null, null, null, null, null, null, null, null, null, null, null, null, false, false, false, false, false, 524287);
                            default:
                                k530.a();
                                return null;
                        }
                    case 10:
                        return jrj.a(jrjVar2, null, null, null, null, null, null, null, null, null, null, null, null, false, false, false, ((xqj) erjVar2).a, false, 393215);
                    case 11:
                        if (y34Var.a()) {
                            y34Var = new y34(nojVar);
                        }
                        return jrj.a(jrjVar2, null, null, null, null, null, null, null, dValueOf, null, null, y34Var, null, false, false, false, false, false, 260991);
                    case 12:
                        if (y34Var.a()) {
                            y34Var = new y34(nojVar);
                        }
                        return jrj.a(jrjVar2, null, null, null, null, null, null, null, Double.valueOf(45.0d), null, null, y34Var, null, false, false, false, false, true, 260991);
                    case 13:
                        return a930.q(this, jrjVar2, new erj[]{new nqj(((uqj) erjVar2).a()), oqjVar, tqjVar}, ofyVar2);
                    default:
                        k530.a();
                        return null;
                }
            default:
                return null;
        }
    }
}
