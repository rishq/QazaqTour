package defpackage;

import com.alltrails.model.rpc.ErrorCollection;
import com.alltrails.model.rpc.response.ProfilePhotoCollectionResponse;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class wm2 implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ hvp c;
    public final /* synthetic */ ihn d;

    public /* synthetic */ wm2(ihn ihnVar, hvp hvpVar, byte b) {
        this.b = b;
        this.d = ihnVar;
        this.c = hvpVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        byte b = this.b;
        hvp hvpVar = this.c;
        ihn ihnVar = this.d;
        switch (b) {
            case 0:
                Throwable th = (Throwable) obj;
                th.getClass();
                hvpVar.c("Error authenticating", th instanceof Exception ? (Exception) th : null);
                ihnVar.b(new an2(new ErrorCollection()));
                break;
            case 1:
                Throwable th2 = (Throwable) obj;
                th2.getClass();
                hvpVar.c("Error authenticating", th2 instanceof Exception ? (Exception) th2 : null);
                ihnVar.b(new an2(new ErrorCollection()));
                break;
            case 2:
                Throwable th3 = (Throwable) obj;
                th3.getClass();
                hvpVar.c("Error authenticating", th3 instanceof Exception ? (Exception) th3 : null);
                ihnVar.b(new an2(new ErrorCollection()));
                break;
            case 3:
                Throwable th4 = (Throwable) obj;
                th4.getClass();
                hvpVar.c("Error authenticating", th4 instanceof Exception ? (Exception) th4 : null);
                ihnVar.b(new an2(new ErrorCollection()));
                break;
            case 4:
                Throwable th5 = (Throwable) obj;
                th5.getClass();
                ihnVar.b(th5);
                hvpVar.b("");
                break;
            default:
                ProfilePhotoCollectionResponse profilePhotoCollectionResponse = (ProfilePhotoCollectionResponse) obj;
                if (profilePhotoCollectionResponse != null && profilePhotoCollectionResponse.getPhotos() != null) {
                    List<odr> photos = profilePhotoCollectionResponse.getPhotos();
                    photos.getClass();
                    if (!photos.isEmpty()) {
                        ihnVar.c(profilePhotoCollectionResponse.getPhotos().get(0));
                        hvpVar.e("Photo emitted");
                    }
                }
                hvpVar.b("");
                ihnVar.a();
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ wm2(hvp hvpVar, ihn ihnVar, byte b) {
        this.b = b;
        this.c = hvpVar;
        this.d = ihnVar;
    }
}
