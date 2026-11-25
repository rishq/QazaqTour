package defpackage;

import com.qazaqtour.infra.deeplink.navtypes.CameraEntryPoint;
import kotlin.Unit;
import kotlin.collections.a;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class yn7 extends lwx implements a4e {
    public final /* synthetic */ byte h;
    public boolean i;
    public /* synthetic */ boolean j;
    public /* synthetic */ boolean k;
    public /* synthetic */ Object l;
    public final /* synthetic */ bl20 m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ yn7(bl20 bl20Var, Continuation continuation, byte b) {
        super(4, continuation);
        this.h = b;
        this.m = bl20Var;
    }

    @Override // defpackage.a4e
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        byte b = this.h;
        bl20 bl20Var = this.m;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        boolean zBooleanValue2 = ((Boolean) obj2).booleanValue();
        switch (b) {
            case 0:
                yn7 yn7Var = new yn7((yq7) bl20Var, (Continuation) obj4, (byte) 0);
                yn7Var.j = zBooleanValue;
                yn7Var.k = zBooleanValue2;
                yn7Var.l = (br7) obj3;
                return yn7Var.invokeSuspend(Unit.a);
            default:
                yn7 yn7Var2 = new yn7((emn) bl20Var, (Continuation) obj4, (byte) 1);
                yn7Var2.j = zBooleanValue;
                yn7Var2.k = zBooleanValue2;
                yn7Var2.l = (CameraEntryPoint) obj3;
                return yn7Var2.invokeSuspend(Unit.a);
        }
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        Object value;
        byte b = this.h;
        bl20 bl20Var = this.m;
        switch (b) {
            case 0:
                yq7 yq7Var = (yq7) bl20Var;
                boolean z = this.j;
                boolean z2 = this.k;
                br7 br7Var = (br7) this.l;
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                boolean z3 = this.i;
                if (!z3) {
                    hzg.W(obj);
                    if (!z2) {
                        this.l = br7Var;
                        this.j = z;
                        this.k = z2;
                        this.i = true;
                        tb60 tb60Var = yq7Var.e;
                        tb60Var.getClass();
                        Object objP = tb60Var.P(a.c(zk7.f), this);
                        if (objP != vo6.COROUTINE_SUSPENDED) {
                            objP = Unit.a;
                        }
                        if (objP == vo6Var) {
                            return vo6Var;
                        }
                    }
                } else {
                    if (!z3) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                tfg tfgVar = br7Var.a;
                tfgVar.getClass();
                xe7 xe7Var = yq7Var.d;
                xe7Var.getClass();
                e6x e6xVar = (e6x) xe7Var.h;
                do {
                    value = e6xVar.getValue();
                } while (!e6xVar.k(value, rj7.a((rj7) value, null, null, null, 0, z && z2 && tfgVar.b.size() >= 2, false, 1007)));
                return Unit.a;
            default:
                boolean z4 = this.j;
                boolean z5 = this.k;
                CameraEntryPoint cameraEntryPoint = (CameraEntryPoint) this.l;
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                boolean z6 = this.i;
                if (!z6) {
                    hzg.W(obj);
                    if (!z4) {
                        if (z5) {
                            return vln.a;
                        }
                        return null;
                    }
                    if (cameraEntryPoint == null) {
                        return null;
                    }
                    emn emnVar = (emn) bl20Var;
                    if (cameraEntryPoint == CameraEntryPoint.Logbook) {
                        emnVar.B6();
                        return null;
                    }
                    kpe kpeVar = emnVar.i;
                    ife ifeVar = ife.b;
                    this.l = null;
                    this.j = z4;
                    this.k = z5;
                    this.i = true;
                    obj = kpeVar.a(ifeVar, this);
                    if (obj == vo6Var2) {
                        return vo6Var2;
                    }
                } else {
                    if (!z6) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return new wln((i1r) obj);
        }
    }
}
