package bo.p000app;

import com.braze.support.BrazeLogger;
import defpackage.unh;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
@Metadata(bv = {}, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u001b\b\u0007\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\u0010\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u0010\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\u000e"}, d2 = {"Lbo/app/t0;", "Lbo/app/m2;", "Lbo/app/l2;", "request", "", "c", "b", "a", "Lbo/app/g2;", "internalEventPublisher", "", "shouldStoreMockedHistory", "<init>", "(Lbo/app/g2;Z)V", "android-sdk-base_release"}, k = 1, mv = {1, 6, 0})
public final class t0 implements m2 {
    private final g2 a;
    private boolean b;
    private final List<z1> c;

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(bv = {}, d1 = {"\u0000\b\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "a", "()Ljava/lang/String;"}, k = 3, mv = {1, 6, 0})
    public static final class a extends unh implements Function0<String> {
        public static final a b = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return "Short circuiting execution of network request and immediately marking it as succeeded.";
        }
    }

    public t0(g2 g2Var, boolean z) {
        g2Var.getClass();
        this.a = g2Var;
        this.b = z;
        this.c = new ArrayList();
    }

    private final void c(l2 request) {
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, this, (BrazeLogger.Priority) null, (Throwable) null, a.b, 3, (Object) null);
        g2 g2Var = this.a;
        request.a(g2Var, g2Var, (d) null);
        request.b(this.a);
        if (request instanceof z1) {
            this.a.a(new s0((z1) request), (Class<s0>) s0.class);
        }
    }

    @Override // bo.p000app.m2
    public void a(l2 request) {
        request.getClass();
        c(request);
    }

    @Override // bo.p000app.m2
    public void b(l2 request) {
        request.getClass();
        c(request);
    }
}
