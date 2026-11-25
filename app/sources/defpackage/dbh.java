package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class dbh extends khl {
    public static final dbh b = new dbh(ebh.class, "jvmFlags", "getJvmFlags(Lkotlin/metadata/KmProperty;)I", 1);

    @Override // defpackage.khl, defpackage.bgh
    public final Object get(Object obj) {
        dgh[] dghVarArr = ebh.a;
        return Integer.valueOf(uwm.z((lkh) obj).a);
    }

    @Override // defpackage.khl, defpackage.nfh
    public final void set(Object obj, Object obj2) {
        int iIntValue = ((Number) obj2).intValue();
        dgh[] dghVarArr = ebh.a;
        uwm.z((lkh) obj).a = iIntValue;
    }
}
