package defpackage;

import java.lang.annotation.Annotation;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00000\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rHÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lup4;", "Lwp4;", "<init>", "()V", "Legh;", "serializer", "()Legh;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "QazaqTour.infra:infra-network-model"}, k = 1, mv = {2, 4, 0}, xi = 48)
@lmv
public final /* data */ class up4 implements wp4 {
    public static final up4 INSTANCE = new up4();
    private static final /* synthetic */ xvh $cachedSerializer$delegate = myh.a(f2i.PUBLICATION, new te4(3));

    private up4() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ egh _init_$_anonymous_() {
        return new mgn("show-generic-upsell", INSTANCE, new Annotation[]{new qp4.a.C0094a("action")});
    }

    private final /* synthetic */ egh get$cachedSerializer() {
        return (egh) $cachedSerializer$delegate.getValue();
    }

    public boolean equals(Object other) {
        return this == other || (other instanceof up4);
    }

    public int hashCode() {
        return 405349907;
    }

    public final egh serializer() {
        return get$cachedSerializer();
    }

    public String toString() {
        return "ShowGenericUpsell";
    }
}
