package defpackage;

import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class nzz implements Function1 {
    public final /* synthetic */ byte b = 1;
    public final /* synthetic */ fet c;
    public final /* synthetic */ tnt d;

    public /* synthetic */ nzz(fet fetVar, tnt tntVar) {
        this.c = fetVar;
        this.d = tntVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        byte b = this.b;
        tnt tntVar = this.d;
        fet fetVar = this.c;
        byte b2 = 1;
        switch (b) {
            case 0:
                fet fetVar2 = (fet) obj;
                fetVar2.getClass();
                ast astVar = (ast) tntVar.b;
                astVar.getClass();
                return new qin(new rew(new tr8(astVar, fetVar2, null, false, (byte) 2), (byte) 0).l(tvu.a).m(), new s3x(new mzz(fetVar, (byte) 1), (byte) 29), (byte) 2);
            default:
                b40 b40Var = (b40) obj;
                b40Var.getClass();
                b40Var.setRating(fetVar.getRating());
                b40Var.setReviewComment(fetVar.getComment());
                b40Var.setActivity(fetVar.getActivity());
                b40Var.setObstacles(fetVar.getObstacles());
                b40Var.setMarkedForSync(true);
                b40Var.getMetadata().setUpdatedAt(hyg.a());
                sfk sfkVar = (sfk) tntVar.c;
                sfkVar.getClass();
                return new vf3(new afk(b40Var, sfkVar, b2), (byte) 2);
        }
    }

    public /* synthetic */ nzz(tnt tntVar, fet fetVar) {
        this.d = tntVar;
        this.c = fetVar;
    }
}
