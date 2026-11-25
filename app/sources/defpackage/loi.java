package defpackage;

import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class loi implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ jpi c;

    public /* synthetic */ loi(jpi jpiVar, byte b) {
        this.b = b;
        this.c = jpiVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        byte b = this.b;
        byte b2 = 2;
        byte b3 = 0;
        jpi jpiVar = this.c;
        fy10 fy10Var = (fy10) obj;
        switch (b) {
            case 0:
                fy10Var.getClass();
                return (h220) new vf3(new ooi(fy10Var, jpiVar, b3), b2).e(null);
            case 1:
                fy10Var.getClass();
                return (h220) new vf3(new ooi(fy10Var, jpiVar, b3), b2).e(h220.e);
            case 2:
                fy10Var.getClass();
                return jpiVar.i0(fy10Var);
            case 3:
                fy10Var.getClass();
                long localId = fy10Var.getLocalId();
                jpiVar.getClass();
                ff3 ff3Var = new ff3(1);
                try {
                    kjn kjnVar = new kjn(ff3Var);
                    try {
                        ihn ihnVar = new ihn(kjnVar);
                        kjnVar.c(ihnVar);
                        try {
                            ihnVar.c(((a120) jpiVar.s.d.U()).c(localId));
                            ihnVar.a();
                            break;
                        } catch (Throwable th) {
                            hvo.K(th);
                            ihnVar.b(th);
                            break;
                        }
                        Object objB = ff3Var.b();
                        if (objB == null) {
                            ea20.f();
                            return null;
                        }
                        h220 h220VarA0 = jpiVar.a0(fy10Var, (List) objB, true, true);
                        Map<? extends r020.b, ? extends Integer> mapB = i220.b(h220VarA0);
                        h220VarA0.a.getItemCountBreakdown().putAll(mapB);
                        h220VarA0.a.setItemCount(CollectionsKt.D0(mapB.values()));
                        return h220VarA0;
                    } catch (NullPointerException e) {
                        throw e;
                    } catch (Throwable th2) {
                        hvo.K(th2);
                        eo1.E(th2);
                        NullPointerException nullPointerException = new NullPointerException("Actually not, but can't throw other exceptions due to RS");
                        nullPointerException.initCause(th2);
                        throw nullPointerException;
                    }
                } catch (NullPointerException e2) {
                    throw e2;
                } catch (Throwable th3) {
                    hvo.K(th3);
                    NullPointerException nullPointerException2 = new NullPointerException("subscribeActual failed");
                    nullPointerException2.initCause(th3);
                    throw nullPointerException2;
                }
            case 4:
                fy10Var.getClass();
                return (h220) new vf3(new ooi(fy10Var, jpiVar, b3), b2).d();
            default:
                fy10Var.getClass();
                return jpiVar.i0(fy10Var);
        }
    }
}
