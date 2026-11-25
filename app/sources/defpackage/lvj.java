package defpackage;

import android.content.res.Resources;
import com.qazaqtour.qazaqtour.ui.map.util.MapDisplayFragment;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.a;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class lvj extends lwx implements Function2 {
    public boolean h;
    public /* synthetic */ long i;
    public final /* synthetic */ MapDisplayFragment j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lvj(MapDisplayFragment mapDisplayFragment, Continuation continuation) {
        super(2, continuation);
        this.j = mapDisplayFragment;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        lvj lvjVar = new lvj(this.j, continuation);
        lvjVar.i = ((Number) obj).longValue();
        return lvjVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((lvj) create(Long.valueOf(((Number) obj).longValue()), (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0065  */
    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        List listR3;
        fio fioVar;
        long j = this.i;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        boolean z = this.h;
        MapDisplayFragment mapDisplayFragment = this.j;
        if (!z) {
            hzg.W(obj);
            y.a(MapDisplayFragment.TAG, "incoming trail id: " + j + " replacing overlay");
            listR3 = mapDisplayFragment.overlayTypesToRestore;
            if (listR3.isEmpty()) {
                fio fioVar2 = mapDisplayFragment.overlayMapController;
                if (fioVar2 != null) {
                    listR3 = fioVar2.R3();
                } else {
                    this.i = j;
                    this.h = true;
                    obj = mapDisplayFragment.getInitialExtrasOverlayTypes(this);
                    if (obj == vo6Var) {
                        return vo6Var;
                    }
                }
            }
            List list = listR3;
            mapDisplayFragment.overlayTypesToRestore = y9a.b;
            fioVar = mapDisplayFragment.overlayMapController;
            if (fioVar != null) {
                mapDisplayFragment.getViewModel().M6(fioVar);
            }
            Resources resources = mapDisplayFragment.getResources();
            resources.getClass();
            fio fioVar3 = new fio(resources, mapDisplayFragment.getMapSelectionSource$ui(), mapDisplayFragment.getOverlayFactory$ui(), j, mapDisplayFragment.getSystemTimeProvider$ui());
            mapDisplayFragment.getViewModel().B6(a.c(fioVar3), null);
            fioVar3.f(list);
            e6x e6xVar = (e6x) mapDisplayFragment._appliedOverlayFlow;
            e6xVar.getClass();
            e6xVar.m(null, list);
            mapDisplayFragment.getViewModel().O6(list);
            mapDisplayFragment.overlayMapController = fioVar3;
            return Unit.a;
        }
        if (!z) {
            k530.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        hzg.W(obj);
        listR3 = (List) obj;
        List list2 = listR3;
        mapDisplayFragment.overlayTypesToRestore = y9a.b;
        fioVar = mapDisplayFragment.overlayMapController;
        if (fioVar != null) {
            mapDisplayFragment.getViewModel().M6(fioVar);
        }
        Resources resources2 = mapDisplayFragment.getResources();
        resources2.getClass();
        fio fioVar4 = new fio(resources2, mapDisplayFragment.getMapSelectionSource$ui(), mapDisplayFragment.getOverlayFactory$ui(), j, mapDisplayFragment.getSystemTimeProvider$ui());
        mapDisplayFragment.getViewModel().B6(a.c(fioVar4), null);
        fioVar4.f(list2);
        e6x e6xVar2 = (e6x) mapDisplayFragment._appliedOverlayFlow;
        e6xVar2.getClass();
        e6xVar2.m(null, list2);
        mapDisplayFragment.getViewModel().O6(list2);
        mapDisplayFragment.overlayMapController = fioVar4;
        return Unit.a;
    }
}
