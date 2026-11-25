package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class i9n extends zvz {
    public static final i9n k = new i9n(0);
    public static final i9n l = new i9n(1);
    public final /* synthetic */ byte j;

    public /* synthetic */ i9n(byte b) {
        this.j = b;
    }

    @Override // defpackage.zvz
    public final boolean x(Object obj, Object obj2) {
        switch (this.j) {
            case 0:
                qig qigVar = (qig) obj;
                qig qigVar2 = (qig) obj2;
                qigVar.getClass();
                qigVar2.getClass();
                t7n t7nVar = qigVar.b;
                t7n t7nVar2 = qigVar2.b;
                if (qigVar.e != qigVar2.e || qigVar.d != qigVar2.d || qigVar.c != qigVar2.c) {
                    return false;
                }
                if ((t7nVar instanceof r7n) && (t7nVar2 instanceof r7n)) {
                    return t7nVar.equals(t7nVar2);
                }
                if ((t7nVar instanceof e7n) && (t7nVar2 instanceof e7n)) {
                    return Intrinsics.f(iym.y((e7n) t7nVar), iym.y((e7n) t7nVar2));
                }
                if ((t7nVar instanceof d7n) && (t7nVar2 instanceof d7n)) {
                    return Intrinsics.f(iym.x((d7n) t7nVar), iym.x((d7n) t7nVar2));
                }
                if ((t7nVar instanceof s7n) && (t7nVar2 instanceof s7n)) {
                    return ((s7n) t7nVar).a.equals(((s7n) t7nVar2).a);
                }
                return false;
            case 1:
                pmt pmtVar = (pmt) obj;
                pmt pmtVar2 = (pmt) obj2;
                pmtVar.getClass();
                pmtVar2.getClass();
                return ((pmtVar instanceof pmt) && (pmtVar2 instanceof pmt)) ? Intrinsics.f(pmtVar.a, pmtVar2.a) : Intrinsics.f(pmtVar, pmtVar2);
            case 2:
                q15 q15Var = (q15) obj;
                q15 q15Var2 = (q15) obj2;
                q15Var.getClass();
                q15Var2.getClass();
                return Intrinsics.f(q15Var, q15Var2);
            case 3:
                d26 d26Var = (d26) obj;
                d26 d26Var2 = (d26) obj2;
                d26Var.getClass();
                d26Var2.getClass();
                return Intrinsics.f(d26Var, d26Var2);
            case 4:
                kg6 kg6Var = (kg6) obj;
                kg6 kg6Var2 = (kg6) obj2;
                kg6Var.getClass();
                kg6Var2.getClass();
                return Intrinsics.f(kg6Var, kg6Var2);
            case 5:
                njc njcVar = (njc) obj;
                njc njcVar2 = (njc) obj2;
                njcVar.getClass();
                njcVar2.getClass();
                return Intrinsics.f(njcVar, njcVar2);
            case 6:
                bnc bncVar = (bnc) obj;
                bnc bncVar2 = (bnc) obj2;
                bncVar.getClass();
                bncVar2.getClass();
                return bncVar.a.equals(bncVar2.a);
            case 7:
                jcn jcnVar = (jcn) obj;
                jcn jcnVar2 = (jcn) obj2;
                jcnVar.getClass();
                jcnVar2.getClass();
                return Intrinsics.f(jcnVar, jcnVar2);
            case 8:
                myo myoVar = (myo) obj;
                myo myoVar2 = (myo) obj2;
                myoVar.getClass();
                myoVar2.getClass();
                return myoVar.b == myoVar2.b;
            case 9:
                lbq lbqVar = (lbq) obj;
                lbq lbqVar2 = (lbq) obj2;
                lbqVar.getClass();
                lbqVar2.getClass();
                return Intrinsics.f(lbqVar, lbqVar2);
            case 10:
                emt emtVar = (emt) obj;
                emt emtVar2 = (emt) obj2;
                emtVar.getClass();
                emtVar2.getClass();
                return Intrinsics.f(emtVar, emtVar2);
            default:
                us20 us20Var = (us20) obj;
                us20 us20Var2 = (us20) obj2;
                us20Var.getClass();
                us20Var2.getClass();
                return us20Var.a.a == us20Var2.a.a;
        }
    }

    @Override // defpackage.zvz
    public final boolean y(Object obj, Object obj2) {
        switch (this.j) {
            case 0:
                qig qigVar = (qig) obj;
                qig qigVar2 = (qig) obj2;
                qigVar.getClass();
                qigVar2.getClass();
                t7n t7nVar = qigVar.b;
                t7n t7nVar2 = qigVar2.b;
                if ((t7nVar instanceof r7n) && (t7nVar2 instanceof r7n)) {
                    return Intrinsics.f(((r7n) t7nVar).e(), ((r7n) t7nVar2).e());
                }
                if ((t7nVar instanceof e7n) && (t7nVar2 instanceof e7n)) {
                    return Intrinsics.f(iym.y((e7n) t7nVar), iym.y((e7n) t7nVar2));
                }
                if ((t7nVar instanceof d7n) && (t7nVar2 instanceof d7n)) {
                    return Intrinsics.f(iym.x((d7n) t7nVar), iym.x((d7n) t7nVar2));
                }
                if ((t7nVar instanceof s7n) && (t7nVar2 instanceof s7n)) {
                    return ((s7n) t7nVar).a.equals(((s7n) t7nVar2).a);
                }
                return false;
            case 1:
                pmt pmtVar = (pmt) obj;
                pmt pmtVar2 = (pmt) obj2;
                pmtVar.getClass();
                pmtVar2.getClass();
                if ((pmtVar instanceof pmt) && (pmtVar2 instanceof pmt)) {
                    return pmtVar.a.a.a == pmtVar2.a.a.a;
                }
                return pmtVar.equals(pmtVar2);
            case 2:
                q15 q15Var = (q15) obj;
                q15 q15Var2 = (q15) obj2;
                q15Var.getClass();
                q15Var2.getClass();
                return jys.m554equalsimpl0(q15Var.m626getIdDKY8Xjw(), q15Var2.m626getIdDKY8Xjw());
            case 3:
                d26 d26Var = (d26) obj;
                d26 d26Var2 = (d26) obj2;
                d26Var.getClass();
                d26Var2.getClass();
                return d26Var.getConnection().getUser().getRemoteId() == d26Var2.getConnection().getUser().getRemoteId();
            case 4:
                kg6 kg6Var = (kg6) obj;
                kg6 kg6Var2 = (kg6) obj2;
                kg6Var.getClass();
                kg6Var2.getClass();
                return kg6Var.a == kg6Var2.a;
            case 5:
                njc njcVar = (njc) obj;
                njc njcVar2 = (njc) obj2;
                njcVar.getClass();
                njcVar2.getClass();
                return njcVar.a == njcVar2.a;
            case 6:
                bnc bncVar = (bnc) obj;
                bnc bncVar2 = (bnc) obj2;
                bncVar.getClass();
                bncVar2.getClass();
                return bncVar.a.a == bncVar2.a.a;
            case 7:
                jcn jcnVar = (jcn) obj;
                jcn jcnVar2 = (jcn) obj2;
                jcnVar.getClass();
                jcnVar2.getClass();
                return jcnVar.a == jcnVar2.a;
            case 8:
                myo myoVar = (myo) obj;
                myo myoVar2 = (myo) obj2;
                myoVar.getClass();
                myoVar2.getClass();
                return myoVar.a == myoVar2.a;
            case 9:
                lbq lbqVar = (lbq) obj;
                lbq lbqVar2 = (lbq) obj2;
                lbqVar.getClass();
                lbqVar2.getClass();
                return lbqVar.b == lbqVar2.b;
            case 10:
                emt emtVar = (emt) obj;
                emt emtVar2 = (emt) obj2;
                emtVar.getClass();
                emtVar2.getClass();
                return emtVar.a.a == emtVar2.a.a;
            default:
                us20 us20Var = (us20) obj;
                us20 us20Var2 = (us20) obj2;
                us20Var.getClass();
                us20Var2.getClass();
                return us20Var.a.a == us20Var2.a.a;
        }
    }
}
