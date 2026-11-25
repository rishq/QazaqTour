package defpackage;

import androidx.fragment.app.y;
import com.qazaqtour.qazaqtour.ui.map.MapPageContext;
import com.qazaqtour.qazaqtour.ui.map.mapviewcontrols.bottomsheet.mapoptions.MapOptionsArgs;
import com.qazaqtour.qazaqtour.ui.map.mapviewcontrols.bottomsheet.mapoptions.l;
import com.qazaqtour.qazaqtour.ui.map.mapviewcontrols.bottomsheet.mapoptions.m;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class ngb extends lwx implements Function2 {
    public final /* synthetic */ ogb h;
    public final /* synthetic */ MapOptionsArgs.InitialTab i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ngb(ogb ogbVar, MapOptionsArgs.InitialTab initialTab, Continuation continuation) {
        super(2, continuation);
        this.h = ogbVar;
        this.i = initialTab;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        return new ngb(this.h, this.i, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ngb) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        hzg.W(obj);
        ogb ogbVar = this.h;
        l lVar = ogbVar.f;
        y yVar = (y) ogbVar.i.invoke();
        dio dioVar = ogbVar.c;
        uad uadVar = ogbVar.a;
        String layerUid = ((l4k) uadVar.h.e.getValue()).a.getLayerUid();
        MapPageContext mapPageContext = ogbVar.j;
        boolean z = ogbVar.g.r() && ((gtj) uadVar.f.c.getValue()).f;
        MapOptionsArgs.InitialTab initialTab = this.i;
        if (initialTab == null) {
            initialTab = MapOptionsArgs.InitialTab.BaseMap;
        }
        ((m) lVar).a(yVar, -1L, dioVar, null, layerUid, z, false, mapPageContext, true, initialTab, true);
        return Unit.a;
    }
}
