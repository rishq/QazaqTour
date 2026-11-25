package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class op50 extends ri30 {
    public final x860 c;
    public final hey d;
    public final /* synthetic */ q560 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public op50(q560 q560Var, hey heyVar) {
        super((byte) 3);
        this.e = q560Var;
        attachInterface(this, "com.google.android.play.agesignals.protocol.IAgeSignalsServiceCallback");
        this.c = new x860("OnCheckAgeSignalsCallback", (byte) 4);
        this.d = heyVar;
    }
}
