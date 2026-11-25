package defpackage;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.q;
import androidx.fragment.app.y;
import com.alltrails.invalid.localmunity.connections.friendsuggestionspage.FriendSuggestionsFragment;
import com.alltrails.ui.alerts.compose.UiAlertDialogFragment;
import com.alltrails.ui.alerts.compose.UiAlertSnackbarDialogFragment;
import com.alltrails.ui.alerts.domain.UiAlert$Parameters;
import java.util.List;
import java.util.regex.Pattern;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class rud extends v4e implements Function1 {
    public final /* synthetic */ byte b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ rud(int i, Object obj, Class cls, String str, String str2, int i2, byte b) {
        super(i, obj, cls, str, str2, i2);
        this.b = b;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        byte b = 3;
        Continuation continuation = null;
        switch (this.b) {
            case 0:
                String str = (String) obj;
                str.getClass();
                ((cps) this.receiver).getClass();
                String strQuote = Pattern.quote(str);
                strQuote.getClass();
                return strQuote;
            case 1:
                long jLongValue = ((Number) obj).longValue();
                q activity = ((FriendSuggestionsFragment) this.receiver).getActivity();
                z13 z13Var = activity instanceof z13 ? (z13) activity : null;
                if (z13Var != null) {
                    z13Var.D(jLongValue, null);
                }
                return Unit.a;
            case 2:
                ((s9e) this.receiver).m5(((Boolean) obj).booleanValue());
                return Unit.a;
            case 3:
                ((s9e) this.receiver).T0(((Boolean) obj).booleanValue());
                return Unit.a;
            case 4:
                s7e s7eVar = (s7e) obj;
                s7eVar.getClass();
                ((s9e) this.receiver).Y(s7eVar);
                return Unit.a;
            case 5:
                ((s9e) this.receiver).P0(((Boolean) obj).booleanValue());
                return Unit.a;
            case 6:
                ((s9e) this.receiver).X(((Number) obj).intValue());
                return Unit.a;
            case 7:
                zae zaeVar = (zae) obj;
                zaeVar.getClass();
                return ((s9e) this.receiver).I2(zaeVar);
            case 8:
                hhq hhqVar = (hhq) obj;
                hhqVar.getClass();
                ((zbe) this.receiver).v3(hhqVar);
                return Unit.a;
            case 9:
                ((zbe) this.receiver).Q0(((Boolean) obj).booleanValue());
                return Unit.a;
            case 10:
                kce kceVar = (kce) obj;
                kceVar.getClass();
                ((s9e) this.receiver).Y5(kceVar);
                return Unit.a;
            case 11:
                mbe mbeVar = (mbe) obj;
                mbeVar.getClass();
                ((s9e) this.receiver).g4(mbeVar);
                return Unit.a;
            case 12:
                gqf gqfVar = (gqf) obj;
                gqfVar.getClass();
                ((z9e) this.receiver).B6(gqfVar);
                return Unit.a;
            case 13:
                zs00 zs00Var = (zs00) obj;
                zs00Var.getClass();
                mk1 mk1Var = (mk1) this.receiver;
                c810 c810Var = zs00Var.b;
                if (c810Var instanceof z710) {
                    z710 z710Var = (z710) c810Var;
                    UiAlertDialogFragment uiAlertDialogFragment = new UiAlertDialogFragment();
                    Bundle bundle = new Bundle();
                    bundle.putInt("UiAlertParcel.Dialog.Args.ImageResId", z710Var.a);
                    bundle.putString("UiAlertParcel.Dialog.Args.Title", z710Var.b);
                    bundle.putString("UiAlertParcel.Dialog.Args.Description", z710Var.c);
                    bundle.putString("UiAlertParcel.Dialog.Args.CtaText", z710Var.d);
                    UiAlert$Parameters uiAlert$Parameters = z710Var.e;
                    if (uiAlert$Parameters != null) {
                        bundle.putParcelable("UiAlertParcel.Dialog.Args.Parameters", uiAlert$Parameters);
                    }
                    uiAlertDialogFragment.setArguments(bundle);
                    y supportFragmentManager = mk1Var.getSupportFragmentManager();
                    supportFragmentManager.getClass();
                    uiAlertDialogFragment.b0(supportFragmentManager, "UiAlertDialogFragment");
                } else if (c810Var instanceof b810) {
                    UiAlertSnackbarDialogFragment uiAlertSnackbarDialogFragmentA = u810.a((b810) c810Var);
                    y supportFragmentManager2 = mk1Var.getSupportFragmentManager();
                    supportFragmentManager2.getClass();
                    uiAlertSnackbarDialogFragmentA.b0(supportFragmentManager2, "UiAlertSnackbarDialogFragment");
                } else {
                    if (!(c810Var instanceof jcp)) {
                        k530.a();
                        return null;
                    }
                    ((jcp) c810Var).a().b0(mk1Var.getSupportFragmentManager(), "ParkDownloadStartedUiAlertSnackbarFragment");
                }
                return Unit.a;
            case 14:
                zs00 zs00Var2 = (zs00) obj;
                zs00Var2.getClass();
                Fragment fragment = (Fragment) this.receiver;
                c810 c810Var2 = zs00Var2.b;
                if (c810Var2 instanceof z710) {
                    z710 z710Var2 = (z710) c810Var2;
                    UiAlertDialogFragment uiAlertDialogFragment2 = new UiAlertDialogFragment();
                    Bundle bundle2 = new Bundle();
                    bundle2.putInt("UiAlertParcel.Dialog.Args.ImageResId", z710Var2.a);
                    bundle2.putString("UiAlertParcel.Dialog.Args.Title", z710Var2.b);
                    bundle2.putString("UiAlertParcel.Dialog.Args.Description", z710Var2.c);
                    bundle2.putString("UiAlertParcel.Dialog.Args.CtaText", z710Var2.d);
                    UiAlert$Parameters uiAlert$Parameters2 = z710Var2.e;
                    if (uiAlert$Parameters2 != null) {
                        bundle2.putParcelable("UiAlertParcel.Dialog.Args.Parameters", uiAlert$Parameters2);
                    }
                    uiAlertDialogFragment2.setArguments(bundle2);
                    y childFragmentManager = fragment.getChildFragmentManager();
                    childFragmentManager.getClass();
                    uiAlertDialogFragment2.b0(childFragmentManager, "UiAlertDialogFragment");
                } else if (c810Var2 instanceof b810) {
                    UiAlertSnackbarDialogFragment uiAlertSnackbarDialogFragmentA2 = u810.a((b810) c810Var2);
                    y childFragmentManager2 = fragment.getChildFragmentManager();
                    childFragmentManager2.getClass();
                    uiAlertSnackbarDialogFragmentA2.b0(childFragmentManager2, "UiAlertSnackbarDialogFragment");
                } else {
                    if (!(c810Var2 instanceof jcp)) {
                        k530.a();
                        return null;
                    }
                    ((jcp) c810Var2).a().b0(fragment.getChildFragmentManager(), "ParkDownloadStartedUiAlertSnackbarFragment");
                }
                return Unit.a;
            case 15:
                x20 x20Var = (x20) obj;
                x20Var.getClass();
                return ((c1e) this.receiver).a(x20Var);
            case 16:
                x20 x20Var2 = (x20) obj;
                x20Var2.getClass();
                return ((c1e) this.receiver).c.a(x20Var2);
            case 17:
                x20 x20Var3 = (x20) obj;
                x20Var3.getClass();
                return ((c1e) this.receiver).a(x20Var3);
            case 18:
                x20 x20Var4 = (x20) obj;
                x20Var4.getClass();
                return ((c1e) this.receiver).c.a(x20Var4);
            case 19:
                dba dbaVar = (dba) obj;
                dbaVar.getClass();
                ((g4k) ((a2k) this.receiver)).M6(dbaVar);
                return Unit.a;
            case 20:
                p5f p5fVar = (p5f) obj;
                p5fVar.getClass();
                k5f k5fVar = (k5f) this.receiver;
                k5fVar.getClass();
                if (k5fVar.c == null || k5fVar.d == 0) {
                    return null;
                }
                if (p5fVar.b instanceof fth) {
                    return lsy.Checked;
                }
                return k5fVar.e ? lsy.LimitReached : lsy.Unchecked;
            case 21:
                sbf sbfVar = (sbf) obj;
                sbfVar.getClass();
                idf idfVar = (idf) this.receiver;
                idfVar.getClass();
                e6x e6xVar = idfVar.n;
                e6xVar.getClass();
                e6xVar.m(null, sbfVar);
                return Unit.a;
            case 22:
                zaf zafVar = (zaf) obj;
                zafVar.getClass();
                ((idf) this.receiver).j.c(zafVar);
                return Unit.a;
            case 23:
                List list = (List) obj;
                list.getClass();
                idf idfVar2 = (idf) this.receiver;
                idfVar2.getClass();
                e6x e6xVar2 = idfVar2.r;
                e6xVar2.getClass();
                e6xVar2.m(null, list);
                return Unit.a;
            case 24:
                long jLongValue2 = ((Number) obj).longValue();
                idf idfVar3 = (idf) ((v8f) this.receiver);
                idfVar3.getClass();
                ln1.f0(a930.G(idfVar3), null, null, new hdf(idfVar3, null, jLongValue2, (byte) 0), 3);
                idfVar3.j.c(new zaf(0L, new naf(jLongValue2)));
                return Unit.a;
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                ncf ncfVar = (ncf) obj;
                ncfVar.getClass();
                idf idfVar4 = (idf) ((v8f) this.receiver);
                idfVar4.getClass();
                ln1.f0(a930.G(idfVar4), null, null, new c2f(idfVar4, continuation, ncfVar, b), 3);
                return Unit.a;
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                long jLongValue3 = ((Number) obj).longValue();
                idf idfVar5 = (idf) ((v8f) this.receiver);
                idfVar5.getClass();
                ln1.f0(a930.G(idfVar5), null, null, new hdf(idfVar5, null, jLongValue3, (byte) 2), 3);
                return Unit.a;
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                long jLongValue4 = ((Number) obj).longValue();
                idf idfVar6 = (idf) ((v8f) this.receiver);
                idfVar6.getClass();
                ln1.f0(a930.G(idfVar6), null, null, new hdf(idfVar6, null, jLongValue4, (byte) 1), 3);
                return Unit.a;
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                return ((cff) this.receiver).a((Continuation) obj);
            default:
                long j = ((aef) obj).a;
                nff nffVar = (nff) this.receiver;
                aef aefVarB6 = nffVar.B6();
                if (aefVarB6 == null || aefVarB6.a != j) {
                    nffVar.H6(j);
                }
                return Unit.a;
        }
    }
}
