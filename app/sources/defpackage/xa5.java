package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class xa5 implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Integer c;
    public final /* synthetic */ String d;
    public final /* synthetic */ long e;

    public /* synthetic */ xa5(Integer num, String str, long j, byte b) {
        this.b = b;
        this.c = num;
        this.d = str;
        this.e = j;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) throws Exception {
        byte b = this.b;
        long j = this.e;
        String str = this.d;
        Integer num = this.c;
        ofu ofuVar = (ofu) obj;
        switch (b) {
            case 0:
                ofuVar.getClass();
                ufu ufuVarI1 = ofuVar.i1("\n                UPDATE table_reviews\n                SET upvote_count = ?,\n                    current_user_vote_type = ?\n                WHERE canonical_id = ?\n            ");
                try {
                    if (num == null) {
                        ufuVarI1.t(1);
                    } else {
                        ufuVarI1.p(1, num.intValue());
                    }
                    if (str == null) {
                        ufuVarI1.t(2);
                    } else {
                        ufuVarI1.I(2, str);
                    }
                    ufuVarI1.p(3, j);
                    ufuVarI1.g1();
                    ufuVarI1.close();
                    return Unit.a;
                } catch (Throwable th) {
                    ufuVarI1.close();
                    throw th;
                }
            default:
                ofuVar.getClass();
                ufu ufuVarI2 = ofuVar.i1("\n                UPDATE table_reviews\n                SET upvote_count = ?,\n                    current_user_vote_type = ?\n                WHERE canonical_id = ?\n            ");
                try {
                    if (num == null) {
                        ufuVarI2.t(1);
                    } else {
                        ufuVarI2.p(1, num.intValue());
                    }
                    if (str == null) {
                        ufuVarI2.t(2);
                    } else {
                        ufuVarI2.I(2, str);
                    }
                    ufuVarI2.p(3, j);
                    ufuVarI2.g1();
                    ufuVarI2.close();
                    return Unit.a;
                } catch (Throwable th2) {
                    ufuVarI2.close();
                    throw th2;
                }
        }
    }
}
