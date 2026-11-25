package defpackage;

import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class yfn implements pe5 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ bgn c;
    public final /* synthetic */ LinkedHashMap d;

    public /* synthetic */ yfn(bgn bgnVar, LinkedHashMap linkedHashMap, byte b) {
        this.b = b;
        this.c = bgnVar;
        this.d = linkedHashMap;
    }

    @Override // defpackage.pe5
    public final void d(ee5 ee5Var) {
        byte b = this.b;
        LinkedHashMap linkedHashMap = this.d;
        bgn bgnVar = this.c;
        switch (b) {
            case 0:
                jq6.m0(bgnVar.a(false).E(bgnVar.c).q(new zfn(new s2n((byte) 3), (byte) 0)), new moi(new e49(linkedHashMap, (byte) 2), (byte) 26), cn1.g, cn1.e);
                ee5Var.a();
                break;
            default:
                jq6.m0(bgnVar.a(false).E(bgnVar.c).q(new zfn(new s2n((byte) 3), (byte) 2)), new moi(new e49(linkedHashMap, (byte) 3), (byte) 29), cn1.g, cn1.e);
                ee5Var.a();
                break;
        }
    }
}
