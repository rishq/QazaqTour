package defpackage;

import android.os.Bundle;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class jm50 implements nm50 {
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final Long e;

    public jm50(String str, Long l, String str2, String str3, String str4) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = l;
    }

    @Override // defpackage.nm50
    public final /* bridge */ /* synthetic */ void a(Object obj) {
        iq50.c("fbs_aeid", this.c, ((k050) obj).b);
    }

    @Override // defpackage.nm50
    public final /* bridge */ /* synthetic */ void c(Object obj) {
        Bundle bundle = ((k050) obj).a;
        iq50.c("gmp_app_id", this.a, bundle);
        iq50.c("fbs_aiid", this.b, bundle);
        iq50.c("fbs_aeid", this.c, bundle);
        iq50.c("apm_id_origin", this.d, bundle);
        Long l = this.e;
        if (l != null) {
            bundle.putLong("sai_timeout", l.longValue());
        }
    }
}
