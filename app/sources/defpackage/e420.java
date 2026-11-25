package defpackage;

import bo.p000app.e6;
import bo.p000app.x2;
import java.util.Comparator;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class e420 implements Comparator {
    public final /* synthetic */ byte b;

    public /* synthetic */ e420(byte b) {
        this.b = b;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.b) {
            case 0:
                pd00 pd00Var = (pd00) obj;
                pd00 pd00Var2 = (pd00) obj2;
                if (pd00Var.getMetadata() != null && pd00Var2.getMetadata() != null) {
                    long jC = hyg.c(pd00Var.getMetadata().getCreatedAt());
                    long jC2 = hyg.c(pd00Var2.getMetadata().getCreatedAt());
                    if (jC != jC2) {
                        return jC > jC2 ? -1 : 1;
                    }
                }
                return 0;
            case 1:
                return Integer.compare(((w130) obj).a.b, ((w130) obj2).a.b);
            case 2:
                return Long.compare(((v130) obj).b, ((v130) obj2).b);
            default:
                return e6.a((x2) obj, (x2) obj2);
        }
    }
}
