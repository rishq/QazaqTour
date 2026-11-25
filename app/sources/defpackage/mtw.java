package defpackage;

import com.qazaqtour.qazaqtour.ui.trail.reviews.TrailAddReviewFragment;
import com.mapbox.bindgen.Value;
import io.netty.handler.codec.http.HttpConstants;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class mtw extends v4e implements Function2 {
    public final /* synthetic */ byte b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mtw(TrailAddReviewFragment trailAddReviewFragment, byte b) {
        super(2, trailAddReviewFragment, TrailAddReviewFragment.class, "updateActivityTags", "updateActivityTags(Lcom/qazaqtour/qazaqtour/ui/recordingdetail/horizontaltags/HorizontalTagItem;Z)V", 0);
        this.b = b;
        switch (b) {
            case 5:
                super(2, trailAddReviewFragment, TrailAddReviewFragment.class, "updateConditionTags", "updateConditionTags(Lcom/qazaqtour/qazaqtour/ui/recordingdetail/horizontaltags/HorizontalTagItem;Z)V", 0);
                break;
            default:
                break;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        boolean z = false;
        Continuation continuation = null;
        switch (this.b) {
            case 0:
                String str = (String) obj;
                Value value = (Value) obj2;
                str.getClass();
                value.getClass();
                ntw ntwVar = (ntw) this.receiver;
                ntwVar.getClass();
                ntwVar.i(str, value, false);
                return Unit.a;
            case 1:
                String str2 = (String) obj;
                String str3 = (String) obj2;
                str2.getClass();
                ixx ixxVar = (ixx) this.receiver;
                ixxVar.getClass();
                if (str3 != null) {
                    ixxVar.d.a(str2, str3, r6q.TrailDetails);
                }
                e6x e6xVar = ixxVar.i;
                Boolean bool = Boolean.TRUE;
                e6xVar.getClass();
                e6xVar.m(null, bool);
                ln1.f0(a930.G(ixxVar), null, null, new ea(ixxVar, continuation, (byte) 23), 3);
                return Unit.a;
            case 2:
                bhv bhvVar = (bhv) obj;
                z8v z8vVar = (z8v) obj2;
                bhvVar.getClass();
                z8vVar.getClass();
                ((lg4) this.receiver).D6(bhvVar, z8vVar);
                return Unit.a;
            case 3:
                String str4 = (String) obj;
                Value value2 = (Value) obj2;
                str4.getClass();
                value2.getClass();
                ((mhy) this.receiver).a(str4, value2);
                return Unit.a;
            case 4:
                v0g v0gVar = (v0g) obj;
                boolean zBooleanValue = ((Boolean) obj2).booleanValue();
                v0gVar.getClass();
                TrailAddReviewFragment trailAddReviewFragment = (TrailAddReviewFragment) this.receiver;
                e6x e6xVar2 = ((iet) trailAddReviewFragment.o.getValue()).g;
                Iterable<v0g> iterable = (Iterable) ((iet) trailAddReviewFragment.o.getValue()).g.getValue();
                ArrayList arrayList = new ArrayList(jz4.q(10, iterable));
                for (v0g v0gVarA : iterable) {
                    if (Intrinsics.f(v0gVarA, v0gVar)) {
                        v0gVarA = v0g.a(v0gVarA, zBooleanValue);
                    } else if (v0gVarA.c) {
                        v0gVarA = v0g.a(v0gVarA, false);
                    }
                    arrayList.add(v0gVarA);
                }
                e6xVar2.m(null, arrayList);
                return Unit.a;
            case 5:
                v0g v0gVar2 = (v0g) obj;
                boolean zBooleanValue2 = ((Boolean) obj2).booleanValue();
                v0gVar2.getClass();
                TrailAddReviewFragment trailAddReviewFragment2 = (TrailAddReviewFragment) this.receiver;
                e6x e6xVar3 = ((mgt) trailAddReviewFragment2.p.getValue()).g;
                Iterable<v0g> iterable2 = (Iterable) ((mgt) trailAddReviewFragment2.p.getValue()).g.getValue();
                ArrayList arrayList2 = new ArrayList(jz4.q(10, iterable2));
                for (v0g v0gVarA2 : iterable2) {
                    if (Intrinsics.f(v0gVarA2, v0gVar2)) {
                        v0gVarA2 = v0g.a(v0gVarA2, zBooleanValue2);
                    }
                    arrayList2.add(v0gVarA2);
                }
                e6xVar3.m(null, arrayList2);
                return Unit.a;
            case 6:
                vmh vmhVar = (vmh) obj;
                vmh vmhVar2 = (vmh) obj2;
                vmhVar.getClass();
                vmhVar2.getClass();
                ((o310) this.receiver).getClass();
                a1n.b.getClass();
                b1n b1nVar = z0n.b;
                if (b1nVar.b(vmhVar, vmhVar2) && !b1nVar.b(vmhVar2, vmhVar)) {
                    z = true;
                }
                return Boolean.valueOf(z);
            case 7:
                vmh vmhVar3 = (vmh) obj;
                vmh vmhVar4 = (vmh) obj2;
                vmhVar3.getClass();
                vmhVar4.getClass();
                return Boolean.valueOf(((b1n) this.receiver).a(vmhVar3, vmhVar4));
            case 8:
                nhi nhiVar = (nhi) obj;
                int iIntValue = ((Number) obj2).intValue();
                nhiVar.getClass();
                b020 b020Var = (b020) this.receiver;
                b020Var.getClass();
                String strA = tos.a.b(nhiVar.getClass()).A();
                if (strA != null && b020Var.D.add(strA)) {
                    b020Var.J6(nhiVar, iIntValue, new q31(3, b020Var.p, rhi.class, "logViewed", "logViewed-J1-UV3M(JLcom/qazaqtour/feature/saved/ui/viewstate/ListHighlightViewState;I)V", 0, (byte) 14));
                }
                return Unit.a;
            case 9:
                nhi nhiVar2 = (nhi) obj;
                int iIntValue2 = ((Number) obj2).intValue();
                nhiVar2.getClass();
                b020 b020Var2 = (b020) this.receiver;
                b020Var2.getClass();
                b020Var2.J6(nhiVar2, iIntValue2, new q31(3, b020Var2.p, rhi.class, "logTapped", "logTapped-J1-UV3M(JLcom/qazaqtour/feature/saved/ui/viewstate/ListHighlightViewState;I)V", 0, HttpConstants.CR));
                if (nhiVar2 instanceof lhi) {
                    ln1.f0(a930.G(b020Var2), null, null, new qs00((Object) b020Var2, (Object) ((lhi) nhiVar2).c, continuation, (byte) 20), 3);
                } else {
                    if (!(nhiVar2 instanceof mhi)) {
                        k530.a();
                        return null;
                    }
                    vhi vhiVar = b020Var2.i;
                    vhiVar.getClass();
                    ((e6x) vhiVar.j).m(null, new hii(((mhi) nhiVar2).c));
                }
                return Unit.a;
            default:
                nhi nhiVar3 = (nhi) obj;
                int iIntValue3 = ((Number) obj2).intValue();
                nhiVar3.getClass();
                b020 b020Var3 = (b020) this.receiver;
                b020Var3.getClass();
                b020Var3.J6(nhiVar3, iIntValue3, new q31(3, b020Var3.p, rhi.class, "logDismissed", "logDismissed-J1-UV3M(JLcom/qazaqtour/feature/saved/ui/viewstate/ListHighlightViewState;I)V", 0, (byte) 12));
                ln1.f0(a930.G(b020Var3), null, null, new qs00((Object) b020Var3, (Object) nhiVar3, continuation, (byte) 18), 3);
                return Unit.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ mtw(int i, Object obj, Class cls, String str, String str2, int i2, byte b) {
        super(i, obj, cls, str, str2, i2);
        this.b = b;
    }
}
