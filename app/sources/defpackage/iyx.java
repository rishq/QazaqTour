package defpackage;

import com.alltrails.alltrails.apiclient.IAllTrailsService;
import com.alltrails.model.rpc.request.UpdateProfileRequest;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class iyx implements hyx {
    public final IAllTrailsService a;

    public iyx(IAllTrailsService iAllTrailsService) {
        iAllTrailsService.getClass();
        this.a = iAllTrailsService;
    }

    public final qgn a(long j) {
        return this.a.deleteTrailPhotoByRemoteId(j, syx.a);
    }

    public final xd5 b(long j) {
        return this.a.regenerateStaticMap(j, null, syx.a);
    }

    public final qgn c(UpdateProfileRequest updateProfileRequest) {
        return this.a.updateProfile(updateProfileRequest, syx.a);
    }

    public final qgn d(long j, String str, String str2, String str3) {
        str.getClass();
        return this.a.updateTrailPhotoByRemoteId(j, str, str2, str3, syx.a);
    }
}
