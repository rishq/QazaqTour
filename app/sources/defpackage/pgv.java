package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class pgv implements d4e {
    public final /* synthetic */ rgv b;

    @Override // defpackage.d4e
    public final Object n(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        guh guhVar = (guh) obj2;
        long j = ((z1o) obj3).a;
        rgv rgvVar = this.b;
        long jA = rgvVar.a(guhVar, j);
        long jA2 = rgvVar.a(guhVar, ((z1o) obj4).a);
        rgvVar.m(zBooleanValue);
        return Boolean.valueOf(rgvVar.p(jA, jA2, ((Boolean) obj5).booleanValue(), (mfv) obj6));
    }
}
