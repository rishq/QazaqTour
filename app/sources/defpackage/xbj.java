package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class xbj extends acj implements w6n {
    public volatile dgn e;
    public final /* synthetic */ c1 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xbj(fcj fcjVar, e6 e6Var, c1 c1Var) {
        super(fcjVar, e6Var);
        this.f = c1Var;
        this.e = null;
    }

    public static /* synthetic */ void c(int i) {
        String str = i != 2 ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[i != 2 ? 2 : 3];
        if (i != 2) {
            objArr[0] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$5";
        } else {
            objArr[0] = "value";
        }
        if (i != 2) {
            objArr[1] = "recursionDetected";
        } else {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$5";
        }
        if (i == 2) {
            objArr[2] = "doPostCompute";
        }
        String str2 = String.format(str, objArr);
        if (i == 2) {
            throw new IllegalArgumentException(str2);
        }
    }

    @Override // defpackage.acj
    public final void a(Object obj) {
        this.e = new dgn(obj);
        try {
            if (obj == null) {
                c(2);
                throw null;
            }
            this.f.invoke(obj);
            this.e = null;
        } catch (Throwable th) {
            this.e = null;
            throw th;
        }
    }

    @Override // defpackage.acj
    public final ecj b(boolean z) {
        return ecj.e(f6.c.invoke(Boolean.valueOf(z)));
    }

    @Override // defpackage.acj, kotlin.jvm.functions.Function0
    public final Object invoke() {
        dgn dgnVar = this.e;
        Object objInvoke = (dgnVar == null || !dgnVar.s()) ? super.invoke() : dgnVar.r();
        if (objInvoke != null) {
            return objInvoke;
        }
        throw new IllegalStateException(String.format("@NotNull method %s.%s must not return null", "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$LockBasedNotNullLazyValueWithPostCompute", "invoke"));
    }
}
