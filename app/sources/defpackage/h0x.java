package defpackage;

import android.app.PendingIntent;
import android.app.RemoteAction;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import com.qazaqtour.qazaqtour.R;
import com.qazaqtour.qazaqtour.sync.task.SyncTaskWorker;
import com.qazaqtour.qazaqtour.ui.navigator.overflowmenu.settings.units.UnitsFragment;
import com.qazaqtour.qazaqtour.ui.passport.StampBookActivity;
import com.qazaqtour.feature.trip.assistant.ui.TripAssistantActivity;
import com.qazaqtour.ui.alerts.compose.UiAlertDialogFragment;
import io.netty.handler.codec.http.multipart.HttpPostBodyUtil;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class h0x implements Function0 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;

    public /* synthetic */ h0x(Object obj, byte b) {
        this.b = b;
        this.c = obj;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() throws PendingIntent.CanceledException {
        dgf dgfVar;
        byte b = this.b;
        bgfVar = null;
        bgf bgfVar = null;
        Object obj = this.c;
        switch (b) {
            case 0:
                el20 el20Var = ((StampBookActivity) obj).q;
                if (el20Var != null) {
                    return el20Var;
                }
                Intrinsics.l("viewModelFactory");
                throw null;
            case 1:
                Integer num = (Integer) ((ilg) obj).invoke();
                if (num.intValue() > 0) {
                    return num;
                }
                return null;
            case 2:
                z5x.i(((z5x) obj).n, 0, 1);
                return Unit.a;
            case 3:
                ((ue1) obj).g = false;
                return Unit.a;
            case 4:
                spu spuVar = ((ixx) obj).c;
                spuVar.getClass();
                Integer num2 = (Integer) spuVar.b.h("InitialPageIndexArg");
                if (num2 != null) {
                    return num2;
                }
                k530.f("Missing initialPageIndex arg");
                return null;
            case 5:
                ((lg4) obj).B6();
                return Unit.a;
            case 6:
                return Boolean.valueOf(((SyncTaskWorker) obj).isStopped());
            case 7:
                PendingIntent actionIntent = ((RemoteAction) obj).getActionIntent();
                if (Build.VERSION.SDK_INT >= 34) {
                    n7.s(actionIntent);
                } else {
                    actionIntent.send();
                }
                return Unit.a;
            case 8:
                tjy tjyVar = (tjy) obj;
                return tjyVar.o ? b3j.u(tjyVar) : djy.b;
            case 9:
                xjy xjyVar = (xjy) obj;
                return new uug(jky.a(xjyVar.b, xjyVar.d, xjyVar.e, jky.a, 1));
            case 10:
                return new mug(((qug) obj).f());
            case 11:
                rny rnyVar = (rny) obj;
                Intent intent = new Intent("android.intent.action.SENDTO");
                intent.putExtra("sms_body", "stub-string-for-matching");
                intent.setData(Uri.parse("smsto:"));
                int i = 0;
                t0r t0rVar = new t0r("sms", intent, R.string.share_sms, new wyp(1, rnyVar, v0r.class, "buildSmsIntent", "buildSmsIntent(Ljava/lang/String;)Landroid/content/Intent;", i, (byte) 12));
                Intent intent2 = new Intent("android.intent.action.SEND");
                intent2.setType(HttpPostBodyUtil.DEFAULT_TEXT_CONTENT_TYPE);
                intent2.putExtra("android.intent.extra.TEXT", "stub-string-for-matching");
                intent2.setPackage("com.whatsapp");
                Class<rny> cls = rny.class;
                t0r t0rVar2 = new t0r("whatsapp", intent2, R.string.empty, new ylx(1, rnyVar, cls, "buildWhatsappIntent", "buildWhatsappIntent(Ljava/lang/String;)Landroid/content/Intent;", i, (byte) 11));
                Intent intent3 = new Intent("android.intent.action.SEND");
                intent3.setType(HttpPostBodyUtil.DEFAULT_TEXT_CONTENT_TYPE);
                intent3.putExtra("android.intent.extra.TEXT", "stub-string-for-matching");
                intent3.setPackage("com.facebook.orca");
                return iz4.j(t0rVar, t0rVar2, new t0r("facebook_messenger", intent3, R.string.empty, new ylx(1, rnyVar, cls, "buildFacebookMessengerIntent", "buildFacebookMessengerIntent(Ljava/lang/String;)Landroid/content/Intent;", i, (byte) 10)));
            case 12:
                hoy hoyVar = (hoy) obj;
                hoyVar.B = null;
                cn3.a0(hoyVar);
                a930.H(hoyVar);
                hzg.y(hoyVar);
                return Boolean.TRUE;
            case 13:
                v8q v8qVar = (v8q) obj;
                z85 z85Var = (z85) v8qVar.g;
                mnc mncVar = (mnc) v8qVar.f;
                z85Var.b(mncVar.o, kf0.NoContent, gf0.ExploreTrails);
                z13 z13Var = ((b55) mncVar.c.a).a;
                z13 z13Var2 = z13Var != null ? z13Var : null;
                if (z13Var2 != null) {
                    z13Var2.w();
                }
                return Unit.a;
            case 14:
                axy axyVar = (axy) obj;
                axyVar.P.invoke(Boolean.valueOf(!axyVar.O));
                return Unit.a;
            case 15:
                e6x e6xVar = ((ihz) obj).l;
                Boolean bool = Boolean.FALSE;
                e6xVar.getClass();
                e6xVar.m(null, bool);
                return Unit.a;
            case 16:
                return Boolean.valueOf(!(((t2v) obj) instanceof r2v));
            case 17:
                ((qlz) obj).a.a(iqz.a);
                return Unit.a;
            case 18:
                return Integer.valueOf(((l9z) obj).a.b.size());
            case 19:
                ((j9z) obj).f.b.a(Boolean.TRUE);
                return Unit.a;
            case 20:
                ((jj00) obj).t.k(fj00.a);
                return Unit.a;
            case 21:
                return Integer.valueOf(((qk00) obj).c.b.size());
            case 22:
                String str = ((dq00) obj).b;
                if (str != null) {
                    return sjk.e(new Pair("emb.is_final_session_part", "1"), new Pair("emb.user_session_termination_reason", str));
                }
                aaa aaaVar = aaa.b;
                aaaVar.getClass();
                return aaaVar;
            case 23:
                int i2 = TripAssistantActivity.k;
                ((TripAssistantActivity) obj).finish();
                return Unit.a;
            case 24:
                return (puq) obj;
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                uw00 uw00Var = (uw00) obj;
                pu00 pu00Var = (pu00) ((g1s) uw00Var.e.e).b.getValue();
                pu00Var.getClass();
                guy guyVar = pu00Var.b;
                tfg tfgVar = pu00Var.c;
                Continuation continuation = null;
                List listM0 = tfgVar != null ? CollectionsKt.M0(tfgVar) : null;
                if (listM0 == null) {
                    listM0 = y9a.b;
                }
                tfg tfgVar2 = pu00Var.d;
                List listM1 = tfgVar2 != null ? CollectionsKt.M0(tfgVar2) : null;
                if (listM1 == null) {
                    listM1 = y9a.b;
                }
                String str2 = pu00Var.e;
                String string = str2 != null ? StringsKt.r0(str2).toString() : null;
                qu00 qu00Var = new qu00(guyVar, listM0, listM1, string);
                euw euwVar = uw00Var.q;
                euwVar.getClass();
                ((hz0) euwVar.c).b(new kx00(string != null ? Long.valueOf(string.length()) : null, f9j.B(guyVar), (ae0) euwVar.d, (Long) euwVar.e, (Long) euwVar.f, f9j.G(qu00Var)));
                ln1.f0(a930.G(uw00Var), null, null, new lhy(uw00Var, pu00Var, qu00Var, continuation, (byte) 20), 3);
                return Unit.a;
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                lnh lnhVar = (lnh) obj;
                knh knhVar = lnhVar instanceof knh ? (knh) lnhVar : null;
                if (knhVar != null && (dgfVar = (dgf) knhVar.a) != null) {
                    bgfVar = dgfVar.c;
                }
                return Boolean.valueOf(bgfVar instanceof agf);
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                ((UiAlertDialogFragment) obj).V(false, false);
                return Unit.a;
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                el20 el20Var2 = ((UnitsFragment) obj).b;
                if (el20Var2 != null) {
                    return el20Var2;
                }
                Intrinsics.l("viewModelFactory");
                throw null;
            default:
                ((ac10) obj).i.g(new y4o());
                return Unit.a;
        }
    }
}
