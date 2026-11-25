package defpackage;

import io.netty.handler.codec.http.HttpConstants;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class lv50 {
    public String a;
    public boolean b;
    public boolean c;
    public byte d;
    public short e;
    public byte f;

    public final mv50 a() {
        String str;
        if (this.f == 63 && (str = this.a) != null) {
            return new mv50(this.d, this.e, str, this.b, this.c);
        }
        StringBuilder sb = new StringBuilder();
        if (this.a == null) {
            sb.append(" clientVersion");
        }
        if ((this.f & 1) == 0) {
            sb.append(" shouldGetAdvertisingId");
        }
        if ((this.f & 2) == 0) {
            sb.append(" isGooglePlayServicesAvailable");
        }
        if ((this.f & 4) == 0) {
            sb.append(" enableQuerySignalsTimeout");
        }
        if ((this.f & 8) == 0) {
            sb.append(" querySignalsTimeoutMs");
        }
        if ((this.f & 16) == 0) {
            sb.append(" enableQuerySignalsCache");
        }
        if ((this.f & HttpConstants.SP) == 0) {
            sb.append(" querySignalsCacheTtlSeconds");
        }
        k530.f("Missing required properties:".concat(sb.toString()));
        return null;
    }
}
