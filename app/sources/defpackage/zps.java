package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class zps {
    public iys a;
    public iys b;
    public tpi c;
    public short d;

    public final aqs a() {
        cn1.o("Must set register function", this.a != null);
        cn1.o("Must set unregister function", this.b != null);
        cn1.o("Must set holder", this.c != null);
        rpi rpiVar = this.c.b;
        cn1.y(rpiVar, "Key must not be null");
        return new aqs(new un30(this, this.c, this.d), new vn30(this, rpiVar));
    }
}
