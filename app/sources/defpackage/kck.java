package defpackage;

import com.alltrails.alltrails.StartActivity;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class kck implements wb {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;

    public /* synthetic */ kck(Object obj, byte b) {
        this.b = b;
        this.c = obj;
    }

    @Override // defpackage.wb
    public final void run() {
        byte b = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                ((ihn) obj).a();
                break;
            default:
                int i = StartActivity.K1;
                ((StartActivity) obj).J().c(qq1.AppStart);
                break;
        }
    }
}
