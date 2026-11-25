package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Parcelable;
import androidx.fragment.app.Fragment;
import com.facebook.AccessToken;
import com.facebook.AuthenticationToken;
import com.facebook.Profile;
import java.util.Date;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class r7c {
    public static final Set a = w52.a0(new String[]{"user_location", "user_friends"});
    public static final Set b = w52.a0(new String[]{"email", "public_profile"});
    public static final Set c = luv.b("user_friends");

    public static final void a() {
        zhj zhjVarM = zhj.e.m();
        Date date = AccessToken.m;
        g7.g.I().u(null, true);
        Parcelable.Creator<AuthenticationToken> creator = AuthenticationToken.CREATOR;
        tb20.L(null);
        Parcelable.Creator<Profile> creator2 = Profile.CREATOR;
        rt60.k.l().H(null, true);
        SharedPreferences.Editor editorEdit = zhjVarM.c.edit();
        editorEdit.putBoolean("express_login_allowed", false);
        editorEdit.apply();
    }

    public static void b(Fragment fragment, t8c t8cVar, Set set, Set set2, Boolean bool) {
        q7c q7cVar = new q7c(fragment, t8cVar, set2, set, bool);
        q7cVar.a = true;
        q7cVar.b = true;
        zhj zhjVarM = zhj.e.m();
        Context contextRequireContext = fragment.requireContext();
        contextRequireContext.getClass();
        xi50 xi50Var = new xi50((Object) q7cVar, (byte) 21);
        String strB = y8c.b();
        String strF = rr4.f();
        vhj vhjVar = new vhj(contextRequireContext, strB);
        if (!zhjVarM.c.getBoolean("express_login_allowed", true)) {
            vhjVar.a(strF);
            q7cVar.c();
            return;
        }
        String strD = y8c.d();
        strD.getClass();
        cij cijVar = new cij(contextRequireContext, strB, strF, strD);
        cijVar.d = new s82(strF, (Object) vhjVar, (Object) xi50Var, (Object) strB, (byte) 2);
        if (!qp6.a.contains(vhjVar)) {
            try {
                vhjVar.b.C(uhj.D(strF), "fb_mobile_login_status_start");
            } catch (Throwable th) {
                qp6.a(vhjVar, th);
            }
        }
        if (cijVar.c()) {
            return;
        }
        vhjVar.a(strF);
        ((q7c) xi50Var.c).c();
    }
}
