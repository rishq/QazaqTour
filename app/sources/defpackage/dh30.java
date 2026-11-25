package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class dh30 extends ri30 {
    public final hm30 c;
    public final hey d;
    public final /* synthetic */ fh30 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dh30(fh30 fh30Var, hey heyVar) {
        super((byte) 0);
        this.e = fh30Var;
        attachInterface(this, "com.google.android.play.core.integrity.protocol.IIntegrityServiceCallback");
        this.c = new hm30("OnRequestIntegrityTokenCallback");
        this.d = heyVar;
    }
}
