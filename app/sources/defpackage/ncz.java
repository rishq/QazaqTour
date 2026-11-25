package defpackage;

import android.net.Uri;
import androidx.fragment.app.a;
import androidx.fragment.app.y;
import com.qazaqtour.qazaqtour.R;
import com.qazaqtour.qazaqtour.ui.explore.TrailDetailsActivity;
import com.qazaqtour.qazaqtour.ui.trail.TrailDetailsFragment;
import com.google.gson.JsonObject;
import java.util.List;
import java.util.Set;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class ncz extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public /* synthetic */ Object i;
    public final /* synthetic */ Object j;
    public final /* synthetic */ Object k;
    public final /* synthetic */ Object l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ncz(Object obj, TrailDetailsActivity trailDetailsActivity, vlz vlzVar, laz lazVar, Continuation continuation) {
        super(2, continuation);
        this.h = (byte) 1;
        this.i = obj;
        this.j = trailDetailsActivity;
        this.k = vlzVar;
        this.l = lazVar;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        Object obj2 = this.l;
        Object obj3 = this.k;
        Object obj4 = this.j;
        switch (b) {
            case 0:
                ncz nczVar = new ncz(obj4, obj3, obj2, continuation, (byte) 0);
                nczVar.i = obj;
                return nczVar;
            case 1:
                return new ncz(this.i, (TrailDetailsActivity) obj4, (vlz) obj3, (laz) obj2, continuation);
            case 2:
                ncz nczVar2 = new ncz(obj4, obj3, obj2, continuation, (byte) 2);
                nczVar2.i = obj;
                return nczVar2;
            default:
                ncz nczVar3 = new ncz(obj4, obj3, obj2, continuation, (byte) 3);
                nczVar3.i = obj;
                return nczVar3;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        to6 to6Var = (to6) obj;
        Continuation continuation = (Continuation) obj2;
        switch (this.h) {
            case 0:
                break;
            case 1:
                break;
            case 2:
                break;
        }
        return ((ncz) create(to6Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v0, types: [kotlin.coroutines.Continuation] */
    /* JADX WARN: Type inference failed for: r6v2 */
    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        Object fctVar;
        String string;
        byte b = this.h;
        byte b2 = 3;
        Object obj2 = this.l;
        Object obj3 = this.k;
        Object obj4 = this.j;
        Long l = 0;
        switch (b) {
            case 0:
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                pcz pczVar = (pcz) obj4;
                xdz xdzVar = pczVar.c;
                abz abzVar = (abz) obj3;
                b40 b40Var = (b40) obj2;
                try {
                    ect ectVar = gct.c;
                    ((v78) xdzVar).T(abzVar, b40Var);
                    v78 v78Var = (v78) xdzVar;
                    ekk ekkVarE = c88.e(b40Var, v78Var.B);
                    v78Var.F(b40Var, ekkVarE);
                    v78Var.p.i(ekkVarE);
                    fctVar = new Long(ekkVarE.a);
                    break;
                } catch (Throwable th) {
                    ect ectVar2 = gct.c;
                    fctVar = new fct(th);
                }
                Throwable thB = gct.b(fctVar);
                if (thB == null) {
                    ((Number) fctVar).longValue();
                    tfj tfjVar = pczVar.t;
                    ggz ggzVar = pczVar.O;
                    long localId = b40Var.getLocalId();
                    long localId2 = abzVar.getLocalId();
                    lci lciVar = pczVar.S;
                    Long l2 = lciVar != null ? new Long(lciVar.getLocalId()) : null;
                    StringBuilder sb = new StringBuilder("updated map with activity from DB: ");
                    sb.append(ggzVar);
                    sb.append(" - ");
                    sb.append(localId);
                    u.B(localId2, " - ", " - ", sb);
                    tfj.b(tfjVar, "TrackRecorder", h18.m(sb, l2, " legacy"), null, 12);
                } else {
                    tfj tfjVar2 = pczVar.t;
                    ggz ggzVar2 = pczVar.O;
                    long localId3 = b40Var.getLocalId();
                    long localId4 = abzVar.getLocalId();
                    lci lciVar2 = pczVar.S;
                    l = lciVar2 != null ? new Long(lciVar2.getLocalId()) : 0;
                    StringBuilder sb2 = new StringBuilder("failed to update map with activity from DB: ");
                    sb2.append(ggzVar2);
                    sb2.append(" - ");
                    sb2.append(localId3);
                    u.B(localId4, " - ", " - ", sb2);
                    tfj.k(tfjVar2, "TrackRecorder", h18.m(sb2, l, " legacy"), thB, null, null, 24);
                }
                return Unit.a;
            case 1:
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                Object obj5 = this.i;
                TrailDetailsActivity trailDetailsActivity = (TrailDetailsActivity) obj4;
                vlz vlzVar = (vlz) obj3;
                kvw kvwVar = ((laz) obj2).d;
                Throwable thB2 = gct.b(obj5);
                if (thB2 == null) {
                    Long l3 = new Long(((v30) obj5).a);
                    int i = TrailDetailsActivity.I;
                    tfj.b(kvwVar, "TrailDetailsActivity", rr4.l("navigateToTrailDetailsViaSlug: trailSlug ", vlzVar.b), null, 12);
                    wtz wtzVar = TrailDetailsFragment.A2;
                    long jLongValue = l3.longValue();
                    plz plzVar = vlzVar.c;
                    String str = vlzVar.f;
                    wtzVar.getClass();
                    TrailDetailsFragment trailDetailsFragmentB = wtz.b(jLongValue, plzVar, false, str);
                    y supportFragmentManager = trailDetailsActivity.getSupportFragmentManager();
                    supportFragmentManager.getClass();
                    if (!supportFragmentManager.T()) {
                        a aVar = new a(supportFragmentManager);
                        aVar.n(R.id.full_screen_layout, trailDetailsFragmentB, "TrailDetailsFragment");
                        Unit unit = Unit.a;
                        aVar.g();
                    }
                } else {
                    int i2 = TrailDetailsActivity.I;
                    tfj.k(kvwVar, "TrailDetailsFragment", "failed to fetch trail to launch trail details fragment", thB2, null, null, 24);
                    hi8 hi8Var = trailDetailsActivity.w;
                    if (hi8Var == null) {
                        Intrinsics.l("deepLinkAnalyticsLogger");
                        throw null;
                    }
                    Uri uri = ((vlz) trailDetailsActivity.r.getValue()).e;
                    List<String> list = hi8.b;
                    hz0 hz0Var = hi8Var.a;
                    String string2 = uri != null ? uri.toString() : null;
                    if (string2 == null) {
                        string2 = "";
                    }
                    for (String str2 : list) {
                        string2 = new Regex(d6e.m(str2, "=[^&]*")).replace(string2, str2 + "=[REDACTED]");
                    }
                    if (uri != null) {
                        JsonObject jsonObject = new JsonObject();
                        Set<String> queryParameterNames = uri.getQueryParameterNames();
                        queryParameterNames.getClass();
                        if (queryParameterNames.isEmpty()) {
                            string = "";
                        } else {
                            Set<String> queryParameterNames2 = uri.getQueryParameterNames();
                            queryParameterNames2.getClass();
                            for (String str3 : queryParameterNames2) {
                                String queryParameter = list.contains(str3) ? "[REDACTED]" : uri.getQueryParameter(str3);
                                if (queryParameter == null) {
                                    queryParameter = "";
                                }
                                jsonObject.addProperty(str3, queryParameter);
                            }
                            string = jsonObject.toString();
                            string.getClass();
                        }
                    } else {
                        string = null;
                    }
                    if (string == null) {
                        string = "";
                    }
                    String path = uri != null ? uri.getPath() : null;
                    if (path == null) {
                        path = "";
                    }
                    String scheme = uri != null ? uri.getScheme() : null;
                    hz0Var.b(new li8(string2, string, path, scheme != null ? scheme : ""));
                    gn.d(trailDetailsActivity);
                    trailDetailsActivity.finish();
                }
                return Unit.a;
            case 2:
                to6 to6Var = (to6) this.i;
                vo6 vo6Var3 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                if (!((o500) obj4).e) {
                    ln1.f0(to6Var, null, null, new mw9((hb1) obj3, l, b2), 3);
                    ln1.f0(to6Var, null, null, new mw9((hb1) obj2, l, (byte) 4), 3);
                }
                return Unit.a;
            default:
                to6 to6Var2 = (to6) this.i;
                vo6 vo6Var4 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                hb1 hb1Var = (hb1) obj3;
                if (((o500) ((uhl) obj4).getValue()).e) {
                    ln1.f0(to6Var2, null, null, new mw9(hb1Var, l, (byte) 9), 3);
                    ln1.f0(to6Var2, null, null, new mw9((hb1) obj2, l, (byte) 10), 3);
                } else {
                    ln1.f0(to6Var2, null, null, new mw9(hb1Var, l, (byte) 11), 3);
                }
                return Unit.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ncz(Object obj, Object obj2, Object obj3, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.j = obj;
        this.k = obj2;
        this.l = obj3;
    }
}
