package defpackage;

import java.io.Serializable;
import java.util.Collections;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class pnk implements r96 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Serializable d;

    public /* synthetic */ pnk(Object obj, Serializable serializable, byte b) {
        this.b = b;
        this.c = obj;
        this.d = serializable;
    }

    @Override // defpackage.r96
    public final void accept(Object obj) {
        byte b = this.b;
        Serializable serializable = this.d;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                qnk qnkVar = (qnk) obj2;
                Throwable th = (Throwable) obj;
                qnkVar.h.a().e(qnk.q, "Error in sync", th, Collections.EMPTY_MAP, Collections.EMPTY_SET);
                qnkVar.A(th);
                ((ihn) serializable).b(th);
                break;
            default:
                y.b((String) obj2, (String) serializable, (Throwable) obj);
                break;
        }
    }
}
