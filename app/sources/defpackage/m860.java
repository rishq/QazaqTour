package defpackage;

import android.net.Uri;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class m860 implements a350 {
    public static final m860 d;
    public static final m860 e;
    public static final m860 f;
    public final /* synthetic */ byte b;
    public String c;

    static {
        byte b = 0;
        d = new m860("TINK", b);
        e = new m860("CRUNCHY", b);
        f = new m860("NO_PREFIX", b);
    }

    public m860() {
        this.b = (byte) 2;
        this.c = (String) cd2.o.e();
    }

    @Override // defpackage.a350
    /* JADX INFO: renamed from: a */
    public void mo404a(Object obj) {
        ((s450) obj).b(this.c);
    }

    public String b(Map map) {
        Uri.Builder builderBuildUpon = Uri.parse(this.c).buildUpon();
        for (Map.Entry entry : map.entrySet()) {
            builderBuildUpon.appendQueryParameter((String) entry.getKey(), (String) entry.getValue());
        }
        return builderBuildUpon.build().toString();
    }

    public String toString() {
        switch (this.b) {
            case 0:
                return this.c;
            default:
                return super.toString();
        }
    }

    public /* synthetic */ m860(String str, byte b) {
        this.b = b;
        this.c = str;
    }
}
