package defpackage;

import android.app.Activity;
import android.content.Intent;
import android.os.Build;
import android.view.View;
import android.view.contentcapture.ContentCaptureSession;
import com.qazaqtour.qazaqtour.ui.activityMap.ActivityMapActivity;
import com.qazaqtour.qazaqtour.ui.settings.QazaqTourSettingsFragment;
import com.qazaqtour.ar.finder.ui.ArFinderPermissionFragment;
import com.qazaqtour.shared.tooltips.domain.Tooltip;
import io.netty.handler.codec.http.HttpConstants;
import kotlin.Unit;
import kotlin.collections.a;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ha extends v4e implements Function0 {
    public final /* synthetic */ byte b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ha(a41 a41Var) {
        super(0, a41Var, o41.class, "getContentCaptureSessionCompat", "getContentCaptureSessionCompat(Landroid/view/View;)Landroidx/compose/ui/contentcapture/ContentCaptureSessionWrapper;", 1);
        this.b = HttpConstants.CR;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        ContentCaptureSession contentCaptureSessionC;
        byte b = 24;
        byte b2 = 1;
        byte b3 = 5;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        Object[] objArr3 = 0;
        Object[] objArr4 = 0;
        switch (this.b) {
            case 0:
                ((ka) this.receiver).getClass();
                y.a("PerformOneTimeIdentityTokenExchange", "Not all features enabled, skipping identity token exchange");
                return Unit.a;
            case 1:
                kk8 kk8Var = (kk8) ((cl) this.receiver);
                dl dlVar = kk8Var.b;
                ((rcn) ((wvh) dlVar.j).get()).a.b(new v85(((j75) kk8Var.d.k.getValue()).a));
                ((b55) ((lnc) ((wvh) dlVar.i).get())).g();
                return Unit.a;
            case 2:
                kk8 kk8Var2 = (kk8) ((cl) this.receiver);
                Activity activity = kk8Var2.a;
                if (activity != null) {
                    kk8Var2.e.E6(a.c(Tooltip.Activity.ProfileMoved.INSTANCE));
                    hn hnVar = (hn) kk8Var2.b.h;
                    wd0 wd0Var = wd0.Activity;
                    ((in) hnVar).getClass();
                    wd0Var.getClass();
                    Intent intentA = gn.a(activity, null, false, wd0Var);
                    intentA.setFlags(196608);
                    activity.startActivity(intentA);
                }
                return Unit.a;
            case 3:
                kk8 kk8Var3 = (kk8) ((cl) this.receiver);
                i75 i75Var = kk8Var3.d;
                vi viVar = i75Var.e;
                Integer num = i75Var.t;
                viVar.a.b(new tjl(num != null ? Long.valueOf(num.intValue()) : null));
                hn hnVar2 = (hn) kk8Var3.b.h;
                Activity activity2 = kk8Var3.a;
                ((in) hnVar2).getClass();
                if (activity2 != null) {
                    int i = ActivityMapActivity.w;
                    activity2.startActivity(new Intent(activity2, (Class<?>) ActivityMapActivity.class));
                }
                return Unit.a;
            case 4:
                ((kk8) ((cl) this.receiver)).f.invoke();
                return Unit.a;
            case 5:
                i75 i75Var2 = ((kk8) ((cl) this.receiver)).d;
                i75Var2.getClass();
                ln1.f0(a930.G(i75Var2), null, null, new e75(i75Var2, objArr == true ? 1 : 0, b2), 3);
                return Unit.a;
            case 6:
                ((un) this.receiver).n0();
                return Unit.a;
            case 7:
                ((jw8) this.receiver).a();
                return Unit.a;
            case 8:
                QazaqTourSettingsFragment qazaqtourSettingsFragment = (QazaqTourSettingsFragment) this.receiver;
                ss4 ss4Var = QazaqTourSettingsFragment.J1;
                qazaqtourSettingsFragment.Z();
                return Unit.a;
            case 9:
                QazaqTourSettingsFragment qazaqtourSettingsFragment2 = (QazaqTourSettingsFragment) this.receiver;
                ss4 ss4Var2 = QazaqTourSettingsFragment.J1;
                qazaqtourSettingsFragment2.Z();
                return Unit.a;
            case 10:
                QazaqTourSettingsFragment qazaqtourSettingsFragment3 = (QazaqTourSettingsFragment) this.receiver;
                ss4 ss4Var3 = QazaqTourSettingsFragment.J1;
                qazaqtourSettingsFragment3.Z();
                return Unit.a;
            case 11:
                QazaqTourSettingsFragment qazaqtourSettingsFragment4 = (QazaqTourSettingsFragment) this.receiver;
                ss4 ss4Var4 = QazaqTourSettingsFragment.J1;
                qazaqtourSettingsFragment4.Z();
                return Unit.a;
            case 12:
                QazaqTourSettingsFragment qazaqtourSettingsFragment5 = (QazaqTourSettingsFragment) this.receiver;
                ss4 ss4Var5 = QazaqTourSettingsFragment.J1;
                qazaqtourSettingsFragment5.Z();
                return Unit.a;
            case 13:
                View view = (View) this.receiver;
                int i2 = Build.VERSION.SDK_INT;
                if (i2 >= 30) {
                    p0n.h(view);
                }
                if (i2 < 29 || (contentCaptureSessionC = c31.c(view)) == null) {
                    return null;
                }
                return new pa6(contentCaptureSessionC, view);
            case 14:
                ((wxs) this.receiver).f.invoke();
                return Unit.a;
            case 15:
                ((wxs) this.receiver).f.invoke();
                return Unit.a;
            case 16:
                ((zq1) this.receiver).w1();
                return Unit.a;
            case 17:
                ((ArFinderPermissionFragment) this.receiver).requireActivity().finish();
                return Unit.a;
            case 18:
                ((boq) this.receiver).H6();
                return Unit.a;
            case 19:
                ((boq) this.receiver).F6();
                return Unit.a;
            case 20:
                boq boqVar = (boq) this.receiver;
                boqVar.getClass();
                ln1.f0(a930.G(boqVar), null, null, new bio((Object) boqVar, (Continuation) (objArr2 == true ? 1 : 0), (byte) 10), 3);
                return Unit.a;
            case 21:
                u22 u22Var = (u22) this.receiver;
                i550 i550Var = u22Var.g;
                ((hz0) i550Var.c).b(new c02(yl0.RemoveDownloadedArea, ((kx50) i550Var.d).m().a.getAnalyticsValue()));
                ln1.f0(u22Var.f, null, null, new or(u22Var, objArr3 == true ? 1 : 0, b3), 3);
                return Unit.a;
            case 22:
                u22 u22Var2 = (u22) this.receiver;
                u22Var2.g.s(yl0.RemoveDownloadedArea, wl0.RemoveAreaDownload);
                u22Var2.c.I4(new wd1((byte) 25));
                ln1.f0(u22Var2.f, null, null, new l0(u22Var2, objArr4 == true ? 1 : 0, (byte) 14), 3);
                return Unit.a;
            case 23:
                u22 u22Var3 = (u22) this.receiver;
                u22Var3.g.s(yl0.RemoveDownloadedArea, wl0.KeepAreaDownload);
                u22Var3.c.I4(new wd1(b));
                return Unit.a;
            case 24:
                u22 u22Var4 = (u22) this.receiver;
                u22Var4.g.s(yl0.RemoveDownloadedArea, wl0.KeepAreaDownload);
                u22Var4.c.I4(new wd1(b));
                return Unit.a;
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                ((u22) this.receiver).a();
                return Unit.a;
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                u22 u22Var5 = (u22) this.receiver;
                u22Var5.b(new t32(u22Var5.b));
                return Unit.a;
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                ((u22) this.receiver).a();
                return Unit.a;
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                return Boolean.valueOf(((m92) this.receiver).b.incrementAndGet() <= 5);
            default:
                return Boolean.valueOf(((m92) this.receiver).b.incrementAndGet() <= 5);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ha(int i, Object obj, Class cls, String str, String str2, int i2, byte b) {
        super(i, obj, cls, str, str2, i2);
        this.b = b;
    }
}
