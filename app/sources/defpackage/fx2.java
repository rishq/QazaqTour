package defpackage;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class fx2 {
    public static final /* synthetic */ AtomicIntegerFieldUpdater b = AtomicIntegerFieldUpdater.newUpdater(fx2.class, "notCompletedCount$volatile");
    public final dt8[] a;
    private volatile /* synthetic */ int notCompletedCount$volatile;

    public fx2(dt8[] dt8VarArr) {
        this.a = dt8VarArr;
        this.notCompletedCount$volatile = dt8VarArr.length;
    }
}
