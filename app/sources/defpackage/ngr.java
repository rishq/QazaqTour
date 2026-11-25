package defpackage;

import android.view.ViewGroup;
import androidx.compose.ui.platform.ComposeView;
import com.alltrails.alltrails.ui.homepage.c;
import com.alltrails.alltrails.ui.recordingdetail.RecordingDetailFragment;
import com.alltrails.alltrails.ui.report.issue.ReportIssueActivity;
import com.alltrails.explore.header.ui.ExploreHeaderViewState;
import com.alltrails.review.flow.ui.ReviewFlowConfig;
import io.ktor.http.CookieEncoding;
import io.ktor.http.CookieKt;
import java.util.regex.Matcher;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.h;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class ngr implements Function0 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ ngr(Object obj, Object obj2, byte b) {
        this.b = b;
        this.c = obj;
        this.d = obj2;
    }

    /* JADX WARN: Code duplicated, block: B:110:0x02bd A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:97:0x02b8 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:98:0x02ba A[LOOP:0: B:88:0x0286->B:98:0x02ba, LOOP_END] */
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.b;
        byte b2 = 7;
        Continuation continuation = null;
        byte b3 = 0;
        Object obj = this.d;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                ((Function1) obj2).invoke(((jfr) obj).d);
                return Unit.a;
            case 1:
                zrr zrrVar = (zrr) obj2;
                dgn dgnVar = (dgn) obj;
                zrrVar.getClass();
                String strA = ((y2r) dgnVar.c).a();
                zrrVar.e.b(strA, zrrVar.i);
                if (!zrrVar.i) {
                    zrrVar.i = true;
                    zrrVar.j = (kps) dgnVar.d;
                    ln1.f0(zrrVar.f, null, null, new gmq((Object) zrrVar, (Object) strA, (Object) dgnVar, (Continuation) null, (byte) 9), 3);
                }
                return Unit.a;
            case 2:
                ohl ohlVar = (ohl) obj2;
                cm5 cm5Var = (cm5) obj;
                Object[] objArr = ohlVar.b;
                long[] jArr = ohlVar.a;
                int length = jArr.length - 2;
                if (length >= 0) {
                    int i = 0;
                    while (true) {
                        long j = jArr[i];
                        if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                            int i2 = 8 - ((~(i - length)) >>> 31);
                            for (int i3 = 0; i3 < i2; i3++) {
                                if ((255 & j) < 128) {
                                    cm5Var.z(objArr[(i << 3) + i3]);
                                }
                                j >>= 8;
                            }
                            if (i2 == 8) {
                                if (i != length) {
                                    i++;
                                }
                            }
                        } else if (i != length) {
                            i++;
                        }
                    }
                }
                return Unit.a;
            case 3:
                RecordingDetailFragment recordingDetailFragment = (RecordingDetailFragment) obj2;
                cv5 cv5Var = RecordingDetailFragment.P;
                recordingDetailFragment.d0().D6(g7y.a);
                Function0 function0A = ((w6y) ((w5x) obj).getValue()).a();
                if (function0A != null) {
                    recordingDetailFragment.d0().D6((u7y) function0A.invoke());
                }
                return Unit.a;
            case 4:
                ((g4k) ((a2k) obj2)).O6();
                ((ks) obj).b(f7w.MidExpanded);
                return Unit.a;
            case 5:
                ums umsVar = (ums) obj;
                yj0 yj0Var = yj0.Dashboard;
                boolean z = ((ams) ((g1s) obj2).b.getValue()).a instanceof x58;
                umsVar.getClass();
                yj0Var.getClass();
                d0e d0eVar = umsVar.c;
                cl20 cl20Var = d0eVar.d;
                ((tms) d0eVar.c).getClass();
                tms tmsVar = umsVar.f;
                String str = umsVar.B6().c;
                tmsVar.getClass();
                cl20Var.b(new sms(tmsVar.g, str, z, yj0Var));
                return Unit.a;
            case 6:
                Regex regex = (Regex) obj2;
                CharSequence charSequence = (CharSequence) obj;
                cps cpsVar = Regex.c;
                regex.getClass();
                Matcher matcher = regex.b.matcher(charSequence);
                matcher.getClass();
                if (matcher.find(0)) {
                    return new alk(matcher, charSequence);
                }
                return null;
            case 7:
                ((Function1) obj2).invoke(new v30(((tws) obj).a));
                return Unit.a;
            case 8:
                q3c q3cVar = (q3c) obj;
                String str2 = ((ExploreHeaderViewState) ((c) obj2).d.d.b.getValue()).b;
                q3cVar.getClass();
                str2.getClass();
                if (!StringsKt.T(str2)) {
                    ln1.f0(a930.G(q3cVar), null, null, new gw(q3cVar, str2, continuation, (byte) 28), 3);
                }
                return Unit.a;
            case 9:
                ReportIssueActivity reportIssueActivity = (ReportIssueActivity) obj2;
                int i4 = ReportIssueActivity.s;
                x5t x5tVar = (x5t) ((w5x) obj).getValue();
                if ((x5tVar instanceof t5t) && ((t5t) x5tVar).a) {
                    reportIssueActivity.setResult(-1);
                }
                reportIssueActivity.finish();
                return Unit.a;
            case 10:
                Function0 function0 = (Function0) obj;
                if (!(((x5t) obj2) instanceof t5t)) {
                    function0.invoke();
                }
                return Unit.a;
            case 11:
                return CookieKt.decodeCookieValue((String) obj2, (CookieEncoding) obj);
            case 12:
                uhl uhlVar = (uhl) obj2;
                a8q a8qVar = (a8q) obj;
                a7q a7qVar = (a7q) uhlVar.getValue();
                z6q z6qVar = a7qVar instanceof z6q ? (z6q) a7qVar : null;
                if (z6qVar != null) {
                    a8qVar.D6(new c7q(z6qVar.a));
                }
                uhlVar.setValue(null);
                return Unit.a;
            case 13:
                nrt nrtVar = (nrt) obj2;
                nrtVar.F6(xet.a);
                nrtVar.B6(false, ((ReviewFlowConfig) obj).i);
                return Unit.a;
            case 14:
                wlt wltVar = (wlt) obj2;
                ln1.f0(a930.G(wltVar), null, null, new uds(wltVar, ((blt) obj).a.a, null, (byte) 2), 3);
                return Unit.a;
            case 15:
                hnt hntVar = (hnt) obj2;
                cot cotVar = (cot) obj;
                ast astVar = hntVar.j;
                long j2 = cotVar.b;
                astVar.getClass();
                oo3.S(h.b, new vl4((Object) astVar, j2, (Continuation) null, (byte) 2)).m().E(tvu.a).n(new o63(hntVar, cotVar, b2)).b(new c9j("ReviewListViewModel", "Unable to delete trail review", (wb) null));
                return Unit.a;
            case 16:
                ViewGroup viewGroup = (ViewGroup) obj2;
                viewGroup.post(new c9i(viewGroup, (ComposeView) obj, (byte) 29));
                return Unit.a;
            case 17:
                ((lf7) obj2).y4((n5u) obj);
                return Unit.a;
            case 18:
                ((Function1) obj2).invoke(((bbu) obj).a);
                return Unit.a;
            case 19:
                ((Function1) obj2).invoke((u320) obj);
                return Unit.a;
            case 20:
                ((Function1) obj2).invoke(((xmu) obj).a);
                return Unit.a;
            case 21:
                ((imi) obj2).K5();
                ((Function0) obj).invoke();
                return Unit.a;
            case 22:
                ((Function1) obj2).invoke(CollectionsKt.U((tfg) obj));
                return Unit.a;
            case 23:
                trw trwVar = (trw) obj2;
                iou iouVar = (iou) obj;
                if (trwVar != null) {
                    ((ou8) trwVar).a();
                }
                ((epu) iouVar).a();
                return Unit.a;
            case 24:
                ((Function1) obj2).invoke(((nru) obj).b);
                return Unit.a;
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                hwu hwuVar = (hwu) obj2;
                hwuVar.d.a.submit(new ewu(hwuVar, (ebx) obj, b3)).getClass();
                return Unit.a;
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                kmd.a((kmd) obj2);
                ((i2v) obj).z0();
                return Unit.a;
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                ((Function1) obj2).invoke((wbv) obj);
                return Unit.a;
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                ((Function1) obj2).invoke(Long.valueOf(((mcv) obj).a));
                return Unit.a;
            default:
                return Integer.valueOf(((Number) ((sqw) obj2).getOrDefault(Integer.valueOf(((fr9) obj).a()), 0)).intValue());
        }
    }
}
