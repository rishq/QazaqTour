package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class v9a implements ztr {
    public static final v9a INSTANCE;
    public static final v9a NEVER;
    public static final /* synthetic */ v9a[] b;

    static {
        v9a v9aVar = new v9a("INSTANCE", 0);
        INSTANCE = v9aVar;
        v9a v9aVar2 = new v9a("NEVER", 1);
        NEVER = v9aVar2;
        b = new v9a[]{v9aVar, v9aVar2};
    }

    public static void complete(mzn mznVar) {
        mznVar.c(INSTANCE);
        mznVar.a();
    }

    public static void error(Throwable th, mzn mznVar) {
        mznVar.c(INSTANCE);
        mznVar.onError(th);
    }

    public static v9a valueOf(String str) {
        return (v9a) Enum.valueOf(v9a.class, str);
    }

    public static v9a[] values() {
        return (v9a[]) b.clone();
    }

    @Override // defpackage.cj9
    public boolean isDisposed() {
        return this == INSTANCE;
    }

    @Override // defpackage.rcw
    public boolean isEmpty() {
        return true;
    }

    @Override // defpackage.rcw
    public boolean offer(Object obj) {
        throw new UnsupportedOperationException("Should not be called!");
    }

    @Override // defpackage.rcw
    public Object poll() throws Exception {
        return null;
    }

    @Override // defpackage.hur
    public int requestFusion(int i) {
        return i & 2;
    }

    public boolean offer(Object obj, Object obj2) {
        throw new UnsupportedOperationException("Should not be called!");
    }

    public static void complete(hnk hnkVar) {
        hnkVar.c(INSTANCE);
        hnkVar.a();
    }

    public static void error(Throwable th, oe5 oe5Var) {
        oe5Var.c(INSTANCE);
        oe5Var.onError(th);
    }

    public static void complete(oe5 oe5Var) {
        oe5Var.c(INSTANCE);
        oe5Var.a();
    }

    public static void error(Throwable th, hfw hfwVar) {
        hfwVar.c(INSTANCE);
        hfwVar.onError(th);
    }

    public static void error(Throwable th, hnk hnkVar) {
        hnkVar.c(INSTANCE);
        hnkVar.onError(th);
    }

    @Override // defpackage.rcw
    public void clear() {
    }

    @Override // defpackage.cj9
    public void dispose() {
    }
}
