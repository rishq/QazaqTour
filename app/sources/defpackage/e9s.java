package defpackage;

import com.qazaqtour.qazaqtour.ui.recordingdetail.RecordingDetailActivity;
import com.qazaqtour.cmty.saving.ui.SaveToListItem;
import io.netty.handler.codec.http.HttpConstants;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class e9s implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ RecordingDetailActivity c;

    public /* synthetic */ e9s(RecordingDetailActivity recordingDetailActivity, byte b) {
        this.b = b;
        this.c = recordingDetailActivity;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        byte b = this.b;
        boolean z = true;
        Object[] objArr = 0;
        Continuation continuation = null;
        RecordingDetailActivity recordingDetailActivity = this.c;
        switch (b) {
            case 0:
                int i = RecordingDetailActivity.B1;
                ((Boolean) obj).getClass();
                return szi.F((tcs) recordingDetailActivity.M.getValue(), recordingDetailActivity.L());
            case 1:
                Throwable th = (Throwable) obj;
                int i2 = RecordingDetailActivity.B1;
                th.getClass();
                y.b("RecordingDetailActivity", "Failed to fetch activity " + ((tcs) recordingDetailActivity.M.getValue()), th);
                recordingDetailActivity.finish();
                return Unit.a;
            case 2:
                b40 b40Var = (b40) obj;
                int i3 = RecordingDetailActivity.B1;
                y.a("RecordingDetailActivity", "map emitting with local id " + b40Var.getLocalId());
                e6x e6xVar = recordingDetailActivity.i1;
                s9 s9Var = recordingDetailActivity.D;
                if (s9Var == null) {
                    Intrinsics.l("withCurrentUser");
                    throw null;
                }
                ws10 ws10Var = s9Var.a.k;
                int i4 = RecordingDetailActivity.B1;
                ws10Var.getClass();
                wq10 user = b40Var.getUser();
                Boolean boolValueOf = Boolean.valueOf(user != null && user.getRemoteId() == ws10Var.p());
                e6xVar.getClass();
                e6xVar.m(null, boolValueOf);
                recordingDetailActivity.Z.g(b40Var);
                return Unit.a;
            case 3:
                Pair pair = (Pair) obj;
                int i5 = RecordingDetailActivity.B1;
                pair.getClass();
                b40 b40Var2 = (b40) pair.b;
                d4y d4yVar = (d4y) pair.c;
                b40Var2.getClass();
                d4yVar.getClass();
                lvp lvpVarA = d4yVar.a(b40Var2);
                recordingDetailActivity.O().J.f.k(Boolean.valueOf((lvpVarA instanceof kvp ? ((Number) ((kvp) lvpVarA).a).intValue() : 0) > 0));
                return Unit.a;
            case 4:
                g7 g7Var = recordingDetailActivity.L;
                b40 b40Var3 = (b40) obj;
                int i6 = RecordingDetailActivity.B1;
                b40Var3.getClass();
                s9 s9Var2 = recordingDetailActivity.D;
                if (s9Var2 == null) {
                    Intrinsics.l("withCurrentUser");
                    throw null;
                }
                ws10 ws10Var2 = s9Var2.a.k;
                int i7 = RecordingDetailActivity.B1;
                ws10Var2.getClass();
                wq10 user2 = b40Var3.getUser();
                if (((user2 == null || user2.getRemoteId() != ws10Var2.p()) ? (char) 0 : (char) 1) != 0) {
                    ((ihs) g7Var.getValue()).e = Long.valueOf(b40Var3.getTrailId());
                    ((ihs) g7Var.getValue()).f.k(Float.valueOf(b40Var3.getRating()));
                    ((ihs) g7Var.getValue()).g.k(b40Var3.getReviewComment());
                    qr0 qr0Var = ((Boolean) recordingDetailActivity.R.getValue()).booleanValue() ? qr0.DeepLink : qr0.ActivityDetails;
                    ((ihs) g7Var.getValue()).B6(pjt.EditViaActivityDetails, null, Long.valueOf(b40Var3.getRemoteId()), qr0Var);
                    dfs dfsVarO = recordingDetailActivity.O();
                    ln1.f0(a930.G(dfsVarO), null, null, new ji1(b40Var3.getTrailId(), (Object) qr0Var, (Object) dfsVarO, (Continuation) null, (byte) 20), 3);
                }
                return Unit.a;
            case 5:
                int i8 = RecordingDetailActivity.B1;
                y.a("RecordingDetailActivity", "processed map photo creation " + ((Integer) obj));
                recordingDetailActivity.X();
                return Unit.a;
            case 6:
                int i9 = RecordingDetailActivity.B1;
                ((ihs) recordingDetailActivity.L.getValue()).B6(pjt.NewViaPostNavigator, null, Long.valueOf(((b40) obj).getRemoteId()), qr0.ActivityReviewFlow);
                return Unit.a;
            case 7:
                b40 b40Var4 = (b40) obj;
                int i10 = RecordingDetailActivity.B1;
                hz0 hz0Var = recordingDetailActivity.v;
                if (hz0Var == null) {
                    Intrinsics.l("analyticsLogger");
                    throw null;
                }
                hz0Var.b(new fhu(ae0.ActivityDetails, null, Long.valueOf(b40Var4.getRemoteId()), ol0.Activity, null, null, kl0.Activity, null, 870));
                SaveToListItem saveToListItem = new SaveToListItem(b40Var4.getRemoteId(), x120.Recording, b40Var4.getLocalId(), 8);
                jiu jiuVar = recordingDetailActivity.B;
                if (jiuVar != null) {
                    jiuVar.a(saveToListItem, vbh.B(recordingDetailActivity.getLifecycle()));
                    return Unit.a;
                }
                Intrinsics.l("saveToListItemClickHandler");
                throw null;
            case 8:
                b40 b40Var5 = (b40) obj;
                int i11 = RecordingDetailActivity.B1;
                b40Var5.getClass();
                y.a("RecordingDetailActivity", "successfully saved map " + b40Var5.getLocalId());
                recordingDetailActivity.X();
                return Unit.a;
            case 9:
                b40 b40Var6 = (b40) obj;
                int i12 = RecordingDetailActivity.B1;
                b40Var6.getClass();
                return sfk.r0(recordingDetailActivity.L(), b40Var6).o(new b7s(new jtr(HttpConstants.CR), z ? (byte) 1 : (byte) 0)).y(qgn.u(b40Var6));
            case 10:
                b40 b40Var7 = (b40) obj;
                int i13 = RecordingDetailActivity.B1;
                b40Var7.getClass();
                g7 g7Var2 = recordingDetailActivity.F;
                Float f = (Float) ((aot) g7Var2.getValue()).e.d();
                b40Var7.setRating(f != null ? (int) f.floatValue() : 0);
                abz abzVar = (abz) CollectionsKt.firstOrNull(b40Var7.getTracks());
                if (abzVar != null) {
                    Float f2 = (Float) ((aot) g7Var2.getValue()).e.d();
                    abzVar.setRating(f2 != null ? (int) f2.floatValue() : 0);
                }
                String str = (String) ((art) recordingDetailActivity.I.getValue()).g.d();
                if (str == null) {
                    str = "";
                }
                b40Var7.setName(str);
                Long l = ((ths) recordingDetailActivity.J.getValue()).f;
                b40Var7.setTrailId(l != null ? l.longValue() : -1L);
                String str2 = (String) ((kgt) recordingDetailActivity.G.getValue()).g.d();
                String str3 = str2 != null ? str2 : "";
                if (!StringsKt.T(str3)) {
                    hz0 hz0Var2 = recordingDetailActivity.v;
                    if (hz0Var2 == null) {
                        Intrinsics.l("analyticsLogger");
                        throw null;
                    }
                    hz0Var2.b(new ky2((byte) 2));
                }
                b40Var7.setReviewComment(str3);
                b40Var7.setMarkedForSync(true);
                return recordingDetailActivity.L().n0(b40Var7);
            case 11:
                b40 b40Var8 = (b40) obj;
                int i14 = RecordingDetailActivity.B1;
                b40Var8.getClass();
                k8r k8rVar = recordingDetailActivity.x;
                if (k8rVar != null) {
                    return new be5(o41.S(k8rVar.j, new riq((Object) k8rVar, (Object) b40Var8, continuation, (byte) 4)), recordingDetailActivity.L().c0(b40Var8.getLocalId()), objArr == true ? 1 : 0);
                }
                Intrinsics.l("privacyPreferenceWorker");
                throw null;
            case 12:
                b40 b40Var9 = (b40) obj;
                int i15 = RecordingDetailActivity.B1;
                b40Var9.getClass();
                return !hzg.J(Long.valueOf(b40Var9.getRemoteId())) ? sfk.a0(recordingDetailActivity.L(), b40Var9.getLocalId()) : qgn.u(b40Var9);
            case 13:
                int i16 = RecordingDetailActivity.B1;
                y.a("RecordingDetailActivity", "successfully saved map " + ((b40) obj).getLocalId());
                recordingDetailActivity.X();
                return Unit.a;
            case 14:
                b40 b40Var10 = (b40) obj;
                int i17 = RecordingDetailActivity.B1;
                b40Var10.getClass();
                return hzg.J(Long.valueOf(b40Var10.getRemoteId())) ? qgn.u(b40Var10) : sfk.a0(recordingDetailActivity.L(), b40Var10.getLocalId());
            default:
                a8k a8kVar = (a8k) obj;
                int i18 = RecordingDetailActivity.B1;
                a8kVar.getClass();
                return recordingDetailActivity.J().a0(a8kVar.getLocalId());
        }
    }
}
