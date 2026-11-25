package defpackage;

import com.qazaqtour.model.MapIdentifier;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.a;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class bm9 extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public boolean i;
    public final /* synthetic */ MapIdentifier j;
    public final /* synthetic */ ftg k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ bm9(MapIdentifier mapIdentifier, ftg ftgVar, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.j = mapIdentifier;
        this.k = ftgVar;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        ftg ftgVar = this.k;
        MapIdentifier mapIdentifier = this.j;
        switch (b) {
            case 0:
                return new bm9(mapIdentifier, ftgVar, continuation, (byte) 0);
            default:
                return new bm9(mapIdentifier, ftgVar, continuation, (byte) 1);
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
        return ((bm9) create(to6Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        byte b = this.h;
        ftg ftgVar = this.k;
        MapIdentifier mapIdentifier = this.j;
        switch (b) {
            case 0:
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                boolean z = this.i;
                if (!z) {
                    hzg.W(obj);
                    Long mapRemoteId = mapIdentifier.getMapRemoteId();
                    if (mapRemoteId != null) {
                        long jLongValue = mapRemoteId.longValue();
                        mgm mgmVar = (mgm) ftgVar.h;
                        List listC = a.c(new r30(jLongValue));
                        this.i = true;
                        if (((pgm) mgmVar).a(listC, this) == vo6Var) {
                            return vo6Var;
                        }
                    }
                } else {
                    if (!z) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            default:
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                boolean z2 = this.i;
                if (!z2) {
                    hzg.W(obj);
                    Long mapRemoteId2 = mapIdentifier.getMapRemoteId();
                    if (mapRemoteId2 != null) {
                        long jLongValue2 = mapRemoteId2.longValue();
                        k3l k3lVar = (k3l) ftgVar.g;
                        Long trailRemoteId = mapIdentifier.getTrailRemoteId();
                        this.i = true;
                        if (al6.a0(new fn(k3lVar, jLongValue2, trailRemoteId, (Continuation) null, (byte) 1), this) == vo6Var2) {
                            return vo6Var2;
                        }
                    }
                } else {
                    if (!z2) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
        }
    }
}
