package defpackage;

import android.view.View;
import android.view.inputmethod.BaseInputConnection;
import android.view.inputmethod.InputMethodManager;
import androidx.fragment.app.Fragment;
import ch.qos.logback.core.CoreConstants;
import io.ktor.http.LinkHeader;
import java.security.cert.Certificate;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class v91 extends unh implements Function0 {
    public final /* synthetic */ byte h;
    public final /* synthetic */ Object i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ v91(Object obj, byte b) {
        super(0);
        this.h = b;
        this.i = obj;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.h;
        boolean z = false;
        Object obj = this.i;
        switch (b) {
            case 0:
                return Unit.a;
            case 1:
                pp00 pp00Var = (pp00) obj;
                Object objJ0 = pp00Var.a.j0();
                roa roaVar = roa.PostExit;
                if (objJ0 == roaVar && ((nqw) pp00Var.d).getValue() == roaVar) {
                    z = true;
                }
                return Boolean.valueOf(z);
            case 2:
                vpf vpfVar = (vpf) obj;
                vpfVar.b.cancel();
                vpfVar.b.removeAllListeners();
                return Unit.a;
            case 3:
                return u.o(new StringBuilder("Segment bucket is null, returning default variant "), ((vva) obj).c, CoreConstants.DOT);
            case 4:
                return u.p(new StringBuilder("Selected bucketing value "), (String) obj, " from target.");
            case 5:
                return u.o(new StringBuilder("Bucketing hit allocation and distribution, returning variant "), ((mva) obj).a, CoreConstants.DOT);
            case 6:
                return "Evaluation completed. " + ((LinkedHashMap) obj);
            case 7:
                ((gnd) obj).e1();
                return Unit.a;
            case 8:
                return ((Fragment) obj).getDefaultViewModelCreationExtras();
            case 9:
                Object systemService = ((View) ((rt60) obj).b).getContext().getSystemService("input_method");
                systemService.getClass();
                return (InputMethodManager) systemService;
            case 10:
                HashMap map = new HashMap();
                qrh qrhVar = (qrh) obj;
                map.put("id", new skr("id", qrhVar.e()));
                map.put(LinkHeader.Parameters.Type, new skr(LinkHeader.Parameters.Type, qrhVar.f()));
                String str = qrhVar.a;
                if (str != null) {
                    map.put("source", new skr("source", str));
                }
                return map;
            case 11:
                fvh fvhVar = ((bvh) obj).H;
                fvhVar.p.g1();
                jkj jkjVar = fvhVar.q;
                if (jkjVar != null) {
                    jkjVar.b1();
                }
                return Unit.a;
            case 12:
                return ((qvm) obj).d;
            case 13:
                return ((vvm) obj).c1();
            case 14:
                w4n w4nVar = ((w4n) obj).r;
                if (w4nVar != null) {
                    w4nVar.p1();
                }
                return Unit.a;
            case 15:
                iif iifVar = ((q1s) obj).e;
                iifVar.getClass();
                List<Certificate> listA = iifVar.a();
                ArrayList arrayList = new ArrayList(jz4.q(10, listA));
                for (Certificate certificate : listA) {
                    certificate.getClass();
                    arrayList.add((X509Certificate) certificate);
                }
                return arrayList;
            case 16:
                HashMap map2 = new HashMap();
                map2.put(LinkHeader.Parameters.Type, new skr(LinkHeader.Parameters.Type, ((rsw) obj).e()));
                return map2;
            case 17:
                return new BaseInputConnection(((mmy) obj).a, false);
            case 18:
                Unit unit = Unit.a;
                ((nqw) ((sd20) obj).i).setValue(unit);
                return unit;
            case 19:
                ((Function0) ((els) obj).b).invoke();
                return Unit.a;
            default:
                return new l96[((ycd[]) obj).length];
        }
    }
}
