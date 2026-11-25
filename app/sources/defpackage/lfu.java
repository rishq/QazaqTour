package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class lfu implements mfu {
    public static final lfu b = new lfu(0);
    public static final lfu c = new lfu(1);
    public final /* synthetic */ byte a;

    public /* synthetic */ lfu(byte b2) {
        this.a = b2;
    }

    @Override // defpackage.mfu
    public final String a() {
        switch (this.a) {
            case 0:
                return "NOT NULL";
            default:
                return "PRIMARY KEY";
        }
    }
}
