package defpackage;

import com.alltrails.alltrails.apiclient.IAllTrailsService;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class m520 extends efu {
    public final long b;
    public final ast c;

    public m520(long j, ast astVar) {
        this.b = j;
        this.c = astVar;
    }

    @Override // defpackage.w1p
    public final Object a(x1p x1pVar) {
        x1pVar.getClass();
        return null;
    }

    @Override // defpackage.efu
    public final ddw e(r1p r1pVar) {
        gfw gfwVarL;
        r1pVar.getClass();
        boolean z = r1pVar.a() == null;
        String str = (String) r1pVar.a();
        IAllTrailsService iAllTrailsService = this.c.t;
        long j = this.b;
        if (str == null) {
            ddw<k520> userReviewsFirstPage = iAllTrailsService.getUserReviewsFirstPage(j);
            b7s b7sVar = new b7s(new fmt((byte) 2), (byte) 15);
            userReviewsFirstPage.getClass();
            gfwVarL = new tew(userReviewsFirstPage, b7sVar, (byte) 0).l(tvu.a);
        } else {
            ddw<k520> userReviewsPaged = iAllTrailsService.getUserReviewsPaged(j, str);
            b7s b7sVar2 = new b7s(new fmt((byte) 3), (byte) 16);
            userReviewsPaged.getClass();
            gfwVarL = new tew(userReviewsPaged, b7sVar2, (byte) 0).l(tvu.a);
        }
        return new xe5(new bfw(gfwVarL, new ozz(new vj2(z, (byte) 17), (byte) 29), (byte) 1), new vaz((byte) 18), null, (byte) 1);
    }
}
