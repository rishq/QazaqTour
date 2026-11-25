package com.alltrails.alltrails.ui.settings.advanced;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;
import androidx.compose.ui.platform.ComposeView;
import androidx.preference.Preference;
import androidx.preference.PreferenceFragmentCompat;
import androidx.preference.PreferenceScreen;
import com.alltrails.alltrails.R;
import defpackage.a930;
import defpackage.al6;
import defpackage.apy;
import defpackage.bpy;
import defpackage.cw;
import defpackage.d6e;
import defpackage.e6x;
import defpackage.ew;
import defpackage.f2i;
import defpackage.f6s;
import defpackage.g7;
import defpackage.ge;
import defpackage.gh5;
import defpackage.hw;
import defpackage.hz0;
import defpackage.i2h;
import defpackage.isg;
import defpackage.iw;
import defpackage.iz4;
import defpackage.j6b;
import defpackage.jy9;
import defpackage.k530;
import defpackage.k930;
import defpackage.ka;
import defpackage.kx50;
import defpackage.l0;
import defpackage.ln1;
import defpackage.lw;
import defpackage.myh;
import defpackage.nvd;
import defpackage.pk5;
import defpackage.qk5;
import defpackage.rk5;
import defpackage.s9;
import defpackage.ss4;
import defpackage.szr;
import defpackage.tb60;
import defpackage.tos;
import defpackage.u9;
import defpackage.uq50;
import defpackage.vbh;
import defpackage.vlf;
import defpackage.vu8;
import defpackage.vzq;
import defpackage.wce;
import defpackage.ws10;
import defpackage.x92;
import defpackage.xvh;
import defpackage.xzq;
import defpackage.y;
import defpackage.yv;
import defpackage.yzq;
import defpackage.z68;
import defpackage.zv;
import defpackage.zzq;
import io.netty.handler.codec.http.HttpConstants;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0006²\u0006\f\u0010\u0005\u001a\u00020\u00048\nX\u008a\u0084\u0002"}, d2 = {"Lcom/alltrails/alltrails/ui/settings/advanced/AdvancedSettingsFragment;", "Landroidx/preference/PreferenceFragmentCompat;", "<init>", "()V", "cw", "state", "app"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class AdvancedSettingsFragment extends PreferenceFragmentCompat {
    public s9 j;
    public vu8 k;
    public k930 l;
    public j6b m;
    public x92 n;
    public i2h o;
    public ka p;
    public u9 q;
    public hz0 r;
    public nvd s;
    public final e6x t = al6.O(cw.NONE);
    public final kx50 u = new kx50((byte) 9, false);
    public final g7 v;
    public final xzq w;
    public final yzq x;
    public final List y;

    public AdvancedSettingsFragment() {
        xvh xvhVarA = myh.a(f2i.NONE, new hw(new hw(this, (byte) 0), (byte) 1));
        this.v = new g7(tos.a.b(lw.class), new iw(xvhVarA, (byte) 0), new ge(this, xvhVarA, (byte) 1), new iw(xvhVarA, (byte) 1));
        xzq xzqVar = new xzq(new zv(this, (byte) 1), (byte) 2);
        this.w = xzqVar;
        yzq yzqVar = new yzq(new zv(this, (byte) 7));
        this.x = yzqVar;
        this.y = iz4.j(new xzq(new zv(this, (byte) 10), (byte) 0), yzqVar, xzqVar);
    }

    @Override // androidx.preference.PreferenceFragmentCompat
    public final void U(String str) {
        zzq zzqVar = this.c;
        if (zzqVar == null) {
            k530.m("This should be called after super.onCreate.");
            return;
        }
        Continuation continuation = null;
        PreferenceScreen preferenceScreenC = zzqVar.c(requireContext(), R.xml.preferences_advanced_settings, null);
        PreferenceScreen preferenceScreen = preferenceScreenC;
        if (str != null) {
            Preference preferenceZ = preferenceScreenC.z(str);
            boolean z = preferenceZ instanceof PreferenceScreen;
            preferenceScreen = preferenceZ;
            if (!z) {
                k530.l(d6e.B("Preference object with key ", str, " is not a PreferenceScreen"));
                return;
            }
        }
        V(preferenceScreen);
        Iterator it = this.y.iterator();
        while (it.hasNext()) {
            ((vzq) it.next()).b(this);
        }
        ln1.f0(vbh.B(getLifecycle()), null, null, new ew(this, continuation, (byte) 1), 3);
        this.w.c(true);
    }

    public final void W(rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-378295448);
        int i2 = (wceVar.j(this) ? 4 : 2) | i;
        if (wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            ss4 ss4Var = ss4.i;
            bpy bpyVar = new bpy(R.string.delete_account_title_delete_account);
            apy apyVar = new apy(uq50.d0(wceVar, R.string.delete_account_this_will_create_an_account_deletion_request) + "\n\n" + uq50.d0(wceVar, R.string.delete_account_once_your_account_is_deleted_you_cannot_undo_this_change) + "\n\n" + uq50.d0(wceVar, R.string.delete_account_note_to_alltrails_subscribers_to_avoid_unwanted_charges) + "\n\n" + uq50.d0(wceVar, R.string.delete_account_are_you_sure_you_want_to_delete_your_account));
            bpy bpyVar2 = new bpy(R.string.delete);
            boolean zJ = wceVar.j(this);
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (zJ || objO0 == pk5Var) {
                objO0 = new zv(this, (byte) 12);
                wceVar.R0(objO0);
            }
            tb60 tb60Var = new tb60(bpyVar2, (Function0) objO0);
            bpy bpyVar3 = new bpy(R.string.cancel);
            boolean zJ2 = wceVar.j(this);
            Object objO1 = wceVar.o0();
            if (zJ2 || objO1 == pk5Var) {
                objO1 = new zv(this, HttpConstants.CR);
                wceVar.R0(objO1);
            }
            tb60 tb60Var2 = new tb60(bpyVar3, (Function0) objO1);
            boolean zJ3 = wceVar.j(this);
            Object objO2 = wceVar.o0();
            if (zJ3 || objO2 == pk5Var) {
                objO2 = new zv(this, (byte) 0);
                wceVar.R0(objO2);
            }
            ss4Var.a(bpyVar, tb60Var, tb60Var2, null, null, apyVar, null, (Function0) objO2, null, null, wceVar, 0, 0, 856);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new yv(this, i, (byte) 1);
        }
    }

    public final void X(rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1409799978);
        int i2 = (wceVar.j(this) ? 4 : 2) | i;
        if (wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            jy9 jy9Var = jy9.r;
            apy apyVar = new apy("Exchange Token");
            boolean zJ = wceVar.j(this);
            Object objO0 = wceVar.o0();
            if (zJ || objO0 == qk5.a) {
                objO0 = new zv(this, (byte) 5);
                wceVar.R0(objO0);
            }
            jy9Var.E(apyVar, null, (Function0) objO0, null, null, false, false, null, null, 0, 0, wceVar, 48, 4088);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new yv(this, i, (byte) 5);
        }
    }

    public final void Y(rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(343147268);
        int i2 = (wceVar.j(this) ? 4 : 2) | i;
        if (wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            jy9 jy9Var = jy9.r;
            apy apyVar = new apy("Expire Token");
            boolean zJ = wceVar.j(this);
            Object objO0 = wceVar.o0();
            if (zJ || objO0 == qk5.a) {
                objO0 = new zv(this, (byte) 6);
                wceVar.R0(objO0);
            }
            jy9Var.E(apyVar, null, (Function0) objO0, null, null, false, false, null, null, 0, 0, wceVar, 48, 4088);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new yv(this, i, (byte) 6);
        }
    }

    public final void Z(rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(316018959);
        int i2 = (wceVar.j(this) ? 4 : 2) | i;
        if (wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            ss4 ss4Var = ss4.i;
            boolean zJ = wceVar.j(this);
            Object objO0 = wceVar.o0();
            if (zJ || objO0 == qk5.a) {
                objO0 = new zv(this, (byte) 11);
                wceVar.R0(objO0);
            }
            ss4Var.c((Function0) objO0, null, null, szr.K(-106314896, wceVar, new yv(this, (byte) 9)), wceVar, 3072, 6);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new yv(this, i, (byte) 10);
        }
    }

    public final void a0(rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1437531424);
        int i2 = (wceVar.j(this) ? 4 : 2) | i;
        if (wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            jy9 jy9Var = jy9.r;
            apy apyVar = new apy("Invalidate Identity Token");
            boolean zJ = wceVar.j(this);
            Object objO0 = wceVar.o0();
            if (zJ || objO0 == qk5.a) {
                objO0 = new zv(this, (byte) 9);
                wceVar.R0(objO0);
            }
            jy9Var.E(apyVar, null, (Function0) objO0, null, null, false, false, null, null, 0, 0, wceVar, 48, 4088);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new yv(this, i, (byte) 8);
        }
    }

    public final void b0(rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-562858069);
        int i2 = (wceVar.j(this) ? 4 : 2) | i;
        if (wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            jy9 jy9Var = jy9.r;
            apy apyVar = new apy("Invalidate Legacy Token");
            boolean zJ = wceVar.j(this);
            Object objO0 = wceVar.o0();
            if (zJ || objO0 == qk5.a) {
                objO0 = new zv(this, (byte) 4);
                wceVar.R0(objO0);
            }
            jy9Var.E(apyVar, null, (Function0) objO0, null, null, false, false, null, null, 0, 0, wceVar, 48, 4088);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new yv(this, i, (byte) 4);
        }
    }

    public final void c0(rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(232540235);
        int i2 = (wceVar.j(this) ? 4 : 2) | i;
        if (wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            jy9 jy9Var = jy9.r;
            apy apyVar = new apy("Invalidate Refresh Token");
            boolean zJ = wceVar.j(this);
            Object objO0 = wceVar.o0();
            if (zJ || objO0 == qk5.a) {
                objO0 = new zv(this, (byte) 8);
                wceVar.R0(objO0);
            }
            jy9Var.E(apyVar, null, (Function0) objO0, null, null, false, false, null, null, 0, 0, wceVar, 48, 4088);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new yv(this, i, (byte) 7);
        }
    }

    public final void d0(rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1524385550);
        int i2 = (wceVar.j(this) ? 4 : 2) | i;
        if (wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            jy9 jy9Var = jy9.r;
            apy apyVar = new apy("Refresh Auth Token");
            boolean zJ = wceVar.j(this);
            Object objO0 = wceVar.o0();
            if (zJ || objO0 == qk5.a) {
                objO0 = new zv(this, (byte) 3);
                wceVar.R0(objO0);
            }
            jy9Var.E(apyVar, null, (Function0) objO0, null, null, false, false, null, null, 0, 0, wceVar, 48, 4088);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new yv(this, i, (byte) 3);
        }
    }

    public final void e0(rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1546816425);
        int i2 = (wceVar.j(this) ? 4 : 2) | i;
        if (wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            jy9 jy9Var = jy9.r;
            apy apyVar = new apy("Reset Token Exchange");
            boolean zJ = wceVar.j(this);
            Object objO0 = wceVar.o0();
            if (zJ || objO0 == qk5.a) {
                objO0 = new zv(this, (byte) 2);
                wceVar.R0(objO0);
            }
            jy9Var.E(apyVar, null, (Function0) objO0, null, null, false, false, null, null, 0, 0, wceVar, 48, 4088);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new yv(this, i, (byte) 2);
        }
    }

    public final lw f0() {
        return (lw) this.v.getValue();
    }

    public final void g0(String str, boolean z) {
        Context contextRequireContext = requireContext();
        contextRequireContext.getClass();
        kx50 kx50Var = this.u;
        kx50Var.getClass();
        Toast toast = (Toast) kx50Var.c;
        if (toast != null) {
            toast.cancel();
        }
        Toast toastMakeText = Toast.makeText(contextRequireContext, str, 0);
        kx50Var.c = toastMakeText;
        toastMakeText.show();
        if (z) {
            y.c("AdvancedSettingsFragment", str, true);
        } else {
            y.a("AdvancedSettingsFragment", str);
        }
    }

    @Override // androidx.preference.PreferenceFragmentCompat, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        isg.J(this);
        super.onCreate(bundle);
        lw lwVarF0 = f0();
        ka kaVar = this.p;
        if (kaVar == null) {
            Intrinsics.l("performTokenExchange");
            throw null;
        }
        k930 k930Var = this.l;
        if (k930Var == null) {
            Intrinsics.l("authTokenHandler");
            throw null;
        }
        lwVarF0.e = kaVar;
        lwVarF0.f = k930Var;
        ln1.f0(a930.G(lwVarF0), null, null, new l0(lwVarF0, null, (byte) 5), 3);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        for (vzq vzqVar : this.y) {
            s9 s9Var = this.j;
            if (s9Var == null) {
                Intrinsics.l("withCurrentUser");
                throw null;
            }
            ws10 ws10Var = s9Var.a.k;
            ws10Var.getClass();
            vzqVar.c(ws10Var.t());
        }
    }

    @Override // androidx.preference.PreferenceFragmentCompat, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        nvd nvdVar;
        View view2;
        View rootView;
        view.getClass();
        super.onViewCreated(view, bundle);
        nvd nvdVar2 = (nvd) z68.a(view);
        if (nvdVar2 != null) {
            nvdVar2.s(getViewLifecycleOwner());
        } else {
            nvdVar2 = null;
        }
        this.s = nvdVar2;
        Bundle arguments = getArguments();
        if (arguments != null && arguments.getBoolean("show_delete_dialog")) {
            this.t.l(cw.DeleteAccount);
        }
        Context context = getContext();
        if (context == null || (nvdVar = this.s) == null || (view2 = nvdVar.d) == null || (rootView = view2.getRootView()) == null) {
            return;
        }
        ViewGroup viewGroup = rootView instanceof ViewGroup ? (ViewGroup) rootView : null;
        if (viewGroup != null) {
            ComposeView composeView = new ComposeView(context, null, 6);
            composeView.setViewCompositionStrategy(vlf.w);
            composeView.setContent(new gh5(true, -1331647228, new yv(this, (byte) 0)));
            viewGroup.addView(composeView);
        }
    }
}
