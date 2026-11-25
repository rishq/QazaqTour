package defpackage;

import java.util.ArrayList;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class hx60 implements lg60 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ String c;
    public final /* synthetic */ ArrayList d;
    public final /* synthetic */ ax60 e;

    public /* synthetic */ hx60(ax60 ax60Var, String str, ArrayList arrayList, byte b) {
        this.b = b;
        this.c = str;
        this.d = arrayList;
        this.e = ax60Var;
    }

    @Override // defpackage.lg60
    public final void i(String str, int i, Throwable th, byte[] bArr, Map map) {
        switch (this.b) {
            case 0:
                this.e.B(true, i, th, bArr, this.c, this.d);
                break;
            default:
                this.e.B(true, i, th, bArr, this.c, this.d);
                break;
        }
    }
}
