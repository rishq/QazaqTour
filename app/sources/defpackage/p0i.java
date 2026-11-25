package defpackage;

import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class p0i implements y3e {
    public final /* synthetic */ byte b;
    public final /* synthetic */ mzh c;
    public final /* synthetic */ long d;
    public final /* synthetic */ int e;
    public final /* synthetic */ int f;

    public /* synthetic */ p0i(mzh mzhVar, long j, int i, int i2, byte b) {
        this.b = b;
        this.c = mzhVar;
        this.d = j;
        this.e = i;
        this.f = i2;
    }

    @Override // defpackage.y3e
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        byte b = this.b;
        int i = this.f;
        int i2 = this.e;
        long j = this.d;
        mzh mzhVar = this.c;
        int iIntValue = ((Integer) obj).intValue();
        int iIntValue2 = ((Integer) obj2).intValue();
        Function1 function1 = (Function1) obj3;
        switch (b) {
            case 0:
                int iG = e96.g(iIntValue + i2, j);
                int iF = e96.f(iIntValue2 + i, j);
                aaa aaaVar = aaa.b;
                aaaVar.getClass();
                return mzhVar.c.f0(iG, iF, aaaVar, function1);
            default:
                int iG2 = e96.g(iIntValue + i2, j);
                int iF2 = e96.f(iIntValue2 + i, j);
                aaa aaaVar2 = aaa.b;
                aaaVar2.getClass();
                return mzhVar.c.f0(iG2, iF2, aaaVar2, function1);
        }
    }
}
