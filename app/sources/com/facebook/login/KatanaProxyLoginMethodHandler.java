package com.facebook.login;

import android.content.Intent;
import android.os.Parcel;
import android.os.Parcelable;
import defpackage.cml;
import defpackage.cs4;
import defpackage.dl8;
import defpackage.dml;
import defpackage.eij;
import defpackage.pw5;
import defpackage.qp6;
import defpackage.rw3;
import defpackage.thj;
import defpackage.wv7;
import defpackage.y8c;
import defpackage.zhj;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/facebook/login/KatanaProxyLoginMethodHandler;", "Lcom/facebook/login/NativeAppLoginMethodHandler;", "facebook-common_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class KatanaProxyLoginMethodHandler extends NativeAppLoginMethodHandler {
    public static final Parcelable.Creator<KatanaProxyLoginMethodHandler> CREATOR = new a();
    public final String e;

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000\u000f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"com/facebook/login/KatanaProxyLoginMethodHandler$a", "Landroid/os/Parcelable$Creator;", "Lcom/facebook/login/KatanaProxyLoginMethodHandler;", "facebook-common_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class a implements Parcelable.Creator<KatanaProxyLoginMethodHandler> {
        @Override // android.os.Parcelable.Creator
        public final KatanaProxyLoginMethodHandler createFromParcel(Parcel parcel) {
            parcel.getClass();
            return new KatanaProxyLoginMethodHandler(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final KatanaProxyLoginMethodHandler[] newArray(int i) {
            return new KatanaProxyLoginMethodHandler[i];
        }
    }

    public KatanaProxyLoginMethodHandler(LoginClient loginClient) {
        super(loginClient);
        this.e = "katana_proxy_auth";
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

    @Override // com.facebook.login.LoginMethodHandler
    public final int m(LoginClient.Request request) {
        boolean z;
        request.getClass();
        boolean z2 = y8c.m && wv7.v() != null && request.b.allowsCustomTabAuth();
        Parcelable.Creator<LoginClient> creator = LoginClient.CREATOR;
        String strJ = thj.J();
        dml dmlVar = dml.a;
        e().g();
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
        boolean z3 = request.l;
        boolean z4 = request.n;
        boolean z5 = request.o;
        String str5 = request.p;
        cs4 cs4Var = request.s;
        if (cs4Var != null) {
            cs4Var.name();
        }
        ArrayList<Intent> arrayList = null;
        if (!qp6.a.contains(dml.class)) {
            try {
                str.getClass();
                set2.getClass();
                dl8Var2.getClass();
                str3.getClass();
                ArrayList arrayList2 = dml.b;
                ArrayList arrayList3 = new ArrayList();
                Iterator it2 = arrayList2.iterator();
                while (it2.hasNext()) {
                    boolean z6 = z4;
                    boolean z7 = z3;
                    String str6 = str5;
                    boolean z8 = z5;
                    String str7 = str4;
                    Intent intentC = dml.a.c((cml) it2.next(), str, set2, strJ, z, dl8Var2, strC, str3, z2, str7, z7, eij.FACEBOOK, z6, z8, str6);
                    if (intentC != null) {
                        arrayList3.add(intentC);
                    }
                    str4 = str7;
                    z3 = z7;
                    z4 = z6;
                    z5 = z8;
                    str5 = str6;
                }
                arrayList = arrayList3;
            } catch (Throwable th) {
                qp6.a(dml.class, th);
            }
        }
        a("e2e", strJ);
        int i = 0;
        for (Intent intent : arrayList) {
            i++;
            Parcelable.Creator<LoginClient> creator2 = LoginClient.CREATOR;
            rw3.Login.toRequestCode();
            if (t(intent)) {
                return i;
            }
        }
        return 0;
    }

    public KatanaProxyLoginMethodHandler(Parcel parcel) {
        super(parcel);
        this.e = "katana_proxy_auth";
    }
}
