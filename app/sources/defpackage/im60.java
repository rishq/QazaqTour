package defpackage;

import android.net.Uri;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public abstract class im60 {
    public static final j52 a = new j52(0);

    public static synchronized Uri a(String str) {
        Uri uri;
        j52 j52Var = a;
        uri = (Uri) j52Var.get(str);
        if (uri == null) {
            uri = Uri.parse("content://com.google.android.gms.phenotype/" + Uri.encode(str));
            j52Var.put(str, uri);
        }
        return uri;
    }
}
