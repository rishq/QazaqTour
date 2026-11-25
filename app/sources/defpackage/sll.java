package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class sll implements rsv {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;

    public /* synthetic */ sll(Object obj, byte b) {
        this.b = b;
        this.c = obj;
    }

    @Override // defpackage.rsv
    public final void a() {
        byte b = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                ((tll) obj).d();
                break;
            default:
                u6a u6aVar = (u6a) ((zs5) ((bal) obj).o()).q.e.getValue();
                ArrayList arrayListA = u6aVar.a();
                u6aVar.e = k9i.a(u6aVar.d);
                u6aVar.d = ((Number) u6aVar.a.invoke()).intValue();
                u6aVar.c = arrayListA;
                u6aVar.f.clear();
                break;
        }
    }
}
