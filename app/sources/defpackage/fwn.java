package defpackage;

import com.alltrails.infra.deeplink.navtypes.CameraEntryPoint;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class fwn extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public final /* synthetic */ emn i;
    public final /* synthetic */ CameraEntryPoint j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ fwn(emn emnVar, CameraEntryPoint cameraEntryPoint, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.i = emnVar;
        this.j = cameraEntryPoint;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        switch (this.h) {
            case 0:
                return new fwn(this.i, this.j, continuation, (byte) 0);
            default:
                return new fwn(this.i, this.j, continuation, (byte) 1);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        to6 to6Var = (to6) obj;
        Continuation continuation = (Continuation) obj2;
        switch (this.h) {
            case 0:
                break;
        }
        return ((fwn) create(to6Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        eo0 eo0Var;
        byte b = this.h;
        CameraEntryPoint cameraEntryPoint = this.j;
        emn emnVar = this.i;
        switch (b) {
            case 0:
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                emnVar.getClass();
                cameraEntryPoint.getClass();
                xvn xvnVar = emnVar.q;
                xvnVar.getClass();
                switch (mvn.c[cameraEntryPoint.ordinal()]) {
                    case 1:
                        eo0Var = eo0.DeepLink;
                        break;
                    case 2:
                        eo0Var = eo0.LogbookPriorIdentification;
                        break;
                    case 3:
                        eo0Var = eo0.PreRecordingNavigatorMap;
                        break;
                    case 4:
                        eo0Var = eo0.ObservationIdResultsPage;
                        break;
                    case 5:
                        eo0Var = eo0.Profile;
                        break;
                    case 6:
                        eo0Var = eo0.Unknown;
                        break;
                    case 7:
                        eo0Var = eo0.Notification;
                        break;
                    default:
                        k530.a();
                        return null;
                }
                xvnVar.a.b(new aon(null, eo0Var, Boolean.valueOf(xvnVar.c.isConnected())));
                return Unit.a;
            default:
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                emnVar.getClass();
                cameraEntryPoint.getClass();
                e6x e6xVar = emnVar.E;
                e6xVar.getClass();
                e6xVar.m(null, cameraEntryPoint);
                if (yln.a[cameraEntryPoint.ordinal()] == 1) {
                    emnVar.C6();
                }
                return Unit.a;
        }
    }
}
