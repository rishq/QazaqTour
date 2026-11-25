package defpackage;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.ViewGroup;
import android.view.animation.DecelerateInterpolator;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.ComposeView;
import androidx.fragment.app.q;
import androidx.fragment.app.y;
import androidx.preference.Preference;
import com.alltrails.alltrails.R;
import com.alltrails.alltrails.component.ProgressDialogFragment;
import com.alltrails.alltrails.ui.settings.AllTrailsSettingsFragment;
import com.alltrails.alltrails.ui.settings.contacts.sync.ContactSettingsFragment;
import com.alltrails.alltrails.ui.settings.facebookconnection.FacebookConnectionFragment;
import com.alltrails.alltrails.ui.settings.notifications.NotificationSettingsFragment;
import com.alltrails.alltrails.ui.settings.privacy.settings.PrivacySettingsFragment;
import com.alltrails.alltrails.ui.user.CalorieInfoActivity;
import com.alltrails.alltrails.ui.user.editprofile.EditProfileActivity;
import com.alltrails.feature.subscription.mgmt.ui.SubscriptionManagementActivity;
import com.alltrails.shared.device.integration.ui.settings.ConnectedDeviceSettingsFragment;
import java.lang.ref.WeakReference;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class f00 implements bzq, azq {
    public final /* synthetic */ byte b;
    public final /* synthetic */ AllTrailsSettingsFragment c;

    public /* synthetic */ f00(AllTrailsSettingsFragment allTrailsSettingsFragment, byte b) {
        this.b = b;
        this.c = allTrailsSettingsFragment;
    }

    @Override // defpackage.azq
    public void a(Preference preference, Object obj) {
        byte b = this.b;
        AllTrailsSettingsFragment allTrailsSettingsFragment = this.c;
        switch (b) {
            case 12:
                ss4 ss4Var = AllTrailsSettingsFragment.J1;
                y.a("AllTrailsSettingsFragment", "coordinateSystem pref changed:" + obj);
                preference.v(obj.toString());
                allTrailsSettingsFragment.b0().b(new vuv(qs0.CoordinateSystem));
                return;
            case 19:
                AllTrailsSettingsFragment.k0("units", null);
                y.a("AllTrailsSettingsFragment", "unitSystem pref changed:" + obj);
                preference.v(obj.toString());
                allTrailsSettingsFragment.b0().b(new vuv(qs0.Units));
                ba20 ba20Var = allTrailsSettingsFragment.V;
                if (ba20Var == null) {
                    Intrinsics.l("userWorker");
                    throw null;
                }
                g0r g0rVarF0 = allTrailsSettingsFragment.f0();
                String string = obj.toString();
                ba20Var.h0(Intrinsics.f(mbj.h0(string) ? Boolean.valueOf(Intrinsics.f(g0rVarF0.b.getString(R.string.preference_units_metric), string)) : null, Boolean.TRUE)).E(tvu.a).b(new c9j("AllTrailsSettingsFragment", "Error saving user units preference", new l00(allTrailsSettingsFragment, (byte) 2)));
                return;
            default:
                AllTrailsSettingsFragment.k0("email_language", null);
                allTrailsSettingsFragment.b0().b(new vuv(qs0.EmailLanguage));
                allTrailsSettingsFragment.l0();
                return;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.bzq
    public void r(Preference preference) {
        byte b = this.b;
        byte b2 = 2;
        final byte b3 = 0;
        final byte b4 = 1;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        final AllTrailsSettingsFragment allTrailsSettingsFragment = this.c;
        switch (b) {
            case 0:
                ss4 ss4Var = AllTrailsSettingsFragment.J1;
                allTrailsSettingsFragment.b0().b(new vuv(qs0.Facebook));
                mvv mvvVarG0 = allTrailsSettingsFragment.g0();
                FacebookConnectionFragment facebookConnectionFragment = (FacebookConnectionFragment) mvvVarG0.b.F("FacebookConnectionFragment");
                if (facebookConnectionFragment == null) {
                    FacebookConnectionFragment.k.getClass();
                    facebookConnectionFragment = new FacebookConnectionFragment();
                }
                mvvVarG0.d(facebookConnectionFragment, "FacebookConnectionFragment");
                return;
            case 1:
                ss4 ss4Var2 = AllTrailsSettingsFragment.J1;
                ln1.f0(vbh.B(allTrailsSettingsFragment.getLifecycle()), null, null, new t00(b4, allTrailsSettingsFragment, objArr == true ? 1 : 0), 3);
                return;
            case 2:
                ss4 ss4Var3 = AllTrailsSettingsFragment.J1;
                allTrailsSettingsFragment.b0().b(new vuv(qs0.PrivacySettings));
                mvv mvvVarG1 = allTrailsSettingsFragment.g0();
                PrivacySettingsFragment.h.getClass();
                mvvVarG1.d(new PrivacySettingsFragment(), "PrivacySettingsFragment");
                return;
            case 3:
                ss4 ss4Var4 = AllTrailsSettingsFragment.J1;
                allTrailsSettingsFragment.i0().C6();
                return;
            case 4:
                ss4 ss4Var5 = AllTrailsSettingsFragment.J1;
                if (allTrailsSettingsFragment.H != null) {
                    return;
                }
                ViewGroup viewGroup = (ViewGroup) allTrailsSettingsFragment.requireActivity().findViewById(android.R.id.content);
                Context contextRequireContext = allTrailsSettingsFragment.requireContext();
                contextRequireContext.getClass();
                final ComposeView composeView = new ComposeView(contextRequireContext, null, 6);
                composeView.setContent(new gh5(true, 361126882, new Function2() { // from class: k00
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        byte b5 = b3;
                        ComposeView composeView2 = composeView;
                        AllTrailsSettingsFragment allTrailsSettingsFragment2 = allTrailsSettingsFragment;
                        rk5 rk5Var = (rk5) obj;
                        int iIntValue = ((Integer) obj2).intValue();
                        switch (b5) {
                            case 0:
                                ss4 ss4Var6 = AllTrailsSettingsFragment.J1;
                                wce wceVar = (wce) rk5Var;
                                if (wceVar.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                                    b39.b(sao.z((Context) wceVar.n(AndroidCompositionLocals_androidKt.b)), false, null, szr.K(1201442225, wceVar, new o00(allTrailsSettingsFragment2, composeView2, ut3.d0(allTrailsSettingsFragment2.i0().u, wceVar, 0), (byte) 1)), wceVar, 3072, 6);
                                } else {
                                    wceVar.w0();
                                }
                                break;
                            default:
                                ss4 ss4Var7 = AllTrailsSettingsFragment.J1;
                                wce wceVar2 = (wce) rk5Var;
                                if (wceVar2.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                                    b39.b(sao.z((Context) wceVar2.n(AndroidCompositionLocals_androidKt.b)), false, null, szr.K(1836226766, wceVar2, new o00(allTrailsSettingsFragment2, composeView2, ut3.d0(allTrailsSettingsFragment2.i0().t, wceVar2, 0), (byte) 0)), wceVar2, 3072, 6);
                                } else {
                                    wceVar2.w0();
                                }
                                break;
                        }
                        return Unit.a;
                    }
                }));
                allTrailsSettingsFragment.H = composeView;
                viewGroup.addView(composeView, new ViewGroup.LayoutParams(-1, -1));
                composeView.setTranslationX(viewGroup.getWidth());
                composeView.animate().translationX(0.0f).setDuration(300L).setInterpolator(new DecelerateInterpolator()).start();
                return;
            case 5:
                ss4 ss4Var6 = AllTrailsSettingsFragment.J1;
                int i = EditProfileActivity.q;
                Context contextRequireContext2 = allTrailsSettingsFragment.requireContext();
                contextRequireContext2.getClass();
                allTrailsSettingsFragment.startActivity(new Intent(contextRequireContext2, (Class<?>) EditProfileActivity.class));
                return;
            case 6:
                ss4 ss4Var7 = AllTrailsSettingsFragment.J1;
                allTrailsSettingsFragment.b0().b(new vuv(qs0.Calories));
                q activity = allTrailsSettingsFragment.getActivity();
                if (activity != null) {
                    int i2 = CalorieInfoActivity.q;
                    activity.startActivity(new Intent(activity, (Class<?>) CalorieInfoActivity.class));
                    return;
                }
                return;
            case 7:
                AllTrailsSettingsFragment.k0("email", null);
                allTrailsSettingsFragment.b0().b(new vuv(qs0.Email));
                try {
                    wvh wvhVar = allTrailsSettingsFragment.y1;
                    if (wvhVar == null) {
                        Intrinsics.l("sendBugReport");
                        throw null;
                    }
                    xiv xivVar = (xiv) wvhVar.get();
                    Context contextRequireContext3 = allTrailsSettingsFragment.requireContext();
                    contextRequireContext3.getClass();
                    xivVar.a(contextRequireContext3);
                    WeakReference weakReference = y.a;
                    try {
                        y.b("ATLog", "User initiated bug report", new RuntimeException("User initiated bug report"));
                        return;
                    } catch (Throwable unused) {
                        return;
                    }
                } catch (ActivityNotFoundException unused2) {
                    gow.n(allTrailsSettingsFragment.requireView(), R.string.cannot_send_email_no_application, -1).k();
                }
                break;
            case 8:
                AllTrailsSettingsFragment.k0("map source", null);
                allTrailsSettingsFragment.b0().b(new vuv(qs0.MapSource));
                ln1.f0(nn1.H(allTrailsSettingsFragment), null, null, new or(allTrailsSettingsFragment, objArr2 == true ? 1 : 0, b4), 3);
                return;
            case 9:
                ss4 ss4Var8 = AllTrailsSettingsFragment.J1;
                allTrailsSettingsFragment.b0().b(new vuv(qs0.Chatbot));
                allTrailsSettingsFragment.a0();
                return;
            case 10:
                ss4 ss4Var9 = AllTrailsSettingsFragment.J1;
                jlx jlxVar = SubscriptionManagementActivity.d;
                Context contextRequireContext4 = allTrailsSettingsFragment.requireContext();
                contextRequireContext4.getClass();
                contextRequireContext4.startActivity(jlx.a(contextRequireContext4, new pgx(allTrailsSettingsFragment.j0() ? css.INSTANCE : bss.INSTANCE)));
                allTrailsSettingsFragment.b0().b(new vuv(qs0.ReiMembership));
                return;
            case 11:
                AllTrailsSettingsFragment.k0("download", null);
                allTrailsSettingsFragment.b0().b(new vuv(qs0.MapsDownloadNetwork));
                if (allTrailsSettingsFragment.G != null) {
                    return;
                }
                ViewGroup viewGroup2 = (ViewGroup) allTrailsSettingsFragment.requireActivity().findViewById(android.R.id.content);
                Context contextRequireContext5 = allTrailsSettingsFragment.requireContext();
                contextRequireContext5.getClass();
                final ComposeView composeView2 = new ComposeView(contextRequireContext5, null, 6);
                composeView2.setContent(new gh5(true, -928755459, new Function2() { // from class: k00
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        byte b5 = b4;
                        ComposeView composeView3 = composeView2;
                        AllTrailsSettingsFragment allTrailsSettingsFragment2 = allTrailsSettingsFragment;
                        rk5 rk5Var = (rk5) obj;
                        int iIntValue = ((Integer) obj2).intValue();
                        switch (b5) {
                            case 0:
                                ss4 ss4Var10 = AllTrailsSettingsFragment.J1;
                                wce wceVar = (wce) rk5Var;
                                if (wceVar.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                                    b39.b(sao.z((Context) wceVar.n(AndroidCompositionLocals_androidKt.b)), false, null, szr.K(1201442225, wceVar, new o00(allTrailsSettingsFragment2, composeView3, ut3.d0(allTrailsSettingsFragment2.i0().u, wceVar, 0), (byte) 1)), wceVar, 3072, 6);
                                } else {
                                    wceVar.w0();
                                }
                                break;
                            default:
                                ss4 ss4Var11 = AllTrailsSettingsFragment.J1;
                                wce wceVar2 = (wce) rk5Var;
                                if (wceVar2.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                                    b39.b(sao.z((Context) wceVar2.n(AndroidCompositionLocals_androidKt.b)), false, null, szr.K(1836226766, wceVar2, new o00(allTrailsSettingsFragment2, composeView3, ut3.d0(allTrailsSettingsFragment2.i0().t, wceVar2, 0), (byte) 0)), wceVar2, 3072, 6);
                                } else {
                                    wceVar2.w0();
                                }
                                break;
                        }
                        return Unit.a;
                    }
                }));
                allTrailsSettingsFragment.G = composeView2;
                viewGroup2.addView(composeView2, new ViewGroup.LayoutParams(-1, -1));
                composeView2.setTranslationX(viewGroup2.getWidth());
                composeView2.animate().translationX(0.0f).setDuration(300L).setInterpolator(new DecelerateInterpolator()).start();
                return;
            case 12:
            case 19:
            case 24:
            default:
                ss4 ss4Var10 = AllTrailsSettingsFragment.J1;
                allTrailsSettingsFragment.b0().b(new vuv(qs0.PushNotifications));
                mvv mvvVarG2 = allTrailsSettingsFragment.g0();
                NotificationSettingsFragment.g.getClass();
                mvvVarG2.d(new NotificationSettingsFragment(), "NotificationSettingsFragment");
                return;
            case 13:
                ss4 ss4Var11 = AllTrailsSettingsFragment.J1;
                allTrailsSettingsFragment.b0().b(new vuv(qs0.ContactSettings));
                mvv mvvVarG3 = allTrailsSettingsFragment.g0();
                mvvVarG3.e(R.string.contacts);
                ContactSettingsFragment.f.getClass();
                ContactSettingsFragment contactSettingsFragment = new ContactSettingsFragment();
                contactSettingsFragment.setArguments(new Bundle(0));
                mvvVarG3.d(contactSettingsFragment, "ContactSettingsFragment");
                return;
            case 14:
                ss4 ss4Var12 = AllTrailsSettingsFragment.J1;
                allTrailsSettingsFragment.i0().D6();
                return;
            case 15:
                ss4 ss4Var13 = AllTrailsSettingsFragment.J1;
                Context contextRequireContext6 = allTrailsSettingsFragment.requireContext();
                contextRequireContext6.getClass();
                String string = allTrailsSettingsFragment.getString(R.string.link_data_attribution);
                string.getClass();
                gn.o(contextRequireContext6, Uri.parse(string));
                return;
            case 16:
                ss4 ss4Var14 = AllTrailsSettingsFragment.J1;
                wvh wvhVar2 = allTrailsSettingsFragment.z1;
                Continuation continuation = null;
                if (wvhVar2 == null) {
                    Intrinsics.l("sendAtzipFile");
                    throw null;
                }
                wiv wivVar = (wiv) wvhVar2.get();
                Context contextRequireContext7 = allTrailsSettingsFragment.requireContext();
                contextRequireContext7.getClass();
                j00 j00Var = new j00(allTrailsSettingsFragment, (byte) 1);
                wivVar.getClass();
                ln1.f0(wivVar.e, wivVar.f, null, new lu6((Object) wivVar, (Object) j00Var, (Object) contextRequireContext7, continuation, (byte) 3), 2);
                WeakReference weakReference2 = y.a;
                try {
                    y.b("ATLog", "User initiated bug report", new RuntimeException("User initiated bug report"));
                    return;
                } catch (Throwable unused3) {
                    return;
                }
            case 17:
                AllTrailsSettingsFragment.k0("privacy", null);
                allTrailsSettingsFragment.b0().b(new vuv(qs0.PrivacyPolicy));
                Context contextRequireContext8 = allTrailsSettingsFragment.requireContext();
                contextRequireContext8.getClass();
                Uri uri = Uri.parse(allTrailsSettingsFragment.getString(R.string.link_privacy));
                uri.getClass();
                v2y v2yVar = gn.a;
                l3j.M(contextRequireContext8, uri, 60);
                return;
            case 18:
                ss4 ss4Var15 = AllTrailsSettingsFragment.J1;
                allTrailsSettingsFragment.b0().b(new vuv(qs0.ConnectADevice));
                mvv mvvVarG4 = allTrailsSettingsFragment.g0();
                mvvVarG4.e(R.string.preference_title_connect_device);
                mvvVarG4.d(new ConnectedDeviceSettingsFragment(), "ConnectedDeviceSettingsFragment");
                return;
            case 20:
                ss4 ss4Var16 = AllTrailsSettingsFragment.J1;
                y childFragmentManager = allTrailsSettingsFragment.getChildFragmentManager();
                childFragmentManager.getClass();
                if (childFragmentManager.F("ProgressDialogFragment") == null) {
                    Bundle bundle = new Bundle();
                    bundle.putString("KEY_MESSAGE", null);
                    bundle.putBoolean("KEY_CANCELABLE", false);
                    ProgressDialogFragment progressDialogFragment = new ProgressDialogFragment();
                    progressDialogFragment.setArguments(bundle);
                    progressDialogFragment.b0(childFragmentManager, "ProgressDialogFragment");
                }
                allTrailsSettingsFragment.b0().b(new vuv(qs0.DownloadedMapTypes));
                al5 al5Var = allTrailsSettingsFragment.J;
                v1k v1kVar = allTrailsSettingsFragment.S;
                if (v1kVar == null) {
                    Intrinsics.l("mapLayerDownloadWorker");
                    throw null;
                }
                qty qtyVar = (qty) v1kVar.s;
                qtyVar.getClass();
                al5Var.a(new rew(new ity(qtyVar), (byte) 0).l(tvu.a).g(tvu.e).h(new m00(new i00(allTrailsSettingsFragment, b2), (byte) 0), new pnk("AllTrailsSettingsFragment", "Error retrieving map layer downloads", (byte) 1)));
                return;
            case 21:
                AllTrailsSettingsFragment.k0("help", null);
                allTrailsSettingsFragment.b0().b(new vuv(qs0.Help));
                allTrailsSettingsFragment.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(allTrailsSettingsFragment.getString(R.string.link_help_center))));
                return;
            case 22:
                AllTrailsSettingsFragment.k0("terms", null);
                allTrailsSettingsFragment.b0().b(new vuv(qs0.Terms));
                Context contextRequireContext9 = allTrailsSettingsFragment.requireContext();
                contextRequireContext9.getClass();
                Uri uri2 = Uri.parse(allTrailsSettingsFragment.getString(R.string.link_terms));
                uri2.getClass();
                v2y v2yVar2 = gn.a;
                l3j.M(contextRequireContext9, uri2, 60);
                return;
            case 23:
                ss4 ss4Var17 = AllTrailsSettingsFragment.J1;
                if (allTrailsSettingsFragment.A1 == null) {
                    Intrinsics.l("openDebugDrawer");
                    throw null;
                }
                cf8 cf8Var = cf8.b;
                ((nqw) cf8.f).setValue(new at9(rs9.Right));
                return;
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                ss4 ss4Var18 = AllTrailsSettingsFragment.J1;
                new s5d((byte) 2);
                gvp gvpVar = new gvp("AllTrailsSettingsFragment", "onRestorePurchases");
                aaa aaaVar = aaa.b;
                aaaVar.getClass();
                lgj lgjVar = new lgj(new anc(new z(aaaVar), qfj.INFO), (byte) 0);
                lgjVar.f(gvpVar);
                allTrailsSettingsFragment.b0().b(new vuv(qs0.Restore));
                ea2 ea2Var = allTrailsSettingsFragment.N;
                if (ea2Var == null) {
                    Intrinsics.l("restorePurchaseUseCase");
                    throw null;
                }
                ea2Var.a(new j00(allTrailsSettingsFragment, (byte) 0), new i00(allTrailsSettingsFragment, b4));
                String str = StringsKt.T("") ? null : "";
                if (str != null) {
                    ((ykg) lgjVar.o()).g(gvpVar, new ruw(str, gvpVar.asSpanRoot()), hvw.a(str));
                }
                lgjVar.c(gvpVar);
                return;
        }
    }
}
