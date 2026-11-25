package defpackage;

import io.ktor.utils.io.ByteChannelKt;
import io.netty.handler.codec.http.HttpConstants;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class vir implements zqk {
    public final a98 a;
    public final wco b;
    public final xp30 c;
    public final pv5 d;
    public final int e;

    public vir(a98 a98Var, zm8 zm8Var) {
        wco wcoVar = new wco(zm8Var, HttpConstants.CR);
        xp30 xp30Var = new xp30((byte) 18);
        pv5 pv5Var = new pv5();
        this.a = a98Var;
        this.b = wcoVar;
        this.c = xp30Var;
        this.d = pv5Var;
        this.e = ByteChannelKt.CHANNEL_MAX_SIZE;
    }

    @Override // defpackage.zqk
    public final d53 c(hqk hqkVar) {
        hqkVar.b.getClass();
        return new wir(hqkVar, this.a, this.b, this.c.p(hqkVar), this.d, this.e, null);
    }
}
