package defpackage;

import android.content.Context;
import android.text.Html;
import android.text.method.LinkMovementMethod;
import android.widget.TextView;
import com.alltrails.alltrails.R;
import com.alltrails.infra.ui.compose.map.layer.menu.component.dialog.LayerMenuErrorDialog;
import com.alltrails.model.filter.Filter;
import com.mapbox.bindgen.Value;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.a;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class zac implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ String c;

    public /* synthetic */ zac(String str, byte b) {
        this.b = b;
        this.c = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) throws Exception {
        byte b = this.b;
        String str = this.c;
        switch (b) {
            case 0:
                miv mivVar = (miv) obj;
                mivVar.getClass();
                jiv.g(mivVar, str);
                return Unit.a;
            case 1:
                miv mivVar2 = (miv) obj;
                mivVar2.getClass();
                jiv.g(mivVar2, str);
                return Unit.a;
            case 2:
                return Filter.Difficulty.toString$lambda$0(str, ((Integer) obj).intValue());
            case 3:
                bih bihVar = (bih) obj;
                bihVar.getClass();
                bihVar.putString("io.embrace.flutter.sdk.version", str);
                return Unit.a;
            case 4:
                bih bihVar2 = (bih) obj;
                bihVar2.getClass();
                bihVar2.putString("io.embrace.dart.sdk.version", str);
                return Unit.a;
            case 5:
                Pair pair = (Pair) obj;
                pair.getClass();
                return Boolean.valueOf(Intrinsics.f(pair.b, str));
            case 6:
                miv mivVar3 = (miv) obj;
                mivVar3.getClass();
                jiv.g(mivVar3, str);
                return Unit.a;
            case 7:
                Context context = (Context) obj;
                context.getClass();
                TextView textView = new TextView(context);
                textView.setText(Html.fromHtml(str, 0));
                textView.setLinksClickable(true);
                textView.setMovementMethod(LinkMovementMethod.getInstance());
                textView.setTextAppearance(R.style.DenaliText_Text100);
                mx8 mx8Var = zfx.a;
                int iC = f29.d.c(context);
                textView.setTextColor(iC);
                textView.setLinkTextColor(iC);
                return textView;
            case 8:
                miv mivVar4 = (miv) obj;
                mivVar4.getClass();
                jiv.g(mivVar4, str);
                return Unit.a;
            case 9:
                Context context2 = (Context) obj;
                context2.getClass();
                TextView textView2 = new TextView(context2);
                textView2.setText(p510.S(context2, str));
                textView2.setTextAppearance(R.style.DenaliText_Text100);
                textView2.setTextColor(context2.getColor(R.color.color_neutral_100));
                return textView2;
            case 10:
                TextView textView3 = (TextView) obj;
                textView3.getClass();
                Context context3 = textView3.getContext();
                context3.getClass();
                textView3.setText(p510.S(context3, str));
                return Unit.a;
            case 11:
                wxr wxrVar = (wxr) obj;
                wxrVar.getClass();
                ((nqw) wxrVar.n).setValue(new cdx(str));
                ((nqw) wxrVar.r).setValue(new ujj(512L));
                ((nqw) wxrVar.p).setValue(new ujj(0L));
                ((nqw) wxrVar.q).setValue(new ujj(16L));
                ((nqw) wxrVar.v).setValue(new ujj(0L));
                ((nqw) wxrVar.y).setValue(new ujj(1L));
                return Unit.a;
            case 12:
                oxr oxrVar = (oxr) obj;
                oxrVar.getClass();
                List listC = a.c(str);
                listC.getClass();
                j0f j0fVar = new j0f(listC);
                Unit unit = Unit.a;
                Iterator it = new tu9(j0fVar.a).entrySet().iterator();
                while (it.hasNext()) {
                    Map.Entry entry = (Map.Entry) it.next();
                    String str2 = (String) entry.getKey();
                    oxrVar.b.put(str2, new skr(str2, (Value) entry.getValue()));
                }
                oxrVar.e();
                oxrVar.c();
                oxrVar.b(16L);
                oxrVar.d();
                oxrVar.c.put("max-overscale-factor-for-parent-tiles", new skr("max-overscale-factor-for-parent-tiles", uny.e(1L)));
                return Unit.a;
            case 13:
                miv mivVar5 = (miv) obj;
                mivVar5.getClass();
                jiv.g(mivVar5, str);
                return Unit.a;
            case 14:
                wxr wxrVar2 = (wxr) obj;
                wxrVar2.getClass();
                ((nqw) wxrVar2.n).setValue(new cdx(str));
                ((nqw) wxrVar2.r).setValue(new ujj(256L));
                ((nqw) wxrVar2.p).setValue(new ujj(8L));
                ((nqw) wxrVar2.q).setValue(new ujj(17L));
                ((nqw) wxrVar2.v).setValue(new ujj(0L));
                return Unit.a;
            case 15:
                miv mivVar6 = (miv) obj;
                mivVar6.getClass();
                jiv.k(mivVar6, 0);
                if (str != null) {
                    jiv.g(mivVar6, str);
                }
                return Unit.a;
            case 16:
                miv mivVar7 = (miv) obj;
                jiv.g(mivVar7, str);
                jiv.k(mivVar7, 5);
                return Unit.a;
            case 17:
                miv mivVar8 = (miv) obj;
                mivVar8.getClass();
                jiv.g(mivVar8, str);
                return Unit.a;
            case 18:
                miv mivVar9 = (miv) obj;
                mivVar9.getClass();
                dgh[] dghVarArr = jiv.a;
                mivVar9.d(hiv.M, str);
                return Unit.a;
            case 19:
                LayerMenuErrorDialog layerMenuErrorDialog = (LayerMenuErrorDialog) obj;
                layerMenuErrorDialog.getClass();
                layerMenuErrorDialog.s = str;
                return Unit.a;
            case 20:
                miv mivVar10 = (miv) obj;
                mivVar10.getClass();
                jiv.g(mivVar10, str);
                return Unit.a;
            case 21:
                miv mivVar11 = (miv) obj;
                mivVar11.getClass();
                jiv.g(mivVar11, str);
                return Unit.a;
            case 22:
                ofu ofuVar = (ofu) obj;
                ofuVar.getClass();
                ufu ufuVarI1 = ofuVar.i1("SELECT * FROM lifelines WHERE dataUid= ?");
                try {
                    ufuVarI1.I(1, str);
                    int iG = syi.G(ufuVarI1, "id");
                    int iG2 = syi.G(ufuVarI1, "dataUid");
                    int iG3 = syi.G(ufuVarI1, "remoteId");
                    int iG4 = syi.G(ufuVarI1, "mapRemoteId");
                    int iG5 = syi.G(ufuVarI1, "startTime");
                    int iG6 = syi.G(ufuVarI1, "endTime");
                    int iG7 = syi.G(ufuVarI1, "timeMarkedSafe");
                    int iG8 = syi.G(ufuVarI1, "activityUid");
                    int iG9 = syi.G(ufuVarI1, "sessionUrl");
                    Object uriVar = null;
                    if (ufuVarI1.g1()) {
                        uriVar = new uri(ufuVarI1.getLong(iG), ufuVarI1.Q0(iG2), ufuVarI1.isNull(iG3) ? null : Long.valueOf(ufuVarI1.getLong(iG3)), ufuVarI1.isNull(iG4) ? null : Long.valueOf(ufuVarI1.getLong(iG4)), ufuVarI1.Q0(iG5), ufuVarI1.isNull(iG6) ? null : ufuVarI1.Q0(iG6), ufuVarI1.isNull(iG7) ? null : ufuVarI1.Q0(iG7), ufuVarI1.Q0(iG8), ufuVarI1.isNull(iG9) ? null : ufuVarI1.Q0(iG9));
                    }
                    return uriVar;
                } finally {
                    ufuVarI1.close();
                }
            case 23:
                miv mivVar12 = (miv) obj;
                mivVar12.getClass();
                jiv.g(mivVar12, str);
                return Unit.a;
            case 24:
                miv mivVar13 = (miv) obj;
                mivVar13.getClass();
                jiv.g(mivVar13, str);
                return Unit.a;
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                miv mivVar14 = (miv) obj;
                mivVar14.getClass();
                jiv.g(mivVar14, str);
                return Unit.a;
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                miv mivVar15 = (miv) obj;
                mivVar15.getClass();
                jiv.g(mivVar15, str);
                return Unit.a;
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                miv mivVar16 = (miv) obj;
                mivVar16.getClass();
                jiv.g(mivVar16, str);
                return Unit.a;
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                return Boolean.valueOf(Intrinsics.f((String) obj, str));
            default:
                miv mivVar17 = (miv) obj;
                mivVar17.getClass();
                jiv.g(mivVar17, str);
                return Unit.a;
        }
    }
}
