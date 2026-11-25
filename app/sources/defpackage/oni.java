package defpackage;

import com.qazaqtour.model.rpc.response.BaseResponse;
import com.qazaqtour.model.rpc.response.UserListCollectionResponse;
import com.qazaqtour.model.rpc.response.UserListDeleteResponse;
import com.qazaqtour.model.rpc.response.UserListItemCollectionResponse;
import com.qazaqtour.model.rpc.response.UserListItemDeleteResponse;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class oni implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ wni c;

    public /* synthetic */ oni(wni wniVar, byte b) {
        this.b = b;
        this.c = wniVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        byte b = this.b;
        wni wniVar = this.c;
        Throwable th = (Throwable) obj;
        switch (b) {
            case 0:
                th.getClass();
                gzx gzxVar = wniVar.r;
                gzxVar.getClass();
                return cn3.E(th, gzxVar.a, UserListCollectionResponse.class);
            case 1:
                th.getClass();
                gzx gzxVar2 = wniVar.r;
                gzxVar2.getClass();
                return cn3.E(th, gzxVar2.a, UserListItemDeleteResponse.class);
            case 2:
                th.getClass();
                gzx gzxVar3 = wniVar.r;
                gzxVar3.getClass();
                return cn3.E(th, gzxVar3.a, UserListItemCollectionResponse.class);
            case 3:
                th.getClass();
                gzx gzxVar4 = wniVar.r;
                gzxVar4.getClass();
                return cn3.E(th, gzxVar4.a, BaseResponse.class);
            case 4:
                th.getClass();
                gzx gzxVar5 = wniVar.r;
                gzxVar5.getClass();
                return cn3.E(th, gzxVar5.a, UserListDeleteResponse.class);
            default:
                th.getClass();
                gzx gzxVar6 = wniVar.r;
                gzxVar6.getClass();
                return cn3.E(th, gzxVar6.a, UserListDeleteResponse.class);
        }
    }
}
