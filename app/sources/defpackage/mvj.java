package defpackage;

import androidx.fragment.app.y;
import com.alltrails.alltrails.ui.map.mapviewcontrols.bottomsheet.mapoptions.l;
import com.alltrails.alltrails.ui.map.mapviewcontrols.bottomsheet.mapoptions.m;
import com.alltrails.alltrails.ui.map.util.MapDisplayFragment;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class mvj extends lwx implements Function2 {
    public final /* synthetic */ MapDisplayFragment h;
    public final /* synthetic */ long i;
    public final /* synthetic */ b40 j;
    public final /* synthetic */ sxj k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mvj(MapDisplayFragment mapDisplayFragment, long j, b40 b40Var, sxj sxjVar, Continuation continuation) {
        super(2, continuation);
        this.h = mapDisplayFragment;
        this.i = j;
        this.j = b40Var;
        this.k = sxjVar;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        return new mvj(this.h, this.i, this.j, this.k, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((mvj) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        hzg.W(obj);
        MapDisplayFragment mapDisplayFragment = this.h;
        l showMapOptionsBottomSheetDialog$ui = mapDisplayFragment.getShowMapOptionsBottomSheetDialog$ui();
        y supportFragmentManager = mapDisplayFragment.requireActivity().getSupportFragmentManager();
        supportFragmentManager.getClass();
        mapDisplayFragment.getViewModel().s.getClass();
        fio fioVar = mapDisplayFragment.overlayMapController;
        sxj sxjVar = this.k;
        ((m) showMapOptionsBottomSheetDialog$ui).a(supportFragmentManager, this.i, fioVar, this.j, sxjVar.b.getLayerUid(), sxjVar.a, mapDisplayFragment.shouldShow3dDisclaimer(sxjVar.c) && sxjVar.a, sxjVar.c, false, sxjVar.d, false);
        return Unit.a;
    }
}
