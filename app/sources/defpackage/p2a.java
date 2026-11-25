package defpackage;

import android.app.PendingIntent;
import android.util.Log;
import android.widget.PopupMenu;
import androidx.fragment.app.Fragment;
import com.qazaqtour.qazaqtour.apiclient.ExperimentalInterceptorBuilder;
import com.qazaqtour.debug.drawer.toolboxes.experiments.ExperimentType;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class p2a implements Function0 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ p2a(nml nmlVar, sml smlVar, fxd fxdVar, Fragment fragment) {
        this.b = (byte) 29;
        this.c = smlVar;
        this.d = fragment;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0, types: [byte] */
    /* JADX WARN: Type inference failed for: r4v2, types: [int] */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v4, types: [int] */
    /* JADX WARN: Type inference failed for: r4v9 */
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() throws PendingIntent.CanceledException {
        ExperimentType experimentType;
        byte b = this.b;
        byte b2 = 6;
        byte b3 = 1;
        ?? r4 = 0;
        Object obj = this.d;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                ((Function1) obj2).invoke(new a2a(((qq4) obj).a));
                return Unit.a;
            case 1:
                ((Function1) obj2).invoke(((mn5) ((un5) obj)).a);
                return Unit.a;
            case 2:
                esa esaVar = (esa) obj2;
                String str = (String) obj;
                vra vraVar = esaVar.b;
                if (vraVar == null) {
                    Enum[] enumArr = esaVar.a;
                    vraVar = new vra(str, enumArr.length);
                    for (Enum r0 : enumArr) {
                        vraVar.k(r0.name(), false);
                    }
                }
                return vraVar;
            case 3:
                Function1 function1 = (Function1) obj2;
                t5b t5bVar = (t5b) obj;
                String str2 = t5bVar.a.b;
                s5b s5bVar = t5bVar.e;
                if (s5bVar != null) {
                    if (s5bVar instanceof q5b) {
                        experimentType = ExperimentType.Experiment;
                    } else if (s5bVar instanceof r5b) {
                        experimentType = ExperimentType.FeatureFlag;
                    }
                    function1.invoke(new o6b(str2, experimentType));
                    return Unit.a;
                }
                k530.a();
                return null;
            case 4:
                return ExperimentalInterceptorBuilder.AnonymousClass1.experimentVariation_delegate$lambda$0((ExperimentalInterceptorBuilder) obj2, (x3b) obj);
            case 5:
                return ExperimentalInterceptorBuilder.AnonymousClass1.interceptor_delegate$lambda$1((Function1) obj2, (ExperimentalInterceptorBuilder.AnonymousClass1) obj);
            case 6:
                dol.c((dol) obj2, new r6b(((o6b) obj).a, null), null, 6);
                return Unit.a;
            case 7:
                ((Function1) obj2).invoke((f9b) obj);
                return Unit.a;
            case 8:
                ((Function1) obj2).invoke(((hl4) obj).a);
                return Unit.a;
            case 9:
                ((q3c) obj2).K6();
                ((uad) obj).J4(z6d.a);
                return Unit.a;
            case 10:
                kmd.a((kmd) obj2);
                ((Function0) obj).invoke();
                return Unit.a;
            case 11:
                ((vzf) obj2).E6((es0) ((z7b) obj).invoke());
                return Unit.a;
            case 12:
                return Float.valueOf(((hvb) obj2).C6(f7w.Expanded, ((s6w) obj).d()));
            case 13:
                ((vi7) obj2).invoke(((jvb) obj).a);
                return Unit.a;
            case 14:
                w5x w5xVar = (w5x) obj;
                ((xvb) obj2).b.invoke(Integer.valueOf(ta20.I((bgb) w5xVar.getValue(), new rjb(b2))), Integer.valueOf(ta20.I((bgb) w5xVar.getValue(), new rjb((byte) 7))));
                return Unit.a;
            case 15:
                xyb xybVar = (xyb) obj2;
                return new c5v(xybVar.e, xybVar.f, (mlw) obj);
            case 16:
                return new a4y((jpi) obj2, (hm2) obj);
            case 17:
                ((Function1) obj2).invoke(((gfc) obj).a.c);
                return Unit.a;
            case 18:
                ((Function1) obj2).invoke(((bcc) obj).c);
                return Unit.a;
            case 19:
                ijc ijcVar = (ijc) obj2;
                g98 g98Var = new g98(new fhc(ijcVar, b3), new s7c((xs5) obj, (byte) 2));
                ((stg) ijcVar.b).c.add(g98Var);
                e98 e98Var = g98Var.a;
                if (e98Var != null) {
                    e98Var.f();
                }
                return g98Var;
            case 20:
                azc azcVar = (azc) obj;
                for (dzc dzcVar : (tfg) obj2) {
                    bzc bzcVar = dzcVar instanceof bzc ? (bzc) dzcVar : null;
                    if ((bzcVar != null ? bzcVar.a : null) == azcVar) {
                        return Integer.valueOf((int) r4);
                    }
                    r4++;
                }
                r4 = -1;
                return Integer.valueOf((int) r4);
            case 21:
                ((Function1) obj2).invoke(((yb1) obj).a);
                return Unit.a;
            case 22:
                ((adb) obj2).invoke((syc) obj);
                return Unit.a;
            case 23:
                sqw sqwVar = (sqw) obj2;
                o0d o0dVar = (o0d) ((r0d) obj);
                Integer numValueOf = Integer.valueOf(o0dVar.a.a.hashCode());
                Boolean bool = (Boolean) sqwVar.get(Integer.valueOf(o0dVar.a.a.hashCode()));
                sqwVar.put(numValueOf, Boolean.valueOf(!(bool != null ? bool.booleanValue() : false)));
                return Unit.a;
            case 24:
                ((adb) obj2).invoke((syc) obj);
                return Unit.a;
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                ist istVar = (ist) ((h0d) obj2);
                sb60 sb60Var = istVar.e;
                List list = (List) istVar.k.getValue();
                sb60Var.getClass();
                list.getClass();
                ((e6x) sb60Var.g).m(null, list);
                ((e6x) sb60Var.e).l(((g1s) sb60Var.d).b.getValue());
                ((h0x) obj).invoke();
                return Unit.a;
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                ((els) obj2).b = yg8.u((mnd) obj, ddq.a);
                return Unit.a;
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                npd npdVar = (npd) obj2;
                sjc sjcVar = (sjc) obj;
                s7c s7cVar = new s7c(npdVar, b2);
                x0 x0Var = ((qjc) npdVar.e).b.g;
                if (x0Var instanceof i06) {
                    return (Unit) s7cVar.invoke();
                }
                if (x0Var instanceof j06) {
                    PopupMenu popupMenu = new PopupMenu(sjcVar.d.getContext(), sjcVar.z);
                    popupMenu.getMenu().add(0, 0, 0, ((j06) x0Var).e);
                    popupMenu.setOnMenuItemClickListener(new kpd(s7cVar, r4));
                    popupMenu.show();
                } else if (!(x0Var instanceof g06) && !(x0Var instanceof h06)) {
                    k530.a();
                    return null;
                }
                return Unit.a;
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                Function0 function0 = (Function0) obj;
                if (((dm10) obj2).r()) {
                    function0.invoke();
                }
                return Unit.a;
            default:
                sml smlVar = (sml) obj2;
                Fragment fragment = (Fragment) obj;
                for (nml nmlVar : (Iterable) smlVar.f.b.getValue()) {
                    if (fxd.n()) {
                        Log.v("FragmentNavigator", "Marking transition complete for entry " + nmlVar + " due to fragment " + fragment + " viewmodel being cleared");
                    }
                    smlVar.b(nmlVar);
                }
                return Unit.a;
        }
    }

    public /* synthetic */ p2a(Object obj, Object obj2, byte b) {
        this.b = b;
        this.c = obj;
        this.d = obj2;
    }
}
