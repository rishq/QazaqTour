package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class slj implements wlj {
    public final /* synthetic */ ylj a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;

    public /* synthetic */ slj(ylj yljVar, int i, int i2) {
        this.a = yljVar;
        this.b = i;
        this.c = i2;
    }

    @Override // defpackage.wlj
    public final void run() {
        ylj yljVar = this.a;
        elj eljVar = yljVar.b;
        int i = this.b;
        int i2 = this.c;
        if (eljVar == null) {
            yljVar.h.add(new slj(yljVar, i, i2));
        } else {
            yljVar.c.i(i, i2 + 0.99f);
        }
    }
}
