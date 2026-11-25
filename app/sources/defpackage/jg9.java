package defpackage;

import android.util.Log;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class jg9 implements a350 {
    public final String b;
    public final String c;

    public /* synthetic */ jg9(String str, String str2) {
        this.b = str;
        this.c = str2;
    }

    @Override // defpackage.a350
    /* JADX INFO: renamed from: a */
    public void mo404a(Object obj) {
        ((dn1) obj).y(this.b, this.c);
    }

    public ms3 b() {
        String str = this.b;
        if (str != null) {
            return ss3.p(str);
        }
        Log.e("CCL", "DimensionDescription: Null value & symbol for " + this.c + ". Using WrapContent.");
        return ss3.p("wrap");
    }
}
