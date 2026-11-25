package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class rlj implements wlj {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ylj b;
    public final /* synthetic */ float c;

    public /* synthetic */ rlj(ylj yljVar, float f, byte b) {
        this.a = b;
        this.b = yljVar;
        this.c = f;
    }

    @Override // defpackage.wlj
    public final void run() {
        byte b = this.a;
        float f = this.c;
        ylj yljVar = this.b;
        switch (b) {
            case 0:
                elj eljVar = yljVar.b;
                if (eljVar != null) {
                    lmj lmjVar = yljVar.c;
                    lmjVar.i(lmjVar.k, t4l.f(eljVar.l, eljVar.m, f));
                } else {
                    yljVar.h.add(new rlj(yljVar, f, (byte) 0));
                }
                break;
            default:
                elj eljVar2 = yljVar.b;
                if (eljVar2 != null) {
                    yljVar.u((int) t4l.f(eljVar2.l, eljVar2.m, f));
                } else {
                    yljVar.h.add(new rlj(yljVar, f, (byte) 1));
                }
                break;
        }
    }
}
