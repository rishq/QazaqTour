package defpackage;

import android.view.ViewGroup;
import com.qazaqtour.ui.alerts.compose.UiAlertDialogFragment;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class hny implements Function0 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ hny(iny inyVar, uf1 uf1Var, ea1 ea1Var) {
        this.b = (byte) 0;
        this.c = uf1Var;
        this.d = ea1Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        ze9 ze9Var;
        byte b = this.b;
        byte b2 = 2;
        byte b3 = 0;
        Object obj = this.d;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                ea1 ea1Var = (ea1) obj;
                idi idiVar = (idi) ((uf1) obj2).a;
                if (idiVar instanceof hdi) {
                    try {
                        ea1Var.a(((hdi) idiVar).a);
                        break;
                    } catch (IllegalArgumentException unused) {
                    }
                } else if ((idiVar instanceof gdi) && (ze9Var = ((gdi) idiVar).c) != null) {
                    ze9Var.a.invoke();
                }
                return Unit.a;
            case 1:
                ((Function1) obj2).invoke((ww8) obj);
                return Unit.a;
            case 2:
                w1z w1zVar = (w1z) obj2;
                ua4 ua4Var = (ua4) obj;
                String str = ua4Var.a;
                String strB0 = CollectionsKt.b0(ua4Var.g, "\n", null, null, null, 62);
                w1zVar.getClass();
                str.getClass();
                w1zVar.a.invoke(str, strB0);
                return Unit.a;
            case 3:
                ((ozq) obj2).d((lzq) obj);
                return Unit.a;
            case 4:
                ozq ozqVar = (ozq) obj;
                Iterator it = ((List) obj2).iterator();
                while (it.hasNext()) {
                    ozqVar.d((lzq) it.next());
                }
                return Unit.a;
            case 5:
                gn1.V(new sey(obj2, obj, (Continuation) (null == true ? 1 : 0), (byte) 4));
                return Unit.a;
            case 6:
                z930 z930Var = (z930) obj2;
                y60 y60Var = (y60) obj;
                if (z930Var != null) {
                    y60Var.getClass();
                    ((xe6) z930Var.c).a.V5((kg6) z930Var.d);
                }
                return Unit.a;
            case 7:
                ((ygz) obj2).k(((y60) obj).b());
                return Unit.a;
            case 8:
                ((Function1) obj2).invoke(Boolean.valueOf(((unz) ((vnz) obj)).a.b.b));
                return Unit.a;
            case 9:
                return Boolean.valueOf(((Boolean) ((Function0) obj2).invoke()).booleanValue() && ((Boolean) ((w5x) obj).getValue()).booleanValue());
            case 10:
                bf5 bf5Var = ((cxz) obj).a;
                bf5Var.getClass();
                ((ooz) obj2).d(bf5Var.equals(af5.a));
                return Unit.a;
            case 11:
                ((Function1) obj2).invoke(new mrz(((i100) ((v100) obj)).a));
                return Unit.a;
            case 12:
                Function0 function0 = (Function0) obj;
                z1o z1oVar = (z1o) ((sqw) obj2).get(2083893032);
                Integer numValueOf = z1oVar != null ? Integer.valueOf((int) Float.intBitsToFloat((int) (z1oVar.a & 4294967295L))) : null;
                return Boolean.valueOf(numValueOf != null && numValueOf.intValue() - ((Number) function0.invoke()).intValue() <= 0);
            case 13:
                n500 n500Var = (n500) obj2;
                ln1.f0(a930.G(n500Var), null, null, new moq((h000) obj, n500Var, null == true ? 1 : 0, (byte) 22), 3);
                return Unit.a;
            case 14:
                n500 n500Var2 = (n500) obj2;
                ((uhl) obj).setValue(null);
                ln1.f0(a930.G(n500Var2), null, null, new ywz(b3, n500Var2, null == true ? 1 : 0), 3);
                return Unit.a;
            case 15:
                return Boolean.valueOf(!((Boolean) ((uhl) obj).getValue()).booleanValue() && ((e1i) obj2).j.b());
            case 16:
                h000 h000Var = (h000) obj;
                if (((cnj) obj2).d >= 1.0f) {
                    h000Var.x.C6();
                }
                h000Var.x.D6();
                return Unit.a;
            case 17:
                return Float.valueOf(((o500) ((uhl) obj2).getValue()).n ? ((fqw) obj).g() : 1.0f);
            case 18:
                hqw hqwVar = (hqw) obj;
                ((Function1) obj2).invoke(chq.a);
                hqwVar.h(hqwVar.g() + 1);
                return Unit.a;
            case 19:
                return new muu(((u8k) obj).d.d, (ViewGroup) obj2);
            case 20:
                uwl uwlVar = (uwl) obj;
                y1x y1xVar = ((uw00) obj2).w;
                if (y1xVar != null) {
                    y1xVar.a(null);
                }
                uwlVar.b();
                return Unit.a;
            case 21:
                ((Function1) obj2).invoke((uv00) obj);
                return Unit.a;
            case 22:
                ((Function1) obj2).invoke((oiu) obj);
                return Unit.a;
            case 23:
                UiAlertDialogFragment uiAlertDialogFragment = (UiAlertDialogFragment) obj2;
                uiAlertDialogFragment.s.invoke(((z710) obj).e);
                uiAlertDialogFragment.V(false, false);
                return Unit.a;
            case 24:
                q810 q810Var = (q810) obj2;
                return new ced(new nrv(new olm(q810Var.c, (byte) 11), (HashSet) obj, (byte) 20), new ra0((Object) q810Var, (Continuation) (null == true ? 1 : 0), (byte) 15), b2);
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                q810 q810Var2 = (q810) obj2;
                return new ced(new nrv(new olm(q810Var2.c, (byte) 12), (Function1) obj, (byte) 21), new j5z(q810Var2, null == true ? 1 : 0, (byte) 9), b2);
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                ((Function1) obj2).invoke(((vn5) ((yn5) obj)).a);
                return Unit.a;
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                ((Function1) obj2).invoke(Integer.valueOf(((List) obj).size()));
                return Unit.a;
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                ((Function1) obj2).invoke(new f8l((yi10) obj));
                return Unit.a;
            default:
                ((Function1) obj2).invoke(new ko10(((e3h) obj).a));
                return Unit.a;
        }
    }

    public /* synthetic */ hny(Object obj, Object obj2, byte b) {
        this.b = b;
        this.c = obj;
        this.d = obj2;
    }
}
