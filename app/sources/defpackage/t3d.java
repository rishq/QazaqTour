package defpackage;

import android.content.Context;
import android.text.TextUtils;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class t3d {
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final String f;
    public final String g;

    public t3d(String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        cn1.z("ApplicationId must be set.", !ldx.a(str));
        this.b = str;
        this.a = str2;
        this.c = str3;
        this.d = str4;
        this.e = str5;
        this.f = str6;
        this.g = str7;
    }

    public static t3d a(Context context) {
        fzq fzqVar = new fzq(context);
        String strE = fzqVar.E("google_app_id");
        if (TextUtils.isEmpty(strE)) {
            return null;
        }
        return new t3d(strE, fzqVar.E("google_api_key"), fzqVar.E("firebase_database_url"), fzqVar.E("ga_trackingId"), fzqVar.E("gcm_defaultSenderId"), fzqVar.E("google_storage_bucket"), fzqVar.E("project_id"));
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof t3d)) {
            return false;
        }
        t3d t3dVar = (t3d) obj;
        return al6.o0(this.b, t3dVar.b) && al6.o0(this.a, t3dVar.a) && al6.o0(this.c, t3dVar.c) && al6.o0(this.d, t3dVar.d) && al6.o0(this.e, t3dVar.e) && al6.o0(this.f, t3dVar.f) && al6.o0(this.g, t3dVar.g);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.b, this.a, this.c, this.d, this.e, this.f, this.g});
    }

    public final String toString() {
        unm unmVar = new unm(this);
        unmVar.b(this.b, "applicationId");
        unmVar.b(this.a, "apiKey");
        unmVar.b(this.c, "databaseUrl");
        unmVar.b(this.e, "gcmSenderId");
        unmVar.b(this.f, "storageBucket");
        unmVar.b(this.g, "projectId");
        return unmVar.toString();
    }
}
