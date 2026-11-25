package com.qazaqtour.qazaqtour.ui.settings;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.Resources;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.animation.AccelerateInterpolator;
import androidx.compose.ui.platform.ComposeView;
import androidx.fragment.app.q;
import androidx.preference.ListPreference;
import androidx.preference.Preference;
import androidx.preference.PreferenceFragmentCompat;
import androidx.preference.PreferenceGroup;
import androidx.preference.PreferenceScreen;
import com.qazaqtour.qazaqtour.R;
import com.qazaqtour.qazaqtour.ui.map.mapviewcontrols.bottomsheet.mapoptions.o;
import com.qazaqtour.qazaqtour.ui.settings.QazaqTourSettingsFragment;
import com.qazaqtour.qazaqtour.ui.settings.advanced.AdvancedSettingsFragment;
import com.qazaqtour.qazaqtour.ui.settings.privacy.settings.PrivacySettingsFragment;
import com.qazaqtour.feature.subscription.mgmt.ui.a;
import com.qazaqtour.shared.device.integration.ui.settings.ConnectedDeviceSettingsFragment;
import defpackage.a9;
import defpackage.aa9;
import defpackage.al5;
import defpackage.azq;
import defpackage.ba20;
import defpackage.bio;
import defpackage.c9j;
import defpackage.ced;
import defpackage.dgh;
import defpackage.e78;
import defpackage.ea2;
import defpackage.el20;
import defpackage.f00;
import defpackage.f2i;
import defpackage.fbu;
import defpackage.fo7;
import defpackage.fv5;
import defpackage.g00;
import defpackage.g0r;
import defpackage.g60;
import defpackage.g7;
import defpackage.ggc;
import defpackage.gh5;
import defpackage.gl;
import defpackage.hk;
import defpackage.hvv;
import defpackage.hw;
import defpackage.hz0;
import defpackage.i00;
import defpackage.isg;
import defpackage.iw;
import defpackage.iz4;
import defpackage.j00;
import defpackage.j10;
import defpackage.j6b;
import defpackage.j740;
import defpackage.jp8;
import defpackage.jr7;
import defpackage.k50;
import defpackage.k530;
import defpackage.k7i;
import defpackage.khl;
import defpackage.l00;
import defpackage.l8i;
import defpackage.lf20;
import defpackage.ln1;
import defpackage.lnx;
import defpackage.m4k;
import defpackage.mk1;
import defpackage.mn3;
import defpackage.mnx;
import defpackage.mvv;
import defpackage.myh;
import defpackage.n640;
import defpackage.nfd;
import defpackage.nn1;
import defpackage.nn3;
import defpackage.nvd;
import defpackage.onx;
import defpackage.p2y;
import defpackage.p45;
import defpackage.psg;
import defpackage.qss;
import defpackage.r00;
import defpackage.r01;
import defpackage.rt60;
import defpackage.s00;
import defpackage.s39;
import defpackage.s9;
import defpackage.shj;
import defpackage.ss4;
import defpackage.t00;
import defpackage.t5a;
import defpackage.tos;
import defpackage.tsy;
import defpackage.tvu;
import defpackage.u;
import defpackage.u920;
import defpackage.un8;
import defpackage.v1k;
import defpackage.v9;
import defpackage.vbh;
import defpackage.vf3;
import defpackage.vn2;
import defpackage.vyx;
import defpackage.vzq;
import defpackage.w00;
import defpackage.wk3;
import defpackage.ws10;
import defpackage.wvh;
import defpackage.wzq;
import defpackage.x00;
import defpackage.xb;
import defpackage.xk3;
import defpackage.xpu;
import defpackage.xvh;
import defpackage.xzq;
import defpackage.y;
import defpackage.y50;
import defpackage.ycd;
import defpackage.yif;
import defpackage.yj;
import defpackage.z68;
import defpackage.zzq;
import io.netty.handler.codec.http.HttpConstants;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003:\u0001\u0006B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\r²\u0006\f\u0010\b\u001a\u00020\u00078\nX\u008a\u0084\u0002²\u0006\f\u0010\n\u001a\u00020\t8\nX\u008a\u0084\u0002²\u0006\u000e\u0010\f\u001a\u0004\u0018\u00010\u000b8\nX\u008a\u0084\u0002"}, d2 = {"Lcom/qazaqtour/qazaqtour/ui/settings/QazaqTourSettingsFragment;", "Landroidx/preference/PreferenceFragmentCompat;", "", "Lm4k;", "<init>", "()V", "ss4", "Le1y;", "state", "Lzm9;", "downloadPrefsState", "Li1r;", "userTierBadge", "app"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class QazaqTourSettingsFragment extends PreferenceFragmentCompat implements m4k {
    public final rt60 A;
    public fv5 A1;
    public final rt60 B;
    public jp8 B1;
    public final rt60 C;
    public o C1;
    public final rt60 D;
    public xpu D1;
    public final rt60 E;
    public yif E1;
    public final List F;
    public n640 F1;
    public ComposeView G;
    public t5a G1;
    public ComposeView H;
    public final yj H1;
    public boolean I;
    public hvv I1;
    public final al5 J;
    public final al5 K;
    public final g7 L;
    public final rt60 M;
    public ea2 N;
    public v9 O;
    public qss P;
    public el20 Q;
    public g0r R;
    public v1k S;
    public s9 T;
    public j6b U;
    public ba20 V;
    public lf20 W;
    public hz0 X;
    public aa9 Y;
    public mvv Z;
    public vyx i1;
    public final rt60 j;
    public final rt60 k;
    public final rt60 l;
    public final rt60 m;
    public final rt60 n;
    public final rt60 o;
    public final rt60 p;
    public final rt60 q;
    public final rt60 r;
    public final rt60 s;
    public final rt60 t;
    public final rt60 u;
    public final rt60 v;
    public final rt60 w;
    public final rt60 x;
    public final rt60 y;
    public wvh y1;
    public final rt60 z;
    public wvh z1;
    public static final /* synthetic */ dgh[] K1 = {new khl(QazaqTourSettingsFragment.class, "unitSystemListPreference", "getUnitSystemListPreference()Landroidx/preference/ListPreference;", 0), new khl(QazaqTourSettingsFragment.class, "coordinateSystemPreference", "getCoordinateSystemPreference()Landroidx/preference/ListPreference;", 0), new khl(QazaqTourSettingsFragment.class, "gpsTrackingMethodPreference", "getGpsTrackingMethodPreference()Landroidx/preference/ListPreference;", 0), new khl(QazaqTourSettingsFragment.class, "mapLayerPreference", "getMapLayerPreference()Landroidx/preference/Preference;", 0), new khl(QazaqTourSettingsFragment.class, "restorePurchasesPreference", "getRestorePurchasesPreference()Landroidx/preference/Preference;", 0), new khl(QazaqTourSettingsFragment.class, "emailPreferences", "getEmailPreferences()Landroidx/preference/Preference;", 0), new khl(QazaqTourSettingsFragment.class, "phoneNumberPreference", "getPhoneNumberPreference()Landroidx/preference/Preference;", 0), new khl(QazaqTourSettingsFragment.class, "subscriptionPreference", "getSubscriptionPreference()Landroidx/preference/Preference;", 0), new khl(QazaqTourSettingsFragment.class, "paymentMethodPreference", "getPaymentMethodPreference()Landroidx/preference/Preference;", 0), new khl(QazaqTourSettingsFragment.class, "reiMembershipPreference", "getReiMembershipPreference()Landroidx/preference/Preference;", 0), new khl(QazaqTourSettingsFragment.class, "connectDevicePreference", "getConnectDevicePreference()Landroidx/preference/Preference;", 0), new khl(QazaqTourSettingsFragment.class, "facebookConnectionPreference", "getFacebookConnectionPreference()Landroidx/preference/Preference;", 0), new khl(QazaqTourSettingsFragment.class, "calorieInfoPreference", "getCalorieInfoPreference()Landroidx/preference/Preference;", 0), new khl(QazaqTourSettingsFragment.class, "maps3dPreference", "getMaps3dPreference()Landroidx/preference/ListPreference;", 0), new khl(QazaqTourSettingsFragment.class, "displaySpeedPreference", "getDisplaySpeedPreference()Landroidx/preference/ListPreference;", 0), new khl(QazaqTourSettingsFragment.class, "downloadMapNetworkPreference", "getDownloadMapNetworkPreference()Landroidx/preference/Preference;", 0), new khl(QazaqTourSettingsFragment.class, "privacyPreference", "getPrivacyPreference()Landroidx/preference/Preference;", 0), new khl(QazaqTourSettingsFragment.class, "notificationPreference", "getNotificationPreference()Landroidx/preference/Preference;", 0), new khl(QazaqTourSettingsFragment.class, "debugDrawerPreference", "getDebugDrawerPreference()Landroidx/preference/Preference;", 0), new khl(QazaqTourSettingsFragment.class, "debugDrawerPreferenceSection", "getDebugDrawerPreferenceSection()Landroidx/preference/PreferenceGroup;", 0), new khl(QazaqTourSettingsFragment.class, "logLevelPreference", "getLogLevelPreference()Landroidx/preference/Preference;", 0), new khl(QazaqTourSettingsFragment.class, "contactSettingsPreference", "getContactSettingsPreference()Landroidx/preference/Preference;", 0), new khl(QazaqTourSettingsFragment.class, "binding", "getBinding()Lcom/qazaqtour/databinding/FragmentQazaqTourSettingsBinding;", 0)};
    public static final ss4 J1 = new ss4(24);

    public QazaqTourSettingsFragment() {
        vn2 vn2VarI = e78.i(this);
        dgh[] dghVarArr = K1;
        this.j = vn2VarI.a(this, dghVarArr[0]);
        this.k = e78.i(this).a(this, dghVarArr[1]);
        byte b = 2;
        this.l = e78.i(this).a(this, dghVarArr[2]);
        byte b2 = 3;
        this.m = e78.i(this).a(this, dghVarArr[3]);
        this.n = e78.i(this).a(this, dghVarArr[4]);
        this.o = e78.i(this).a(this, dghVarArr[5]);
        this.p = e78.i(this).a(this, dghVarArr[6]);
        this.q = e78.i(this).a(this, dghVarArr[7]);
        this.r = e78.i(this).a(this, dghVarArr[8]);
        this.s = e78.i(this).a(this, dghVarArr[9]);
        this.t = e78.i(this).a(this, dghVarArr[10]);
        this.u = e78.i(this).a(this, dghVarArr[11]);
        this.v = e78.i(this).a(this, dghVarArr[12]);
        this.w = e78.i(this).a(this, dghVarArr[13]);
        this.x = e78.i(this).a(this, dghVarArr[14]);
        this.y = e78.i(this).a(this, dghVarArr[15]);
        this.z = e78.i(this).a(this, dghVarArr[16]);
        this.A = e78.i(this).a(this, dghVarArr[17]);
        this.B = e78.i(this).a(this, dghVarArr[18]);
        this.C = e78.i(this).a(this, dghVarArr[19]);
        this.D = e78.i(this).a(this, dghVarArr[20]);
        this.E = e78.i(this).a(this, dghVarArr[21]);
        this.F = iz4.j(new xzq(new j00(this, b), (byte) 1), new wzq(new j00(this, b2)));
        this.J = new al5();
        this.K = new al5();
        j00 j00Var = new j00(this, (byte) 4);
        xvh xvhVarA = myh.a(f2i.NONE, new hw(new hw(this, b), b2));
        this.L = new g7(tos.a.b(j10.class), new iw(xvhVarA, (byte) 2), j00Var, new iw(xvhVarA, (byte) 3));
        this.M = e78.i(this).a(this, dghVarArr[22]);
        yj yjVarRegisterForActivityResult = registerForActivityResult(new a(), new hk(new i00(this, (byte) 7), (byte) 9));
        yjVarRegisterForActivityResult.getClass();
        this.H1 = yjVarRegisterForActivityResult;
    }

    public static void k0(String str, String str2) {
        String strZ = s39.z("Settings_Action");
        HashMap map = new HashMap();
        String strK = fbu.k("action_type", map, str, strZ);
        HashMap map2 = !map.isEmpty() ? new HashMap(map) : null;
        if (str2 != null) {
            HashMap map3 = map2 == null ? new HashMap() : map2;
            map3.put(s39.z("action_value"), str2);
            new s39(strK, map3);
        }
        r01.d(strK, map2);
        try {
            Map mapB = r01.b(map2);
            wk3 wk3Var = r01.e;
            if (wk3Var != null) {
                ((xk3) wk3Var).a(s39.z(strK), mapB);
            }
        } catch (Exception e) {
            y.b("AnalyticsUtil", "Error logging braze event", e);
        }
    }

    public static void m0(ListPreference listPreference, String str) {
        CharSequence[] charSequenceArr = listPreference.U;
        CharSequence[] charSequenceArr2 = listPreference.V;
        int length = charSequenceArr.length;
        String string = null;
        for (int i = 0; i < length; i++) {
            if (Intrinsics.f(charSequenceArr2[i], str)) {
                string = charSequenceArr[i].toString();
            }
        }
        listPreference.v(string);
    }

    public static void n0(Preference preference) {
        if (preference == null) {
            return;
        }
        if (preference.C) {
            preference.C = false;
            preference.h();
        }
        if (preference instanceof PreferenceGroup) {
            PreferenceGroup preferenceGroup = (PreferenceGroup) preference;
            int size = preferenceGroup.P.size();
            for (int i = 0; i < size; i++) {
                n0(preferenceGroup.A(i));
            }
        }
    }

    @Override // androidx.preference.PreferenceFragmentCompat
    public final void U(String str) {
        Preference preference;
        zzq zzqVar = this.c;
        if (zzqVar == null) {
            k530.m("This should be called after super.onCreate.");
            return;
        }
        V(zzqVar.c(requireContext(), R.xml.preferences, (PreferenceScreen) this.c.g));
        Iterator it = this.F.iterator();
        while (it.hasNext()) {
            ((vzq) it.next()).b(this);
        }
        ListPreference listPreference = (ListPreference) T(getString(R.string.preference_key_unit_system));
        rt60 rt60Var = this.j;
        dgh[] dghVarArr = K1;
        final byte b = 0;
        rt60Var.setValue(this, dghVarArr[0], listPreference);
        ListPreference listPreferenceH0 = h0();
        byte b2 = 19;
        if (listPreferenceH0 != null) {
            listPreferenceH0.f = new f00(this, b2);
        }
        ListPreference listPreference2 = (ListPreference) T(getString(R.string.preference_key_coordinate_system));
        final byte b3 = 1;
        dgh dghVar = dghVarArr[1];
        rt60 rt60Var2 = this.k;
        rt60Var2.setValue(this, dghVar, listPreference2);
        ListPreference listPreference3 = (ListPreference) rt60Var2.getValue(this, dghVarArr[1]);
        byte b4 = 12;
        if (listPreference3 != null) {
            listPreference3.f = new f00(this, b4);
        }
        Preference preferenceT = T("map_layer");
        dgh dghVar2 = dghVarArr[3];
        rt60 rt60Var3 = this.m;
        rt60Var3.setValue(this, dghVar2, preferenceT);
        Preference preference2 = (Preference) rt60Var3.getValue(this, dghVarArr[3]);
        if (preference2 != null) {
            String string = preference2.b.getString(R.string.preference_title_default_map_layer_type_experiment);
            if (!TextUtils.equals(string, preference2.i)) {
                preference2.i = string;
                preference2.h();
            }
            preference2.g = new f00(this, (byte) 8);
        }
        jp8 jp8Var = this.B1;
        if (jp8Var == null) {
            Intrinsics.l("defaultMapTypePreference");
            throw null;
        }
        o0(jp8Var.a().getLayerUid());
        Preference preferenceT2 = T(getString(R.string.preference_key_download_preferred_network));
        byte b5 = 15;
        dgh dghVar3 = dghVarArr[15];
        rt60 rt60Var4 = this.y;
        rt60Var4.setValue(this, dghVar3, preferenceT2);
        Preference preference3 = (Preference) rt60Var4.getValue(this, dghVarArr[15]);
        byte b6 = 11;
        if (preference3 != null) {
            preference3.g = new f00(this, b6);
        }
        Preference preferenceT3 = T(getString(R.string.preference_key_downloaded_map_layers));
        if (preferenceT3 != null) {
            String string2 = preferenceT3.b.getString(R.string.map_downloaded_maps_type_experiment);
            if (!TextUtils.equals(string2, preferenceT3.i)) {
                preferenceT3.i = string2;
                preferenceT3.h();
            }
            preferenceT3.g = new f00(this, (byte) 20);
        }
        Preference preferenceT4 = T(getString(R.string.preference_key_restore_purchase));
        byte b7 = 4;
        dgh dghVar4 = dghVarArr[4];
        rt60 rt60Var5 = this.n;
        rt60Var5.setValue(this, dghVar4, preferenceT4);
        Preference preference4 = (Preference) rt60Var5.getValue(this, dghVarArr[4]);
        if (preference4 != null) {
            preference4.g = new f00(this, (byte) 25);
        }
        byte b8 = 6;
        this.p.setValue(this, dghVarArr[6], T(getString(R.string.preference_key_phone_number)));
        Preference preferenceE0 = e0();
        byte b9 = 5;
        if (preferenceE0 != null) {
            preferenceE0.g = new f00(this, b9);
        }
        Preference preferenceT5 = T(getString(R.string.preference_key_rei_membership));
        dgh dghVar5 = dghVarArr[9];
        rt60 rt60Var6 = this.s;
        rt60Var6.setValue(this, dghVar5, preferenceT5);
        qss qssVar = this.P;
        if (qssVar == null) {
            Intrinsics.l("reiMembershipDiscountsEnabled");
            throw null;
        }
        W(((Boolean) qssVar.b.getValue(qssVar, qss.c[0])).booleanValue(), j0());
        Preference preference5 = (Preference) rt60Var6.getValue(this, dghVarArr[9]);
        byte b10 = 10;
        if (preference5 != null) {
            preference5.g = new f00(this, b10);
        }
        String string3 = getString(R.string.preference_key_email_preferences);
        string3.getClass();
        Preference preferenceT6 = T(string3);
        this.o.setValue(this, dghVarArr[5], preferenceT6);
        if (preferenceT6 != null) {
            preferenceT6.g = new f00(this, b3);
        }
        Preference preferenceT7 = T(getString(R.string.preference_key_marketing_language));
        if (preferenceT7 != null) {
            preferenceT7.f = new f00(this, (byte) 24);
        }
        this.t.setValue(this, dghVarArr[10], T(getString(R.string.preference_key_connect_device)));
        Preference preferenceD0 = d0();
        byte b11 = 18;
        if (preferenceD0 != null) {
            preferenceD0.g = new f00(this, b11);
        }
        Preference preferenceT8 = T(getString(R.string.preference_key_login_with_facebook));
        dgh dghVar6 = dghVarArr[11];
        rt60 rt60Var7 = this.u;
        rt60Var7.setValue(this, dghVar6, preferenceT8);
        Preference preference6 = (Preference) rt60Var7.getValue(this, dghVarArr[11]);
        if (preference6 != null) {
            preference6.g = new f00(this, b);
        }
        Preference preferenceT9 = T(getString(R.string.preference_key_help_center));
        byte b12 = 21;
        if (preferenceT9 != null) {
            preferenceT9.g = new f00(this, b12);
        }
        Preference preferenceT10 = T(getString(R.string.preference_key_email_us));
        if (preferenceT10 != null) {
            preferenceT10.g = new f00(this, (byte) 7);
        }
        Preference preferenceT11 = T(getString(R.string.preference_key_send_atzip_file));
        if (preferenceT11 != null) {
            nn3.Companion.getClass();
            preferenceT11.w(!(mn3.a() == nn3.Prod));
        }
        byte b13 = 16;
        if (preferenceT11 != null) {
            preferenceT11.g = new f00(this, b13);
        }
        Preference preferenceT12 = T(getString(R.string.preference_key_sync_status));
        if (preferenceT12 != null) {
            preferenceT12.g = new f00(this, b7);
        }
        Preference preferenceT13 = T(getString(R.string.preference_key_terms_of_use));
        if (preferenceT13 != null) {
            preferenceT13.g = new f00(this, (byte) 22);
        }
        Preference preferenceT14 = T(getString(R.string.preference_key_privacy_policy));
        byte b14 = 17;
        if (preferenceT14 != null) {
            preferenceT14.g = new f00(this, b14);
        }
        Preference preferenceT15 = T(getString(R.string.preference_key_data_attribution));
        if (preferenceT15 != null) {
            preferenceT15.g = new f00(this, b5);
        }
        Preference preferenceT16 = T(getString(R.string.preference_key_version_number));
        if (preferenceT16 != null) {
            try {
                lf20 lf20Var = this.W;
                if (lf20Var == null) {
                    Intrinsics.l("versionManager");
                    throw null;
                }
                String str2 = lf20Var.d;
                if (lf20Var == null) {
                    Intrinsics.l("versionManager");
                    throw null;
                }
                String str3 = str2 + " (" + lf20Var.f + ")";
                if (!TextUtils.equals(str3, preferenceT16.i)) {
                    preferenceT16.i = str3;
                    preferenceT16.h();
                }
            } catch (Exception e) {
                y.b("QazaqTourSettingsFragment", "Error checking for version name", e);
            }
        }
        ListPreference listPreference4 = (ListPreference) T(getString(R.string.preference_key_gps_tracking));
        final byte b15 = 2;
        dgh dghVar7 = dghVarArr[2];
        rt60 rt60Var8 = this.l;
        rt60Var8.setValue(this, dghVar7, listPreference4);
        final ListPreference listPreference5 = (ListPreference) rt60Var8.getValue(this, dghVarArr[2]);
        if (listPreference5 != null) {
            listPreference5.f = new azq(this) { // from class: h00
                public final /* synthetic */ QazaqTourSettingsFragment c;

                {
                    this.c = this;
                }

                @Override // defpackage.azq
                public final void a(Preference preference7, Object obj) {
                    byte b16 = b3;
                    ListPreference listPreference6 = listPreference5;
                    QazaqTourSettingsFragment qazaqtourSettingsFragment = this.c;
                    switch (b16) {
                        case 0:
                            QazaqTourSettingsFragment.k0("speed", null);
                            qazaqtourSettingsFragment.b0().b(new vuv(qs0.Speed));
                            qazaqtourSettingsFragment.f0().h("DISPLAY_SPEED", Intrinsics.f(qazaqtourSettingsFragment.getString(R.string.display_speed_speed_value), obj));
                            QazaqTourSettingsFragment.m0(listPreference6, String.valueOf(qazaqtourSettingsFragment.f0().a()));
                            y.e("QazaqTourSettingsFragment", "Setting: " + listPreference6 + " -> " + qazaqtourSettingsFragment.f0().a());
                            ba20 ba20Var = qazaqtourSettingsFragment.V;
                            if (ba20Var != null) {
                                new vf3(new u920(ba20Var, (byte) 0), (byte) 2).E(tvu.a).b(new c9j("QazaqTourSettingsFragment", "Error marking user for sync", new l00(qazaqtourSettingsFragment, (byte) 0)));
                                return;
                            } else {
                                Intrinsics.l("userWorker");
                                throw null;
                            }
                        case 1:
                            ss4 ss4Var = QazaqTourSettingsFragment.J1;
                            qazaqtourSettingsFragment.b0().b(new vuv(qs0.GpsTracking));
                            QazaqTourSettingsFragment.m0(listPreference6, obj.toString());
                            return;
                        default:
                            ss4 ss4Var2 = QazaqTourSettingsFragment.J1;
                            qazaqtourSettingsFragment.b0().b(new vuv(qs0.Maps3d));
                            String string4 = obj.toString();
                            QazaqTourSettingsFragment.k0("3d_maps", string4);
                            QazaqTourSettingsFragment.m0(listPreference6, string4);
                            return;
                    }
                }
            };
            m0(listPreference5, f0().b());
        }
        ListPreference listPreference6 = (ListPreference) T(getString(R.string.preference_key_display_speed));
        dgh dghVar8 = dghVarArr[14];
        rt60 rt60Var9 = this.x;
        rt60Var9.setValue(this, dghVar8, listPreference6);
        final ListPreference listPreference7 = (ListPreference) rt60Var9.getValue(this, dghVarArr[14]);
        if (listPreference7 != null) {
            listPreference7.setValue(String.valueOf(f0().a()));
            listPreference7.f = new azq(this) { // from class: h00
                public final /* synthetic */ QazaqTourSettingsFragment c;

                {
                    this.c = this;
                }

                @Override // defpackage.azq
                public final void a(Preference preference7, Object obj) {
                    byte b16 = b;
                    ListPreference listPreference8 = listPreference7;
                    QazaqTourSettingsFragment qazaqtourSettingsFragment = this.c;
                    switch (b16) {
                        case 0:
                            QazaqTourSettingsFragment.k0("speed", null);
                            qazaqtourSettingsFragment.b0().b(new vuv(qs0.Speed));
                            qazaqtourSettingsFragment.f0().h("DISPLAY_SPEED", Intrinsics.f(qazaqtourSettingsFragment.getString(R.string.display_speed_speed_value), obj));
                            QazaqTourSettingsFragment.m0(listPreference8, String.valueOf(qazaqtourSettingsFragment.f0().a()));
                            y.e("QazaqTourSettingsFragment", "Setting: " + listPreference8 + " -> " + qazaqtourSettingsFragment.f0().a());
                            ba20 ba20Var = qazaqtourSettingsFragment.V;
                            if (ba20Var != null) {
                                new vf3(new u920(ba20Var, (byte) 0), (byte) 2).E(tvu.a).b(new c9j("QazaqTourSettingsFragment", "Error marking user for sync", new l00(qazaqtourSettingsFragment, (byte) 0)));
                                return;
                            } else {
                                Intrinsics.l("userWorker");
                                throw null;
                            }
                        case 1:
                            ss4 ss4Var = QazaqTourSettingsFragment.J1;
                            qazaqtourSettingsFragment.b0().b(new vuv(qs0.GpsTracking));
                            QazaqTourSettingsFragment.m0(listPreference8, obj.toString());
                            return;
                        default:
                            ss4 ss4Var2 = QazaqTourSettingsFragment.J1;
                            qazaqtourSettingsFragment.b0().b(new vuv(qs0.Maps3d));
                            String string4 = obj.toString();
                            QazaqTourSettingsFragment.k0("3d_maps", string4);
                            QazaqTourSettingsFragment.m0(listPreference8, string4);
                            return;
                    }
                }
            };
            String string4 = f0().a() ? getString(R.string.display_speed_speed_value) : getString(R.string.display_speed_pace_value);
            string4.getClass();
            m0(listPreference7, string4);
        }
        Preference preferenceT17 = T(getString(R.string.preference_key_calorie_info));
        dgh dghVar9 = dghVarArr[12];
        rt60 rt60Var10 = this.v;
        rt60Var10.setValue(this, dghVar9, preferenceT17);
        Preference preference7 = (Preference) rt60Var10.getValue(this, dghVarArr[12]);
        if (preference7 != null) {
            preference7.g = new f00(this, b8);
        }
        Preference preferenceT18 = T(getString(R.string.preference_key_privacy));
        dgh dghVar10 = dghVarArr[16];
        rt60 rt60Var11 = this.z;
        rt60Var11.setValue(this, dghVar10, preferenceT18);
        Preference preference8 = (Preference) rt60Var11.getValue(this, dghVarArr[16]);
        if (preference8 != null) {
            preference8.g = new f00(this, b15);
        }
        Preference preferenceT19 = T(getString(R.string.preference_key_notifications));
        dgh dghVar11 = dghVarArr[17];
        rt60 rt60Var12 = this.A;
        rt60Var12.setValue(this, dghVar11, preferenceT19);
        Preference preference9 = (Preference) rt60Var12.getValue(this, dghVarArr[17]);
        if (preference9 != null) {
            preference9.g = new f00(this, (byte) 26);
        }
        Preference preferenceT20 = T(getString(R.string.preference_key_debug_drawer));
        dgh dghVar12 = dghVarArr[18];
        rt60 rt60Var13 = this.B;
        rt60Var13.setValue(this, dghVar12, preferenceT20);
        PreferenceGroup preferenceGroup = (PreferenceGroup) T(getString(R.string.settings_debug_drawer_section_key));
        dgh dghVar13 = dghVarArr[19];
        rt60 rt60Var14 = this.C;
        rt60Var14.setValue(this, dghVar13, preferenceGroup);
        nn3.Companion.getClass();
        boolean zHasDebugDrawer = mn3.a().hasDebugDrawer();
        PreferenceGroup preferenceGroup2 = (PreferenceGroup) rt60Var14.getValue(this, dghVarArr[19]);
        if (preferenceGroup2 != null) {
            preferenceGroup2.w(zHasDebugDrawer);
        }
        if (zHasDebugDrawer && (preference = (Preference) rt60Var13.getValue(this, dghVarArr[18])) != null) {
            preference.g = new f00(this, (byte) 23);
        }
        ListPreference listPreference8 = (ListPreference) T(getString(R.string.preference_key_3d_maps));
        byte b16 = HttpConstants.CR;
        dgh dghVar14 = dghVarArr[13];
        rt60 rt60Var15 = this.w;
        rt60Var15.setValue(this, dghVar14, listPreference8);
        final ListPreference listPreference9 = (ListPreference) rt60Var15.getValue(this, dghVarArr[13]);
        if (listPreference9 != null) {
            listPreference9.f = new azq(this) { // from class: h00
                public final /* synthetic */ QazaqTourSettingsFragment c;

                {
                    this.c = this;
                }

                @Override // defpackage.azq
                public final void a(Preference preference10, Object obj) {
                    byte b17 = b15;
                    ListPreference listPreference10 = listPreference9;
                    QazaqTourSettingsFragment qazaqtourSettingsFragment = this.c;
                    switch (b17) {
                        case 0:
                            QazaqTourSettingsFragment.k0("speed", null);
                            qazaqtourSettingsFragment.b0().b(new vuv(qs0.Speed));
                            qazaqtourSettingsFragment.f0().h("DISPLAY_SPEED", Intrinsics.f(qazaqtourSettingsFragment.getString(R.string.display_speed_speed_value), obj));
                            QazaqTourSettingsFragment.m0(listPreference10, String.valueOf(qazaqtourSettingsFragment.f0().a()));
                            y.e("QazaqTourSettingsFragment", "Setting: " + listPreference10 + " -> " + qazaqtourSettingsFragment.f0().a());
                            ba20 ba20Var = qazaqtourSettingsFragment.V;
                            if (ba20Var != null) {
                                new vf3(new u920(ba20Var, (byte) 0), (byte) 2).E(tvu.a).b(new c9j("QazaqTourSettingsFragment", "Error marking user for sync", new l00(qazaqtourSettingsFragment, (byte) 0)));
                                return;
                            } else {
                                Intrinsics.l("userWorker");
                                throw null;
                            }
                        case 1:
                            ss4 ss4Var = QazaqTourSettingsFragment.J1;
                            qazaqtourSettingsFragment.b0().b(new vuv(qs0.GpsTracking));
                            QazaqTourSettingsFragment.m0(listPreference10, obj.toString());
                            return;
                        default:
                            ss4 ss4Var2 = QazaqTourSettingsFragment.J1;
                            qazaqtourSettingsFragment.b0().b(new vuv(qs0.Maps3d));
                            String string5 = obj.toString();
                            QazaqTourSettingsFragment.k0("3d_maps", string5);
                            QazaqTourSettingsFragment.m0(listPreference10, string5);
                            return;
                    }
                }
            };
            g0r g0rVarF0 = f0();
            Resources resources = g0rVarF0.b;
            String string5 = resources.getString(R.string.preference_key_3d_maps);
            string5.getClass();
            String string6 = resources.getString(R.string.boolean_string_true);
            string6.getClass();
            m0(listPreference9, String.valueOf(Intrinsics.f(g0rVarF0.a.getString(string5, string6), string6)));
        }
        Preference preferenceT21 = T(getString(R.string.preference_key_contact_settings));
        dgh dghVar15 = dghVarArr[21];
        rt60 rt60Var16 = this.E;
        rt60Var16.setValue(this, dghVar15, preferenceT21);
        Preference preference10 = (Preference) rt60Var16.getValue(this, dghVarArr[21]);
        if (preference10 != null) {
            preference10.g = new f00(this, b16);
        }
    }

    @Override // androidx.preference.PreferenceFragmentCompat
    public final void V(PreferenceScreen preferenceScreen) {
        n0(preferenceScreen);
        super.V(preferenceScreen);
    }

    public final void W(boolean z, boolean z2) {
        Preference preference;
        dgh[] dghVarArr = K1;
        dgh dghVar = dghVarArr[9];
        rt60 rt60Var = this.s;
        Preference preference2 = (Preference) rt60Var.getValue(this, dghVar);
        if (preference2 != null) {
            preference2.w(z);
        }
        if (!z || (preference = (Preference) rt60Var.getValue(this, dghVarArr[9])) == null) {
            return;
        }
        preference.v(getString(z2 ? R.string.settings_rei_membership_connected : R.string.settings_rei_membership_not_connected));
    }

    public final void X(View view) {
        view.animate().translationX(view.getWidth()).setDuration(300L).setInterpolator(new AccelerateInterpolator()).withEndAction(new r00(view, this, (byte) 0)).start();
    }

    public final void Y(View view) {
        view.animate().translationX(view.getWidth()).setDuration(300L).setInterpolator(new AccelerateInterpolator()).withEndAction(new r00(view, this, (byte) 1)).start();
    }

    public final void Z() {
        ComposeView composeView;
        ComposeView composeView2;
        nvd nvdVarC0 = c0();
        if (nvdVarC0 != null && (composeView2 = nvdVarC0.s) != null) {
            composeView2.setVisibility(8);
        }
        nvd nvdVarC1 = c0();
        if (nvdVarC1 == null || (composeView = nvdVarC1.s) == null) {
            return;
        }
        composeView.setContent(psg.c);
    }

    public final void a0() {
        l8i viewLifecycleOwner = getViewLifecycleOwner();
        viewLifecycleOwner.getClass();
        ln1.f0(vbh.B(viewLifecycleOwner.getLifecycle()), null, null, new t00((byte) 0, this, null), 3);
    }

    public final hz0 b0() {
        hz0 hz0Var = this.X;
        if (hz0Var != null) {
            return hz0Var;
        }
        Intrinsics.l("analyticsLogger");
        throw null;
    }

    public final nvd c0() {
        return (nvd) this.M.getValue(this, K1[22]);
    }

    public final Preference d0() {
        return (Preference) this.t.getValue(this, K1[10]);
    }

    public final Preference e0() {
        return (Preference) this.p.getValue(this, K1[6]);
    }

    public final g0r f0() {
        g0r g0rVar = this.R;
        if (g0rVar != null) {
            return g0rVar;
        }
        Intrinsics.l("preferencesManager");
        throw null;
    }

    public final mvv g0() {
        mvv mvvVar = this.Z;
        if (mvvVar != null) {
            return mvvVar;
        }
        Intrinsics.l("settingsNavigator");
        throw null;
    }

    public final ListPreference h0() {
        return (ListPreference) this.j.getValue(this, K1[0]);
    }

    public final j10 i0() {
        return (j10) this.L.getValue();
    }

    public final boolean j0() {
        s9 s9Var = this.T;
        if (s9Var == null) {
            Intrinsics.l("withCurrentUser");
            throw null;
        }
        ws10 ws10Var = s9Var.a.k;
        ws10Var.getClass();
        return ws10Var.g() != null;
    }

    @Override // defpackage.m4k
    public final void l(String str) {
        str.getClass();
        jp8 jp8Var = this.B1;
        if (jp8Var == null) {
            Intrinsics.l("defaultMapTypePreference");
            throw null;
        }
        k50 k50Var = y50.Companion;
        k50Var.getClass();
        y50 y50VarB = k50.b(str);
        if (y50VarB == null) {
            y50VarB = y50.QazaqTour;
        }
        y50VarB.getClass();
        y50 y50Var = y50VarB.isDownloadable() ? y50VarB : null;
        if (y50Var == null) {
            k50Var.getClass();
            y50Var = y50.h;
        }
        jp8Var.c.setValue(jp8Var, jp8.e[0], y50Var.getLayerUid());
        Preference preference = (Preference) this.m.getValue(this, K1[3]);
        if (preference != null) {
            Context contextRequireContext = requireContext();
            contextRequireContext.getSharedPreferences(contextRequireContext.getPackageName() + "_preferences", 0).edit().putString(preference.m, str).apply();
        }
        o0(str);
    }

    public final void l0() {
        y.e("QazaqTourSettingsFragment", "Marking user for sync");
        ba20 ba20Var = this.V;
        if (ba20Var != null) {
            new vf3(new u920(ba20Var, (byte) 0), (byte) 2).E(tvu.a).b(new c9j("QazaqTourSettingsFragment", "Error setting user subscription preference", new l00(this, (byte) 1)));
        } else {
            Intrinsics.l("userWorker");
            throw null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0029  */
    public final void o0(String str) {
        String string;
        Preference preference = (Preference) this.m.getValue(this, K1[3]);
        if (preference != null) {
            y50.Companion.getClass();
            y50 y50VarB = k50.b(str);
            if (y50VarB != null) {
                int i = tsy.e;
                string = getString(shj.N(y50VarB).b);
                if (string == null) {
                    string = "";
                }
            } else {
                string = "";
            }
            preference.v(string);
        }
    }

    /* JADX WARN: Code duplicated, block: B:6:0x0025  */
    @Override // androidx.preference.PreferenceFragmentCompat, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        hvv hvvVar;
        isg.J(this);
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        if (arguments != null) {
            hvvVar = hvv.values()[arguments.getInt("QazaqTourSettingsFragment_Destination", hvv.values()[0].ordinal())];
            if (hvvVar == null) {
                hvvVar = hvv.ROOT;
            }
        } else {
            hvvVar = hvv.ROOT;
        }
        this.I1 = hvvVar;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroy() {
        this.J.d();
        super.onDestroy();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onPause() {
        super.onPause();
        if (this.I) {
            y.e("QazaqTourSettingsFragment", "Requesting sync");
            vyx vyxVar = this.i1;
            if (vyxVar == null) {
                Intrinsics.l("syncOrchestrationService");
                throw null;
            }
            vyxVar.s(p2y.SettingsClosed);
        }
        this.K.dispose();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        PreferenceScreen preferenceScreen = (PreferenceScreen) this.c.g;
        hvv hvvVar = this.I1;
        Continuation continuation = null;
        if (hvvVar == null) {
            Intrinsics.l("navigateTo");
            throw null;
        }
        byte b = 1;
        switch (s00.a[hvvVar.ordinal()]) {
            case 1:
                break;
            case 2:
                mvv mvvVarG0 = g0();
                PrivacySettingsFragment.h.getClass();
                mvvVarG0.d(new PrivacySettingsFragment(), "PrivacySettingsFragment");
                break;
            case 3:
                mvv mvvVarG1 = g0();
                mvvVarG1.e(R.string.preference_title_connect_device);
                mvvVarG1.d(new ConnectedDeviceSettingsFragment(), "ConnectedDeviceSettingsFragment");
                break;
            case 4:
                mvv mvvVarG2 = g0();
                AdvancedSettingsFragment advancedSettingsFragment = new AdvancedSettingsFragment();
                Bundle bundle = new Bundle();
                bundle.putBoolean("show_delete_dialog", true);
                advancedSettingsFragment.setArguments(bundle);
                mvvVarG2.d(advancedSettingsFragment, "AdvancedSettingsFragment");
                break;
            case 5:
                i0().D6();
                break;
            case 6:
                i0().C6();
                break;
            case 7:
                a0();
                break;
            default:
                k530.a();
                return;
        }
        this.I1 = hvv.ROOT;
        s9 s9Var = this.T;
        if (s9Var == null) {
            Intrinsics.l("withCurrentUser");
            throw null;
        }
        new i00(this, (byte) 0).invoke(s9Var.a.k);
        if (f0().e()) {
            ListPreference listPreferenceH0 = h0();
            if (listPreferenceH0 != null) {
                listPreferenceH0.v(getString(R.string.preference_units_metric));
            }
            ListPreference listPreferenceH1 = h0();
            if (listPreferenceH1 != null) {
                listPreferenceH1.setValue(getString(R.string.preference_units_metric));
            }
        } else {
            ListPreference listPreferenceH2 = h0();
            if (listPreferenceH2 != null) {
                listPreferenceH2.v(getString(R.string.preference_units_imperial));
            }
            ListPreference listPreferenceH3 = h0();
            if (listPreferenceH3 != null) {
                listPreferenceH3.setValue(getString(R.string.preference_units_imperial));
            }
        }
        String string = getString(R.string.preference_key_coordinate_system);
        string.getClass();
        ListPreference listPreference = (ListPreference) this.k.getValue(this, K1[1]);
        if (listPreference != null) {
            zzq zzqVar = preferenceScreen.c;
            SharedPreferences sharedPreferencesB = zzqVar != null ? zzqVar.b() : null;
            listPreference.v(sharedPreferencesB != null ? sharedPreferencesB.getString(string, getString(R.string.preference_coordinates_decimal_degrees)) : null);
        }
        ln1.f0(nn1.H(this), null, null, new t00((byte) 2, this, continuation), 3);
        b0().b(new jr7(b));
    }

    @Override // androidx.preference.PreferenceFragmentCompat, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        ComposeView composeView;
        xb supportActionBar;
        view.getClass();
        super.onViewCreated(view, bundle);
        nvd nvdVar = (nvd) z68.a(view);
        dgh[] dghVarArr = K1;
        this.M.setValue(this, dghVarArr[22], nvdVar);
        q activity = getActivity();
        Continuation continuation = null;
        mk1 mk1Var = activity instanceof mk1 ? (mk1) activity : null;
        if (mk1Var != null && (supportActionBar = mk1Var.getSupportActionBar()) != null) {
            supportActionBar.z(getString(R.string.label_settings));
        }
        l8i viewLifecycleOwner = getViewLifecycleOwner();
        byte b = 3;
        ln1.f0(vbh.B(viewLifecycleOwner.getLifecycle()), null, null, new w00(u.c(viewLifecycleOwner, viewLifecycleOwner), k7i.STARTED, i0().d.e, null, this, (byte) 2), 3);
        this.D.setValue(this, dghVarArr[20], T(getString(R.string.preference_key_log_level)));
        l8i viewLifecycleOwner2 = getViewLifecycleOwner();
        viewLifecycleOwner2.getClass();
        un8 un8Var = new un8(viewLifecycleOwner2);
        j6b j6bVar = this.U;
        if (j6bVar == null) {
            Intrinsics.l("experimentWorker");
            throw null;
        }
        ggc ggcVar = ggc.LOG_LEVEL;
        ggcVar.getClass();
        ycd ycdVarG = p45.G(j740.v(new nfd(j6bVar.d, j6bVar.c.d(ggcVar), new fo7(new g60(j6bVar, ggcVar, continuation, (byte) 16), j6bVar, ggcVar, continuation, (byte) 2))), j6bVar.a);
        k7i k7iVar = k7i.CREATED;
        ln1.f0(vbh.B(viewLifecycleOwner2.getLifecycle()), null, null, new w00(un8Var, k7iVar, ycdVarG, null, this, (byte) 3), 3);
        nvd nvdVarC0 = c0();
        if (nvdVarC0 != null) {
            nvdVarC0.s(getViewLifecycleOwner());
        }
        nvd nvdVarC1 = c0();
        byte b2 = 0;
        if (nvdVarC1 != null && (composeView = nvdVarC1.v) != null) {
            composeView.setContent(new gh5(true, 327196087, new g00(this, b2)));
        }
        Preference preferenceT = T(getString(R.string.preference_key_ada_chatbot));
        l8i viewLifecycleOwner3 = getViewLifecycleOwner();
        un8 un8VarC = u.c(viewLifecycleOwner3, viewLifecycleOwner3);
        j6b j6bVar2 = this.U;
        if (j6bVar2 == null) {
            Intrinsics.l("experimentWorker");
            throw null;
        }
        ln1.f0(vbh.B(viewLifecycleOwner3.getLifecycle()), null, null, new gl(un8VarC, k7iVar, j6bVar2.a(ggc.AdaChatBot), (Continuation) null, (Object) preferenceT, (byte) 2), 3);
        if (preferenceT != null) {
            preferenceT.g = new f00(this, (byte) 9);
        }
        Preference preferenceT2 = T(getString(R.string.preference_key_subscription));
        dgh dghVar = dghVarArr[7];
        rt60 rt60Var = this.q;
        rt60Var.setValue(this, dghVar, preferenceT2);
        Preference preference = (Preference) rt60Var.getValue(this, dghVarArr[7]);
        if (preference != null) {
            preference.g = new f00(this, (byte) 14);
        }
        p0();
        Preference preferenceT3 = T(getString(R.string.preference_key_payment_method));
        dgh dghVar2 = dghVarArr[8];
        rt60 rt60Var2 = this.r;
        rt60Var2.setValue(this, dghVar2, preferenceT3);
        Preference preference2 = (Preference) rt60Var2.getValue(this, dghVarArr[8]);
        if (preference2 != null) {
            preference2.g = new f00(this, b);
        }
        l8i viewLifecycleOwner4 = getViewLifecycleOwner();
        Continuation continuation2 = null;
        ln1.f0(vbh.B(viewLifecycleOwner4.getLifecycle()), null, null, new w00(u.c(viewLifecycleOwner4, viewLifecycleOwner4), k7iVar, i0().s, continuation2, this, (byte) 4), 3);
        l8i viewLifecycleOwner5 = getViewLifecycleOwner();
        ln1.f0(vbh.B(viewLifecycleOwner5.getLifecycle()), null, null, new w00(u.c(viewLifecycleOwner5, viewLifecycleOwner5), k7iVar, i0().w, continuation2, this, (byte) 1), 3);
        l8i viewLifecycleOwner6 = getViewLifecycleOwner();
        un8 un8VarC2 = u.c(viewLifecycleOwner6, viewLifecycleOwner6);
        qss qssVar = this.P;
        if (qssVar == null) {
            Intrinsics.l("reiMembershipDiscountsEnabled");
            throw null;
        }
        ced cedVar = new ced(qssVar.a.a(ggc.ReiMembershipDiscounts), new bio((Object) qssVar, continuation, (byte) 26), (byte) 2);
        v9 v9Var = this.O;
        if (v9Var == null) {
            Intrinsics.l("getAuthUpdateFlow");
            throw null;
        }
        nfd nfdVar = new nfd(cedVar, j740.v(new a9(v9Var.a(), this, (byte) 5)), new x00(b, continuation, b2));
        Continuation continuation3 = null;
        ln1.f0(vbh.B(viewLifecycleOwner6.getLifecycle()), null, null, new gl(un8VarC2, k7iVar, (ycd) nfdVar, continuation3, (Object) this, (byte) 1), 3);
        l8i viewLifecycleOwner7 = getViewLifecycleOwner();
        ln1.f0(vbh.B(viewLifecycleOwner7.getLifecycle()), null, null, new w00(u.c(viewLifecycleOwner7, viewLifecycleOwner7), k7i.RESUMED, i0().t, continuation3, this, (byte) 0), 3);
    }

    public final void p0() {
        Integer numValueOf;
        ws10 ws10Var = i0().l.a.k;
        ws10Var.getClass();
        onx onxVar = ws10Var.i().a;
        if (Intrinsics.f(onxVar, lnx.INSTANCE)) {
            numValueOf = Integer.valueOf(R.string.peak_display_name);
        } else {
            numValueOf = Intrinsics.f(onxVar, mnx.INSTANCE) ? Integer.valueOf(R.string.plus_display_name) : null;
        }
        if (numValueOf != null) {
            int iIntValue = numValueOf.intValue();
            Preference preference = (Preference) this.q.getValue(this, K1[7]);
            if (preference != null) {
                preference.v(getString(iIntValue));
            }
        }
    }
}
