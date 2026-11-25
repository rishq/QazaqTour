package defpackage;

import android.text.TextUtils;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class wuc {
    public final String a;
    public final String b;

    public wuc(String str, String str2) {
        str.getClass();
        str2.getClass();
        this.a = str;
        this.b = str2;
    }

    public static wuc c(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            k530.l("Name is null or empty");
            return null;
        }
        if (!TextUtils.isEmpty(str2)) {
            return new wuc(str, str2, false);
        }
        k530.l("Version is null or empty");
        return null;
    }

    public String a() {
        return this.a;
    }

    public String b() {
        return this.b;
    }

    public /* synthetic */ wuc(String str, String str2, boolean z) {
        this.a = str;
        this.b = str2;
    }
}
