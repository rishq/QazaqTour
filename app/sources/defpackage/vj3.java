package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class vj3 {
    public final /* synthetic */ byte a;
    public long b;
    public long c;

    public /* synthetic */ vj3(byte b) {
        this.a = b;
        this.b = -9223372036854775807L;
        this.c = -9223372036854775807L;
    }

    public String toString() {
        switch (this.a) {
            case 2:
                return this.b + "/" + this.c;
            default:
                return super.toString();
        }
    }

    public /* synthetic */ vj3(byte b, long j, long j2) {
        this.a = b;
        this.b = j;
        this.c = j2;
    }

    public vj3(long j, int i, long j2) {
        this.a = (byte) 1;
        this.b = j;
        this.c = j2;
    }
}
