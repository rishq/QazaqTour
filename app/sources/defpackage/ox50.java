package defpackage;

import android.content.ContentResolver;
import android.content.Context;
import android.database.Cursor;
import android.hardware.camera2.CameraCaptureSession;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.provider.MediaStore;
import android.util.Log;
import androidx.fragment.app.q;
import ch.qos.logback.classic.Level;
import com.alltrails.alltrails.ui.sharing.BaseShareFragment;
import com.alltrails.model.MapIdentifier;
import com.facebook.AccessToken;
import com.facebook.FacebookException;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import io.netty.handler.codec.http.HttpConstants;
import java.io.Serializable;
import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.TimeZone;
import kotlin.collections.a;
import kotlin.jvm.functions.Function1;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class ox50 implements gsy, pyj, hu5, pox, mr1, cm9, yzg, t8c, d72 {
    public static ox50 d;
    public static final String[] e = {"_data"};
    public static final t360 f = new t360(8);
    public final /* synthetic */ byte b;
    public Object c;

    public ox50(byte b) {
        this.b = b;
        switch (b) {
            case 5:
                Looper mainLooper = Looper.getMainLooper();
                if (mainLooper != null) {
                    this.c = new Handler(mainLooper);
                    return;
                } else {
                    k530.f("Required value was null.");
                    throw null;
                }
            case 12:
                this.c = new s740();
                return;
            default:
                it60[] it60VarArr = {s2l.x, f};
                qt50 qt50Var = new qt50();
                qt50Var.b = it60VarArr;
                Charset charset = hr60.a;
                this.c = qt50Var;
                return;
        }
    }

    public static final ox50 n(Context context) {
        ox50 ox50Var;
        synchronized (ox50.class) {
            try {
                ox50Var = d;
                if (ox50Var == null) {
                    ox50Var = new ox50(context);
                    d = ox50Var;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return ox50Var;
    }

    @Override // defpackage.t8c
    public void K() {
        ((x93) this.c).onError(new q2("onFacebookLoginFailedInsufficientPermissions", (byte) 5));
    }

    @Override // defpackage.cm9
    public void L(String str, String str2) {
        str.getClass();
        str2.getClass();
        tfj.c(((ofy) ((o38) this.c).g).a(), "DownloadListUseCase", "Connectivity error downloading list item", null, 12);
    }

    @Override // defpackage.t8c
    public void P3() {
        ((x93) this.c).onError(new q2("onFacebookLoginCanceled", (byte) 5));
    }

    @Override // defpackage.hu5
    public void Q() {
        q activity = ((BaseShareFragment) this.c).getActivity();
        if (activity != null) {
            activity.finish();
        }
    }

    public ct2 a() {
        return new ct2((bt2) this.c);
    }

    @Override // defpackage.d72
    /* JADX INFO: renamed from: apply */
    public lpi mo567apply(Object obj) {
        return k4q.T(((h4e) this.c).apply(obj));
    }

    @Override // defpackage.gsy
    public Cursor b(Uri uri) {
        String lastPathSegment = uri.getLastPathSegment();
        return ((ContentResolver) this.c).query(MediaStore.Images.Thumbnails.EXTERNAL_CONTENT_URI, e, "kind = 1 AND image_id = ?", new String[]{lastPathSegment}, null);
    }

    @Override // defpackage.mr1
    public Object c(xyu xyuVar, Float f2, Float f3, Function1 function1, gpw gpwVar) {
        Object objG = x2j.G(xyuVar, f2.floatValue(), p45.a(28, 0.0f, f3.floatValue()), (ch8) this.c, function1, gpwVar);
        return objG == vo6.COROUTINE_SUSPENDED ? objG : (oe1) objG;
    }

    @Override // defpackage.pyj
    public void d(MapIdentifier mapIdentifier) {
        if (mapIdentifier != null) {
            ((of) this.c).i.d(mapIdentifier);
        }
    }

    public lsa e() {
        zx10 zx10Var = (zx10) ((qyn) this.c).invoke();
        String str = zx10Var.a;
        String str2 = zx10Var.b;
        String str3 = zx10Var.c;
        Set set = zx10Var.d;
        if (set == null) {
            set = jaa.b;
        }
        return new lsa(str, str2, str3, set, TimeZone.getDefault().getID(), d6e.o(Locale.getDefault().getLanguage(), "_", Locale.getDefault().getCountry()));
    }

    @Override // defpackage.hu5
    public void e0() {
        q activity = ((BaseShareFragment) this.c).getActivity();
        if (activity != null) {
            activity.finish();
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Enum f(vie vieVar, yk6 yk6Var) {
        nye nyeVar;
        if (yk6Var instanceof nye) {
            nyeVar = (nye) yk6Var;
            int i = nyeVar.k;
            if ((i & Level.ALL_INT) != 0) {
                nyeVar.k = i - Level.ALL_INT;
            } else {
                nyeVar = new nye(this, yk6Var);
            }
        } else {
            nyeVar = new nye(this, yk6Var);
        }
        Object objT = nyeVar.i;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = nyeVar.k;
        if (i2 == 0) {
            hzg.W(objT);
            anc ancVar = (anc) this.c;
            nyeVar.h = vieVar;
            nyeVar.k = 1;
            objT = ancVar.t(nyeVar);
            if (objT == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            vieVar = nyeVar.h;
            hzg.W(objT);
        }
        vie vieVar2 = (vie) objT;
        if (vieVar2 == null) {
            return lm00.Far;
        }
        return xih.g(vieVar.b(vieVar2)) <= 1.0d ? lm00.Near : lm00.Far;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object g(long j, yk6 yk6Var) {
        tne tneVar;
        if (yk6Var instanceof tne) {
            tneVar = (tne) yk6Var;
            int i = tneVar.j;
            if ((i & Level.ALL_INT) != 0) {
                tneVar.j = i - Level.ALL_INT;
            } else {
                tneVar = new tne(this, yk6Var);
            }
        } else {
            tneVar = new tne(this, yk6Var);
        }
        Object objO = tneVar.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = tneVar.j;
        if (i2 == 0) {
            hzg.W(objO);
            dfw dfwVarL0 = ((sfk) this.c).l0(a.c(new Long(j)), false);
            tneVar.j = 1;
            objO = p45.o(dfwVarL0, k6l.SINGLE, tneVar);
            if (objO == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(objO);
        }
        objO.getClass();
        return objO;
    }

    public void h(db3 db3Var, List list) {
        ge5 ge5Var = (ge5) this.c;
        db3Var.getClass();
        list.getClass();
        ge5Var.S(new asr(db3Var, list));
    }

    @Override // defpackage.cm9
    public void i(String str) {
        tfj.c(((ofy) ((o38) this.c).g).a(), "DownloadListUseCase", rr4.l("Error downloading list item: ", str), null, 12);
    }

    public void j(Object obj) {
        ((lu8) this.c).i(obj);
    }

    @Override // defpackage.pox
    public Task k(Object obj) {
        tuv tuvVar = (tuv) obj;
        xp6 xp6Var = ((vp6) this.c).f;
        if (tuvVar != null) {
            return Tasks.e(Arrays.asList(xp6Var.g(), xp6Var.m.t(null, (jr6) xp6Var.e.c)));
        }
        Log.w("FirebaseCrashlytics", "Received null app settings, cannot send reports at crash time.", null);
        return Tasks.d(null);
    }

    @Override // defpackage.t8c
    public void k2(AccessToken accessToken, Boolean bool) {
        x93 x93Var = (x93) this.c;
        y.a("FacebookUserFriendsTokenFetcher", "success. token is non-null: true");
        String str = accessToken.f;
        if (str == null || StringsKt.T(str)) {
            x93Var.onError(new q2("access token is null or blank", (byte) 5));
        } else {
            x93Var.g(str);
        }
    }

    public void l(Exception exc) {
        ((lu8) this.c).j(exc);
    }

    public void m(bt2 bt2Var) {
        this.c = bt2Var;
    }

    public void o() {
        synchronized (ox50.class) {
            ((f000) this.c).L("vendor_scoped_gpid_v2_id");
            ((f000) this.c).L("vendor_scoped_gpid_v2_creation_time");
        }
    }

    @Override // defpackage.t8c
    public void o1(FacebookException facebookException) {
        ((x93) this.c).onError(new q2("onFacebookLoginFailed", (byte) 5));
    }

    @Override // defpackage.hu5
    public void p0() {
        q activity = ((BaseShareFragment) this.c).getActivity();
        if (activity != null) {
            activity.finish();
        }
    }

    @Override // defpackage.yzg
    public void s() {
        mtk mtkVar;
        switch (this.b) {
            case 20:
                fz9 fz9Var = (fz9) this.c;
                String strR = x9j.R(fz9Var.u);
                i60 i60Var = fz9Var.y;
                if (i60Var != null) {
                    ((mgl) i60Var.d).k(strR);
                }
                break;
            default:
                eyd eydVar = (eyd) this.c;
                String strR2 = x9j.R(eydVar.F);
                pfs pfsVar = eydVar.C;
                if (pfsVar != null && (mtkVar = pfsVar.h) != null) {
                    mtkVar.k(strR2);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ ox50(Object obj, byte b) {
        this.b = b;
        this.c = obj;
    }

    public ox50(Context context) {
        this.b = (byte) 0;
        f000 f000Var = f000.e;
        if (f000Var == null) {
            f000Var = new f000(context, (byte) 24);
            f000.e = f000Var;
        }
        this.c = f000Var;
        kx50.O(context);
    }

    public ox50(yif yifVar) {
        this.b = (byte) 28;
        yifVar.getClass();
        this.c = yifVar;
    }

    public ox50(z13 z13Var) {
        this.b = HttpConstants.CR;
        z13Var.getClass();
        this.c = z13Var;
    }

    public ox50(sfk sfkVar) {
        this.b = (byte) 27;
        sfkVar.getClass();
        this.c = sfkVar;
    }

    public ox50(wvh wvhVar) {
        this.b = (byte) 6;
        wvhVar.getClass();
        this.c = wvhVar;
    }

    public /* synthetic */ ox50(byte b, boolean z) {
        this.b = b;
    }

    public ox50(xp30 xp30Var, euw euwVar, pl40 pl40Var, sxn sxnVar, mth mthVar, g8a g8aVar) {
        this.b = (byte) 21;
        this.c = new k3l((Object) xp30Var, (Object) euwVar, (Object) pl40Var, (Object) sxnVar, (Serializable) mthVar, (Object) g8aVar, (byte) 16);
    }

    public ox50(CameraCaptureSession cameraCaptureSession) {
        this.b = (byte) 11;
        this.c = new mpd(cameraCaptureSession);
    }

    public ox50(vp6 vp6Var, String str) {
        this.b = (byte) 15;
        this.c = vp6Var;
    }
}
