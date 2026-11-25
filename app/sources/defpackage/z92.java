package defpackage;

import android.app.Activity;
import androidx.fragment.app.y;
import com.qazaqtour.model.MapIdentifier;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class z92 implements Function0 {
    public final /* synthetic */ byte b = 0;
    public final /* synthetic */ l8i c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ Object h;

    public /* synthetic */ z92(uad uadVar, l8i l8iVar, q3c q3cVar, z7b z7bVar, acb acbVar, un8 un8Var) {
        this.d = uadVar;
        this.c = l8iVar;
        this.e = q3cVar;
        this.f = z7bVar;
        this.g = acbVar;
        this.h = un8Var;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.b;
        Continuation continuation = null;
        Object obj = this.h;
        Object obj2 = this.g;
        Object obj3 = this.f;
        Object obj4 = this.e;
        Object obj5 = this.d;
        switch (b) {
            case 0:
                l8i l8iVar = this.c;
                ln1.f0(szr.x(l8iVar), null, null, new fu(obj5, obj4, obj3, obj2, (Object) l8iVar, obj, (Continuation) null, (byte) 3), 3);
                break;
            default:
                uad uadVar = (uad) obj5;
                q3c q3cVar = (q3c) obj4;
                acb acbVar = (acb) obj2;
                un8 un8Var = (un8) obj;
                uadVar.J4(s7d.a);
                uadVar.D6(this.c, "ExploreFragment");
                ycd ycdVar = (ycd) ((z7b) obj3).invoke();
                q3cVar.getClass();
                y1x y1xVar = q3cVar.a2;
                if (y1xVar != null) {
                    y1xVar.a(null);
                }
                q3cVar.a2 = ln1.f0(a930.G(q3cVar), null, null, new v6b((Object) ycdVar, (Object) q3cVar, continuation, (byte) 18), 3);
                acbVar.invoke();
                ofy ofyVar = (ofy) un8Var.c;
                ofyVar.c(ykb.FromAppLaunchTimeToInteractive);
                ofyVar.c(ykb.FromHomepageLaunchTimeToInteractive);
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ z92(l8i l8iVar, da2 da2Var, MapIdentifier mapIdentifier, y yVar, Activity activity, Function1 function1) {
        this.c = l8iVar;
        this.d = da2Var;
        this.e = mapIdentifier;
        this.f = yVar;
        this.g = activity;
        this.h = function1;
    }
}
