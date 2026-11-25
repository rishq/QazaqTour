package defpackage;

import android.content.res.Resources;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class a30 extends ts3 {
    public final boolean a;
    public final /* synthetic */ byte b;

    public a30(Resources resources, String str, boolean z, byte b) {
        this.b = b;
        resources.getClass();
        str.getClass();
        this.a = z;
    }

    @Override // defpackage.ts3
    public final long a() {
        switch (this.b) {
            case 0:
                return this.a ? 10000L : 9000L;
            case 1:
                return 2000L;
            case 2:
                return 10000L;
            default:
                return ((long) (this.a ? 4 : 1)) * 10000;
        }
    }
}
