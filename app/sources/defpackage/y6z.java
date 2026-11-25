package defpackage;

import android.adservices.topics.GetTopicsRequest;
import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class y6z extends b7z {
    public final /* synthetic */ byte c;

    /* JADX WARN: Illegal instructions before constructor call */
    public y6z(Context context, byte b) {
        this.c = b;
        switch (b) {
            case 1:
                Object systemService = context.getSystemService((Class<Object>) gww.i());
                systemService.getClass();
                super(gww.d(systemService));
                break;
            default:
                Object systemService2 = context.getSystemService((Class<Object>) gww.i());
                systemService2.getClass();
                super(gww.d(systemService2));
                break;
        }
    }

    @Override // defpackage.b7z
    public GetTopicsRequest O(lxe lxeVar) {
        switch (this.c) {
            case 1:
                lxeVar.getClass();
                GetTopicsRequest getTopicsRequestBuild = q61.a().setAdsSdkName("com.google.android.gms.ads").setShouldRecordObservation(lxeVar.a).build();
                getTopicsRequestBuild.getClass();
                return getTopicsRequestBuild;
            default:
                return super.O(lxeVar);
        }
    }
}
