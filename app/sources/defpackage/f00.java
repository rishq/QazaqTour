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
import com.qazaqtour.qazaqtour.R;
import com.qazaqtour.invalid.localponent.ProgressDialogFragment;
import com.qazaqtour.qazaqtour.ui.settings.QazaqTourSettingsFragment;
import com.qazaqtour.qazaqtour.ui.settings.contacts.sync.ContactSettingsFragment;
import com.qazaqtour.qazaqtour.ui.settings.facebookconnection.FacebookConnectionFragment;
import com.qazaqtour.qazaqtour.ui.settings.notifications.NotificationSettingsFragment;
import com.qazaqtour.qazaqtour.ui.settings.privacy.settings.PrivacySettingsFragment;
import com.qazaqtour.qazaqtour.ui.user.CalorieInfoActivity;
import com.qazaqtour.qazaqtour.ui.user.editprofile.EditProfileActivity;
import com.qazaqtour.feature.subscription.mgmt.ui.SubscriptionManagementActivity;
import com.qazaqtour.shared.device.integration.ui.settings.ConnectedDeviceSettingsFragment;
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
    public final /* synthetic */ QazaqTourSettingsFragment c;

    public /* synthetic */ f00(QazaqTourSettingsFragment qazaqtourSettingsFragment, byte b) {
        this.b = b;
        this.c = qazaqtourSettingsFragment;
    }

    @Override // defpackage.azq
    public void a(Preference preference, Object obj) {
        byte b = this.b;
        QazaqTourSettingsFragment qazaqtourSettingsFragment = this.c;
        switch (b) {
            case 12:
                ss4 ss4Var = QazaqTourSettingsFragment.J1;
                y.a("QazaqTourSettingsFragment", "coordinateSystem pref changed:" + obj);
                preference.v(obj.toString());
                qazaqtourSettingsFragment.b0().b(new vuv(qs0.CoordinateSystem));
                return;
            case 19:
                QazaqTourSettingsFragment.k0("units", null);
                y.a("QazaqTourSettingsFragment", "unitSystem pref changed:" + obj);
                preference.v(obj.toString());
                qazaqtourSettingsFragment.b0().b(new vuv(qs0.Units));
                ba20 ba20Var = qazaqtourSettingsFragment.V;
                if (ba20Var == null) {
                    Intrinsics.l("userWorker");
                    throw null;
                }
                g0r g0rVarF0 = qazaqtourSettingsFragment.f0();
                String string = obj.toString();
                ba20Var.h0(Intrinsics.f(mbj.h0(string) ? Boolean.valueOf(Intrinsics.f(g0rVarF0.b.getString(R.string.preference_units_metric), string)) : null, Boolean.TRUE)).E(tvu.a).b(new c9j("QazaqTourSettingsFragment", "Error saving user units preference", new l00(qazaqtourSettingsFragment, (byte) 2)));
                return;
            default:
                QazaqTourSettingsFragment.k0("email_language", null);
                qazaqtourSettingsFragment.b0().b(new vuv(qs0.EmailLanguage));
                qazaqtourSettingsFragment.l0();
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
        final QazaqTourSettingsFragment qazaqtourSettingsFragment = this.c;
        switch (b) {
            case 0:
                ss4 ss4Var = QazaqTourSettingsFragment.J1;
                qazaqtourSettingsFragment.b0().b(new vuv(qs0.Facebook));
                mvv mvvVarG0 = qazaqtourSettingsFragment.g0();
                FacebookConnectionFragment facebookConnectionFragment = (FacebookConnectionFragment) mvvVarG0.b.F("FacebookConnectionFragment");
                if (facebookConnectionFragment == null) {
                    FacebookConnectionFragment.k.getClass();
                    facebookConnectionFragment = new FacebookConnectionFragment();
                }
                mvvVarG0.d(facebookConnectionFragment, "FacebookConnectionFragment");
                return;
            case 1:
                ss4 ss4Var2 = QazaqTourSettingsFragment.J1;
                ln1.f0(vbh.B(qazaqtourSettingsFragment.getLifecycle()), null, null, new t00(b4, qazaqtourSettingsFragment, objArr == true ? 1 : 0), 3);
                return;
            case 2:
                ss4 ss4Var3 = QazaqTourSettingsFragment.J1;
                qazaqtourSettingsFragment.b0().b(new vuv(qs0.PrivacySettings));
                mvv mvvVarG1 = qazaqtourSettingsFragment.g0();
                PrivacySettingsFragment.h.getClass();
                mvvVarG1.d(new PrivacySettingsFragment(), "PrivacySettingsFragment");
                return;
            case 3:
                ss4 ss4Var4 = QazaqTourSettingsFragment.J1;
                qazaqtourSettingsFragment.i0().C6();
                return;
            case 4:
                ss4 ss4Var5 = QazaqTourSettingsFragment.J1;
                if (qazaqtourSettingsFragment.H != null) {
                    return;
                }
                ViewGroup viewGroup = (ViewGroup) qazaqtourSettingsFragment.requireActivity().findViewById(android.R.id.content);
                Context contextRequireContext = qazaqtourSettingsFragment.requireContext();
                contextRequireContext.getClass();
                final ComposeView composeView = new ComposeView(contextRequireContext, null, 6);
                composeView.setContent(new gh5(true, 361126882, new Function2() { // from class: k00
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        byte b5 = b3;
                        ComposeView composeView2 = composeView;
                        QazaqTourSettingsFragment qazaqtourSettingsFragment2 = qazaqtourSettingsFragment;
                        rk5 rk5Var = (rk5) obj;
                        int iIntValue = ((Integer) obj2).intValue();
                        switch (b5) {
                            case 0:
                                ss4 ss4Var6 = QazaqTourSettingsFragment.J1;
                                wce wceVar = (wce) rk5Var;
                                if (wceVar.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                                    b39.b(sao.z((Context) wceVar.n(AndroidCompositionLocals_androidKt.b)), false, null, szr.K(1201442225, wceVar, new o00(qazaqtourSettingsFragment2, composeView2, ut3.d0(qazaqtourSettingsFragment2.i0().u, wceVar, 0), (byte) 1)), wceVar, 3072, 6);
                                } else {
                                    wceVar.w0();
                                }
                                break;
                            default:
                                ss4 ss4Var7 = QazaqTourSettingsFragment.J1;
                                wce wceVar2 = (wce) rk5Var;
                                if (wceVar2.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                                    b39.b(sao.z((Context) wceVar2.n(AndroidCompositionLocals_androidKt.b)), false, null, szr.K(1836226766, wceVar2, new o00(qazaqtourSettingsFragment2, composeView2, ut3.d0(qazaqtourSettingsFragment2.i0().t, wceVar2, 0), (byte) 0)), wceVar2, 3072, 6);
                                } else {
                                    wceVar2.w0();
                                }
                                break;
                        }
                        return Unit.a;
                    }
                }));
                qazaqtourSettingsFragment.H = composeView;
                viewGroup.addView(composeView, new ViewGroup.LayoutParams(-1, -1));
                composeView.setTranslationX(viewGroup.getWidth());
                composeView.animate().translationX(0.0f).setDuration(300L).setInterpolator(new DecelerateInterpolator()).start();
                return;
            case 5:
                ss4 ss4Var6 = QazaqTourSettingsFragment.J1;
                int i = EditProfileActivity.q;
                Context contextRequireContext2 = qazaqtourSettingsFragment.requireContext();
                contextRequireContext2.getClass();
                qazaqtourSettingsFragment.startActivity(new Intent(contextRequireContext2, (Class<?>) EditProfileActivity.class));
                return;
            case 6:
                ss4 ss4Var7 = QazaqTourSettingsFragment.J1;
                qazaqtourSettingsFragment.b0().b(new vuv(qs0.Calories));
                q activity = qazaqtourSettingsFragment.getActivity();
                if (activity != null) {
                    int i2 = CalorieInfoActivity.q;
                    activity.startActivity(new Intent(activity, (Class<?>) CalorieInfoActivity.class));
                    return;
                }
                return;
            case 7:
                QazaqTourSettingsFragment.k0("email", null);
                qazaqtourSettingsFragment.b0().b(new vuv(qs0.Email));
                try {
                    wvh wvhVar = qazaqtourSettingsFragment.y1;
                    if (wvhVar == null) {
                        Intrinsics.l("sendBugReport");
                        throw null;
                    }
                    xiv xivVar = (xiv) wvhVar.get();
                    Context contextRequireContext3 = qazaqtourSettingsFragment.requireContext();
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
                    gow.n(qazaqtourSettingsFragment.requireView(), R.string.cannot_send_email_no_application, -1).k();
                }
                break;
            case 8:
                QazaqTourSettingsFragment.k0("map source", null);
                qazaqtourSettingsFragment.b0().b(new vuv(qs0.MapSource));
                ln1.f0(nn1.H(qazaqtourSettingsFragment), null, null, new or(qazaqtourSettingsFragment, objArr2 == true ? 1 : 0, b4), 3);
                return;
            case 9:
                ss4 ss4Var8 = QazaqTourSettingsFragment.J1;
                qazaqtourSettingsFragment.b0().b(new vuv(qs0.Chatbot));
                qazaqtourSettingsFragment.a0();
                return;
            case 10:
                ss4 ss4Var9 = QazaqTourSettingsFragment.J1;
                jlx jlxVar = SubscriptionManagementActivity.d;
                Context contextRequireContext4 = qazaqtourSettingsFragment.requireContext();
                contextRequireContext4.getClass();
                contextRequireContext4.startActivity(jlx.a(contextRequireContext4, new pgx(qazaqtourSettingsFragment.j0() ? css.INSTANCE : bss.INSTANCE)));
                qazaqtourSettingsFragment.b0().b(new vuv(qs0.ReiMembership));
                return;
            case 11:
                QazaqTourSettingsFragment.k0("download", null);
                qazaqtourSettingsFragment.b0().b(new vuv(qs0.MapsDownloadNetwork));
                if (qazaqtourSettingsFragment.G != null) {
                    return;
                }
                ViewGroup viewGroup2 = (ViewGroup) qazaqtourSettingsFragment.requireActivity().findViewById(android.R.id.content);
                Context contextRequireContext5 = qazaqtourSettingsFragment.requireContext();
                contextRequireContext5.getClass();
                final ComposeView composeView2 = new ComposeView(contextRequireContext5, null, 6);
                composeView2.setContent(new gh5(true, -928755459, new Function2() { // from class: k00
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        byte b5 = b4;
                        ComposeView composeView3 = composeView2;
                        QazaqTourSettingsFragment qazaqtourSettingsFragment2 = qazaqtourSettingsFragment;
                        rk5 rk5Var = (rk5) obj;
                        int iIntValue = ((Integer) obj2).intValue();
                        switch (b5) {
                            case 0:
                                ss4 ss4Var10 = QazaqTourSettingsFragment.J1;
                                wce wceVar = (wce) rk5Var;
                                if (wceVar.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                                    b39.b(sao.z((Context) wceVar.n(AndroidCompositionLocals_androidKt.b)), false, null, szr.K(1201442225, wceVar, new o00(qazaqtourSettingsFragment2, composeView3, ut3.d0(qazaqtourSettingsFragment2.i0().u, wceVar, 0), (byte) 1)), wceVar, 3072, 6);
                                } else {
                                    wceVar.w0();
                                }
                                break;
                            default:
                                ss4 ss4Var11 = QazaqTourSettingsFragment.J1;
                                wce wceVar2 = (wce) rk5Var;
                                if (wceVar2.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                                    b39.b(sao.z((Context) wceVar2.n(AndroidCompositionLocals_androidKt.b)), false, null, szr.K(1836226766, wceVar2, new o00(qazaqtourSettingsFragment2, composeView3, ut3.d0(qazaqtourSettingsFragment2.i0().t, wceVar2, 0), (byte) 0)), wceVar2, 3072, 6);
                                } else {
                                    wceVar2.w0();
                                }
                                break;
                        }
                        return Unit.a;
                    }
                }));
                qazaqtourSettingsFragment.G = composeView2;
                viewGroup2.addView(composeView2, new ViewGroup.LayoutParams(-1, -1));
                composeView2.setTranslationX(viewGroup2.getWidth());
                composeView2.animate().translationX(0.0f).setDuration(300L).setInterpolator(new DecelerateInterpolator()).start();
                return;
            case 12:
            case 19:
            case 24:
            default:
                ss4 ss4Var10 = QazaqTourSettingsFragment.J1;
                qazaqtourSettingsFragment.b0().b(new vuv(qs0.PushNotifications));
                mvv mvvVarG2 = qazaqtourSettingsFragment.g0();
                NotificationSettingsFragment.g.getClass();
                mvvVarG2.d(new NotificationSettingsFragment(), "NotificationSettingsFragment");
                return;
            case 13:
                ss4 ss4Var11 = QazaqTourSettingsFragment.J1;
                qazaqtourSettingsFragment.b0().b(new vuv(qs0.ContactSettings));
                mvv mvvVarG3 = qazaqtourSettingsFragment.g0();
                mvvVarG3.e(R.string.contacts);
                ContactSettingsFragment.f.getClass();
                ContactSettingsFragment contactSettingsFragment = new ContactSettingsFragment();
                contactSettingsFragment.setArguments(new Bundle(0));
                mvvVarG3.d(contactSettingsFragment, "ContactSettingsFragment");
                return;
            case 14:
                ss4 ss4Var12 = QazaqTourSettingsFragment.J1;
                qazaqtourSettingsFragment.i0().D6();
                return;
            case 15:
                ss4 ss4Var13 = QazaqTourSettingsFragment.J1;
                Context contextRequireContext6 = qazaqtourSettingsFragment.requireContext();
                contextRequireContext6.getClass();
                String string = qazaqtourSettingsFragment.getString(R.string.link_data_attribution);
                string.getClass();
                gn.o(contextRequireContext6, Uri.parse(string));
                return;
            case 16:
                ss4 ss4Var14 = QazaqTourSettingsFragment.J1;
                wvh wvhVar2 = qazaqtourSettingsFragment.z1;
                Continuation continuation = null;
                if (wvhVar2 == null) {
                    Intrinsics.l("sendAtzipFile");
                    throw null;
                }
                wiv wivVar = (wiv) wvhVar2.get();
                Context contextRequireContext7 = qazaqtourSettingsFragment.requireContext();
                contextRequireContext7.getClass();
                j00 j00Var = new j00(qazaqtourSettingsFragment, (byte) 1);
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
                QazaqTourSettingsFragment.k0("privacy", null);
                qazaqtourSettingsFragment.b0().b(new vuv(qs0.PrivacyPolicy));
                Context contextRequireContext8 = qazaqtourSettingsFragment.requireContext();
                contextRequireContext8.getClass();
                Uri uri = Uri.parse(qazaqtourSettingsFragment.getString(R.string.link_privacy));
                uri.getClass();
                v2y v2yVar = gn.a;
                l3j.M(contextRequireContext8, uri, 60);
                return;
            case 18:
                ss4 ss4Var15 = QazaqTourSettingsFragment.J1;
                qazaqtourSettingsFragment.b0().b(new vuv(qs0.ConnectADevice));
                mvv mvvVarG4 = qazaqtourSettingsFragment.g0();
                mvvVarG4.e(R.string.preference_title_connect_device);
                mvvVarG4.d(new ConnectedDeviceSettingsFragment(), "ConnectedDeviceSettingsFragment");
                return;
            case 20:
                ss4 ss4Var16 = QazaqTourSettingsFragment.J1;
                y childFragmentManager = qazaqtourSettingsFragment.getChildFragmentManager();
                childFragmentManager.getClass();
                if (childFragmentManager.F("ProgressDialogFragment") == null) {
                    Bundle bundle = new Bundle();
                    bundle.putString("KEY_MESSAGE", null);
                    bundle.putBoolean("KEY_CANCELABLE", false);
                    ProgressDialogFragment progressDialogFragment = new ProgressDialogFragment();
                    progressDialogFragment.setArguments(bundle);
                    progressDialogFragment.b0(childFragmentManager, "ProgressDialogFragment");
                }
                qazaqtourSettingsFragment.b0().b(new vuv(qs0.DownloadedMapTypes));
                al5 al5Var = qazaqtourSettingsFragment.J;
                v1k v1kVar = qazaqtourSettingsFragment.S;
                if (v1kVar == null) {
                    Intrinsics.l("mapLayerDownloadWorker");
                    throw null;
                }
                qty qtyVar = (qty) v1kVar.s;
                qtyVar.getClass();
                al5Var.a(new rew(new ity(qtyVar), (byte) 0).l(tvu.a).g(tvu.e).h(new m00(new i00(qazaqtourSettingsFragment, b2), (byte) 0), new pnk("QazaqTourSettingsFragment", "Error retrieving map layer downloads", (byte) 1)));
                return;
            case 21:
                QazaqTourSettingsFragment.k0("help", null);
                qazaqtourSettingsFragment.b0().b(new vuv(qs0.Help));
                qazaqtourSettingsFragment.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(qazaqtourSettingsFragment.getString(R.string.link_help_center))));
                return;
            case 22:
                QazaqTourSettingsFragment.k0("terms", null);
                qazaqtourSettingsFragment.b0().b(new vuv(qs0.Terms));
                Context contextRequireContext9 = qazaqtourSettingsFragment.requireContext();
                contextRequireContext9.getClass();
                Uri uri2 = Uri.parse(qazaqtourSettingsFragment.getString(R.string.link_terms));
                uri2.getClass();
                v2y v2yVar2 = gn.a;
                l3j.M(contextRequireContext9, uri2, 60);
                return;
            case 23:
                ss4 ss4Var17 = QazaqTourSettingsFragment.J1;
                if (qazaqtourSettingsFragment.A1 == null) {
                    Intrinsics.l("openDebugDrawer");
                    throw null;
                }
                cf8 cf8Var = cf8.b;
                ((nqw) cf8.f).setValue(new at9(rs9.Right));
                return;
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                ss4 ss4Var18 = QazaqTourSettingsFragment.J1;
                new s5d((byte) 2);
                gvp gvpVar = new gvp("QazaqTourSettingsFragment", "onRestorePurchases");
                aaa aaaVar = aaa.b;
                aaaVar.getClass();
                lgj lgjVar = new lgj(new anc(new z(aaaVar), qfj.INFO), (byte) 0);
                lgjVar.f(gvpVar);
                qazaqtourSettingsFragment.b0().b(new vuv(qs0.Restore));
                ea2 ea2Var = qazaqtourSettingsFragment.N;
                if (ea2Var == null) {
                    Intrinsics.l("restorePurchaseUseCase");
                    throw null;
                }
                ea2Var.a(new j00(qazaqtourSettingsFragment, (byte) 0), new i00(qazaqtourSettingsFragment, b4));
                String str = StringsKt.T("") ? null : "";
                if (str != null) {
                    ((ykg) lgjVar.o()).g(gvpVar, new ruw(str, gvpVar.asSpanRoot()), hvw.a(str));
                }
                lgjVar.c(gvpVar);
                return;
        }
    }
}
