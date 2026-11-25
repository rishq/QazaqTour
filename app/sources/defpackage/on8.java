package defpackage;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class on8 implements oyq {
    public final /* synthetic */ byte b;

    @Override // defpackage.oyq
    public final boolean apply(Object obj) {
        switch (this.b) {
            case 0:
                return ((Map.Entry) obj).getKey() != null;
            case 1:
                return ((String) obj) != null;
            default:
                txg txgVar = (txg) obj;
                return txgVar.b.equals("com.apple.iTunes") && txgVar.c.equals("iTunSMPB");
        }
    }
}
