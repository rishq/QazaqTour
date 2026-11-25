package defpackage;

import android.content.Context;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.q;
import ch.qos.logback.classic.Level;
import com.qazaqtour.qazaqtour.ui.homepage.HomepageActivity;
import com.qazaqtour.infra.permissions.android.PermissionPrePromptDialog;
import com.mapbox.common.HttpHeaders;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class swp implements twp {
    public final d3j a;
    public final jwp b;
    public final wvp c;
    public final io6 d;
    public final String e;
    public qwp f;
    public boolean g;
    public final xh h;
    public final xh i;
    public final Context j;

    public swp(d3j d3jVar, jwp jwpVar, wvp wvpVar, io6 io6Var) {
        Context contextRequireContext;
        jwpVar.getClass();
        io6Var.getClass();
        this.a = d3jVar;
        this.b = jwpVar;
        this.c = wvpVar;
        this.d = io6Var;
        this.e = jwpVar.b().getPermissionString();
        boolean z = d3jVar instanceof owp;
        if (z) {
            contextRequireContext = ((owp) d3jVar).b;
        } else {
            if (!(d3jVar instanceof pwp)) {
                k530.a();
                throw null;
            }
            contextRequireContext = ((pwp) d3jVar).b.requireContext();
            contextRequireContext.getClass();
        }
        this.j = contextRequireContext;
        b();
        if (d3jVar instanceof pwp) {
            Fragment fragment = ((pwp) d3jVar).b;
            int i = 0;
            int i2 = 0;
            Class<swp> cls = swp.class;
            this.h = lwp.b(fragment, new pgp(i2, this, cls, "userAcceptedPermissionRationale", "userAcceptedPermissionRationale$infra_permissions_android()V", i, (byte) 18), new pgp(i2, this, cls, "onDialogDismissed", "onDialogDismissed$infra_permissions_android()V", i, (byte) 19));
            this.i = lwp.b(fragment, new pgp(i2, this, cls, "userAcceptedPermissionRejectionMessage", "userAcceptedPermissionRejectionMessage()V", i, (byte) 20), new pgp(i2, this, cls, "onDialogDismissed", "onDialogDismissed$infra_permissions_android()V", i, (byte) 21));
            return;
        }
        if (!z) {
            k530.a();
            throw null;
        }
        mk1 mk1Var = ((owp) d3jVar).b;
        int i3 = 0;
        int i4 = 0;
        Class<swp> cls2 = swp.class;
        this.h = lwp.a(mk1Var, new pgp(i4, this, cls2, "userAcceptedPermissionRationale", "userAcceptedPermissionRationale$infra_permissions_android()V", i3, (byte) 22), new pgp(i4, this, cls2, "onDialogDismissed", "onDialogDismissed$infra_permissions_android()V", i3, (byte) 23));
        this.i = lwp.a(mk1Var, new pgp(i4, this, cls2, "userAcceptedPermissionRejectionMessage", "userAcceptedPermissionRejectionMessage()V", i3, (byte) 24), new pgp(i4, this, cls2, "onDialogDismissed", "onDialogDismissed$infra_permissions_android()V", i3, (byte) 25));
    }

    public static q e(d3j d3jVar) {
        if (d3jVar instanceof pwp) {
            q qVarRequireActivity = ((pwp) d3jVar).b.requireActivity();
            qVarRequireActivity.getClass();
            return qVarRequireActivity;
        }
        if (d3jVar instanceof owp) {
            return ((owp) d3jVar).b;
        }
        k530.a();
        return null;
    }

    public final boolean b() {
        Context context = this.j;
        String str = this.e;
        boolean z = szr.n(context, str) == 0;
        this.g = z;
        y.a("PermissionManager", "Permission " + str + " - " + z);
        return this.g;
    }

    public final boolean c() {
        return this.g;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0066  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object d(yk6 yk6Var) {
        rwp rwpVar;
        boolean z;
        if (yk6Var instanceof rwp) {
            rwpVar = (rwp) yk6Var;
            int i = rwpVar.j;
            if ((i & Level.ALL_INT) != 0) {
                rwpVar.j = i - Level.ALL_INT;
            } else {
                rwpVar = new rwp(this, yk6Var);
            }
        } else {
            rwpVar = new rwp(this, yk6Var);
        }
        Object objK0 = rwpVar.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = rwpVar.j;
        Continuation continuation = null;
        String str = this.e;
        if (i2 == 0) {
            hzg.W(objK0);
            if (!szr.S(e(this.a), str)) {
                sno snoVar = new sno(this, continuation, (byte) 2);
                rwpVar.j = 1;
                objK0 = ln1.K0(this.d, snoVar, rwpVar);
                if (objK0 == vo6Var) {
                    return vo6Var;
                }
            }
            return Boolean.valueOf(z);
        }
        if (i2 != 1) {
            k530.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        hzg.W(objK0);
        if (((Boolean) objK0).booleanValue()) {
            Context context = this.j;
            context.getClass();
            str.getClass();
            z = szr.n(context, str) != 0;
        }
        return Boolean.valueOf(z);
    }

    public final void f(String str) {
        String str2 = this.e;
        if (!Intrinsics.f(str2, "android.permission.ACCESS_FINE_LOCATION")) {
            if (Intrinsics.f(str2, "android.permission.ACCESS_MEDIA_LOCATION")) {
                this.c.a(this.b.b(), zwp.Unknown, str.equals("granted"));
                return;
            }
            return;
        }
        String strZ = s39.z("Location_Permission");
        HashMap map = new HashMap();
        String strK = fbu.k("location_permission", map, str, strZ);
        HashMap map2 = !map.isEmpty() ? new HashMap(map) : null;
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

    public final void g(boolean z, zwp zwpVar) {
        jwp jwpVar = this.b;
        this.c.a(jwpVar.b(), zwpVar, z);
        if (z) {
            k(this.a);
        } else {
            qwp qwpVar = this.f;
            if (qwpVar != null) {
                qwpVar.k();
            }
        }
        jwpVar.c(!z);
    }

    public final boolean h(String[] strArr, int[] iArr) {
        strArr.getClass();
        iArr.getClass();
        String strH = w52.H(strArr, null, null, null, null, 63);
        String strG = w52.G(iArr);
        String str = this.e;
        StringBuilder sbW = rr4.w("onRequestPermissionsResult permission: ", str, ", permissions: ", strH, " grant results: ");
        sbW.append(strG);
        y.e("PermissionManager", sbW.toString());
        boolean z = false;
        if (strArr.length != 0) {
            List listJ = iz4.j(Arrays.copyOf(strArr, strArr.length));
            if (listJ.contains(str)) {
                String strB0 = CollectionsKt.b0(listJ, null, null, null, null, 63);
                String strG2 = w52.G(iArr);
                StringBuilder sbW2 = rr4.w("setHasPromptedForPermissionBefore permission: ", str, " permissions: ", strB0, " grant results: ");
                sbW2.append(strG2);
                y.e("PermissionManager", sbW2.toString());
                this.b.d(iArr[w52.D(strArr, str)] == -1);
                String strZ = s39.z("Permission_Granted");
                HashMap map = new HashMap();
                String strK = fbu.k("permission_action", map, HttpHeaders.ACCEPT, strZ);
                HashMap map2 = !map.isEmpty() ? new HashMap(map) : null;
                if (map2 == null) {
                    map2 = new HashMap();
                }
                map2.put(s39.z("permission"), str);
                s39 s39Var = new s39(strK, map2);
                uq50.e0(s39Var);
                String str2 = (String) s39Var.c;
                try {
                    Map mapB = r01.b((HashMap) s39Var.d);
                    wk3 wk3Var = r01.e;
                    if (wk3Var != null) {
                        ((xk3) wk3Var).a(s39.z(str2), mapB);
                    }
                } catch (Exception e) {
                    y.b("AnalyticsUtil", "Error logging braze event", e);
                }
                f("granted");
                z = true;
            } else {
                f("denied");
            }
        }
        b();
        return z;
    }

    public final void i(boolean z, zwp zwpVar) {
        jwp jwpVar = this.b;
        this.c.a(jwpVar.b(), zwpVar, z);
        if (z) {
            o();
        } else {
            qwp qwpVar = this.f;
            if (qwpVar != null) {
                qwpVar.k();
            }
        }
        jwpVar.c(!z);
    }

    public final boolean j(wyr wyrVar, wyr wyrVar2, boolean z, zwp zwpVar) {
        wyrVar.getClass();
        wyrVar2.getClass();
        zwpVar.getClass();
        Context context = this.j;
        String str = this.e;
        byte b = 1;
        if (szr.n(context, str) == 0) {
            y.h("PermissionManager", "Attempted to prompt for permission that was already granted: ".concat(str));
            this.g = true;
            return true;
        }
        jwp jwpVar = this.b;
        byte b2 = 0;
        if (jwpVar.a() && !z) {
            y.e("PermissionManager", "Skipping permission prompt because user has seen it before");
            return false;
        }
        d3j d3jVar = this.a;
        if (szr.S(e(d3jVar), str) && (wyrVar instanceof vyr)) {
            y.e("PermissionManager", "Showing rationale for permission ".concat(str));
            xh xhVar = this.h;
            if (xhVar != null) {
                xhVar.I(wyrVar);
                return true;
            }
            Intrinsics.l("dialog");
            throw null;
        }
        if (szr.S(e(d3jVar), str) && (wyrVar instanceof uyr)) {
            y.e("PermissionManager", "Showing pre prompt rationale for permission ".concat(str));
            m((uyr) wyrVar, zwpVar);
            return true;
        }
        boolean zA = jwpVar.a();
        wvp wvpVar = this.c;
        if (!zA) {
            y.e("PermissionManager", "Prompting for permission ".concat(str));
            if (wyrVar instanceof uyr) {
                m((uyr) wyrVar, zwpVar);
                return true;
            }
            wvpVar.b(jwpVar.b(), zwpVar);
            k(d3jVar);
            str.getClass();
            wvpVar.a.b(new exp(str));
            return true;
        }
        y.e("PermissionManager", "User has permanently rejected permission " + str + " - showing resolution dialog");
        if (z) {
            if (wyrVar2 instanceof vyr) {
                xh xhVar2 = this.i;
                if (xhVar2 != null) {
                    xhVar2.I(wyrVar2);
                    return false;
                }
                Intrinsics.l("postRejectionDialog");
                throw null;
            }
            if (wyrVar2 instanceof uyr) {
                uyr uyrVar = (uyr) wyrVar2;
                boolean z2 = d3jVar instanceof owp;
                xwp xwpVar = PermissionPrePromptDialog.u;
                if (z2) {
                    new xh("PermissionPrePromptDialog", ((owp) d3jVar).b, new wwp(b2), new sxn(1, xwpVar, xwp.class, "newInstance", "newInstance(Lcom/qazaqtour/qazaqtour/permissions/RationaleDialogContent$PrePromptContent;)Lcom/qazaqtour/infra/permissions/android/PermissionPrePromptDialog;", 0, (byte) 29), new dep(new nwp(this, zwpVar, (byte) 2), (byte) 2)).I(uyrVar);
                } else {
                    if (!(d3jVar instanceof pwp)) {
                        k530.a();
                        return false;
                    }
                    Fragment fragment = ((pwp) d3jVar).b;
                    nwp nwpVar = new nwp(this, zwpVar, (byte) 3);
                    fragment.getClass();
                    new xh("PermissionPrePromptDialog", fragment, new gsn((byte) 29), new sxn(1, xwpVar, xwp.class, "newInstance", "newInstance(Lcom/qazaqtour/qazaqtour/permissions/RationaleDialogContent$PrePromptContent;)Lcom/qazaqtour/infra/permissions/android/PermissionPrePromptDialog;", 0, (byte) 28), new dep(nwpVar, b)).I(uyrVar);
                }
                wvpVar.b(jwpVar.b(), zwpVar);
                return false;
            }
            if (!(wyrVar2 instanceof tyr)) {
                k530.a();
            }
        }
        return false;
    }

    public final void k(d3j d3jVar) {
        boolean z = d3jVar instanceof owp;
        String str = this.e;
        if (z) {
            szr.N(((owp) d3jVar).b, new String[]{str}, 7);
        } else if (d3jVar instanceof pwp) {
            ((pwp) d3jVar).b.requestPermissions(new String[]{str}, 7);
        } else {
            k530.a();
        }
    }

    public final void l(HomepageActivity homepageActivity) {
        this.f = homepageActivity;
    }

    public final void m(uyr uyrVar, zwp zwpVar) {
        d3j d3jVar = this.a;
        boolean z = d3jVar instanceof owp;
        xwp xwpVar = PermissionPrePromptDialog.u;
        if (z) {
            int i = 1;
            Class<xwp> cls = xwp.class;
            String str = "newInstance";
            String str2 = "newInstance(Lcom/qazaqtour/qazaqtour/permissions/RationaleDialogContent$PrePromptContent;)Lcom/qazaqtour/infra/permissions/android/PermissionPrePromptDialog;";
            new xh("PermissionPrePromptDialog", ((owp) d3jVar).b, new wwp((byte) 0), new sxn(i, xwpVar, cls, str, str2, 0, (byte) 29), new dep(new nwp(this, zwpVar, (byte) 0), (byte) 2)).I(uyrVar);
        } else {
            if (!(d3jVar instanceof pwp)) {
                k530.a();
                return;
            }
            Fragment fragment = ((pwp) d3jVar).b;
            nwp nwpVar = new nwp(this, zwpVar, (byte) 1);
            fragment.getClass();
            new xh("PermissionPrePromptDialog", fragment, new gsn((byte) 29), new sxn(1, xwpVar, xwp.class, "newInstance", "newInstance(Lcom/qazaqtour/qazaqtour/permissions/RationaleDialogContent$PrePromptContent;)Lcom/qazaqtour/infra/permissions/android/PermissionPrePromptDialog;", 0, (byte) 28), new dep(nwpVar, (byte) 1)).I(uyrVar);
        }
        this.c.b(this.b.b(), zwpVar);
    }

    public final void n() {
        StringBuilder sb = new StringBuilder("userAcceptedPermissionRationale ");
        String str = this.e;
        sb.append(str);
        y.e("PermissionManager", sb.toString());
        String strZ = s39.z("Permission Rationale");
        HashMap map = new HashMap();
        String strK = fbu.k("permission_action", map, "accept_rationale", strZ);
        HashMap map2 = !map.isEmpty() ? new HashMap(map) : null;
        if (map2 == null) {
            map2 = new HashMap();
        }
        map2.put(s39.z("permission"), str);
        uq50.e0(new s39(strK, map2));
        k(this.a);
        str.getClass();
        this.c.a.b(new exp(str));
    }

    public final void o() {
        StringBuilder sb = new StringBuilder("userAcceptedPermissionRejectionMessage ");
        String str = this.e;
        sb.append(str);
        y.e("PermissionManager", sb.toString());
        String strZ = s39.z("Permission Rejection");
        HashMap map = new HashMap();
        String strK = fbu.k("permission_action", map, "appsettings", strZ);
        HashMap map2 = !map.isEmpty() ? new HashMap(map) : null;
        if (map2 == null) {
            map2 = new HashMap();
        }
        map2.put(s39.z("permission"), str);
        uq50.e0(new s39(strK, map2));
        qwp qwpVar = this.f;
        if (qwpVar != null) {
            qwpVar.n();
        }
        p0n.k(e(this.a));
    }
}
