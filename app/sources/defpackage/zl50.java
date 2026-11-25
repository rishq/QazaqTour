package defpackage;

import android.os.Bundle;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class zl50 implements nm50 {
    public final String a;
    public final Integer b;
    public final String c;
    public final String d;
    public final String e;
    public final String f;

    public zl50(String str, Integer num, String str2, String str3, String str4, String str5) {
        this.a = str;
        this.b = num;
        this.c = str2;
        this.d = str3;
        this.e = str4;
        this.f = str5;
    }

    @Override // defpackage.nm50
    public final /* bridge */ /* synthetic */ void a(Object obj) {
        Bundle bundle = ((k050) obj).b;
        iq50.c("pn", this.a, bundle);
        iq50.c("dl", this.d, bundle);
    }

    @Override // defpackage.nm50
    public final /* bridge */ /* synthetic */ void c(Object obj) {
        Bundle bundle = ((k050) obj).a;
        iq50.c("pn", this.a, bundle);
        Integer num = this.b;
        if (num != null) {
            bundle.putInt("vc", num.intValue());
        }
        iq50.c("vnm", this.c, bundle);
        iq50.c("dl", this.d, bundle);
        iq50.c("ins_pn", this.e, bundle);
        iq50.c("ini_pn", this.f, bundle);
    }
}
