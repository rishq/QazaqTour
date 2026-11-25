package defpackage;

import android.os.Parcelable;
import com.alltrails.alltrails.R;
import com.alltrails.alltrails.ui.homepage.HomepageActivity;
import com.alltrails.alltrails.ui.homepage.HomepageFragment;
import com.alltrails.alltrails.ui.homepage.HomepageState;
import com.alltrails.alltrails.ui.homepage.c;
import com.alltrails.explore.header.ui.ExploreHeaderViewState;
import com.google.android.gms.location.LocationRequest;
import com.google.android.gms.location.LocationServices;
import com.google.android.gms.location.LocationSettingsRequest;
import com.google.android.gms.tasks.Task;
import io.netty.handler.codec.http.HttpConstants;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class pxf extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public /* synthetic */ Object i;
    public final /* synthetic */ HomepageFragment j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ pxf(byte b, HomepageFragment homepageFragment, Continuation continuation) {
        super(2, continuation);
        this.h = b;
        this.j = homepageFragment;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        HomepageFragment homepageFragment = this.j;
        switch (b) {
            case 0:
                pxf pxfVar = new pxf((byte) 0, homepageFragment, continuation);
                pxfVar.i = obj;
                return pxfVar;
            case 1:
                pxf pxfVar2 = new pxf((byte) 1, homepageFragment, continuation);
                pxfVar2.i = obj;
                return pxfVar2;
            case 2:
                pxf pxfVar3 = new pxf((byte) 2, homepageFragment, continuation);
                pxfVar3.i = obj;
                return pxfVar3;
            default:
                pxf pxfVar4 = new pxf((byte) 3, homepageFragment, continuation);
                pxfVar4.i = obj;
                return pxfVar4;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Continuation continuation = (Continuation) obj2;
        switch (this.h) {
            case 0:
                break;
            case 1:
                break;
            case 2:
                break;
        }
        return ((pxf) create(obj, continuation)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        Object value;
        ExploreHeaderViewState exploreHeaderViewStateU4;
        byte b = this.h;
        HomepageFragment homepageFragment = this.j;
        Object obj2 = this.i;
        switch (b) {
            case 0:
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                gyf gyfVar = (gyf) obj2;
                if (gyfVar != null) {
                    if (gyfVar instanceof fyf) {
                        c56 c56Var = HomepageFragment.G;
                        c cVarD0 = homepageFragment.d0();
                        String string = homepageFragment.getString(R.string.map_area);
                        string.getClass();
                        cVarD0.F6(string);
                    } else if (gyfVar instanceof dyf) {
                        c56 c56Var2 = HomepageFragment.G;
                        homepageFragment.b0().i7(new HomepageState.InputMode(HomepageState.HybridMapResults.c));
                        c cVarD1 = homepageFragment.d0();
                        b6x b6xVar = cVarD1.d;
                        b6xVar.getClass();
                        e6x e6xVar = b6xVar.c;
                        do {
                            value = e6xVar.getValue();
                            ((ExploreHeaderViewState) b6xVar.U4()).getClass();
                            ga6 ga6Var = cVarD1.f;
                            exploreHeaderViewStateU4 = cVarD1.U4();
                            ga6Var.getClass();
                        } while (!e6xVar.k(value, ga6.h(exploreHeaderViewStateU4, true)));
                    } else if (!(gyfVar instanceof cyf)) {
                        if (gyfVar instanceof eyf) {
                            String str = ((eyf) gyfVar).a;
                            c56 c56Var3 = HomepageFragment.G;
                            HomepageState homepageState = (HomepageState) homepageFragment.b0().r2.b.getValue();
                            if (homepageState instanceof HomepageState.InputMode) {
                                q3c q3cVarB0 = homepageFragment.b0();
                                HomepageState homepageState2 = ((HomepageState.InputMode) homepageState).c;
                                Parcelable.Creator<HomepageState.InputMode> creator = HomepageState.InputMode.CREATOR;
                                str.getClass();
                                q3cVarB0.i7(new HomepageState.InputMode(homepageState2, str));
                            }
                        }
                    }
                    return Unit.a;
                }
                k530.a();
                return null;
            case 1:
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                boolean zBooleanValue = ((Boolean) obj2).booleanValue();
                c56 c56Var4 = HomepageFragment.G;
                HomepageState homepageState3 = (HomepageState) homepageFragment.b0().r2.b.getValue();
                if (zBooleanValue && !(homepageState3 instanceof HomepageState.InputMode)) {
                    homepageFragment.b0().i7(new HomepageState.InputMode(homepageState3));
                }
                return Unit.a;
            case 2:
                vo6 vo6Var3 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                boolean zBooleanValue2 = ((Boolean) obj2).booleanValue();
                c56 c56Var5 = HomepageFragment.G;
                homepageFragment.a0().g.setContent(new gh5(true, 2003002175, new wxf(zBooleanValue2, homepageFragment)));
                return Unit.a;
            default:
                vo6 vo6Var4 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                if (((Boolean) obj2).booleanValue()) {
                    c56 c56Var6 = HomepageFragment.G;
                    HomepageActivity homepageActivityC0 = homepageFragment.c0();
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(LocationRequest.Z());
                    int i = LocationServices.a;
                    z350 z350Var = new z350(homepageActivityC0, homepageActivityC0, lu40.b, oh1.a0, j1f.c);
                    LocationSettingsRequest locationSettingsRequest = new LocationSettingsRequest(arrayList, false, false);
                    fey feyVarBuilder = gey.builder();
                    feyVarBuilder.a = new fe20(locationSettingsRequest, (byte) 8);
                    feyVarBuilder.d = (short) 2426;
                    Task taskDoRead = z350Var.doRead(feyVarBuilder.a());
                    taskDoRead.getClass();
                    taskDoRead.addOnSuccessListener(new e42(new qwf(homepageActivityC0, (byte) 0), HttpConstants.CR));
                    taskDoRead.addOnFailureListener(new e42(homepageActivityC0, (byte) 14));
                }
                return Unit.a;
        }
    }
}
