package defpackage;

import com.qazaqtour.model.rpc.response.BaseResponse;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class he00 implements x3e {
    public final /* synthetic */ byte b;
    public final /* synthetic */ je00 c;

    public /* synthetic */ he00(je00 je00Var, byte b) {
        this.b = b;
        this.c = je00Var;
    }

    @Override // defpackage.x3e
    public Object apply(Object obj) {
        byte b = this.b;
        je00 je00Var = this.c;
        Throwable th = (Throwable) obj;
        switch (b) {
            case 0:
                break;
        }
        return je00Var.q.a(th, BaseResponse.class);
    }
}
