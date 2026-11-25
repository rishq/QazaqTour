package com.facebook.login;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.os.Parcel;
import android.os.Parcelable;
import defpackage.a9c;
import defpackage.bml;
import defpackage.dl8;
import defpackage.dml;
import defpackage.eij;
import defpackage.i7;
import defpackage.pw5;
import defpackage.qp6;
import defpackage.rw3;
import defpackage.thj;
import defpackage.y8c;
import defpackage.zhj;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/facebook/login/InstagramAppLoginMethodHandler;", "Lcom/facebook/login/NativeAppLoginMethodHandler;", "facebook-common_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class InstagramAppLoginMethodHandler extends NativeAppLoginMethodHandler {
    public static final Parcelable.Creator<InstagramAppLoginMethodHandler> CREATOR = new a();
    public final String e;
    public final i7 f;

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000\u000f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"com/facebook/login/InstagramAppLoginMethodHandler$a", "Landroid/os/Parcelable$Creator;", "Lcom/facebook/login/InstagramAppLoginMethodHandler;", "facebook-common_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class a implements Parcelable.Creator<InstagramAppLoginMethodHandler> {
        @Override // android.os.Parcelable.Creator
        public final InstagramAppLoginMethodHandler createFromParcel(Parcel parcel) {
            parcel.getClass();
            return new InstagramAppLoginMethodHandler(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final InstagramAppLoginMethodHandler[] newArray(int i) {
            return new InstagramAppLoginMethodHandler[i];
        }
    }

    public InstagramAppLoginMethodHandler(LoginClient loginClient) {
        super(loginClient);
        this.e = "instagram_login";
        this.f = i7.INSTAGRAM_APPLICATION_WEB;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // com.facebook.login.LoginMethodHandler
    /* JADX INFO: renamed from: g, reason: from getter */
    public final String getE() {
        return this.e;
    }

    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    @Override // com.facebook.login.LoginMethodHandler
    public final int m(LoginClient.Request request) {
        boolean z;
        Object obj;
        request.getClass();
        Parcelable.Creator<LoginClient> creator = LoginClient.CREATOR;
        String strJ = thj.J();
        dml dmlVar = dml.a;
        Context contextG = e().g();
        if (contextG == null) {
            contextG = y8c.a();
        }
        String str = request.e;
        Set set = request.c;
        Set set2 = set;
        Iterator it = set.iterator();
        while (true) {
            if (!it.hasNext()) {
                z = false;
                break;
            }
            String str2 = (String) it.next();
            pw5 pw5Var = zhj.e;
            if (pw5.p(str2)) {
                z = true;
                break;
            }
        }
        dl8 dl8Var = request.d;
        if (dl8Var == null) {
            dl8Var = dl8.NONE;
        }
        dl8 dl8Var2 = dl8Var;
        String strC = c(request.f);
        String str3 = request.i;
        String str4 = request.k;
        boolean z2 = request.l;
        boolean z3 = request.n;
        boolean z4 = request.o;
        Set set3 = qp6.a;
        Intent intent = null;
        if (!set3.contains(dml.class)) {
            try {
                str.getClass();
                set2.getClass();
                dl8Var2.getClass();
                str3.getClass();
                try {
                    obj = dml.class;
                    try {
                        Intent intentC = dml.a.c(new bml(), str, set2, strJ, z, dl8Var2, strC, str3, false, str4, z2, eij.INSTAGRAM, z3, z4, "");
                        if (!set3.contains(obj) && intentC != null) {
                            try {
                                ResolveInfo resolveInfoResolveActivity = contextG.getPackageManager().resolveActivity(intentC, 0);
                                if (resolveInfoResolveActivity != null) {
                                    HashSet hashSet = a9c.a;
                                    String str5 = resolveInfoResolveActivity.activityInfo.packageName;
                                    str5.getClass();
                                    if (a9c.a(contextG, str5)) {
                                        intent = intentC;
                                    }
                                }
                            } catch (Throwable th) {
                                qp6.a(obj, th);
                            }
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        qp6.a(obj, th);
                    }
                } catch (Throwable th3) {
                    th = th3;
                    obj = dml.class;
                }
            } catch (Throwable th4) {
                th = th4;
                obj = dml.class;
            }
        }
        Intent intent2 = intent;
        a("e2e", strJ);
        Parcelable.Creator<LoginClient> creator2 = LoginClient.CREATOR;
        rw3.Login.toRequestCode();
        return t(intent2) ? 1 : 0;
    }

    @Override // com.facebook.login.NativeAppLoginMethodHandler
    /* JADX INFO: renamed from: o, reason: from getter */
    public final i7 getD() {
        return this.f;
    }

    @Override // com.facebook.login.LoginMethodHandler, android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        super.writeToParcel(parcel, i);
    }

    public InstagramAppLoginMethodHandler(Parcel parcel) {
        super(parcel);
        this.e = "instagram_login";
        this.f = i7.INSTAGRAM_APPLICATION_WEB;
    }
}
