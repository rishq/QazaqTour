package defpackage;

import ch.qos.logback.classic.Level;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class h1c implements add {
    public final /* synthetic */ byte b;
    public final /* synthetic */ q3c c;

    public /* synthetic */ h1c(q3c q3cVar, byte b) {
        this.b = b;
        this.c = q3cVar;
    }

    /* JADX WARN: Code duplicated, block: B:40:0x00d8 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:41:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:8:0x001a  */
    public Object b(wak wakVar, Continuation continuation) {
        m1c m1cVar;
        Object objZ6;
        wak wakVar2;
        if (continuation instanceof m1c) {
            m1cVar = (m1c) continuation;
            int i = m1cVar.k;
            if ((i & Level.ALL_INT) != 0) {
                m1cVar.k = i - Level.ALL_INT;
            } else {
                m1cVar = new m1c(this, continuation);
            }
        } else {
            m1cVar = new m1c(this, continuation);
        }
        m1c m1cVar2 = m1cVar;
        Object obj = m1cVar2.i;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = m1cVar2.k;
        Continuation continuation2 = null;
        q3c q3cVar = this.c;
        if (i2 == 0) {
            hzg.W(obj);
            wakVar.getClass();
            m1cVar2.h = wakVar;
            m1cVar2.k = 1;
            int i3 = q3c.V2;
            if (wakVar instanceof sak) {
                q3cVar.X1 = true;
                ln1.f0(a930.G(q3cVar), null, null, new v6b((Object) q3cVar, continuation2, wakVar, (byte) 16), 3);
            } else if (wakVar instanceof oak) {
                oak oakVar = (oak) wakVar;
                q3cVar.i2 = true;
                q3cVar.Y6(oakVar.e, oakVar.c, oakVar.d);
            } else {
                q3cVar = q3cVar;
                if (wakVar instanceof qak) {
                    qak qakVar = (qak) wakVar;
                    objZ6 = q3cVar.Z6(qakVar.c, qakVar.d, qakVar.f, qakVar.e, qakVar.g, qakVar.h, qakVar.i, m1cVar2);
                    if (objZ6 != vo6Var) {
                        objZ6 = Unit.a;
                    }
                    if (objZ6 != vo6Var) {
                        objZ6 = Unit.a;
                    }
                    q3cVar = q3cVar;
                } else if (wakVar instanceof pak) {
                    pak pakVar = (pak) wakVar;
                    if (pakVar.g) {
                        ln1.f0(a930.G(q3cVar), null, null, new qb6(q3cVar, pakVar.c, pakVar.d, pakVar.e, pakVar.f, null, (byte) 1), 3);
                    }
                    q3cVar.B6(true);
                } else {
                    q3cVar = q3cVar;
                }
                if (objZ6 == vo6Var) {
                    return vo6Var;
                }
                wakVar2 = wakVar;
            }
            objZ6 = Unit.a;
            if (objZ6 == vo6Var) {
                return vo6Var;
            }
            wakVar2 = wakVar;
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            wakVar2 = m1cVar2.h;
            hzg.W(obj);
        }
        wakVar2.getClass();
        q3cVar.k3(new egb(wakVar2));
        return Unit.a;
    }

    @Override // defpackage.add
    public final Object emit(Object obj, Continuation continuation) {
        byte b = this.b;
        q3c q3cVar = this.c;
        Continuation continuation2 = null;
        switch (b) {
            case 0:
                e9b e9bVar = (e9b) obj;
                if (e9bVar == null) {
                    k530.a();
                    return null;
                }
                szb szbVar = new szb(e9bVar.a);
                g830 g830Var = q3cVar.H;
                tee teeVar = tee.b;
                byte b2 = 0;
                e1c e1cVar = new e1c(b2, szbVar, q3cVar, continuation2);
                f1c f1cVar = new f1c(q3cVar, continuation2, b2);
                g1c g1cVar = new g1c(b2, szbVar, q3cVar, continuation2);
                g830Var.getClass();
                Object objG = g830.g(g830Var, teeVar, e1cVar, f1cVar, g1cVar, continuation);
                return objG == vo6.COROUTINE_SUSPENDED ? objG : Unit.a;
            case 1:
                ovb ovbVar = ((psw) obj).a;
                for (jvb jvbVar : qvb.a.b) {
                    if (jvbVar.a == vzd.C(ovbVar)) {
                        q3cVar.d.I4(new gd8((Object) q3cVar, (Object) ovbVar, (Object) jvbVar.b, (byte) 10));
                        return Unit.a;
                    }
                }
                wg3.r("Collection contains no element matching the predicate.");
                return null;
            default:
                return b((wak) obj, continuation);
        }
    }
}
