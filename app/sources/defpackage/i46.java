package defpackage;

import com.qazaqtour.qazaqtour.ui.connections.ConnectionsListFragment;
import com.qazaqtour.qazaqtour.ui.user.profile.feed.UserProfileFeedFragment;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.a;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class i46 implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ oyo c;

    public /* synthetic */ i46(oyo oyoVar, byte b) {
        this.b = b;
        this.c = oyoVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        byte b = this.b;
        oyo oyoVar = this.c;
        switch (b) {
            case 0:
                p0p p0pVar = (p0p) obj;
                fv5 fv5Var = ConnectionsListFragment.o;
                p0pVar.getClass();
                oyoVar.g.A(p0pVar);
                return Unit.a;
            case 1:
                e1p e1pVar = (e1p) obj;
                if (e1pVar != null) {
                    if (e1pVar instanceof d1p) {
                        oyoVar.x(a.c(oyoVar.n), true);
                    } else if (e1pVar instanceof c1p) {
                        t7f t7fVar = (t7f) oyoVar.i.invoke(((c1p) e1pVar).a);
                        if (t7fVar != null) {
                            oyoVar.x(a.c(t7fVar), true);
                        }
                    }
                    return Unit.a;
                }
                k530.a();
                return null;
            case 2:
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                d8v d8vVar = oyoVar.m;
                if (zBooleanValue) {
                    d8vVar.x((List) oyoVar.q.getValue(), true);
                } else {
                    ArrayList arrayList = d8vVar.d;
                    if (!arrayList.isEmpty()) {
                        d8vVar.u(new ArrayList(arrayList));
                    }
                }
                return Unit.a;
            case 3:
                boolean zBooleanValue2 = ((Boolean) obj).booleanValue();
                d8v d8vVar2 = oyoVar.l;
                if (zBooleanValue2) {
                    d8vVar2.x((List) oyoVar.p.getValue(), true);
                } else {
                    ArrayList arrayList2 = d8vVar2.d;
                    if (!arrayList2.isEmpty()) {
                        d8vVar2.u(new ArrayList(arrayList2));
                    }
                }
                return Unit.a;
            case 4:
                boolean zBooleanValue3 = ((Boolean) obj).booleanValue();
                d8v d8vVar3 = oyoVar.k;
                if (zBooleanValue3) {
                    d8vVar3.x((List) oyoVar.o.getValue(), true);
                } else {
                    d8vVar3.x(a.c(oyoVar.g), true);
                }
                return Unit.a;
            default:
                p0p p0pVar2 = (p0p) obj;
                i420 i420Var = UserProfileFeedFragment.o;
                p0pVar2.getClass();
                oyoVar.g.A(p0pVar2);
                return Unit.a;
        }
    }
}
