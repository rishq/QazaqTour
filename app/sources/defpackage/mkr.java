package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract class mkr extends okr implements cgh {
    public mkr(Class cls) {
        super(hw3.NO_RECEIVER, cls, "dataStore", "getDataStore(Landroid/content/Context;)Landroidx/datastore/core/DataStore;", 0);
    }

    @Override // defpackage.hw3
    public final aeh computeReflected() {
        return tos.a.i(this);
    }

    @Override // defpackage.dgh
    public final u59 getGetter() {
        return ((cgh) getReflected()).getGetter();
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((nkr) this).getGetter().call(obj, obj2);
    }

    public mkr() {
    }
}
