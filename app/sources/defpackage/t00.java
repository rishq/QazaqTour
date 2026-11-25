package defpackage;

import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import android.widget.ProgressBar;
import androidx.compose.ui.platform.ComposeView;
import androidx.fragment.app.y;
import androidx.preference.Preference;
import com.alltrails.alltrails.R;
import com.alltrails.alltrails.ui.settings.AllTrailsSettingsFragment;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import support.ada.embed.ui.AdaEmbedDialog;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class t00 extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public boolean i;
    public final /* synthetic */ AllTrailsSettingsFragment j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ t00(byte b, AllTrailsSettingsFragment allTrailsSettingsFragment, Continuation continuation) {
        super(2, continuation);
        this.h = b;
        this.j = allTrailsSettingsFragment;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        AllTrailsSettingsFragment allTrailsSettingsFragment = this.j;
        switch (b) {
            case 0:
                return new t00((byte) 0, allTrailsSettingsFragment, continuation);
            case 1:
                return new t00((byte) 1, allTrailsSettingsFragment, continuation);
            default:
                return new t00((byte) 2, allTrailsSettingsFragment, continuation);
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
        }
        return ((t00) create(to6Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        ProgressBar progressBar;
        ComposeView composeView;
        ComposeView composeView2;
        ProgressBar progressBar2;
        byte b = this.h;
        AllTrailsSettingsFragment allTrailsSettingsFragment = this.j;
        switch (b) {
            case 0:
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                boolean z = this.i;
                byte b2 = 0;
                if (!z) {
                    hzg.W(obj);
                    ss4 ss4Var = AllTrailsSettingsFragment.J1;
                    nvd nvdVarC0 = allTrailsSettingsFragment.c0();
                    if (nvdVarC0 != null && (progressBar = nvdVarC0.u) != null) {
                        progressBar.setVisibility(0);
                    }
                    n640 n640Var = allTrailsSettingsFragment.F1;
                    if (n640Var == null) {
                        Intrinsics.l("chatbotMetadataDataSource");
                        throw null;
                    }
                    this.i = true;
                    obj = al6.a0(new ap(n640Var, null), this);
                    if (obj == vo6Var) {
                        return vo6Var;
                    }
                } else {
                    if (!z) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                dj4 dj4Var = (dj4) obj;
                ss4 ss4Var2 = AllTrailsSettingsFragment.J1;
                nvd nvdVarC1 = allTrailsSettingsFragment.c0();
                if (nvdVarC1 != null && (progressBar2 = nvdVarC1.u) != null) {
                    progressBar2.setVisibility(8);
                }
                if (Intrinsics.f(dj4Var, aj4.a)) {
                    j00 j00Var = new j00(allTrailsSettingsFragment, (byte) 6);
                    nvd nvdVarC2 = allTrailsSettingsFragment.c0();
                    if (nvdVarC2 != null && (composeView2 = nvdVarC2.s) != null) {
                        composeView2.setVisibility(0);
                        composeView2.setContent(new gh5(true, -270821543, new p00(allTrailsSettingsFragment, j00Var, b2)));
                    }
                } else if (Intrinsics.f(dj4Var, bj4.a)) {
                    nvd nvdVarC3 = allTrailsSettingsFragment.c0();
                    if (nvdVarC3 != null && (composeView = nvdVarC3.s) != null) {
                        composeView.setVisibility(0);
                        composeView.setContent(new gh5(true, 1680674258, new g00(allTrailsSettingsFragment, (byte) 7)));
                    }
                } else {
                    if (!(dj4Var instanceof cj4)) {
                        k530.a();
                        return null;
                    }
                    mvv mvvVarG0 = allTrailsSettingsFragment.g0();
                    Parcelable parcelable = ((cj4) dj4Var).a;
                    z340 z340Var = mvvVarG0.d;
                    y yVar = mvvVarG0.b;
                    yVar.getClass();
                    AdaEmbedDialog adaEmbedDialog = new AdaEmbedDialog();
                    adaEmbedDialog.getLifecycle().a(new pp(z340Var, adaEmbedDialog, (byte) 0));
                    Bundle bundle = new Bundle();
                    bundle.putParcelable("ARGUMENT_SETTINGS", parcelable);
                    adaEmbedDialog.setArguments(bundle);
                    adaEmbedDialog.b0(yVar, "AdaEmbedDialog");
                }
                return Unit.a;
            case 1:
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                boolean z2 = this.i;
                if (!z2) {
                    hzg.W(obj);
                    allTrailsSettingsFragment.b0().b(new vuv(qs0.EmailPreferences));
                    mvv mvvVarG1 = allTrailsSettingsFragment.g0();
                    this.i = true;
                    if (mvvVarG1.a(this) == vo6Var2) {
                        return vo6Var2;
                    }
                } else {
                    if (!z2) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                ss4 ss4Var3 = AllTrailsSettingsFragment.J1;
                allTrailsSettingsFragment.l0();
                return Unit.a;
            default:
                vo6 vo6Var3 = vo6.COROUTINE_SUSPENDED;
                boolean z3 = this.i;
                if (!z3) {
                    hzg.W(obj);
                    allTrailsSettingsFragment.t.setValue(allTrailsSettingsFragment, AllTrailsSettingsFragment.K1[10], allTrailsSettingsFragment.T(allTrailsSettingsFragment.getString(R.string.preference_key_connect_device)));
                    j10 j10VarI0 = allTrailsSettingsFragment.i0();
                    this.i = true;
                    obj = j10VarI0.B6(this);
                    if (obj == vo6Var3) {
                        return vo6Var3;
                    }
                } else {
                    if (!z3) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                b10 b10Var = (b10) obj;
                ss4 ss4Var4 = AllTrailsSettingsFragment.J1;
                Preference preferenceD0 = allTrailsSettingsFragment.d0();
                if (preferenceD0 != null) {
                    String string = allTrailsSettingsFragment.getString(b10Var.a);
                    if (!TextUtils.equals(string, preferenceD0.i)) {
                        preferenceD0.i = string;
                        preferenceD0.h();
                    }
                }
                Preference preferenceD1 = allTrailsSettingsFragment.d0();
                if (preferenceD1 != null) {
                    Integer num = b10Var.b;
                    preferenceD1.v(allTrailsSettingsFragment.getString(num != null ? num.intValue() : R.string.empty));
                }
                Preference preferenceD2 = allTrailsSettingsFragment.d0();
                if (preferenceD2 != null) {
                    preferenceD2.w(allTrailsSettingsFragment.i0().m.isConnected());
                }
                return Unit.a;
        }
    }
}
