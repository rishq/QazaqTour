package defpackage;

import com.qazaqtour.model.MapIdentifier;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class b5v extends lwx implements y3e {
    public List h;
    public Map i;
    public boolean j;
    public /* synthetic */ Map k;
    public /* synthetic */ Map l;
    public final /* synthetic */ MapIdentifier m;
    public final /* synthetic */ c5v n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b5v(MapIdentifier mapIdentifier, c5v c5vVar, Continuation continuation) {
        super(3, continuation);
        this.m = mapIdentifier;
        this.n = c5vVar;
    }

    @Override // defpackage.y3e
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        b5v b5vVar = new b5v(this.m, this.n, (Continuation) obj3);
        b5vVar.k = (Map) obj;
        b5vVar.l = (Map) obj2;
        return b5vVar.invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        Map map;
        boolean zBooleanValue;
        List list;
        List list2;
        Map map2 = this.k;
        Map map3 = this.l;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        boolean z = this.j;
        MapIdentifier mapIdentifier = this.m;
        if (!z) {
            hzg.W(obj);
            map2.getClass();
            List list3 = (List) map2.get(mapIdentifier.getMapLocalId());
            map3.getClass();
            map = (Map) map3.get(mapIdentifier.getMapLocalId());
            Long mapLocalId = mapIdentifier.getMapLocalId();
            if (mapLocalId != null) {
                long jLongValue = mapLocalId.longValue();
                mlw mlwVar = this.n.d;
                long jM30constructorimpl = b40.c.m30constructorimpl(jLongValue);
                this.k = null;
                this.l = null;
                this.h = list3;
                this.i = map;
                this.j = true;
                Object objC = ((cmw) mlwVar).c(jM30constructorimpl, this);
                if (objC == vo6Var) {
                    return vo6Var;
                }
                obj = objC;
                list2 = list3;
            } else {
                zBooleanValue = false;
                list = list3;
            }
            return new nsy(mapIdentifier, list, map, zBooleanValue, 8);
        }
        if (!z) {
            k530.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        map = this.i;
        list2 = this.h;
        hzg.W(obj);
        list = list2;
        zBooleanValue = ((Boolean) obj).booleanValue();
        return new nsy(mapIdentifier, list, map, zBooleanValue, 8);
    }
}
