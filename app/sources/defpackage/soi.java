package defpackage;

import com.qazaqtour.model.rpc.response.UserListCollectionResponse;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class soi implements Function1 {
    public final /* synthetic */ byte b = 0;
    public final /* synthetic */ hvp c;
    public final /* synthetic */ ihn d;
    public final /* synthetic */ jpi e;
    public final /* synthetic */ long f;

    public /* synthetic */ soi(long j, jpi jpiVar, ihn ihnVar, hvp hvpVar) {
        this.f = j;
        this.e = jpiVar;
        this.d = ihnVar;
        this.c = hvpVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        byte b = this.b;
        long j = this.f;
        jpi jpiVar = this.e;
        ihn ihnVar = this.d;
        hvp hvpVar = this.c;
        switch (b) {
            case 0:
                Throwable th = (Throwable) obj;
                th.getClass();
                y.b("ListWorker", "Error retrieving items list " + j, th);
                jpiVar.W();
                ihnVar.a();
                hvpVar.b("");
                return Unit.a;
            case 1:
                UserListCollectionResponse userListCollectionResponse = (UserListCollectionResponse) obj;
                hvpVar.e("Network request complete");
                if (userListCollectionResponse != UserListCollectionResponse.NONE && userListCollectionResponse.getUserLists() != null) {
                    List<UserListCollectionResponse.NetworkUserList> userLists = userListCollectionResponse.getUserLists();
                    userLists.getClass();
                    jpiVar.getClass();
                    Object objD = new qin(qgn.t(userLists), new api(new jc8(j, (byte) 18), (byte) 3), (byte) 0).I().d();
                    objD.getClass();
                    ihnVar.c((List) objD);
                }
                hvpVar.b("");
                ihnVar.a();
                return Unit.a;
            default:
                UserListCollectionResponse userListCollectionResponse2 = (UserListCollectionResponse) obj;
                hvpVar.e("Network request complete");
                List<UserListCollectionResponse.NetworkUserList> userLists2 = userListCollectionResponse2.getUserLists();
                UserListCollectionResponse.NetworkUserList networkUserList = userLists2 != null ? (UserListCollectionResponse.NetworkUserList) CollectionsKt.firstOrNull(userLists2) : null;
                UserListCollectionResponse userListCollectionResponse3 = UserListCollectionResponse.NONE;
                long j2 = this.f;
                if (userListCollectionResponse2 != userListCollectionResponse3 && networkUserList != null) {
                    jpi jpiVar2 = this.e;
                    jpiVar2.p0(ihnVar, userListCollectionResponse2);
                    uoi uoiVar = new uoi(j2, networkUserList.user.getRemoteId(), jpiVar2);
                    try {
                        ihn ihnVar2 = new ihn(szr.w("ListWorker"));
                        try {
                            uoiVar.f(ihnVar2);
                        } catch (Throwable th2) {
                            hvo.K(th2);
                            ihnVar2.b(th2);
                        }
                        ihnVar.a();
                    } catch (NullPointerException e) {
                        throw e;
                    } catch (Throwable th3) {
                        hvo.K(th3);
                        eo1.E(th3);
                        NullPointerException nullPointerException = new NullPointerException("Actually not, but can't throw other exceptions due to RS");
                        nullPointerException.initCause(th3);
                        throw nullPointerException;
                    }
                    break;
                } else {
                    ihnVar.d(new RuntimeException("Unable to retrieve list - " + j2 + " - " + userListCollectionResponse2));
                }
                hvpVar.b("");
                return Unit.a;
        }
    }

    public /* synthetic */ soi(hvp hvpVar, jpi jpiVar, ihn ihnVar, long j) {
        this.c = hvpVar;
        this.e = jpiVar;
        this.d = ihnVar;
        this.f = j;
    }

    public /* synthetic */ soi(hvp hvpVar, ihn ihnVar, jpi jpiVar, long j) {
        this.c = hvpVar;
        this.d = ihnVar;
        this.e = jpiVar;
        this.f = j;
    }
}
