package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class jk50 implements nm50 {
    public final /* synthetic */ byte a;
    public final ArrayList b;

    public /* synthetic */ jk50(ArrayList arrayList, byte b) {
        this.a = b;
        this.b = arrayList;
    }

    @Override // defpackage.nm50
    public final /* synthetic */ void a(Object obj) {
        switch (this.a) {
            case 0:
                ((k050) obj).b.putStringArrayList("ad_types", this.b);
                break;
        }
    }

    @Override // defpackage.nm50
    public final /* bridge */ /* synthetic */ void c(Object obj) {
        byte b = this.a;
        ArrayList<String> arrayList = this.b;
        switch (b) {
            case 0:
                ((k050) obj).a.putStringArrayList("ad_types", arrayList);
                break;
            default:
                iq50.d(((k050) obj).a, "android_permissions", arrayList);
                break;
        }
    }

    private final /* synthetic */ void b(Object obj) {
    }
}
