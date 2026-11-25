package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class w2b {
    public final gbz a;
    public final int[] b;

    public w2b(gbz gbzVar, int... iArr) {
        if (iArr.length == 0) {
            sm30.u("ETSDefinition", "Empty tracks are not allowed", new IllegalArgumentException());
        }
        this.a = gbzVar;
        this.b = iArr;
    }
}
